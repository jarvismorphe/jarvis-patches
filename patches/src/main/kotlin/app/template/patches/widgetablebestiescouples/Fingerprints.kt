package app.template.patches.widgetablebestiescouples

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object VipInfoClassFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/String;",
    parameters = emptyList(),
    filters = listOf(string("UserVipInfo(isVip="))
)

internal object ActiveVipInfoFingerprint : Fingerprint(
    classFingerprint = VipInfoClassFingerprint,
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList()
)

internal object VipInfoConstructorFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    returnType = "V",
    filters = listOf(string("thirdparty"))
)

internal object DeserializedVipInfoConstructorFingerprint : Fingerprint(
    classFingerprint = VipInfoClassFingerprint,
    accessFlags = listOf(
        AccessFlags.PUBLIC,
        AccessFlags.SYNTHETIC,
        AccessFlags.CONSTRUCTOR
    ),
    returnType = "V"
)

