package app.template.patches.netwallnovpnrootfirewall

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction

val COMPATIBILITY_NETWALLNOVPNROOTFIREWALL = Compatibility(
    name = "NetWall - No VPN/ROOT Firewall",
    packageName = "com.ysy.app.firewall",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2.0.3"))
)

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

        val integrityMethod = IntegrityCheckFingerprint.method
        val instructions = integrityMethod.instructions
        val killProcessIndex = instructions.indexOfFirst { instruction ->
            instruction.opcode == Opcode.INVOKE_STATIC &&
                (instruction as? ReferenceInstruction)?.reference?.toString() ==
                "Landroid/os/Process;->killProcess(I)V"
        }
        check(killProcessIndex >= 0) { "Could not find the integrity check's Process.killProcess call." }

        val conditionalJumpIndex = instructions.subList(0, killProcessIndex)
            .indexOfLast { it.opcode == Opcode.IF_EQZ }
        check(conditionalJumpIndex >= 0) { "Could not find the integrity check's conditional jump." }
        integrityMethod.replaceInstruction(conditionalJumpIndex, "nop")
    }
}
