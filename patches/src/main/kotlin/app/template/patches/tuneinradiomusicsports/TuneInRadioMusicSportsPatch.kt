package app.template.patches.tuneinradiomusicsports

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_TUNEINRADIOMUSICSPORTS = Compatibility(
    name = "TuneIn Radio: Music & Sports",
    packageName = "tunein.player",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "35.2"))
)

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Removes banner, interstitial, audio, and preroll ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TUNEINRADIOMUSICSPORTS)

    execute {
        listOf(
            AdsDisabledFingerprint,
            PrerollsDisabledFingerprint,
            PremiumUserFingerprint
        ).forEach { fingerprint ->
            fingerprint.method.addInstructions(
                0,
                """
                    const/4 v0, 0x0
                    return v0
                """
            )
        }
    }
}

@Suppress("unused")
val unlockPremiumPatch = patch(
    name = "Unlock Premium",
    description = "Unlocks locally available TuneIn Premium features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TUNEINRADIOMUSICSPORTS)

    execute {
        SubscriptionStatusFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
