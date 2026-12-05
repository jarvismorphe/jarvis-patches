package app.template.patches.operabrowser

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

private const val BROWSER_ACTIVITY = "Lcom/opera/android/BrowserActivity;"

internal object AdProviderCallbackFingerprint : Fingerprint(
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("L", "L", "I"),
    filters = listOf(
        string("ads provider not available")
    )
)

internal object FullscreenAdFingerprint : Fingerprint(
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(BROWSER_ACTIVITY, "L")
)
