package app.template.patches.glassifywidgetsthemes

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_GLASSIFYWIDGETSTHEMES
import com.android.tools.smali.dexlib2.Opcode

@Suppress("unused")
val glassifyWidgetsThemesPatch = patch(
    name = "Unlock premium",
    description = "Unlocks premium features and bypasses the app's PairIP license check.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GLASSIFYWIDGETSTHEMES)

    execute {
        PairIpLicenseCheckFingerprint.method.addInstructions(0, "return-void")

        ProStateFingerprint.method.apply {
            val returnIndex = implementation!!.instructions.lastIndex
            if (implementation!!.instructions[returnIndex].opcode != Opcode.RETURN_OBJECT) {
                throw PatchException("Unexpected end of Glassify secure state loader")
            }

            addInstructions(
                returnIndex,
                """
                    const/4 v2, 0x1
                    invoke-virtual {v1, v2}, Lvv4;->setProUser(Z)V
                """
            )
        }
    }
}
