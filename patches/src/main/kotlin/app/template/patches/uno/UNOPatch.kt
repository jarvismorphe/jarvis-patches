package app.template.patches.uno

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_UNO = Compatibility(
    name = "UNO",
    packageName = "com.matteljv.uno",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.18.7042")),
)

private const val COMPLETE_PURCHASE = """
    invoke-static {p1, p2}, Lapp/template/extension/uno/PurchaseHandler;->completePurchase(Ljava/lang/Object;Ljava/lang/Object;)V
    return-void
"""

private const val COMPLETE_RESTORED_ORDER = """
    invoke-static {p1}, Lapp/template/extension/uno/PurchaseHandler;->completeRestore(Ljava/lang/Object;)V
    return-void
"""

@Suppress("unused")
val unlockPremiumPatch = patch(
    name = "Unlock premium features",
    description = "Completes in-app purchases and restores without contacting the store.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_UNO)

    extendWith("extensions/extension.mpe")

    execute {
        PurchaseFingerprint.method.addInstructions(0, COMPLETE_PURCHASE)
        SubscriptionPurchaseFingerprint.method.addInstructions(0, COMPLETE_PURCHASE)
        RestoreOrderFingerprint.method.addInstructions(0, COMPLETE_RESTORED_ORDER)
    }
}

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Prevents banner, interstitial, and fallback ads from being shown.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_UNO)

    execute {
        ShowBannerFingerprint.method.addInstructions(0, "return-void")
        ShowBannerWithPositionFingerprint.method.addInstructions(0, "return-void")
        ShowDefaultAdFingerprint.method.addInstructions(0, "return-void")
        ShowInterstitialFingerprint.method.addInstructions(0, "return-void")
        StaticShowDefaultAdFingerprint.method.addInstructions(0, "return-void")
    }
}
