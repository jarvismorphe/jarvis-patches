package app.template.patches.elevatebraintraininggames

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_ELEVATEBRAINTRAININGGAMES = Compatibility(
    name = "Elevate - Brain Training Games",
    packageName = "com.wonder",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "5.257.0"))
)

@Suppress("unused")
val elevateBrainTrainingGamesPatch = patch(
    name = "Unlock premium and remove ads",
    description = "Treats the account as a lifetime subscriber, unlocking local premium features and removing ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ELEVATEBRAINTRAININGGAMES)

    execute {
        SubscriptionActiveFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        SubscriptionExpirationFingerprint.method.addInstructions(
            0,
            """
                const-wide v0, 0x41fd63c37f000000L
                return-wide v0
            """
        )
    }
}
