package app.template.patches.tplinktapo

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.AccessFlags

internal object AiSubscriptionStatusFingerprint : Fingerprint(
    definingClass = "Lcom/tplink/iot/aiassistant/repo/AIAssistantRepository;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Lcom/tplink/libaiassistantapi/enumerate/" +
        "EnumAiAccountSubscriptionStatusAtAppAtSubscriptionVersion;",
    parameters = emptyList()
)

internal object AiSubscriptionScenarioFingerprint : Fingerprint(
    definingClass = "Lcom/tplink/iot/aiassistant/viewmodel/AIAssistantViewModel;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Lcom/tplink/iot/aiassistant/viewmodel/AIAssistantViewModel\$SubscriptionScenario;",
    parameters = listOf("Lcom/tplink/libiotcloud/bean/SubscriptionHistoryResponse;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/tplink/libiotcloud/bean/SubscriptionHistoryResponse;",
            name = "getOldTypeSubscription"
        ),
        methodCall(
            definingClass = "Lcom/tplink/libiotcloud/bean/SubscriptionHistoryResponse;",
            name = "getNewTypeSubscription"
        )
    )
)
