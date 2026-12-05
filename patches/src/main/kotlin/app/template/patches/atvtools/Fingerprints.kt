package app.template.patches.atvtools

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal object BillingHelperConstructorFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    returnType = "V",
    parameters = listOf("Ldev/vodik7/atvtools/App;", "Ljava/util/List;"),
    strings = listOf(
        "Please provide a valid listener for purchases updates.",
        "Pending purchases for one-time products must be supported.",
    ),
    filters = listOf(
        fieldAccess(type = "Ljava/util/List;", opcode = Opcode.IPUT_OBJECT),
        fieldAccess(type = "Lkotlinx/coroutines/flow/MutableStateFlow;", opcode = Opcode.IPUT_OBJECT),
        fieldAccess(type = "Lkotlinx/coroutines/flow/StateFlow;", opcode = Opcode.IPUT_OBJECT),
    ),
)

internal object PurchaseToStringFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    parameters = emptyList(),
    strings = listOf("Purchase. Json: "),
)

internal object PremiumActivityOnCreateFingerprint : Fingerprint(
    definingClass = "Ldev/vodik7/atvtools/PremiumActivity;",
    name = "onCreate",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;"),
    filters = listOf(
        methodCall(name = "onCreate", opcode = Opcode.INVOKE_SUPER),
    ),
)
