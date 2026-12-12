package app.template.patches.scorehero

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal object PairIpSignatureFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/SignatureCheck;",
    name = "verifySignatureMatches",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Ljava/lang/String;"),
    filters = listOf(
        fieldAccess(type = "Ljava/lang/String;", opcode = Opcode.SGET_OBJECT),
        methodCall(
            definingClass = "Ljava/lang/String;",
            name = "equals"
        )
    )
)

internal object PairIpLicenseInitializationFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "initializeLicenseCheck",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = emptyList()
)

internal object LicenseCheckResultFingerprint : Fingerprint(
    definingClass = "Lcom/firsttouchgames/story/LicenseCheck;",
    name = "GetLicenseCheckResult",
    returnType = "I",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = emptyList(),
    filters = listOf(
        fieldAccess(type = "Z", opcode = Opcode.SGET_BOOLEAN),
        fieldAccess(type = "I", opcode = Opcode.SGET)
    )
)

internal object IapHasPurchasedFingerprint : Fingerprint(
    definingClass = "Lcom/firsttouchgames/ftt/FTTIAP;",
    name = "HasPurchased",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Ljava/lang/String;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/android/billingclient/api/Purchase;",
            name = "getProducts"
        ),
        methodCall(
            definingClass = "Lcom/android/billingclient/api/Purchase;",
            name = "getPurchaseState"
        )
    )
)
