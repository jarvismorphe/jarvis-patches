package app.template.patches.niagaralauncher

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object PurchaseProActivityOnCreateFingerprint : Fingerprint(
    definingClass = "Lbitpit/launcher/purchase/ui/PurchaseProActivity;",
    name = "onCreate",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Landroid/os/Bundle;")
)
