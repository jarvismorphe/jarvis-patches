package app.template.patches.fujixweeklyfilmrecipes

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

val COMPATIBILITY_FUJIXWEEKLYFILMRECIPES = Compatibility(
    name = "Fuji X Weekly — Film Recipes",
    packageName = "com.fujixweekly.FujiXWeekly",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0xFF0045,
    targets = listOf(AppTarget(version = "1.11.0"))
)

@Suppress("unused")
val fujiXWeeklyFilmRecipesPatch = patch(
    name = "Unlock Patron features",
    description = "Unlocks local Patron features and removes their feature gates.",
    default = true
) {
    compatibleWith(COMPATIBILITY_FUJIXWEEKLYFILMRECIPES)

    execute {
        PatronLiveDataFingerprint.method.addInstructions(
            0,
            """
                new-instance v0, Landroidx/lifecycle/MutableLiveData;
                const/4 v1, 0x1
                invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
                move-result-object v1
                invoke-direct {v0, v1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V
                return-object v0
            """
        )

        PatronRefreshFingerprint.method.addInstructions(
            0,
            """
                const/4 v2, 0x1
                invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
                move-result-object v1
                sget-object v0, Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;->INSTANCE:Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;
                invoke-virtual {v0}, Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;->isPatron()Landroidx/lifecycle/MutableLiveData;
                move-result-object v0
                invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
                sget-object v0, Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;->INSTANCE:Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;
                invoke-direct {v0, v2}, Lcom/fujixweekly/FujiXWeekly/SubscriptionObserver;->onPatronChanged(Z)V
                sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
                return-object v0
            """
        )

        PatronPersistedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
