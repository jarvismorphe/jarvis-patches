package app.template.patches.vintedshopsellpreloved

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

private const val EMPOWER_MANAGER = "Lnet/empower/mobile/ads/api/EMAManager;"

internal object EmpowerBannerAdFingerprint : Fingerprint(
    definingClass = "Lnet/empower/mobile/ads/compose/EmpowerBannerAdKt;",
    name = "EmpowerBannerAd",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = listOf(
        "Lltc;",
        "Ljava/lang/String;",
        "Landroid/content/Context;",
        "Landroidx/lifecycle/LifecycleOwner;",
        "Lt44;",
        "I",
        "I"
    )
)

internal object EmpowerAppOpenAdFingerprint : Fingerprint(
    definingClass = EMPOWER_MANAGER,
    name = "showEmpowerAppOpen",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = listOf(
        "Ljava/lang/String;",
        "Landroid/app/Activity;",
        "Lkotlin/jvm/functions/Function0;"
    )
)

internal object EmpowerInterstitialAdFingerprint : Fingerprint(
    definingClass = EMPOWER_MANAGER,
    name = "showEmpowerInterstitial",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = listOf(
        "Ljava/lang/String;",
        "Landroid/app/Activity;",
        "Lkotlin/jvm/functions/Function0;"
    )
)

internal object EmpowerRewardedAdFingerprint : Fingerprint(
    definingClass = EMPOWER_MANAGER,
    name = "showEmpowerRewarded",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = listOf(
        "Ljava/lang/String;",
        "Landroid/app/Activity;",
        "Lkotlin/jvm/functions/Function0;"
    )
)
