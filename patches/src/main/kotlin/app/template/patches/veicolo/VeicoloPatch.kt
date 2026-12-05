package app.template.patches.veicolo

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.rawResourcePatch

val COMPATIBILITY_VEICOLO = Compatibility(
    name = "Veicolo",
    packageName = "it.talimac.veicolo",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "10.0.20")),
)

@Suppress("unused")
val veicoloPatch = rawResourcePatch(
    name = "Remove ads and unlock Veicolo Plus",
    description = "Removes ads and unlocks local Veicolo Plus features.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_VEICOLO)

    execute {
        patchVeicoloBundle(
            get(BUNDLE_ASSET_PATH),
            ADS_SITE,
            REVENUECAT_PLUS_SITE,
            USER_STATE_PLUS_SITE,
        )
    }
}
