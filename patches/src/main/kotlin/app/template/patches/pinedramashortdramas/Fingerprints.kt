package app.template.patches.pinedramashortdramas

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object PineDramaSubscriptionEnabledFingerprint : Fingerprint(
    definingClass = "Lcom/ss/android/ugc/aweme/experiment/PineDramaSubscriptionEnabled;",
    name = "isEnabled",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    parameters = listOf()
)
