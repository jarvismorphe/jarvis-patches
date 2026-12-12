package app.template.patches.vigloopremiershortdramas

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

internal object MembershipStatusFingerprint : Fingerprint(
    definingClass = "Lcom/vigloo/data/source/remote/api/resp/MembershipStatusResponse;",
    name = "toMembershipStatus",
    returnType = "Lls7;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(),
    filters = listOf(
        string("NONE"),
        methodCall(
            definingClass = "Lcom/vigloo/data/source/remote/api/resp/MembershipTicketResponse;",
            name = "toMembershipTicket"
        )
    )
)

internal object MembershipTicketFingerprint : Fingerprint(
    definingClass = "Lcom/vigloo/data/source/remote/api/resp/MembershipTicketResponse;",
    name = "toMembershipTicket",
    returnType = "Lms7;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Ljava/lang/Integer;",
            name = "intValue"
        ),
        string("")
    )
)

internal object MobileAdsInitializationFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Landroid/content/Context;")
)

internal object AppLovinSdkInitializationFingerprint : Fingerprint(
    definingClass = "Lcom/applovin/sdk/AppLovinSdk;",
    name = "initialize",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(
        "Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;",
        "Lcom/applovin/sdk/AppLovinSdk\$SdkInitializationListener;"
    )
)

internal object AudienceNetworkInitializationFingerprint : Fingerprint(
    definingClass = "Lcom/facebook/ads/AudienceNetworkContentProvider;",
    name = "onCreate",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf()
)
