package app.template.patches.angrybirds2

import app.morphe.patcher.patch.PatchException
import java.io.File

internal const val LIBIL2CPP_ARM64 = "lib/arm64-v8a/libil2cpp.so"
internal const val LIBIL2CPP_ARM64_LENGTH = 142_702_240
internal const val LIBIL2CPP_ARMV7 = "lib/armeabi-v7a/libil2cpp.so"
internal const val LIBIL2CPP_ARMV7_LENGTH = 122_516_532

internal class NativeSite(
    val label: String,
    val offset: Int,
    val expected: ByteArray,
    val replacement: ByteArray,
)

internal val ARM64_NATIVE_SITES = listOf(
    NativeSite(
        label = "Wallet.Gems",
        offset = 0x3D19704,
        expected = hexBytes("0040009101000014"),
        replacement = hexBytes("E0FF8F52C0035FD6"),
    ),
    NativeSite(
        label = "Wallet.SecondaryCurrency",
        offset = 0x3D19944,
        expected = hexBytes("0000019171FFFF17"),
        replacement = hexBytes("E0FF8F52C0035FD6"),
    ),
    NativeSite(
        label = "Wallet.FreeBirdTokens",
        offset = 0x3D1994C,
        expected = hexBytes("006001916FFFFF17"),
        replacement = hexBytes("E0FF8F52C0035FD6"),
    ),
    NativeSite(
        label = "Wallet.TOFExpressTickets",
        offset = 0x3D19964,
        expected = hexBytes("00C0019169FFFF17"),
        replacement = hexBytes("E0FF8F52C0035FD6"),
    ),
    NativeSite(
        label = "Wallet.TOFEntryTickets",
        offset = 0x3D1997C,
        expected = hexBytes("0020029163FFFF17"),
        replacement = hexBytes("E0FF8F52C0035FD6"),
    ),
    NativeSite(
        label = "Wallet.ArenaTickets",
        offset = 0x3D19994,
        expected = hexBytes("008002915DFFFF17"),
        replacement = hexBytes("E0FF8F52C0035FD6"),
    ),
    NativeSite(
        label = "PlayerGemWallet.CanAfford",
        offset = 0x3C13CE0,
        expected = hexBytes("1F00136B"),
        replacement = hexBytes("1F00006B"),
    ),
    NativeSite(
        label = "PlayerGemWallet purchase deduction",
        offset = 0x3C13D60,
        expected = hexBytes("E103134B"),
        replacement = hexBytes("E1031F2A"),
    ),
    NativeSite(
        label = "PlayerBlackPearlWallet.CanAfford",
        offset = 0x3C1358C,
        expected = hexBytes("1F00136B"),
        replacement = hexBytes("1F00006B"),
    ),
    NativeSite(
        label = "PlayerBlackPearlWallet purchase deduction",
        offset = 0x3C1360C,
        expected = hexBytes("E103134B"),
        replacement = hexBytes("E1031F2A"),
    ),
)

internal val ARMV7_NATIVE_SITES = listOf(
    NativeSite(
        label = "Wallet.Gems",
        offset = 0x244DE7C,
        expected = hexBytes("080080E2FFFFFFEA"),
        replacement = hexBytes("FF0F07E31EFF2FE1"),
    ),
    NativeSite(
        label = "Wallet.SecondaryCurrency",
        offset = 0x244E13C,
        expected = hexBytes("280080E24FFFFFEA"),
        replacement = hexBytes("FF0F07E31EFF2FE1"),
    ),
    NativeSite(
        label = "Wallet.FreeBirdTokens",
        offset = 0x244E144,
        expected = hexBytes("380080E24DFFFFEA"),
        replacement = hexBytes("FF0F07E31EFF2FE1"),
    ),
    NativeSite(
        label = "Wallet.TOFExpressTickets",
        offset = 0x244E160,
        expected = hexBytes("480080E246FFFFEA"),
        replacement = hexBytes("FF0F07E31EFF2FE1"),
    ),
    NativeSite(
        label = "Wallet.TOFEntryTickets",
        offset = 0x244E17C,
        expected = hexBytes("580080E23FFFFFEA"),
        replacement = hexBytes("FF0F07E31EFF2FE1"),
    ),
    NativeSite(
        label = "Wallet.ArenaTickets",
        offset = 0x244E198,
        expected = hexBytes("680080E238FFFFEA"),
        replacement = hexBytes("FF0F07E31EFF2FE1"),
    ),
    NativeSite(
        label = "PlayerGemWallet.CanAfford",
        offset = 0x2316790,
        expected = hexBytes("040050E1"),
        replacement = hexBytes("000050E1"),
    ),
    NativeSite(
        label = "PlayerGemWallet purchase deduction",
        offset = 0x2316810,
        expected = hexBytes("001066E2"),
        replacement = hexBytes("0010A0E3"),
    ),
    NativeSite(
        label = "PlayerBlackPearlWallet.CanAfford",
        offset = 0x2315F04,
        expected = hexBytes("040050E1"),
        replacement = hexBytes("000050E1"),
    ),
    NativeSite(
        label = "PlayerBlackPearlWallet purchase deduction",
        offset = 0x2315F84,
        expected = hexBytes("001066E2"),
        replacement = hexBytes("0010A0E3"),
    ),
)

internal fun patchLibil2cpp(
    file: File,
    path: String,
    expectedLength: Int,
    sites: List<NativeSite>,
) {
    if (!file.exists()) {
        throw PatchException("$path was not found in the APK.")
    }

    val original = file.readBytes()
    if (original.size != expectedLength) {
        throw PatchException(
            "$path has ${original.size} bytes, expected $expectedLength. " +
                "This is not the supported game build.",
        )
    }

    val patched = original.copyOf()
    var changed = false
    sites.forEach { site ->
        require(site.expected.size == site.replacement.size) {
            "${site.label} must use equally sized byte sequences."
        }
        require(site.offset >= 0 && site.offset + site.expected.size <= patched.size) {
            "${site.label} lies outside the supported library."
        }

        val actual = patched.copyOfRange(site.offset, site.offset + site.expected.size)
        when {
            actual.contentEquals(site.replacement) -> Unit
            actual.contentEquals(site.expected) -> {
                site.replacement.copyInto(patched, site.offset)
                changed = true
            }
            else -> throw PatchException(
                "${site.label} signature did not match at " +
                    "0x${site.offset.toString(16).uppercase()}.",
            )
        }
    }

    if (changed) file.writeBytes(patched)
}

private fun hexBytes(hex: String): ByteArray {
    val clean = hex.filterNot(Char::isWhitespace)
    require(clean.length % 2 == 0) { "Odd-length hex string." }
    return ByteArray(clean.length / 2) {
        clean.substring(it * 2, it * 2 + 2).toInt(16).toByte()
    }
}
