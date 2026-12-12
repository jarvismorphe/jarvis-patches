package app.template.patches.vphoneosandroidemulator

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_VPHONEOSANDROIDEMULATOR

private val adEntrypoints = mapOf(
    "Lcom/vphonegaga/titan/ads/ADHelper;" to setOf(
        "initialize",
        "initialize_disabled",
        "loadLauncherAD",
        "loadSplashAd",
        "loadStartAd",
        "onPluginInitialized",
        "processPendingLoads",
        "showLauncherAd",
        "showSplashAd",
        "showStartAd"
    ),
    "Lcom/vphonegaga/titan/ads/AppLovinADHelper;" to setOf(
        "init",
        "loadInterstitialAD",
        "loadNativeAD",
        "showInterstitialAD",
        "showNativeAD"
    ),
    "Lcom/vphonegaga/titan/ads/GDTAdHelper;" to setOf(
        "init",
        "loadInterstitialAD",
        "loadSplashAD",
        "showInterstitialAD",
        "showSplashAD"
    ),
    "Lcom/vphonegaga/titan/ads/TTADHelper;" to setOf(
        "init",
        "loadAppBinderAd",
        "loadFullScreenVideoAD",
        "loadSplashAdAsync",
        "showFullScreenVideoAD",
        "showSplashAd"
    ),
    "Lcom/vphonegaga/titan/ads/MobileAdsHelper;" to setOf(
        "init",
        "loadInterstitialAd",
        "loadSplashAd",
        "showInterstitialAd",
        "showSplashAd"
    )
)

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Stops the app's launcher, splash, native, interstitial and rewarded ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VPHONEOSANDROIDEMULATOR)

    execute {
        adEntrypoints.forEach { (classDescriptor, methodNames) ->
            val methods = mutableClassDefBy(classDescriptor).methods

            methodNames.forEach { methodName ->
                val method = methods.singleOrNull { it.name == methodName }
                    ?: error("Remove ads: $methodName not found in $classDescriptor")
                check(method.returnType == "V") {
                    "Remove ads: $methodName in $classDescriptor does not return void"
                }
                method.addInstructions(0, "return-void")
            }
        }
    }
}
