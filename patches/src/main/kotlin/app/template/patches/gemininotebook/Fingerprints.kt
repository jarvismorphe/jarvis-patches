package app.template.patches.gemininotebook

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object LaunchingUrlFingerprint : Fingerprint(
    definingClass = "Lcom/google/androidbrowserhelper/trusted/LauncherActivity;",
    name = "getLaunchingUrl",
    accessFlags = listOf(AccessFlags.PROTECTED),
    returnType = "Landroid/net/Uri;",
    parameters = emptyList()
)
