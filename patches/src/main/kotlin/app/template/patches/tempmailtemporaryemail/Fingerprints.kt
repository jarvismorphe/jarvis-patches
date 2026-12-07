package app.template.patches.tempmailtemporaryemail

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal object PairIpSignatureFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/SignatureCheck;",
    name = "verifyIntegrity",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        string("SHA-256"),
        methodCall(
            definingClass = "Ljava/security/MessageDigest;",
            name = "getInstance"
        )
    )
)

internal object PairIpLicenseFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck3/LicenseClientV3;",
    name = "onActivityCreate",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Landroid/app/Activity;"),
    filters = listOf(
        opcode(Opcode.NEW_INSTANCE),
        methodCall(
            definingClass = "Lcom/pairip/licensecheck3/LicenseClientV3;",
            name = "<init>"
        ),
        methodCall(
            definingClass = "Lcom/pairip/licensecheck3/LicenseClientV3;",
            name = "initializeLicenseCheck"
        )
    )
)

internal object FreePlanFingerprint : Fingerprint(
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        string("context"),
        methodCall(
            definingClass = "Lkotlin/jvm/internal/Intrinsics;",
            name = "checkNotNullParameter"
        ),
        opcode(Opcode.SGET_OBJECT),
        methodCall(
            definingClass = "Landroid/text/TextUtils;",
            name = "isEmpty"
        )
    )
)

internal object AdRemovedFingerprint : Fingerprint(
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        string("context"),
        methodCall(
            definingClass = "Lkotlin/jvm/internal/Intrinsics;",
            name = "checkNotNullParameter"
        ),
        methodCall(
            definingClass = "Landroid/content/Context;",
            name = "getApplicationContext"
        ),
        string("null cannot be cast to non-null type com.tempmail.ApplicationClass"),
        opcode(Opcode.CHECK_CAST)
    )
)
