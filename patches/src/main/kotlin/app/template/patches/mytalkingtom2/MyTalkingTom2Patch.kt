package app.template.patches.mytalkingtom2

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.rawResourcePatch

val COMPATIBILITY_MYTALKINGTOM2 = Compatibility(
    name = "My Talking Tom 2",
    packageName = "com.outfit7.mytalkingtom2",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "26.3.1.24748")),
)

@Suppress("unused")
val myTalkingTom2Patch = rawResourcePatch(
    name = "Free purchases",
    description = "Makes purchases with coins, diamonds and tickets free.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_MYTALKINGTOM2)

    execute {
        patchLibapp(get(LIBAPP_ARM64))
    }
}
