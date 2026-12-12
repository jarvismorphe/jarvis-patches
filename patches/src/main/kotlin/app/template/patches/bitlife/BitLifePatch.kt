package app.template.patches.bitlife

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_BITLIFE = Compatibility(
    name = "BitLife",
    packageName = "com.candywriter.bitlife",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "3.28.0"))
)

@Suppress("unused")
val bitLifePatch = patch(
    name = "Free in-app purchases",
    description = "Unlocks in-app purchases without charging the user.",
    default = true
) {
    compatibleWith(COMPATIBILITY_BITLIFE)

    execute {
        BillingLaunchFingerprint.method.addInstructions(
            0,
            """
                move-object/from16 v0, p1
                invoke-virtual { v0 }, Lcom/android/billingclient/api/BillingFlowParams;->zzk()Ljava/util/List;
                move-result-object v1
                const/4 v2, 0x0
                invoke-interface { v1, v2 }, Ljava/util/List;->get(I)Ljava/lang/Object;
                move-result-object v1
                check-cast v1, Lcom/android/billingclient/api/BillingFlowParams${'$'}ProductDetailsParams;
                invoke-virtual { v1 }, Lcom/android/billingclient/api/BillingFlowParams${'$'}ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;
                move-result-object v1
                invoke-virtual { v1 }, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;
                move-result-object v1

                new-instance v2, Lorg/json/JSONObject;
                invoke-direct { v2 }, Lorg/json/JSONObject;-><init>()V
                const-string v3, "productId"
                invoke-virtual { v2, v3, v1 }, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

                new-instance v3, Ljava/lang/StringBuilder;
                invoke-direct { v3 }, Ljava/lang/StringBuilder;-><init>()V
                const-string v4, "morphe-"
                invoke-virtual { v3, v4 }, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                invoke-virtual { v3, v1 }, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
                move-result-wide v4
                invoke-virtual { v3, v4, v5 }, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;
                move-result-object v3
                invoke-virtual { v3 }, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                move-result-object v3

                const-string v4, "purchaseToken"
                invoke-virtual { v2, v4, v3 }, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string v4, "orderId"
                invoke-virtual { v2, v4, v3 }, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string v4, "packageName"
                const-string v5, "com.candywriter.bitlife"
                invoke-virtual { v2, v4, v5 }, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string v4, "purchaseTime"
                invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
                move-result-wide v5
                invoke-virtual { v2, v4, v5, v6 }, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
                const-string v4, "purchaseState"
                const/4 v5, 0x0
                invoke-virtual { v2, v4, v5 }, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
                const-string v4, "quantity"
                const/4 v5, 0x1
                invoke-virtual { v2, v4, v5 }, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
                const-string v4, "acknowledged"
                const/4 v5, 0x1
                invoke-virtual { v2, v4, v5 }, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
                const-string v4, "autoRenewing"
                const/4 v5, 0x0
                invoke-virtual { v2, v4, v5 }, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

                invoke-virtual { v2 }, Lorg/json/JSONObject;->toString()Ljava/lang/String;
                move-result-object v2
                new-instance v4, Lcom/android/billingclient/api/Purchase;
                const-string v3, ""
                invoke-direct { v4, v2, v3 }, Lcom/android/billingclient/api/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V
                new-instance v2, Ljava/util/ArrayList;
                invoke-direct { v2 }, Ljava/util/ArrayList;-><init>()V
                invoke-virtual { v2, v4 }, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

                invoke-static {}, Lcom/android/billingclient/api/BillingResult;->newBuilder()Lcom/android/billingclient/api/BillingResult${'$'}Builder;
                move-result-object v3
                const/4 v4, 0x0
                invoke-virtual { v3, v4 }, Lcom/android/billingclient/api/BillingResult${'$'}Builder;->setResponseCode(I)Lcom/android/billingclient/api/BillingResult${'$'}Builder;
                move-result-object v3
                invoke-virtual { v3 }, Lcom/android/billingclient/api/BillingResult${'$'}Builder;->build()Lcom/android/billingclient/api/BillingResult;
                move-result-object v3

                iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->zzf:Lcom/android/billingclient/api/zzab;
                invoke-virtual { v4 }, Lcom/android/billingclient/api/zzab;->zzf()Lcom/android/billingclient/api/PurchasesUpdatedListener;
                move-result-object v4
                invoke-interface { v4, v3, v2 }, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V
                return-object v3
            """
        )
    }
}
