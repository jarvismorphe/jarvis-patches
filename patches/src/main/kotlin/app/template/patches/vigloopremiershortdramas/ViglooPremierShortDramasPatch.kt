package app.template.patches.vigloopremiershortdramas

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.Opcode

val COMPATIBILITY_VIGLOOPREMIERSHORTDRAMAS = Compatibility(
    name = "Vigloo - Premier Short Dramas",
    packageName = "com.vigloo",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.7.81"))
)

@Suppress("unused")
val viglooPremierShortDramasPatch = patch(
    name = "Remove ads and unlock membership",
    description = "Removes app ads, bypasses the PairIP license check, and unlocks local membership benefits.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VIGLOOPREMIERSHORTDRAMAS)

    execute {
        PairIpLicenseCheckFingerprint.method.addInstructions(0, "return-void")

        MembershipStatusFingerprint.method.replaceInstruction(
            1,
            """
                const-string v1, "ACTIVE"
            """
        )

        MembershipTicketFingerprint.method.apply {
            val constructorIndex = implementation!!.instructions.indexOfLast {
                it.opcode == Opcode.INVOKE_DIRECT_RANGE
            }
            if (constructorIndex < 0) {
                throw PatchException("Unable to find the membership ticket constructor call")
            }

            addInstructions(
                constructorIndex,
                """
                    const/4 v1, 0x0
                    const/4 v2, 0x0
                    const/4 v4, 0x0
                """
            )
        }

        MobileAdsInitializationFingerprint.method.addInstructions(0, "return-void")
        AppLovinSdkInitializationFingerprint.method.addInstructions(0, "return-void")
        AudienceNetworkInitializationFingerprint.method.addInstructions(
            0,
            """
                const/4 p0, 0x0
                return p0
            """
        )
    }
}
