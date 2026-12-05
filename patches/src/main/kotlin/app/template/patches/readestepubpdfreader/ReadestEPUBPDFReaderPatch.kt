package app.template.patches.readestepubpdfreader

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_READESTEPUBPDFREADER

@Suppress("unused")
val readestUnlockPremiumPatch = patch(
    name = "Unlock premium features",
    description = "Unlocks Readest's client-side premium features by enabling self-hosted mode.",
    default = true
) {
    compatibleWith(COMPATIBILITY_READESTEPUBPDFREADER)

    execute {
        WebViewPageStartedFingerprint.method.addInstructions(
            0,
            """
                const-string v0, "window.__READEST_RUNTIME_CONFIG = Object.assign({}, window.__READEST_RUNTIME_CONFIG || {}, { selfHosted: true });"
                const/4 v1, 0x0
                invoke-virtual { p1, v0, v1 }, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V
            """
        )
    }
}
