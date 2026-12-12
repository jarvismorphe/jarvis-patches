package app.template.patches.app8ballpool

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object LoadAdFingerprint : Fingerprint(
    definingClass = "Lcom/miniclip/madsandroidsdk/base/interfaces/ABaseAdHandler;",
    name = "loadAd",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf("Lcom/miniclip/madsandroidsdk/parameters/AAdLoadParameters;")
)

internal object ShowAdFingerprint : Fingerprint(
    definingClass = "Lcom/miniclip/madsandroidsdk/base/interfaces/ABaseAdHandler;",
    name = "showAd",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf("Lcom/miniclip/madsandroidsdk/parameters/AdShowParameters;")
)
