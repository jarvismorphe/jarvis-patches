package app.template.patches.virtualmasterandroidclone

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object MemberStatusFingerprint : Fingerprint(
    definingClass = "Lcom/android/vmapp/billing/MemberStatusResponse;",
    name = "getMemberStatus",
    returnType = "Ljava/lang/String;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = emptyList()
)

internal object MemberExpiryFingerprint : Fingerprint(
    definingClass = "Lcom/android/vmapp/billing/MemberStatusResponse;",
    name = "getExpiresAt",
    returnType = "J",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = emptyList()
)
