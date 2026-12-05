package app.template.patches.vphoneosandroidemulator

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object UserIsVipFingerprint : Fingerprint(
    definingClass = "Lcom/vphonegaga/titan/user/User;",
    name = "isVip",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = emptyList()
)

internal object UserSetVipFingerprint : Fingerprint(
    definingClass = "Lcom/vphonegaga/titan/user/User;",
    name = "setVip",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf("Z")
)
