package app.template.patches.pkpintercitykupujbilety

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_PKPINTERCITYKUPUJBILETY = Compatibility(
    name = "PKP INTERCITY - Kupuj bilety",
    packageName = "pkp.ic.eicmobile",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.11.10"))
)

@Suppress("unused")
val pKPINTERCITYKupujBiletyPatch = patch(
    name = "Allow screenshots",
    description = "Allows screenshots and screen recording by blocking the app's secure-window flag.",
    default = true
) {
    compatibleWith(COMPATIBILITY_PKPINTERCITYKUPUJBILETY)

    execute {
        EntryPointFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}
