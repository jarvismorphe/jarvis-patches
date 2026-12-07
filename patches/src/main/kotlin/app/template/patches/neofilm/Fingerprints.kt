package app.template.patches.neofilm

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object IsProUserFingerprint : Fingerprint(
    definingClass = "Lcom/zerodev/neofilm/data/subscription/UserSubscriptionRepositoryImpl;",
    name = "isProUser",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "Ldc/i;",
    parameters = emptyList()
)
