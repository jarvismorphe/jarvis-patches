package app.template.patches.jkupdatesjobsjknewsmocks

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object PairIpLicenseCheckFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "checkLicense",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
            name = "isIsolatedProcess"
        ),
        string("Skipping license check in isolated process.")
    )
)

internal object CheckProSubscriptionFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/utils/Functions;",
    name = "checkProSubscription",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(
        "Landroid/content/Context;",
        "Lkotlin/jvm/functions/Function0;",
        "Lkotlin/jvm/functions/Function0;"
    ),
    filters = listOf(
        string("callbackFree"),
        string("callbackPro"),
        methodCall(
            definingClass = "Lin/jkupdates/JKUpdates/utils/Subscription;",
            name = "setup"
        )
    )
)

internal object CheckOnlyProSubscriptionFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/utils/Functions;",
    name = "checkOnlyProSubscription",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(
        "Landroid/content/Context;",
        "Lkotlin/jvm/functions/Function0;",
        "Lkotlin/jvm/functions/Function0;"
    ),
    filters = listOf(
        string("callbackFree"),
        string("callbackPro"),
        methodCall(
            definingClass = "Lin/jkupdates/JKUpdates/utils/Subscription;",
            name = "setup"
        )
    )
)

internal object IsSubscribedFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/utils/Subscription;",
    name = "isSubscribed",
    returnType = "Ljava/lang/Object;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Lkotlin/coroutines/Continuation;"),
    filters = listOf(
        string("one_year"),
        string("checking is subscribed ")
    )
)

internal object CheckInAppPurchasedFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/utils/Subscription;",
    name = "checkInAppPurchased",
    returnType = "Ljava/lang/Object;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(
        "Lkotlin/jvm/functions/Function3;",
        "Lkotlin/coroutines/Continuation;"
    ),
    filters = listOf(
        string("AllPurchase::"),
        string("isInAppPurchase")
    )
)

internal object TabAdapterProFilterFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/adapters/TabAdapter;",
    name = "filterPostsIfProOrNot",
    returnType = "Ljava/util/ArrayList;",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.FINAL),
    parameters = listOf("Ljava/util/ArrayList;"),
    filters = listOf(
        string("proVersion"),
        methodCall(
            definingClass = "Landroid/content/SharedPreferences;",
            name = "getBoolean"
        ),
        string("Home Tuition")
    )
)

internal object PostViewProFilterFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/activities/PostViewActivity;",
    name = "filterPostsIfProOrNot",
    returnType = "Ljava/util/ArrayList;",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.FINAL),
    parameters = listOf("Ljava/util/ArrayList;"),
    filters = listOf(
        string("proVersion"),
        methodCall(
            definingClass = "Landroid/content/SharedPreferences;",
            name = "getBoolean"
        ),
        string("Home Tuition")
    )
)

internal object RewardedAdRequiredFingerprint : Fingerprint(
    definingClass = "Lin/jkupdates/JKUpdates/utils/Functions;",
    name = "isRewardedAdRequired",
    returnType = "I",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        string("last_ad_view"),
        string("reward_hours")
    )
)
