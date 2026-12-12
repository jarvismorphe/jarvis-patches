package app.template.patches.gemininotebook

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_GEMININOTEBOOK

@Suppress("unused")
val geminiNotebookPatch = patch(
    name = "Open NotebookLM directly",
    description = "Launches the canonical NotebookLM URL without promotional deep-link parameters.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GEMININOTEBOOK)

    execute {
        LaunchingUrlFingerprint.method.addInstructions(
            0,
            """
                const-string v0, "https://notebooklm.google.com/"
                invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;
                move-result-object v0
                return-object v0
            """
        )
    }
}
