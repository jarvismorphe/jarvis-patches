package app.template.patches.netwallnovpnrootfirewall

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_NETWALLNOVPNROOTFIREWALL

private const val MARK_PREMIUM = """
    invoke-static {}, Lk7/a;->D()I
    move-result v0
    new-instance v1, Lp5/i;
    const/4 v2, 0x0
    const/4 v3, 0x1
    invoke-direct {v1, v0, v2, v3}, Lp5/i;-><init>(ILe9/c;Z)V
    invoke-static {v1}, Ly9/a0;->y(Ln9/e;)Ljava/lang/Object;
    return-void
"""

@Suppress("unused")
val netWallNoVPNROOTFirewallPatch = patch(
    name = "Unlock premium",
    description = "Unlocks premium features and disables the app's license and integrity checks.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NETWALLNOVPNROOTFIREWALL)

    execute {
        PairIpLocalInstallerFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        PremiumBillingErrorFingerprint.method.addInstructions(0, MARK_PREMIUM)
        PremiumPurchaseQueryFingerprint.method.addInstructions(0, MARK_PREMIUM)

        SafeEnvironmentFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
