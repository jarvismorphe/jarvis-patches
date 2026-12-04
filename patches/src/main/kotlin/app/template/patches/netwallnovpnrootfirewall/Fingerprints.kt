package app.template.patches.netwallnovpnrootfirewall

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object PremiumBillingErrorFingerprint : Fingerprint(
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("I"),
    filters = listOf(
        string("eXN5OTUwODAzQGdtYWlsLmNvbQ")
    )
)

internal object PremiumPurchaseQueryFingerprint : Fingerprint(
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Ljava/util/ArrayList;"),
    filters = listOf(
        methodCall(
            definingClass = "Ljava/util/ArrayList;",
            name = "isEmpty"
        )
    )
)

internal object PairIpLocalInstallerFingerprint : Fingerprint(
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PRIVATE),
    filters = listOf(
        string("LicenseClient"),
        methodCall(
            definingClass = "Landroid/content/pm/PackageManager;",
            name = "getInstallSourceInfo"
        ),
        string("Local install check failed due to wrong installer.")
    )
)

internal object IntegrityCheckFingerprint : Fingerprint(
    returnType = "Ljava/lang/Object;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Ljava/lang/Object;"),
    filters = listOf(
        methodCall(
            definingClass = "Landroid/os/Process;",
            name = "killProcess"
        ),
        string("System.exit returned normally, while it was supposed to halt JVM.")
    )
)
