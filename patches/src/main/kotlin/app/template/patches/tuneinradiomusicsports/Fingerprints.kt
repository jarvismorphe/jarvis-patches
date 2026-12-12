package app.template.patches.tuneinradiomusicsports

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object AdsDisabledFingerprint : Fingerprint(
    name = "shouldEnableAdsForUser",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList()
)

internal object PrerollsDisabledFingerprint : Fingerprint(
    name = "shouldPlayPrerolls",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    returnType = "Z"
)

internal object PremiumUserFingerprint : Fingerprint(
    name = "isPremiumUser",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList()
)

internal object SubscriptionStatusFingerprint : Fingerprint(
    name = "isSubscribed",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("value_subscription_token")
    )
)
