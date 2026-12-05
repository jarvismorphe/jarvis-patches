package app.template.patches.uno

import app.morphe.patcher.Fingerprint

private const val OMNI_SDK_API_MANAGER = "Lcom/mattel/nosdk/OmniSdkApiManager;"
private const val PAYMENT_PARAMS = "Lcom/mattel/nosdk/bean/PaymentParams;"
private const val PAYMENT_CALLBACK = "Lcom/mattel/nosdk/callback/SdkPaymentCallback;"
private const val MATTEL_AD_SDK = "Lcom/mattel/ad/MattelAdSdk;"
private const val ACTIVITY = "Landroid/app/Activity;"
private const val AD_SIZE = "Lcom/mattel/ad/bean/MattelAdSize;"

internal object PurchaseFingerprint : Fingerprint(
    definingClass = OMNI_SDK_API_MANAGER,
    name = "pay",
    returnType = "V",
    parameters = listOf(PAYMENT_PARAMS, PAYMENT_CALLBACK),
)

internal object SubscriptionPurchaseFingerprint : Fingerprint(
    definingClass = OMNI_SDK_API_MANAGER,
    name = "paySub",
    returnType = "V",
    parameters = listOf(PAYMENT_PARAMS, PAYMENT_CALLBACK),
)

internal object RestoreOrderFingerprint : Fingerprint(
    definingClass = OMNI_SDK_API_MANAGER,
    name = "setRestoreOrderCallback",
    returnType = "V",
    parameters = listOf(PAYMENT_CALLBACK),
)

internal object ShowBannerFingerprint : Fingerprint(
    definingClass = MATTEL_AD_SDK,
    name = "showBannerAd",
    returnType = "V",
    parameters = listOf(ACTIVITY, AD_SIZE, "I"),
)

internal object ShowBannerWithPositionFingerprint : Fingerprint(
    definingClass = MATTEL_AD_SDK,
    name = "showBannerAd",
    returnType = "V",
    parameters = listOf(ACTIVITY, AD_SIZE, "I", "I"),
)

internal object ShowDefaultAdFingerprint : Fingerprint(
    definingClass = MATTEL_AD_SDK,
    name = "showDefaultAd",
    returnType = "V",
    parameters = listOf(ACTIVITY, "I"),
)

internal object ShowInterstitialFingerprint : Fingerprint(
    definingClass = MATTEL_AD_SDK,
    name = "showInterstitialAd",
    returnType = "V",
    parameters = listOf(ACTIVITY),
)

internal object StaticShowDefaultAdFingerprint : Fingerprint(
    definingClass = "Lcom/mattel/ad/custom/DefaultAdManager;",
    name = "showDefaultAd",
    returnType = "V",
    parameters = listOf(ACTIVITY, "I"),
)
