package app.template.patches.zetaaichatstoryplay

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile

val COMPATIBILITY_ZETAAICHATSTORYPLAY = Compatibility(
    name = "zeta: AI Chat, Story, Play",
    packageName = "com.scatterlab.messenger",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.53.23")),
)

@Suppress("unused")
val zetaAIChatStoryPlayPatch = patch(
    name = "Remove ads and unlock Zeta Pass Pro",
    description = "Removes interstitial and rewarded ads and unlocks locally gated Zeta Pass Pro features.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ZETAAICHATSTORYPLAY)

    execute {
        patchZetaBundle(
            resourceFile(BUNDLE_ASSET_PATH),
            ADS_SITE,
            TIER_SITE,
        )
    }
}
