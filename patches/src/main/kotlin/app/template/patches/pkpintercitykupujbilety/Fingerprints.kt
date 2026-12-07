package app.template.patches.pkpintercitykupujbilety

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.AccessFlags

internal object EntryPointFingerprint : Fingerprint(
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = emptyList(),
    filters = listOf(
        literal(8192L),
        methodCall(
            definingClass = "Landroid/view/Window;",
            name = "addFlags"
        )
    )
)
