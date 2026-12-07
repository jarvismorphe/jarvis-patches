package app.template.patches.tradingview

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.addInstructionsWithLabels
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.morphe.patcher.util.smali.ExternalLabel

private const val BANNER_MODEL_PACKAGE =
    "Lcom/tradingview/tradingviewapp/feature/banner/api/model"
private const val MENU_STATE =
    "Lcom/tradingview/tradingviewapp/feature/menu/impl/state/MenuSectionState;"
private const val REFER_FRIEND_ITEM =
    "Lcom/tradingview/tradingviewapp/feature/menu/impl/state/MenuItem\$ReferFriend;"
private const val PAYMENT_ERROR_BANNER =
    "$BANNER_MODEL_PACKAGE/ProfileBanner\$PaymentErrorBanner;"
private const val GO_PRO_WATCHLIST_BANNER =
    "$BANNER_MODEL_PACKAGE/GoProWatchlistBanner;"
private const val BLACK_FRIDAY_TEASER_BANNER =
    "$BANNER_MODEL_PACKAGE/WatchlistBanner\$BlackFridayTeaserHeader;"

val COMPATIBILITY_TRADINGVIEW = Compatibility(
    name = "TradingView",
    packageName = "com.tradingview.tradingviewapp",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.20.79.0.1002355"))
)

@Suppress("unused")
val tradingViewPatch = patch(
    name = "Hide premium upsells",
    description = "Hides premium upgrade prompts, banners, paywalls, and GoPro advertisements.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TRADINGVIEW)

    execute {
        PaywallPushFingerprint.method.returnUnit()
        GoProActionFingerprint.method.addInstructions(0, "return-void")
        ForcePromoFingerprint.method.returnNull()
        ProfileBannerFingerprint.method.hideNonPaymentBanners()
        ProfileMenuFingerprint.method.returnOnlyReferFriend()
        WatchlistBannerFingerprint.method.hideGoProBanners()
        GoProAdFingerprint.method.addInstructions(0, "return-void")
    }
}

private fun MutableMethod.returnUnit() = addInstructions(
    0,
    """
        sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
        return-object v0
    """
)

private fun MutableMethod.returnNull() = addInstructions(
    0,
    """
        const/4 v0, 0x0
        return-object v0
    """
)

private fun MutableMethod.hideNonPaymentBanners() = addInstructionsWithLabels(
    0,
    """
        instance-of v1, p1, $PAYMENT_ERROR_BANNER
        if-eqz v1, :hide_banner
        goto :keep_banner
        :hide_banner
        const/4 v0, 0x0
        return-object v0
    """,
    ExternalLabel("keep_banner", instructions[0])
)

private fun MutableMethod.returnOnlyReferFriend() = addInstructions(
    0,
    """
        iget-object v0, p0, $MENU_STATE->referFriend:$REFER_FRIEND_ITEM
        invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;
        move-result-object v0
        return-object v0
    """
)

private fun MutableMethod.hideGoProBanners() = addInstructions(
    0,
    """
        instance-of v0, p1, $GO_PRO_WATCHLIST_BANNER
        if-nez v0, :check_black_friday
        const/4 p1, 0x0
        :check_black_friday
        instance-of v0, p1, $BLACK_FRIDAY_TEASER_BANNER
        if-nez v0, :keep_banner
        const/4 p1, 0x0
        :keep_banner
    """
)
