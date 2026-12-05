package app.template.patches.bikeindoorcorridapilates

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_BIKEINDOORCORRIDAPILATES = Compatibility(
    name = "Bike Indoor, Corrida, Pilates",
    packageName = "com.weflowoficial.weflowapp",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "2.2.7"))
)

@Suppress("unused")
val bikeIndoorCorridaPilatesPatch = patch(
    name = "Unlock premium",
    description = "Unlocks the app's premium subscriptions.",
    default = true
) {
    compatibleWith(COMPATIBILITY_BIKEINDOORCORRIDAPILATES)

    extendWith("extensions/extension.mpe")

    execute {
        val targetMethod = CustomerInfoMapFingerprint.method
        val instructionCount = checkNotNull(targetMethod.implementation?.instructions?.count())
        targetMethod.addInstructions(
            instructionCount - 1,
            """
                invoke-static {p0}, Lapp/template/extension/bikeindoor/PremiumHandler;->forcePremium(Ljava/util/Map;)Ljava/util/Map;
                move-result-object p0
            """
        )
    }
}
