package app.template.patches.frameosharetophotoframes

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_FRAMEOSHARETOPHOTOFRAMES = Compatibility(
    name = "Frameo: Share to photo frames",
    packageName = "net.frameo.app",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.37.17"))
)

@Suppress("unused")
val frameoShareToPhotoFramesPatch = patch(
    name = "Unlock premium",
    description = "Unlocks locally gated premium features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_FRAMEOSHARETOPHOTOFRAMES)

    execute {
        ActiveSubscriptionFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
