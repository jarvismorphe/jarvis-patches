package app.template.patches.wallpaperengine

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile

val COMPATIBILITY_WALLPAPERENGINE = Compatibility(
    name = "Wallpaper Engine",
    packageName = "io.wallpaperengine.weclient",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2.1.32"))
)

private const val VERSION_VALIDATOR_SYMBOL =
    "Java_io_wallpaperengine_wrapper_SceneLib_isWallpaperVersionValid"

@Suppress("unused")
val wallpaperEnginePatch = patch(
    name = "Allow all wallpaper versions",
    description = "Allows wallpaper packages with unsupported format versions to be imported.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WALLPAPERENGINE)

    execute {
        // Resolve the Java declaration first so the native symbol cannot silently drift.
        WallpaperVersionValidatorFingerprint.method

        patchNativeFunction(
            path = "lib/arm64-v8a/libscenejni.so",
            symbol = VERSION_VALIDATOR_SYMBOL,
            expected = byteArrayOf(
                0xFF.toByte(), 0x03, 0x04, 0xD1.toByte(),
                0xFD.toByte(), 0x7B, 0x0B, 0xA9.toByte()
            ),
            replacement = byteArrayOf(
                0x20, 0x00, 0x80.toByte(), 0x52,
                0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte()
            )
        )
        patchNativeFunction(
            path = "lib/armeabi-v7a/libscenejni.so",
            symbol = VERSION_VALIDATOR_SYMBOL,
            expected = byteArrayOf(
                0xF0.toByte(), 0xB5.toByte(), 0x03, 0xAF.toByte(),
                0x2D, 0xE9.toByte(), 0x00, 0x0F
            ),
            replacement = byteArrayOf(
                0x01, 0x20,
                0x70, 0x47
            )
        )
    }
}

private fun patchNativeFunction(
    path: String,
    symbol: String,
    expected: ByteArray,
    replacement: ByteArray
) {
    val file = resourceFile(path)
    val bytes = file.readBytes()
    val symbolAddress = bytes.dynamicSymbolAddress(symbol, path)
    val fileOffset = bytes.virtualAddressToFileOffset(symbolAddress, path)

    if (!bytes.copyOfRange(fileOffset, fileOffset + expected.size).contentEquals(expected)) {
        throw PatchException("Unexpected bytes in $symbol.")
    }

    replacement.copyInto(bytes, fileOffset)
    file.writeBytes(bytes)
}

private fun ByteArray.dynamicSymbolAddress(symbol: String, path: String): Long {
    requireElf(path)

    val is64Bit = this[4].toInt() == 2
    val sectionOffset = if (is64Bit) u64(0x28) else u32(0x20).toLong()
    val sectionEntrySize = u16(if (is64Bit) 0x3A else 0x2E)
    val sectionCount = u16(if (is64Bit) 0x3C else 0x30)
    var dynamicSymbolsOffset = -1L
    var dynamicSymbolsSize = 0
    var dynamicSymbolsEntrySize = 0
    var dynamicSymbolsLink = -1
    var dynamicStringsOffset = -1L

    repeat(sectionCount) { index ->
        val section = sectionOffset + index.toLong() * sectionEntrySize
        val type = u32(section + 4)
        when (type) {
            3 -> if (index == dynamicSymbolsLink) {
                dynamicStringsOffset =
                    (if (is64Bit) u64(section + 24) else u32(section + 16).toLong())
            }

            11 -> {
                dynamicSymbolsOffset =
                    (if (is64Bit) u64(section + 24) else u32(section + 16).toLong())
                dynamicSymbolsSize = (if (is64Bit) u64(section + 32) else u32(section + 20).toLong()).toInt()
                dynamicSymbolsEntrySize = if (is64Bit) {
                    u64(section + 56).toInt()
                } else {
                    u32(section + 36)
                }
                dynamicSymbolsLink =
                    u32(if (is64Bit) section + 40 else section + 24)
            }
        }
    }

    if (dynamicSymbolsOffset < 0 || dynamicStringsOffset < 0) {
        throw PatchException("Could not locate dynamic symbols in $path.")
    }

    val symbolBytes = symbol.encodeToByteArray()
    repeat(dynamicSymbolsSize / dynamicSymbolsEntrySize) { index ->
        val entry = dynamicSymbolsOffset + index.toLong() * dynamicSymbolsEntrySize
        val nameOffset = u32(entry)
        val candidate = copyOfRange(
            (dynamicStringsOffset + nameOffset).toInt(),
            (dynamicStringsOffset + nameOffset).toInt() + symbolBytes.size
        )
        if (!candidate.contentEquals(symbolBytes)) return@repeat

        val value = if (is64Bit) u64(entry + 8) else u32(entry + 4).toLong()
        return if (is64Bit) value else value and -2L
    }

    throw PatchException("Could not find native symbol $symbol in $path.")
}

private fun ByteArray.virtualAddressToFileOffset(address: Long, path: String): Int {
    requireElf(path)

    val is64Bit = this[4].toInt() == 2
    val programOffset = if (is64Bit) u64(0x20) else u32(0x1C).toLong()
    val programEntrySize = u16(if (is64Bit) 0x36 else 0x2A)
    val programCount = u16(if (is64Bit) 0x38 else 0x2C)

    repeat(programCount) { index ->
        val program = programOffset + index.toLong() * programEntrySize
        if (u32(program) != 1) return@repeat

        val offset = if (is64Bit) u64(program + 8) else u32(program + 4).toLong()
        val virtualAddress = if (is64Bit) u64(program + 16) else u32(program + 8).toLong()
        val fileSize = if (is64Bit) u64(program + 32) else u32(program + 16).toLong()
        if (address >= virtualAddress && address < virtualAddress + fileSize) {
            return (offset + address - virtualAddress).toInt()
        }
    }

    throw PatchException("Could not map native symbol address in $path.")
}

private fun ByteArray.requireElf(path: String) {
    if (size < 4 || this[0] != 0x7F.toByte() || this[1] != 'E'.code.toByte() ||
        this[2] != 'L'.code.toByte() || this[3] != 'F'.code.toByte()
    ) {
        throw PatchException("$path is not an ELF library.")
    }
}

private fun ByteArray.u16(offset: Int): Int =
    (this[offset].toInt() and 0xFF) or ((this[offset + 1].toInt() and 0xFF) shl 8)

private fun ByteArray.u32(offset: Int): Int =
    (this[offset].toInt() and 0xFF) or
        ((this[offset + 1].toInt() and 0xFF) shl 8) or
        ((this[offset + 2].toInt() and 0xFF) shl 16) or
        ((this[offset + 3].toInt() and 0xFF) shl 24)

private fun ByteArray.u32(offset: Long): Int = u32(offset.toInt())

private fun ByteArray.u64(offset: Long): Long =
    (u32(offset).toLong() and 0xFFFFFFFFL) or
        (u32(offset + 4).toLong() shl 32)
