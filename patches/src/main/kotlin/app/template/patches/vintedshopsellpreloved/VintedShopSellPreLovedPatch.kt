package app.template.patches.vintedshopsellpreloved

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_VINTEDSHOPSELLPRELOVED

private const val SKIP_FULLSCREEN_AD = """
    if-eqz p2, :skip_callback
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :skip_callback
    return-void
"""

@Suppress("unused")
val vintedShopSellPreLovedPatch = patch(
    name = "Remove ads",
    description = "Removes banner, app open, interstitial, and rewarded ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VINTEDSHOPSELLPRELOVED)

    execute {
        EmpowerBannerAdFingerprint.method.addInstructions(0, "return-void")
        EmpowerAppOpenAdFingerprint.method.addInstructions(0, SKIP_FULLSCREEN_AD)
        EmpowerInterstitialAdFingerprint.method.addInstructions(0, SKIP_FULLSCREEN_AD)
        EmpowerRewardedAdFingerprint.method.addInstructions(0, SKIP_FULLSCREEN_AD)
    }
}
