package app.template.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi

object Constants {
    val COMPATIBILITY_GLASSIFYWIDGETSTHEMES = Compatibility(
        name = "Glassify: Widgets & Themes",
        packageName = "com.mahmoudzadah.glassifywidgets",
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "1.7.1")
        )
    )

    val COMPATIBILITY_VINTEDSHOPSELLPRELOVED = Compatibility(
        name = "Vinted: Shop & sell pre-loved",
        packageName = "fr.vinted",
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "26.47.0")
        )
    )

    val COMPATIBILITY_NETWALLNOVPNROOTFIREWALL = Compatibility(
        name = "NetWall - No VPN/ROOT Firewall",
        packageName = "com.ysy.app.firewall",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "2.0.3")
        )
    )
}
