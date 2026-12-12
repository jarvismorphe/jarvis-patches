package app.template.patches.bleachbypass

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference

val COMPATIBILITY_BLEACHBYPASS = Compatibility(
    name = "Bleach Bypass",
    packageName = "com.bleachbypass.app",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.26"))
)

@Suppress("unused")
val bleachBypassPatch = patch(
    name = "Unlock premium",
    description = "Bypasses the PairIP license check and unlocks local premium effects, presets, and settings.",
    default = true
) {
    compatibleWith(COMPATIBILITY_BLEACHBYPASS)

    execute {
        PairIpLicenseCheckFingerprint.method.addInstructions(0, "return-void")

        PremiumStateInitializerFingerprint.method.apply {
            val initialValueIndex = implementation!!.instructions.indexOfFirst { instruction ->
                val reference = (instruction as? ReferenceInstruction)?.reference
                reference is FieldReference &&
                    reference.definingClass == "Ljava/lang/Boolean;" &&
                    reference.name == "FALSE"
            }
            if (initialValueIndex < 0) {
                throw PatchException("Unable to find the initial premium state")
            }

            replaceInstruction(
                initialValueIndex,
                "sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;"
            )
        }

        PremiumStateFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        PremiumEntitlementCheckFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
