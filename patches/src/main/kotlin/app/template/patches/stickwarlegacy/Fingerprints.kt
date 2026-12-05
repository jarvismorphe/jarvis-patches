package app.template.patches.stickwarlegacy

import app.morphe.patcher.patch.PatchException
import java.io.File

internal const val AD_METADATA_PATH =
    "assets/bin/Data/Managed/Metadata/global-metadata.dat"
internal const val AD_METADATA_SIZE = 11_732_628

internal class MetadataSite(
    val label: String,
    val offset: Int,
    val expected: ByteArray,
    val replacement: ByteArray,
) {
    init {
        require(expected.isNotEmpty() && expected.size == replacement.size) {
            "$label must have equally sized, non-empty byte sequences"
        }
        require(offset >= 0 && offset + expected.size <= AD_METADATA_SIZE) {
            "$label lies outside the supported metadata"
        }
    }
}

/**
 * Replaces all three AdMob unit IDs in the IL2CPP metadata string blob.
 *
 * The game stores its interstitial, rewarded, and banner units consecutively at 0x96F1A.
 * Keeping the valid AdMob ID format while pointing at nonexistent units makes every ad load
 * return no fill without removing the game's owned AdMob account ID.
 */
internal val AD_UNIT_SITE = MetadataSite(
    label = "AdMob ad units",
    offset = 0x96F1A,
    expected = (
        "ca-app-pub-8773688456560649/3641605998" +
            "ca-app-pub-8773688456560649/6082884150" +
            "ca-app-pub-8773688456560649/7395965825"
        ).encodeToByteArray(),
    replacement = "ca-app-pub-0000000000000000/0000000000".repeat(3).encodeToByteArray(),
)

internal fun patchAdMobAdUnits(metadata: File, site: MetadataSite) {
    if (!metadata.exists()) {
        throw PatchException("$AD_METADATA_PATH was not found in the APK.")
    }

    val original = metadata.readBytes()
    if (original.size != AD_METADATA_SIZE) {
        throw PatchException(
            "$AD_METADATA_PATH has ${original.size} bytes, expected $AD_METADATA_SIZE. " +
                "This is not the supported Stick War: Legacy build.",
        )
    }

    val actual = original.copyOfRange(site.offset, site.offset + site.expected.size)
    when {
        actual.contentEquals(site.replacement) -> Unit
        actual.contentEquals(site.expected) -> {
            site.replacement.copyInto(original, site.offset)
            metadata.writeBytes(original)
        }
        else -> throw PatchException(
            "${site.label} signature did not match at " +
                "0x${site.offset.toString(16).uppercase()}.",
        )
    }
}
