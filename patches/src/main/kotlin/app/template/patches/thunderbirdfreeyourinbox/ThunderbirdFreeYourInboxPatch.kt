package app.template.patches.thunderbirdfreeyourinbox

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_THUNDERBIRDFREEYOURINBOX = Compatibility(
    name = "Thunderbird: Free Your Inbox",
    packageName = "net.thunderbird.android",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "20.0"))
)

@Suppress("unused")
val thunderbirdFreeYourInboxPatch = patch(
    name = "Enable EML export",
    description = "Enables exporting messages as EML files.",
    default = true
) {
    compatibleWith(COMPATIBILITY_THUNDERBIRDFREEYOURINBOX)

    execute {
        FeatureFlagProviderFingerprint.method.addInstructions(
            0,
            """
                const-string v0, "message_view_action_export_eml"
                invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                move-result v0
                if-eqz v0, :not_eml_export
                sget-object v0, Lnet/thunderbird/core/featureflag/FeatureFlagResult${'$'}Enabled;->INSTANCE:Lnet/thunderbird/core/featureflag/FeatureFlagResult${'$'}Enabled;
                return-object v0
                :not_eml_export
            """
        )
    }
}
