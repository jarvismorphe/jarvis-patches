package app.template.patches.videoplayerallformat

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_VIDEOPLAYERALLFORMAT = Compatibility(
    name = "Video Player All Format",
    packageName = "video.player.videoplayer",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2.5.1"))
)

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Removes banner and interstitial ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VIDEOPLAYERALLFORMAT)

    execute {
        listOf(
            InterstitialAdsFingerprint,
            DrawerBannerAdsFingerprint,
            BannerAdsFingerprint,
            MainBannerAdsFingerprint
        ).forEach { fingerprint ->
            fingerprint.method.addInstructions(
                0,
                """
                    new-instance p0, Ljava/util/ArrayList;
                    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V
                    return-object p0
                """
            )
        }
    }
}
