package app.template.patches.alohabrowserprivatevpn

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.AccessFlags

internal object PremiumPreferencesClassFingerprint : Fingerprint(
    name = "<clinit>",
    accessFlags = listOf(AccessFlags.STATIC, AccessFlags.CONSTRUCTOR),
    returnType = "V",
    parameters = emptyList(),
    strings = listOf("isPremiumSubscriptionPurchased", "isPremiumBypassed")
)

internal object PremiumSubscriptionFingerprint : Fingerprint(
    classFingerprint = PremiumPreferencesClassFingerprint,
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        literal(0L),
        methodCall(
            definingClass = "Ljava/lang/Boolean;",
            name = "booleanValue"
        )
    )
)
