package app.template.patches.scorehero

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_SCOREHERO = Compatibility(
    name = "Score! Hero",
    packageName = "com.firsttouchgames.story",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "4.300"))
)

@Suppress("unused")
val scoreHeroPatch = patch(
    name = "Unlock premium and remove ads",
    description = "Unlocks premium features and ad removal by treating all local purchases as owned and bypassing PairIP protection.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SCOREHERO)

    execute {
        PairIpSignatureFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        PairIpLicenseInitializationFingerprint.method.addInstructions(0, "return-void")

        LicenseCheckResultFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        IapHasPurchasedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
