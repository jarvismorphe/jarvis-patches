package app.template.patches.polregiobiletykolejowe

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_POLREGIOBILETYKOLEJOWE = Compatibility(
    name = "POLREGIO - bilety kolejowe",
    packageName = "pl.polregio",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2.0.0.8"))
)

@Suppress("unused")
val pOLREGIOBiletyKolejowePatch = patch(
    name = "No ads or paid tiers",
    description = "Keeps the app unchanged because this build contains no in-app billing, entitlement gates, or ad-network SDK.",
    default = false
) {
    compatibleWith(COMPATIBILITY_POLREGIOBILETYKOLEJOWE)

    execute {}
}
