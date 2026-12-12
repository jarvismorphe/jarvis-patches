package app.template.patches.tradingview

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object PaywallPushFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/paywalls/impl/service/PaywallEventsDelegate;",
    name = "push",
    returnType = "Ljava/lang/Object;",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(
        "Lcom/tradingview/paywalls/api/model/Paywall;",
        "Lcom/tradingview/paywalls/api/model/Paywall\$Source;",
        "Lcom/tradingview/paywalls/api/model/PaywallParams;",
        "Lkotlin/coroutines/Continuation;"
    )
)

internal object GoProActionFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/tradingviewapp/gopro/impl/core/interactor/GoProTypeInteractorImpl;",
    name = "dispatchAction",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf("Lcom/tradingview/tradingviewapp/gopro/api/model/BaseGoProAction;")
)

internal object ForcePromoFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/tradingviewapp/gopro/impl/promo/ForcePromoInteractorImpl;",
    name = "getSourceForForcePromoShowing",
    returnType = "Lcom/tradingview/tradingviewapp/gopro/model/bf/PromoSource;",
    accessFlags = listOf(AccessFlags.PUBLIC)
)

internal object ProfileBannerFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/tradingviewapp/feature/menu/impl/state/ProfileBannerContentMapper;",
    name = "mapToBannerContentInfo",
    returnType = "Lcom/tradingview/tradingviewapp/feature/menu/impl/state/ProfileBannerContentInfo;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Lcom/tradingview/tradingviewapp/feature/banner/api/model/ProfileBanner;")
)

internal object ProfileMenuFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/tradingviewapp/feature/menu/impl/state/MenuSectionState;",
    name = "profileMenuItems",
    returnType = "Ljava/util/List;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL)
)

internal object WatchlistBannerFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/tradingviewapp/watchlist/impl/module/symbols/service/WatchlistBannerServiceImpl;",
    name = "updateBanner",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf("Lcom/tradingview/tradingviewapp/feature/banner/api/model/WatchlistBanner;")
)

internal object GoProAdFingerprint : Fingerprint(
    definingClass = "Lcom/tradingview/tradingviewapp/feature/ads/api/view/AdvertisementContainerView;",
    name = "showGoProAd",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.FINAL)
)
