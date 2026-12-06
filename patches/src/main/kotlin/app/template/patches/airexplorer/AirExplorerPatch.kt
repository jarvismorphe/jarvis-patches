package app.template.patches.airexplorer

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile

val COMPATIBILITY_AIREXPLORER = Compatibility(
    name = "Air Explorer",
    packageName = "com.mobile.airexplorer",
    apkFileType = ApkFileType.XAPK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.6.0"))
)

@Suppress("unused")
val airExplorerPatch = patch(
    name = "Unlock Pro features",
    description = "Unlocks all Pro features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_AIREXPLORER)

    execute {
        patchAssemblyStore(
            resourceFile(ASSEMBLY_STORE_LIBRARY).readBytes()
        ).also {
            resourceFile(ASSEMBLY_STORE_LIBRARY).writeBytes(it)
        }
        patchAotImage(
            resourceFile(AOT_LIBRARY).readBytes()
        ).also {
            resourceFile(AOT_LIBRARY).writeBytes(it)
        }
    }
}
