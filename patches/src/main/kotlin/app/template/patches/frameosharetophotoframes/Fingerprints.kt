package app.template.patches.frameosharetophotoframes

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object ActiveSubscriptionFingerprint : Fingerprint(
    definingClass = "Lnet/frameo/app/data/SubscriptionRepository;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(string("ACTIVE"))
)
