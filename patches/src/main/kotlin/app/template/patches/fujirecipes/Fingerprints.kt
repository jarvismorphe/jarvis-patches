package app.template.patches.fujirecipes

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

private const val PREMIUM_MANAGER = "Lcom/example/fujirecipe/data/service/PremiumManager;"

internal object PremiumManagerConstructorFingerprint : Fingerprint(
    definingClass = PREMIUM_MANAGER,
    name = "<init>",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    parameters = listOf(
        "Landroid/content/Context;",
        "Lcom/example/fujirecipe/data/service/RemoteConfigService;"
    )
)

internal object PremiumApplyFingerprint : Fingerprint(
    definingClass = PREMIUM_MANAGER,
    name = "apply",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.FINAL),
    parameters = listOf("Lcom/revenuecat/purchases/CustomerInfo;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/revenuecat/purchases/CustomerInfo;",
            name = "getEntitlements"
        ),
        string("pro"),
        methodCall(
            definingClass = "Lcom/revenuecat/purchases/EntitlementInfo;",
            name = "isActive"
        )
    )
)
