package app.template.patches.alohabrowserprivatevpn

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

/**
 * Aloha stores the premium entitlement locally after validating the active Play subscription.
 * Forcing this state unlocks the features gated by the local entitlement.
 */
val COMPATIBILITY_ALOHABROWSERPRIVATEVPN = Compatibility(
    name = "Aloha Browser - Private VPN",
    packageName = "com.aloha.browser",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "7.11.2"))
)

@Suppress("unused")
val alohaBrowserPrivateVPNPatch = patch(
    name = "Unlock premium",
    description = "Unlocks locally gated Premium and VPN features by treating the device as having an active subscription.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ALOHABROWSERPRIVATEVPN)

    execute {
        PremiumSubscriptionFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
