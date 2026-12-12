package app.template.patches.thunderbirdfreeyourinbox

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object FeatureFlagProviderFingerprint : Fingerprint(
    definingClass = "Lnet/thunderbird/core/featureflag/InMemoryFeatureFlagProvider;",
    name = "provide-dj3aFNw",
    returnType = "Lnet/thunderbird/core/featureflag/FeatureFlagResult;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf("Ljava/lang/String;")
)
