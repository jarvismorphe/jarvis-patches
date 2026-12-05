package app.template.patches.veicolo

import app.morphe.patcher.patch.PatchException
import java.io.File

internal const val BUNDLE_ASSET_PATH = "assets/index.android.bundle"
internal const val BUNDLE_LENGTH = 5_474_744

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
 * Returns false from useShouldShowAds in the Hermes bytecode (v96).
 *
 * Function 19432 at 0x004BD0EB starts with GetEnvironment, LoadFromEnvironment and GetById.
 * Replacing that sequence with LoadConstFalse(r0), Ret(r0) removes every JavaScript ad gate.
 */
internal val ADS_SITE = BundleSite(
    label = "useShouldShowAds",
    offset = 0x004BD0EB,
    expected = hexBytes("2900002e00000037000001144b"),
    replacement = hexBytes("79005c0000000037000001144b"),
)

/**
 * Forces the RevenueCat-derived isPlus value in the Hermes bytecode (v96).
 *
 * Function 15496 at 0x0044FF91 derives isPlus from customerInfo.entitlements.active.plus.
 * Its false path at 0x0044FFD9 loads false into r1; loading true unlocks local Plus features.
 */
internal val REVENUECAT_PLUS_SITE = BundleSite(
    label = "RevenueCat isPlus",
    offset = 0x0044FFD9,
    expected = hexBytes("79010800015c00"),
    replacement = hexBytes("78010800015c00"),
)

/**
 * Keeps the local account state Plus flag truthy after a user refresh.
 *
 * Function 15914 at 0x00457A9A normalizes the server's associated flag with two Not
 * instructions at 0x00457B3A and 0x00457B3D. Loading 0 into the first slot makes the
 * second Not produce a boolean true, so the Zustand user record retains local Plus access.
 */
internal val USER_STATE_PLUS_SITE = BundleSite(
    label = "local user isPlus",
    offset = 0x00457B3A,
    expected = hexBytes("0b0404"),
    replacement = hexBytes("6e0400"),
)

internal fun patchVeicoloBundle(bundle: File, vararg sites: BundleSite) {
    if (!bundle.exists()) {
        throw PatchException("$BUNDLE_ASSET_PATH was not found in the APK.")
    }

    val original = bundle.readBytes()
    if (original.size != BUNDLE_LENGTH) {
        throw PatchException(
            "$BUNDLE_ASSET_PATH has ${original.size} bytes, expected $BUNDLE_LENGTH. " +
                "This is not the supported Veicolo build.",
        )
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

private fun hexBytes(hex: String): ByteArray {
    val clean = hex.filterNot(Char::isWhitespace)
    require(clean.length % 2 == 0) { "Odd-length hex string" }
    return ByteArray(clean.length / 2) {
        clean.substring(it * 2, it * 2 + 2).toInt(16).toByte()
    }
}
