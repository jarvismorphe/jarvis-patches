package app.template.patches.virtualmasterandroidclone

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_VIRTUALMASTERANDROIDCLONE = Compatibility(
    name = "Virtual Master - Android Clone",
    packageName = "com.clone.android.dual.space",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.2.78"))
)

@Suppress("unused")
val virtualMasterAndroidClonePatch = patch(
    name = "Unlock VIP features",
    description = "Unlocks VIP features and removes the VIP expiration check.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VIRTUALMASTERANDROIDCLONE)

    execute {
        MemberStatusFingerprint.method.addInstructions(
            0,
            """
                const-string v0, "active"
                return-object v0
            """
        )

        MemberExpiryFingerprint.method.addInstructions(
            0,
            """
                const-wide v0, 0x7fffffffffffffffL
                return-wide v0
            """
        )
    }
}
