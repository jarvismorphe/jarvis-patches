package app.template.patches.sensu

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21s
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.NarrowLiteralInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction

private data class GuardSite(val method: MutableMethod, val index: Int, val register: Int)

private fun checkLayout(condition: Boolean, message: String) {
    if (!condition) throw PatchException("Unsupported Sensu bytecode: $message")
}

val COMPATIBILITY_SENSU = Compatibility(
    name = "Sensu",
    packageName = "com.piyush.pie",
    apkFileType = ApkFileType.XAPK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "0.1.3"))
)

@Suppress("unused")
val sensuPatch = patch(
    name = "Unlock Sensu Pro",
    description = "Unlocks Sensu Pro and all themes.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SENSU)

    execute {
        ProductCatalogFingerprint.match()
        ProductStateGetterFingerprint.match()
        val refreshMatch = ProductStateRefreshFingerprint.match()
        val guardMatches = FeatureGuardsFingerprint.matchAll()

        InstallerCheckFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """,
        )

        val refresh = refreshMatch.method
        val refreshInstructions = refresh.implementation?.instructions?.toList()
            ?: throw PatchException("Unsupported Sensu bytecode: missing product refresh body.")
        val catalogRead = refreshMatch.instructionMatches[0]
        val catalogRegister = catalogRead.getInstruction<OneRegisterInstruction>().registerA
        val setInit = refreshMatch.instructionMatches[1]
        val initCall = setInit.getInstruction<FiveRegisterInstruction>()
        val setRegister = initCall.registerC
        val allocation = refreshInstructions[setInit.index - 1]
        checkLayout(
            setInit.index == catalogRead.index + 2 &&
                initCall.registerCount == 1 &&
                allocation.opcode == Opcode.NEW_INSTANCE &&
                (allocation as OneRegisterInstruction).registerA == setRegister &&
                (allocation as ReferenceInstruction).reference.toString() == "Ljava/util/HashSet;" &&
                setRegister != catalogRegister &&
                setRegister <= 15 &&
                catalogRegister <= 15,
            "The observable purchase refresh no longer constructs a set beside its product catalog.",
        )

        val guardSites = guardMatches.flatMap { match ->
            val instructions = match.method.implementation?.instructions?.toList()
                ?: throw PatchException("Unsupported Sensu bytecode: missing feature gate body.")
            val sites = mutableListOf<GuardSite>()
            for (index in 0 until instructions.size - 2) {
                if (instructions[index].opcode != Opcode.NEG_INT ||
                    instructions[index + 1].opcode != Opcode.OR_INT_2ADDR ||
                    instructions[index + 2].opcode != Opcode.USHR_INT_LIT8
                ) continue

                val negation = instructions[index] as TwoRegisterInstruction
                val combine = instructions[index + 1] as TwoRegisterInstruction
                val shift = instructions[index + 2] as TwoRegisterInstruction
                checkLayout(
                    negation.registerA != negation.registerB &&
                        ((combine.registerA == negation.registerA &&
                            combine.registerB == negation.registerB) ||
                            (combine.registerA == negation.registerB &&
                                combine.registerB == negation.registerA)) &&
                        shift.registerA == combine.registerA &&
                        shift.registerB == combine.registerA &&
                        (shift as NarrowLiteralInstruction).narrowLiteral == 31,
                    "Unexpected feature-mask register flow in ${match.method}.",
                )
                sites += GuardSite(match.method, index + 2, shift.registerA)
            }
            checkLayout(sites.isNotEmpty(), "No local feature gates in ${match.method}.")
            sites
        }

        // Seed each purchase refresh with the full catalog while preserving its
        // equality check, StateFlow update, and billing listeners.
        refresh.replaceInstruction(
            setInit.index,
            "invoke-direct {v$setRegister, v$catalogRegister}, " +
                "Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V",
        )

        // ((status | -status) >>> 31) is zero on success. Replacing the shift
        // keeps instruction widths and branch targets unchanged.
        guardSites.forEach { site ->
            site.method.replaceInstruction(
                site.index,
                BuilderInstruction21s(Opcode.CONST_16, site.register, 0),
            )
        }
    }
}
