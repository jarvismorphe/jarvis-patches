package app.template.patches.zetaaichatstoryplay

import app.morphe.patcher.patch.PatchException
import java.io.File

internal const val BUNDLE_ASSET_PATH = "assets/index.android.bundle"
internal const val BUNDLE_LENGTH = 14_976_104
internal const val BUNDLE_VERSION = 99

private val HERMES_MAGIC = hexBytes("c61fbc03c103191f")

internal class BundleSite(
    val label: String,
    val offset: Int,
    val expected: ByteArray,
    val replacement: ByteArray,
) {
    init {
        require(expected.isNotEmpty() && expected.size == replacement.size) {
            "$label must have equally sized, non-empty byte sequences"
        }
        require(offset >= 0 && offset + expected.size <= BUNDLE_LENGTH) {
            "$label lies outside the supported bundle"
        }
    }
}

/**
 * Returns true from isAdShowBlocked in the Hermes bytecode (v99).
 *
 * Function 21421 at 0x0088B815 checks the active ad guard and returns false when no ad is
 * in flight. Loading true and returning immediately makes every interstitial and rewarded
 * ad request stop before the native AppLovin show path.
 */
internal val ADS_SITE = BundleSite(
    label = "isAdShowBlocked",
    offset = 0x0088B815,
    expected = hexBytes("3403003b020304"),
    replacement = hexBytes("950076003b0203"),
)

/**
 * Treats a NONE Zeta Pass response as PRO_ONLY in the Hermes bytecode (v99).
 *
 * useUserTier at 0x0087B745 compares the subscription response type with "NONE" before
 * constructing the tier consumed by local feature gates. Loading "PRO_ONLY" instead makes a
 * free account pass that branch and produce the existing PRO tier object.
 */
internal val TIER_SITE = BundleSite(
    label = "useUserTier",
    offset = 0x0087B851,
    expected = hexBytes("9005b198"),
    replacement = hexBytes("90059633"),
)

internal fun patchZetaBundle(bundle: File, vararg sites: BundleSite) {
    if (!bundle.exists()) {
        throw PatchException("$BUNDLE_ASSET_PATH was not found in the APK.")
    }

    val original = bundle.readBytes()
    if (original.size != BUNDLE_LENGTH) {
        throw PatchException(
            "$BUNDLE_ASSET_PATH has ${original.size} bytes, expected $BUNDLE_LENGTH. " +
                "This is not the supported zeta build.",
        )
    }
    if (!original.copyOfRange(0, HERMES_MAGIC.size).contentEquals(HERMES_MAGIC) ||
        original.u32(8) != BUNDLE_VERSION
    ) {
        throw PatchException("$BUNDLE_ASSET_PATH is not Hermes bytecode version $BUNDLE_VERSION.")
    }

    val patched = original.copyOf()
    var changed = false
    sites.forEach { site ->
        val actual = patched.copyOfRange(site.offset, site.offset + site.expected.size)
        when {
            actual.contentEquals(site.replacement) -> Unit
            actual.contentEquals(site.expected) -> {
                site.replacement.copyInto(patched, site.offset)
                changed = true
            }
            else -> throw PatchException(
                "${site.label} bytecode signature did not match at " +
                    "0x${site.offset.toString(16).uppercase()}.",
            )
        }
    }

    if (changed) bundle.writeBytes(patched)
}

private fun ByteArray.u32(offset: Int): Int =
    (this[offset].toInt() and 0xFF) or
        ((this[offset + 1].toInt() and 0xFF) shl 8) or
        ((this[offset + 2].toInt() and 0xFF) shl 16) or
        ((this[offset + 3].toInt() and 0xFF) shl 24)

private fun hexBytes(hex: String): ByteArray {
    val clean = hex.filterNot(Char::isWhitespace)
    require(clean.length % 2 == 0) { "Odd-length hex string" }
    return ByteArray(clean.length / 2) {
        clean.substring(it * 2, it * 2 + 2).toInt(16).toByte()
    }
}
