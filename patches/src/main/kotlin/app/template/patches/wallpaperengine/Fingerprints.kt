package app.template.patches.wallpaperengine

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object WallpaperVersionValidatorFingerprint : Fingerprint(
    definingClass = "Lio/wallpaperengine/wrapper/SceneLib;",
    name = "isWallpaperVersionValid",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
    accessFlags = listOf(
        AccessFlags.PUBLIC,
        AccessFlags.FINAL,
        AccessFlags.NATIVE
    )
)
