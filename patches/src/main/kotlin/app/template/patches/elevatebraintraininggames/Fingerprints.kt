package app.template.patches.elevatebraintraininggames

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal
import com.android.tools.smali.dexlib2.AccessFlags

internal object SubscriptionExpirationFingerprint : Fingerprint(
    returnType = "D",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = emptyList(),
    filters = listOf(
        literal(0x41fd63c37f000000L)
    )
)

internal object SubscriptionActiveFingerprint : Fingerprint(
    classFingerprint = SubscriptionExpirationFingerprint,
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = emptyList()
)
