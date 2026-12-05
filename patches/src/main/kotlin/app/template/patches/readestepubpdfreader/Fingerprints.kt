package app.template.patches.readestepubpdfreader

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object WebViewPageStartedFingerprint : Fingerprint(
    definingClass = "Lcom/bilingify/readest/RustWebViewClient;",
    name = "onPageStarted",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(
        "Landroid/webkit/WebView;",
        "Ljava/lang/String;",
        "Landroid/graphics/Bitmap;"
    ),
    filters = listOf(
        string("view"),
        string("url"),
        methodCall(
            definingClass = "Lcom/bilingify/readest/RustWebView;",
            name = "getInitScripts"
        )
    )
)
