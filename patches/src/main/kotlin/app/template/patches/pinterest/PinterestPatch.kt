package app.template.patches.pinterest

import app.morphe.patcher.extensions.InstructionExtensions.addInstructionsWithLabels
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.smali.ExternalLabel

private const val PIN_CLASS = "Lcom/pinterest/api/model/ne;"

val COMPATIBILITY_PINTEREST = Compatibility(
    name = "Pinterest",
    packageName = "com.pinterest",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "14.37.0"))
)

@Suppress("unused")
val pinterestPatch = patch(
    name = "Hide promoted Pins",
    description = "Hides promoted Pins from feeds, search results, and related Pins.",
    default = true
) {
    compatibleWith(COMPATIBILITY_PINTEREST)

    execute {
        val addCallIndex = PinListFingerprint.instructionMatches[2].index
        val method = PinListFingerprint.method
        val afterAddInstruction = method.instructions[addCallIndex + 1]

        method.addInstructionsWithLabels(
            addCallIndex,
            """
                invoke-virtual {v4}, $PIN_CLASS->Y5()Ljava/lang/Boolean;
                move-result-object v5
                invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z
                move-result v5
                if-nez v5, :skip_promoted
            """,
            ExternalLabel("skip_promoted", afterAddInstruction)
        )
    }
}
