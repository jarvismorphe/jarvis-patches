package app.template.patches.fujixweeklyfilmrecipes

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

private const val SUBSCRIPTION_OBSERVER =
    "Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;"

internal object PatronLiveDataFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_OBSERVER,
    name = "isPatron_delegate\$lambda\$0",
    returnType = "Landroidx/lifecycle/MutableLiveData;",
    accessFlags = listOf(AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = emptyList(),
    filters = listOf(
        methodCall(
            definingClass = "Ljava/lang/Boolean;",
            name = "valueOf"
        ),
        methodCall(
            definingClass = "Landroidx/lifecycle/MutableLiveData;",
            name = "<init>"
        )
    )
)

internal object PatronRefreshFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_OBSERVER,
    name = "refreshSubscription\$lambda\$3",
    returnType = "Lkotlin/Unit;",
    accessFlags = listOf(AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = listOf("Lcom/revenuecat/purchases/CustomerInfo;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/revenuecat/purchases/CustomerInfo;",
            name = "getEntitlements"
        ),
        string("Patron"),
        methodCall(
            definingClass = "Lcom/revenuecat/purchases/EntitlementInfo;",
            name = "isActive"
        ),
        methodCall(
            definingClass = SUBSCRIPTION_OBSERVER,
            name = "isPatron"
        )
    )
)

internal object PatronPersistedFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_OBSERVER,
    name = "isPatronPersisted",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        string("SubscriptionObserverPrefs"),
        methodCall(
            definingClass = "Landroid/content/Context;",
            name = "getSharedPreferences"
        ),
        string("isPatron"),
        methodCall(
            definingClass = "Landroid/content/SharedPreferences;",
            name = "getBoolean"
        )
    )
)
