package app.template.patches.tplinktapo

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_TPLINKTAPO = Compatibility(
    name = "TP-Link Tapo",
    packageName = "com.tplink.iot",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.20.512"))
)

@Suppress("unused")
val tPLinkTapoPatch = patch(
    name = "Treat AI subscription as active",
    description = "Treats the AI Assistant account subscription as active.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TPLINKTAPO)

    execute {
        AiSubscriptionStatusFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lcom/tplink/libaiassistantapi/enumerate/EnumAiAccountSubscriptionStatusAtAppAtSubscriptionVersion;->SUBSCRIPTION_ORDER_IN_APP_ACTIVE:Lcom/tplink/libaiassistantapi/enumerate/EnumAiAccountSubscriptionStatusAtAppAtSubscriptionVersion;
                return-object v0
            """
        )
        AiSubscriptionScenarioFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lcom/tplink/iot/aiassistant/viewmodel/AIAssistantViewModel${'$'}SubscriptionScenario;->ACTIVE_LEGACY_PLAN:Lcom/tplink/iot/aiassistant/viewmodel/AIAssistantViewModel${'$'}SubscriptionScenario;
                return-object v0
            """
        )
    }
}
