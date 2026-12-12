package app.template.patches.bitlife

import app.morphe.patcher.Fingerprint

internal object BillingLaunchFingerprint : Fingerprint(
    definingClass = "Lcom/android/billingclient/api/BillingClientImpl;",
    name = "launchBillingFlow",
    returnType = "Lcom/android/billingclient/api/BillingResult;",
    parameters = listOf(
        "Landroid/app/Activity;",
        "Lcom/android/billingclient/api/BillingFlowParams;"
    ),
    strings = listOf("Current client doesn't support multi-item purchases.")
)
