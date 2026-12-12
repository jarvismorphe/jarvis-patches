package app.template.patches.hellochinese

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import java.io.IOException

private val nativeReplacements = listOf(
    "00008012a03700b9" to "00008052a03700b9",
    "01c00051a05340f9010400b9" to "01008052a05340f9010400b9",
)

private fun String.hexBytes() =
    chunked(2).map { it.toInt(radix = 16).toByte() }.toByteArray()

private fun ByteArray.findPattern(pattern: ByteArray): Int {
    if (pattern.isEmpty() || pattern.size > size) {
        return -1
    }

    for (offset in 0..size - pattern.size) {
        if (pattern.indices.all { this[offset + it] == pattern[it] }) {
            return offset
        }
    }

    return -1
}

private fun patchNativeLibrary(path: String) {
    val library = resourceFile(path)
    val bytes = library.readBytes()

    nativeReplacements.forEach { (search, replacement) ->
        val from = search.hexBytes()
        val to = replacement.hexBytes()
        val offset = bytes.findPattern(from)
        if (offset < 0) {
            throw IOException("Could not find native signature in $path: $search")
        }

        to.copyInto(bytes, destinationOffset = offset)
    }

    library.writeBytes(bytes)
}

@Suppress("unused")
val helloChinesePatch = patch(
    name = "Enable Premium",
    description = "Enables app features locked behind the subscription paywall.",
    default = true,
) {
    compatibleWith(
        Compatibility(
            name = "HelloChinese",
            packageName = "com.hellochinese",
            apkFileType = ApkFileType.APKM,
            appIconColor = 0xFF0045,
            targets = listOf(AppTarget(version = "7.11.4")),
        ),
    )

    execute {
        patchNativeLibrary("lib/arm64-v8a/libalg.so")

        AuthInvalidFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """,
        )
        PremiumUserTypeFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """,
        )
        PaidUserTypeFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """,
        )
    }
}
