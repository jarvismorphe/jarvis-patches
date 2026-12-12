package app.template.patches.tutamailsecureemail

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object MainActivityFingerprint : Fingerprint(
    definingClass = "Lde/tutao/tutanota/MainActivity;",
    name = "onCreate",
    accessFlags = listOf(AccessFlags.PROTECTED),
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;")
)

internal const val MAIN_BUNDLE_PATH = "assets/tutanota/main-BdVX6Eqg.js"
internal const val APP_BUNDLE_PATH = "assets/tutanota/app.js"
internal const val COMMON_BUNDLE_PATH = "assets/tutanota/common-0cBeArlj.js"
internal const val WORKER_BUNDLE_PATH = "assets/tutanota/worker-lazy-BNFhOxe5.js"
