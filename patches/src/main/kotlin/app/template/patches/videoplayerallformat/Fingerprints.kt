package app.template.patches.videoplayerallformat

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object InterstitialAdsFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/util/ArrayList;",
    parameters = listOf(
        "Landroid/content/Context;",
        "Z",
        "Ljava/lang/String;"
    ),
    filters = listOf(
        string("AD_INTERSTITIAL")
    )
)

internal object DrawerBannerAdsFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/util/ArrayList;",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;"
    ),
    filters = listOf(
        string("B_Drawer")
    )
)

internal object BannerAdsFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/util/ArrayList;",
    parameters = listOf(
        "Landroid/content/Context;",
        "I",
        "Z",
        "Ljava/lang/String;",
        "F",
        "I"
    ),
    filters = listOf(
        string("AD_B")
    )
)

internal object MainBannerAdsFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/util/ArrayList;",
    parameters = listOf(
        "Landroid/content/Context;",
        "I",
        "Z",
        "Ljava/lang/String;",
        "F",
        "I"
    ),
    filters = listOf(
        string("B_N_Main01")
    )
)
