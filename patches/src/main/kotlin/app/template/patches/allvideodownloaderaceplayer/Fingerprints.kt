package app.template.patches.allvideodownloaderaceplayer

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object AppOpenActivityStartedFingerprint : Fingerprint(
    definingClass = "Landroid/supprot/design/widgit/open_ad/AppOpenManager;",
    name = "onActivityStarted",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Landroid/app/Activity;")
)
