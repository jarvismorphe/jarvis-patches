package app.template.patches.jkupdatesjobsjknewsmocks

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_JKUPDATESJOBSJKNEWSMOCKS = Compatibility(
    name = "JKUpdates Jobs, JK News, Mocks",
    packageName = "in.jkupdates.JKUpdates",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.0.7"))
)

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks Pro and in-app purchased features and bypasses the PairIP license check.",
    default = true
) {
    compatibleWith(COMPATIBILITY_JKUPDATESJOBSJKNEWSMOCKS)

    execute {
        PairIpLicenseCheckFingerprint.method.addInstructions(0, "return-void")

        CheckProSubscriptionFingerprint.method.addInstructions(
            0,
            """
                invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
                move-result-object v0
                return-void
            """
        )

        CheckOnlyProSubscriptionFingerprint.method.addInstructions(
            0,
            """
                invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
                move-result-object v0
                return-void
            """
        )

        IsSubscribedFingerprint.method.addInstructions(
            0,
            """
                const/4 v2, 0x1
                invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
                move-result-object v2
                return-object v2
            """
        )

        CheckInAppPurchasedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                const/4 v1, 0x1
                invoke-static {v1}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;
                move-result-object v2
                move-object v3, p1
                invoke-interface {v3, v0, v2, v2}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                move-result-object v0
                sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
                return-object v0
            """
        )

        TabAdapterProFilterFingerprint.method.addInstructions(0, "return-object p1")
        PostViewProFilterFingerprint.method.addInstructions(0, "return-object p1")
    }
}

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Removes AppLovin and AdMob advertisements.",
    default = true
) {
    compatibleWith(COMPATIBILITY_JKUPDATESJOBSJKNEWSMOCKS)
    dependsOn(unlockProPatch)

    execute {
        RewardedAdRequiredFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}
