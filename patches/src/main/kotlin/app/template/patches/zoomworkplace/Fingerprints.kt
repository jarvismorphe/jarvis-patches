package app.template.patches.zoomworkplace

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object PurchaseQualificationFingerprint : Fingerprint(
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    filters = listOf(
        string("IS_IN_APP_BILLING_AVAILABE"),
        methodCall(
            definingClass = "Lus/zoom/libtools/storage/PreferenceUtil;",
            name = "readBooleanValue"
        ),
        string("IS_IN_APP_SUBSCRIPTION_PURCHASED")
    )
)
