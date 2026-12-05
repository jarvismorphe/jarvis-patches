package app.template.patches.simplyguitarlearnguitar

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_SIMPLYGUITARLEARNGUITAR

private const val ENABLE = """
    const/4 v0, 0x1
    return v0
"""

@Suppress("unused")
val simplyGuitarLearnGuitarPatch = patch(
    name = "Unlock premium content",
    description = "Unlocks premium courses, song and chord libraries, and all journey levels.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SIMPLYGUITARLEARNGUITAR)

    execute {
        AndroidNoPaywallFingerprint.method.addInstructions(0, ENABLE)
        AndroidUnlockAllLevelsFingerprint.method.addInstructions(0, ENABLE)
        AndroidEnableChordLibraryFingerprint.method.addInstructions(0, ENABLE)
        AndroidEnableSongLibraryFingerprint.method.addInstructions(0, ENABLE)

        EmptyNoPaywallFingerprint.method.addInstructions(0, ENABLE)
        EmptyUnlockAllLevelsFingerprint.method.addInstructions(0, ENABLE)
        EmptyEnableChordLibraryFingerprint.method.addInstructions(0, ENABLE)
        EmptyEnableSongLibraryFingerprint.method.addInstructions(0, ENABLE)
    }
}
