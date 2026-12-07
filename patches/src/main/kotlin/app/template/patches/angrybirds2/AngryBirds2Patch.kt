package app.template.patches.angrybirds2

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.rawResourcePatch

val COMPATIBILITY_ANGRYBIRDS2 = Compatibility(
    name = "Angry Birds 2",
    packageName = "com.rovio.baba",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "4.0.5"))
)

@Suppress("unused")
val angryBirds2Patch = rawResourcePatch(
    name = "Unlimited currency",
    description = "Provides a large amount of every spendable currency and makes gem and pearl purchases free.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ANGRYBIRDS2)

    execute {
        patchLibil2cpp(
            get(LIBIL2CPP_ARM64),
            LIBIL2CPP_ARM64,
            LIBIL2CPP_ARM64_LENGTH,
            ARM64_NATIVE_SITES,
        )
        patchLibil2cpp(
            get(LIBIL2CPP_ARMV7),
            LIBIL2CPP_ARMV7,
            LIBIL2CPP_ARMV7_LENGTH,
            ARMV7_NATIVE_SITES,
        )
    }
}
