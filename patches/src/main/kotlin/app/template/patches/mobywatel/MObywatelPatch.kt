package app.template.patches.mobywatel

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_MOBYWATEL = Compatibility(
    name = "mObywatel",
    packageName = "pl.nask.mobywatel",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "4.87.0"))
)

@Suppress("unused")
val mObywatelPatch = patch(
    name = "No ads or paid tiers",
    description = "Keeps the app unchanged because this build contains no ads, in-app purchases, or local premium gates.",
    default = false
) {
    compatibleWith(COMPATIBILITY_MOBYWATEL)

    execute {}
}
