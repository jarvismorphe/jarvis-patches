package app.template.patches.atvtools

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_ATVTOOLS = Compatibility(
    name = "atvTools",
    packageName = "dev.vodik7.atvtools",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.3.2"))
)

@Suppress("unused")
val atvToolsPatch = patch(
    name = "Unlock premium",
    description = "Unlocks premium features and removes ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ATVTOOLS)

    execute {
        val purchaseType = PurchaseToStringFingerprint.match().classDef.type

        BillingHelperConstructorFingerprint.match().apply {
            val (_, _, purchasesFlowStore) = instructionMatches
            val purchasesFlowField = purchasesFlowStore.fieldReference

            method.addInstructions(
                purchasesFlowStore.index + 1,
                """
                    new-instance t0, $purchaseType
                    const-string t1, "{}"
                    const-string t2, "morphe"
                    invoke-direct { t0, t1, t2 }, $purchaseType-><init>(Ljava/lang/String;Ljava/lang/String;)V
                    invoke-static { t0 }, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;
                    move-result-object t1
                    invoke-static { t1 }, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;
                    move-result-object t1
                    iput-object t1, p0, $purchasesFlowField
                """,
            )
        }

        PremiumActivityOnCreateFingerprint.match().apply {
            val (superOnCreate) = instructionMatches
            method.addInstructions(
                superOnCreate.index + 1,
                """
                    invoke-virtual { p0 }, Ldev/vodik7/atvtools/PremiumActivity;->finish()V
                    return-void
                """,
            )
        }
    }
}
