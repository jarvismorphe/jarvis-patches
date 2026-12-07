package app.template.patches.pinterest

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal object PinListFingerprint : Fingerprint(
    definingClass = "Lcom/pinterest/api/model/deserializer/PinDeserializer;",
    returnType = "Ljava/util/List;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("L"),
    filters = listOf(
        string("type"),
        string("pin"),
        opcode(Opcode.INVOKE_INTERFACE)
    )
)
