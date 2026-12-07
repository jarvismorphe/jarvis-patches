package app.template.patches.neofilm

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_NEOFILM

@Suppress("unused")
val neoFilmPatch = patch(
    name = "Unlock NeoFilm Pro",
    description = "Unlocks NeoFilm Pro features by making the subscription state always report an active Pro subscription.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NEOFILM)

    execute {
        IsProUserFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
                move-result-object v0
                invoke-static {v0}, Ldc/m0;->c(Ljava/lang/Object;)Ldc/v0;
                move-result-object v0
                return-object v0
            """
        )
    }
}
