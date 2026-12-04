package app.template.patches.vphoneosandroidemulator

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_VPHONEOSANDROIDEMULATOR

@Suppress("unused")
val vPhoneOSAndroidEmulatorPatch = patch(
    name = "Unlock VIP features",
    description = "Unlocks VIP features and removes the VIP expiration check.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VPHONEOSANDROIDEMULATOR)

    execute {
        UserIsVipFingerprint.method.addInstructions(
            0,
            """
                const/4 p0, 0x1
                return p0
            """
        )

        UserSetVipFingerprint.method.addInstructions(0, "const/4 p1, 0x1")
    }
}
