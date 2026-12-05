package app.template.patches.tutamailsecureemail

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.template.patches.shared.Constants.COMPATIBILITY_TUTAMAILSECUREEMAIL

@Suppress("unused")
val tutaMailSecureEmailPatch = patch(
    name = "Unlock paid features",
    description = "Unlocks paid account status and locally gated plan features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_TUTAMAILSECUREEMAIL)

    execute {
        MainActivityFingerprint.method

        patchTextAsset(
            MAIN_BUNDLE_PATH,
            "isFreeAccount(){return this.user.accountType===ys.FREE}" to
                "isFreeAccount(){return!1}",
            "isPaidAccount(){return this.user.accountType===ys.PAID}" to
                "isPaidAccount(){return!0}",
            "getUserAccountType(){return this.user.accountType}" to
                "getUserAccountType(){return ys.PAID}",
            "async loadCustomerInfo(){const e=await this.reloadCustomer();return await this.entityClient.load(Vo,e.customerInfo)}" to
                "async loadCustomerInfo(){const e=await this.reloadCustomer(),t=await this.entityClient.load(Vo,e.customerInfo);return t.plan=bo.Unlimited,t}",
            "async getPlanType(){const e=await this.loadCustomerInfo();return ye(e.plan)}" to
                "async getPlanType(){return bo.Unlimited}",
            "async getPlanConfig(){if(null===this.planConfig){const e=await this.serviceExecutor.execute(qo,va,null);this.planConfig=e.config}return ye(this.planConfig)}" to
                "async getPlanConfig(){if(null===this.planConfig){const e=await this.serviceExecutor.execute(qo,va,null);this.planConfig=e.config}const e=ye(this.planConfig);return e.sharing=!0,e.eventInvites=!0,e.whitelabel=!0,e.multiUser=!0,e.templates=!0,e.autoResponder=!0,e.contactList=!0,e.scheduledMails=!0,e.drive=!0,e.nbrOfAliases=\"1000\",e.storageGb=\"1000000\",e.customDomainType=\"4\",e.maxLabels=\"1000\",e}",
            "async canHaveUsers(){const e=await this.reloadCustomer(),t=await this.getPlanType(),i=await this.getPlanConfig();return this.isLegacyPlan(t)||i.multiUser||uo(e,Rt.MultipleUsers)}" to
                "async canHaveUsers(){return!0}"
        )

        val blockedFeatures = "\"0\",\"1\",\"2\",\"3\",\"5\",\"6\",\"9\""
        patchTextAsset(
            APP_BUNDLE_PATH,
            "isEnabled(e){return null!=this.customizations&&-1!==this.customizations.indexOf(e)}" to
                "isEnabled(e){return![$blockedFeatures].includes(e)}"
        )
        patchTextAsset(
            COMMON_BUNDLE_PATH,
            "function XS(e,n){return e.customizations.some(e=>e.feature===n)}" to
                "function XS(e,n){return![$blockedFeatures].includes(n)}"
        )
        patchTextAsset(
            WORKER_BUNDLE_PATH,
            "async isEnabled(e){return null!=this.customizations&&-1!==this.customizations.indexOf(e)}" to
                "async isEnabled(e){return![$blockedFeatures].includes(e)}"
        )
    }
}

private fun patchTextAsset(path: String, vararg replacements: Pair<String, String>) {
    val file = resourceFile(path)
    val source = file.readBytes().toString(Charsets.UTF_8)
    var patched = source

    for ((original, replacement) in replacements) {
        val occurrence = patched.indexOf(original)
        if (occurrence < 0) {
            throw PatchException("Could not find target JavaScript in $path.")
        }
        if (patched.indexOf(original, occurrence + original.length) >= 0) {
            throw PatchException("Found multiple target JavaScript locations in $path.")
        }
        patched = patched.replaceRange(occurrence, occurrence + original.length, replacement)
    }

    file.writeBytes(patched.toByteArray(Charsets.UTF_8))
}
