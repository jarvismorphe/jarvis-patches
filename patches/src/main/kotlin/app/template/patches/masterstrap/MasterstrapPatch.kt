package app.template.patches.masterstrap

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_MASTERSTRAP = Compatibility(
    name = "Masterstrap",
    packageName = "com.masterstrap.app",
    apkFileType = ApkFileType.XAPK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.4.2"))
)

@Suppress("unused")
val unlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Bypasses PairIP license checks and unlocks Plus and Max plan features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_MASTERSTRAP)

    execute {
        PairIpLicenseCheckFingerprint.method.addInstructions(0, "return-void")

        PremiumPlanFingerprint.method.addInstructions(
            0,
            """
                const-string v0, "Max"
                return-object v0
            """
        )
    }
}

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Blocks interstitial, app-open, and rewarded ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_MASTERSTRAP)

    execute {
        InterstitialAdFingerprint.method.addInstructions(0, "return-void")

        AppOpenAdFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        RewardedAdFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        ResumeAppOpenAdFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        ResumeInterstitialAdFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}
