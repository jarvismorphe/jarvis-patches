package app.template.patches.plagueinc

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object OnGameSessionStartedFingerprint : Fingerprint(
    definingClass = "Lcom/miniclip/plagueinc/AdController;",
    name = "onGameSessionStarted",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    filters = listOf(
        string("e21aea1fadb44ed2"),
        methodCall(
            definingClass = "Lcom/applovin/mediation/ads/MaxAdView;",
            name = "loadAd"
        )
    )
)

internal object CreateRewardedAdFingerprint : Fingerprint(
    definingClass = "Lcom/miniclip/plagueinc/VideoAdController;",
    name = "createRewardedAd",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(
        "Ljava/lang/Runnable;",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Runnable;"
    ),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/applovin/mediation/ads/MaxRewardedAd;",
            name = "getInstance"
        ),
        methodCall(
            definingClass = "Lcom/applovin/mediation/ads/MaxRewardedAd;",
            name = "loadAd"
        ),
        string("Setting up a new reward ad")
    )
)
