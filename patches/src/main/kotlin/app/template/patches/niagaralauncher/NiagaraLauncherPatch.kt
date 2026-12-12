package app.template.patches.niagaralauncher

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_NIAGARALAUNCHER = Compatibility(
    name = "Niagara Launcher",
    packageName = "bitpit.launcher",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.16.4"))
)

@Suppress("unused")
val niagaraLauncherPatch = patch(
    name = "Hide premium upsells",
    description = "Hides premium upgrade prompts and upsells.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NIAGARALAUNCHER)

    execute {
        PurchaseProActivityOnCreateFingerprint.method.addInstructions(
            0,
            """
                invoke-virtual {p0}, Landroid/app/Activity;->finish()V
                return-void
            """
        )
    }
}
