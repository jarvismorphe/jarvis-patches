package app.template.patches.vscodroidcodeeditoride

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_VSCODROIDCODEEDITORIDE

@Suppress("unused")
val vSCodroidCodeEditorIDEPatch = patch(
    name = "Remove PairIP license check",
    description = "Removes the PairIP license check that blocks modified builds.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VSCODROIDCODEEDITORIDE)

    execute {
        PairIpLicenseCheckFingerprint.method.addInstructions(0, "return-void")
    }
}
