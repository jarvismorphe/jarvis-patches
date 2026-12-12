package app.template.patches.tempmailtemporaryemail

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch

val COMPATIBILITY_TEMPMAILTEMPORARYEMAIL = Compatibility(
    name = "Temp Mail - Temporary Email",
    packageName = "com.tempmail",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.48"))
)

private val adEntrypoints = mapOf(
    "Lcom/google/android/gms/ads/MobileAds;" to setOf("initialize", "startPreload"),
    "Lcom/google/android/gms/ads/AdLoader;" to setOf("loadAd", "loadAds"),
    "Lcom/google/android/gms/ads/BaseAdView;" to setOf("loadAd"),
    "Lcom/google/android/gms/ads/interstitial/InterstitialAd;" to setOf("load"),
    "Lcom/google/android/gms/ads/rewarded/RewardedAd;" to setOf("load"),
    "Lcom/google/android/gms/ads/rewardedinterstitial/RewardedInterstitialAd;" to setOf("load"),
    "Lcom/google/android/gms/ads/appopen/AppOpenAd;" to setOf("load"),
    "Lcom/applovin/sdk/AppLovinSdk;" to setOf("initialize", "reinitialize"),
    "Lcom/applovin/mediation/ads/MaxAdView;" to setOf("loadAd"),
    "Lcom/applovin/mediation/ads/MaxInterstitialAd;" to setOf("loadAd"),
    "Lcom/applovin/mediation/ads/MaxRewardedAd;" to setOf("loadAd"),
    "Lcom/applovin/mediation/ads/MaxRewardedInterstitialAd;" to setOf("loadAd"),
    "Lcom/applovin/mediation/ads/MaxAppOpenAd;" to setOf("loadAd"),
    "Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;" to setOf("loadAd"),
    "Lcom/startapp/sdk/adsbase/StartAppSDK;" to setOf(
        "init",
        "enableMediationMode",
        "startNewSession"
    ),
    "Lcom/startapp/sdk/adsbase/StartAppAd;" to setOf("loadAd", "load", "showSplash")
)

@Suppress("unused")
val unlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Unlocks local premium access by bypassing the PairIP license check.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TEMPMAILTEMPORARYEMAIL)

    execute {
        PairIpSignatureFingerprint.method.addInstructions(0, "return-void")
        PairIpLicenseFingerprint.method.addInstructions(0, "return-void")

        FreePlanFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Disables the bundled ad SDKs and treats ad removal as active.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TEMPMAILTEMPORARYEMAIL)
    dependsOn(unlockPremiumPatch)

    execute {
        AdRemovedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        adEntrypoints.forEach { (classDescriptor, methodNames) ->
            runCatching {
                mutableClassDefBy(classDescriptor).methods
                    .filter { it.name in methodNames && it.returnType == "V" }
                    .forEach { it.addInstructions(0, "return-void") }
            }
        }
    }
}
