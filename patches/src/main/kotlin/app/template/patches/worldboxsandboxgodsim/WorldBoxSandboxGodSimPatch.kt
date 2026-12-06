package app.template.patches.worldboxsandboxgodsim

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_WORLDBOXSANDBOXGODSIM

@Suppress("unused")
val worldBoxSandboxGodSimPatch = patch(
    name = "Remove interstitial ads",
    description = "Prevents interstitial ads from loading while preserving rewarded ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WORLDBOXSANDBOXGODSIM)

    execute {
        IronSourceInterstitialLoadFingerprint.method.addInstructions(0, "return-void")
        GoogleUnityInterstitialLoadFingerprint.method.addInstructions(0, "return-void")
    }
}
