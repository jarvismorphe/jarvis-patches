package app.template.patches.zoomworkplace

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_ZOOMWORKPLACE = Compatibility(
    name = "Zoom Workplace",
    packageName = "us.zoom.videomeetings",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "7.2.5.45052"))
)

@Suppress("unused")
val zoomWorkplaceHidePremiumUpsellsPatch = patch(
    name = "Hide premium upsells",
    description = "Hides premium subscription upsells.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ZOOMWORKPLACE)

    execute {
        PurchaseQualificationFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}
