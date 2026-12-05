package app.template.patches.fujirecipes

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference

val COMPATIBILITY_FUJIRECIPES = Compatibility(
    name = "Fuji Recipes",
    packageName = "com.bechir.fujifilmrecipes",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.2.0"))
)

@Suppress("unused")
val fujiRecipesPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks local Pro features and removes free-tier render, filter, and library limits.",
    default = true
) {
    compatibleWith(COMPATIBILITY_FUJIRECIPES)

    execute {
        PremiumManagerConstructorFingerprint.method.apply {
            val instructions = implementation?.instructions
                ?: throw PatchException("PremiumManager constructor has no implementation")
            val premiumFieldIndex = instructions.indexOfFirst { instruction ->
                val reference = (instruction as? ReferenceInstruction)?.reference
                reference is FieldReference &&
                    reference.definingClass == "Lcom/example/fujirecipe/data/service/PremiumManager;" &&
                    reference.name == "_isPremium"
            }
            val initialValueIndex = premiumFieldIndex - 5

            if (
                premiumFieldIndex < 0 ||
                initialValueIndex < 0 ||
                instructions[initialValueIndex].opcode != Opcode.CONST_4
            ) {
                throw PatchException("Unexpected PremiumManager premium state initialization")
            }

            replaceInstruction(initialValueIndex, "const/4 v3, 0x1")
        }

        PremiumApplyFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
                move-result-object v1
                iget-object v0, p0, Lcom/example/fujirecipe/data/service/PremiumManager;->_isPremium:Lkotlinx/coroutines/flow/MutableStateFlow;
                invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V
                return-void
            """
        )
    }
}
