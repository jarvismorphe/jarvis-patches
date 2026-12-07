package app.template.patches.plagueinc

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_PLAGUEINC = Compatibility(
    name = "Plague Inc.",
    packageName = "com.miniclip.plagueinc",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.24.2"))
)

@Suppress("unused")
val plagueIncPatch = patch(
    name = "Remove ads",
    description = "Removes banner and rewarded video ads, including the in-game premium promotion.",
    default = true
) {
    compatibleWith(COMPATIBILITY_PLAGUEINC)

    execute {
        OnGameSessionStartedFingerprint.method.addInstructions(
            0,
            """
                invoke-direct {p0}, Lcom/miniclip/plagueinc/AdController;->hideNdemicAd()V
                return-void
            """
        )

        CreateRewardedAdFingerprint.method.addInstructions(
            0,
            """
                if-eqz p1, :plague_skip_reward
                invoke-interface {p1}, Ljava/lang/Runnable;->run()V
                :plague_skip_reward
                if-eqz p3, :plague_skip_close
                invoke-interface {p3}, Ljava/lang/Runnable;->run()V
                :plague_skip_close
                return-void
            """
        )
    }
}
