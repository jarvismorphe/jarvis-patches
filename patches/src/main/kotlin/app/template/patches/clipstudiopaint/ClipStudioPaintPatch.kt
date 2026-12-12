package app.template.patches.clipstudiopaint

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_CLIPSTUDIOPAINT = Compatibility(
    name = "Clip Studio Paint",
    packageName = "jp.co.celsys.clipstudiopaint.googleplay",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "5.2.1"))
)

@Suppress("unused")
val clipStudioPaintPatch = patch(
    name = "Hide premium upsells",
    description = "Skips the premium trial prompt and starts a doodle-mode trial automatically.",
    default = true
) {
    compatibleWith(COMPATIBILITY_CLIPSTUDIOPAINT)

    execute {
        hidePremiumUpsells()
    }
}
