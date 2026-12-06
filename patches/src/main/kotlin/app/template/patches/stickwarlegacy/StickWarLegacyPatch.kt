package app.template.patches.stickwarlegacy

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.rawResourcePatch

val COMPATIBILITY_STICKWARLEGACY = Compatibility(
    name = "Stick War: Legacy",
    packageName = "com.maxgames.stickwarlegacy",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2026.1.983"))
)

@Suppress("unused")
val stickWarLegacyPatch = rawResourcePatch(
    name = "Remove ads",
    description = "Removes interstitial, rewarded, and banner ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_STICKWARLEGACY)

    execute {
        patchAdMobAdUnits(get(AD_METADATA_PATH), AD_UNIT_SITE)
    }
}
