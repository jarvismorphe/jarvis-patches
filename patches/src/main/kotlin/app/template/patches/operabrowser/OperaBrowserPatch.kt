package app.template.patches.operabrowser

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_OPERABROWSER = Compatibility(
    name = "Opera Browser",
    packageName = "com.opera.browser",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "104.3.5262.91672"))
)

@Suppress("unused")
val operaBrowserPatch = patch(
    name = "Remove ads",
    description = "Removes feed and fullscreen ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_OPERABROWSER)

    execute {
        AdProviderCallbackFingerprint.method.addInstructions(0, "return-void")

        FullscreenAdFingerprint.matchAll(2..3).forEach {
            it.method.addInstructions(
                0,
                """
                    const/4 p0, 0x0
                    return p0
                """
            )
        }
    }
}
