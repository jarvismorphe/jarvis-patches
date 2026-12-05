package app.template.patches.widgetablebestiescouples

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_WIDGETABLEBESTIESCOUPLES = Compatibility(
    name = "Widgetable: Besties & Couples",
    packageName = "com.widgetable.theme.android",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "4.3.030"))
)

@Suppress("unused")
val widgetableBestiesCouplesUnlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Unlocks local premium features and removes ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WIDGETABLEBESTIESCOUPLES)

    execute {
        VipInfoConstructorFingerprint.method.addInstructions(
            0,
            """
                const/4 p1, 0x1
                const-wide p2, 0x7fffffffffffffffL
            """
        )

        DeserializedVipInfoConstructorFingerprint.method.addInstructions(
            0,
            """
                const/4 p2, 0x1
                const-wide p3, 0x7fffffffffffffffL
            """
        )

        ActiveVipInfoFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
