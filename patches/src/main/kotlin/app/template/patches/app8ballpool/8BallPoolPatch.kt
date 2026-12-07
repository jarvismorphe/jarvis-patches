package app.template.patches.app8ballpool

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_APP8BALLPOOL = Compatibility(
    name = "8 Ball Pool",
    packageName = "com.miniclip.eightballpool",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(
        AppTarget(
            version = "56.36.2",
            versionCode = 4098,
            minSdk = 23
        )
    )
)

@Suppress("unused")
val eightBallPoolRemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Stops banners, interstitials, rewarded videos, and other ads from loading or showing.",
    default = true
) {
    compatibleWith(COMPATIBILITY_APP8BALLPOOL)

    execute {
        LoadAdFingerprint.method.addInstructions(0, "return-void")
        ShowAdFingerprint.method.addInstructions(0, "return-void")
    }
}
