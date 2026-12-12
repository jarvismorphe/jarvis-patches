package app.template.patches.pinedramashortdramas

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_PINEDRAMASHORTDRAMAS = Compatibility(
    name = "PineDrama - Short Dramas",
    packageName = "com.ss.android.ttmd.video",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "48.0.4"))
)

@Suppress("unused")
val pineDramaShortDramasPatch = patch(
    name = "Hide premium upsells",
    description = "Hides premium subscription upsells.",
    default = true
) {
    compatibleWith(COMPATIBILITY_PINEDRAMASHORTDRAMAS)

    execute {
        PineDramaSubscriptionEnabledFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}
