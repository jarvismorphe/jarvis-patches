package app.template.patches.sensu

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation.MatchAfterImmediately
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal object ProductCatalogFingerprint : Fingerprint(
    name = "<clinit>",
    isStatic = true,
    returnType = "V",
    parameters = emptyList(),
    strings = listOf("pro_unlock", "themes_all", "pro_everything"),
)

internal object ProductStateGetterFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Ljava/lang/String;"),
    returnType = "I",
    filters = listOf(
        methodCall("Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;"),
        literal(4096L),
    ),
    custom = { _, clazz ->
        clazz.fields.any { it.type == "Ljava/util/concurrent/CopyOnWriteArrayList;" }
    },
)

internal object ProductStateRefreshFingerprint : Fingerprint(
    classFingerprint = ProductStateGetterFingerprint,
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = emptyList(),
    returnType = "V",
    filters = listOf(
        fieldAccess(opcode = Opcode.IGET_OBJECT, type = "Ljava/util/List;"),
        methodCall("Ljava/util/HashSet;-><init>()V"),
        methodCall("Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;"),
    ),
)

// R8 inlines purchase, signature, and installer checks into every feature method.
internal object FeatureGuardsFingerprint : Fingerprint(
    strings = listOf("pie_pro", "purchase.", "signature.", "purchaseState"),
    filters = listOf(
        opcode(Opcode.NEG_INT),
        opcode(Opcode.OR_INT_2ADDR, MatchAfterImmediately()),
        opcode(Opcode.USHR_INT_LIT8, MatchAfterImmediately()),
    ),
)

internal object InstallerCheckFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "performLocalInstallerCheck",
    accessFlags = listOf(AccessFlags.PRIVATE),
    parameters = emptyList(),
    returnType = "Z",
    filters = listOf(
        string("Local install check failed due to wrong installer."),
    ),
)
