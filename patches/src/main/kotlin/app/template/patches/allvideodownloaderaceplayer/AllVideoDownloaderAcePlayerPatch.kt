package app.template.patches.allvideodownloaderaceplayer

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_ALLVIDEODOWNLOADERACEPLAYER = Compatibility(
    name = "All Video Downloader & Ace Player",
    packageName = "videoplayer.videodownloader.downloader",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2.0.1"))
)

@Suppress("unused")
val disableAppOpenAdsPatch = patch(
    name = "Disable app-open ads",
    description = "Disables full-screen ads shown when opening or returning to the app.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ALLVIDEODOWNLOADERACEPLAYER)

    execute {
        AppOpenActivityStartedFingerprint.method.addInstructions(0, "return-void")
    }
}
