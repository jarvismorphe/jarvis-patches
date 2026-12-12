package app.template.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi

object Constants {
    val COMPATIBILITY_NEOFILM = Compatibility(
        name = "NeoFilm",
        packageName = "com.zerodev.neofilm",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "1.7.6")
        )
    )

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

    val COMPATIBILITY_VPHONEOSANDROIDEMULATOR = Compatibility(
        name = "VPhoneOS: Android Emulator",
        packageName = "com.yoyo.snake.rush",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "5.3.2")
        )
    )

    val COMPATIBILITY_VSCODROIDCODEEDITORIDE = Compatibility(
        name = "VSCodroid: Code Editor & IDE",
        packageName = "com.vscodroid",
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "1.11.0")
        )
    )

    val COMPATIBILITY_WORLDBOXSANDBOXGODSIM = Compatibility(
        name = "WorldBox - Sandbox God Sim",
        packageName = "com.mkarpenko.worldbox",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "0.22.21")
        )
    )

    val COMPATIBILITY_READESTEPUBPDFREADER = Compatibility(
        name = "Readest: EPUB & PDF Reader",
        packageName = "com.bilingify.readest",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "0.12.26")
        )
    )

    val COMPATIBILITY_SIMPLYGUITARLEARNGUITAR = Compatibility(
        name = "Simply Guitar - Learn Guitar",
        packageName = "com.joytunes.simplyguitar",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "9.7.43")
        )
    )

    val COMPATIBILITY_TUTAMAILSECUREEMAIL = Compatibility(
        name = "Tuta Mail: Secure Email",
        packageName = "de.tutao.tutanota",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "359.260904.0")
        )
    )

    val COMPATIBILITY_GEMININOTEBOOK = Compatibility(
        name = "Gemini Notebook",
        packageName = "com.google.android.apps.labs.language.tailwind",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xFF0045,
        targets = listOf(
            AppTarget(version = "1.49.7.952838403.twa")
        )
    )
}
