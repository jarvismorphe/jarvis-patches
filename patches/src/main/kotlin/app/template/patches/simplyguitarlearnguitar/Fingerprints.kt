package app.template.patches.simplyguitarlearnguitar

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object AndroidNoPaywallFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/AndroidCheatSheet;",
    name = "getNoPaywall",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    filters = listOf(string("getNoPaywall"))
)

internal object AndroidUnlockAllLevelsFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/AndroidCheatSheet;",
    name = "getUnlockAllLevels",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    filters = listOf(string("getUnlockAllLevels"))
)

internal object AndroidEnableChordLibraryFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/AndroidCheatSheet;",
    name = "getEnableChordLibrary",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    filters = listOf(string("getEnableChordLibrary"))
)

internal object AndroidEnableSongLibraryFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/AndroidCheatSheet;",
    name = "getEnableSongLibrary",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    filters = listOf(string("getEnableSongLibrary"))
)

internal object EmptyNoPaywallFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/EmptyCheatSheet;",
    name = "getNoPaywall",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC)
)

internal object EmptyUnlockAllLevelsFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/EmptyCheatSheet;",
    name = "getUnlockAllLevels",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC)
)

internal object EmptyEnableChordLibraryFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/EmptyCheatSheet;",
    name = "getEnableChordLibrary",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC)
)

internal object EmptyEnableSongLibraryFingerprint : Fingerprint(
    definingClass = "Lcom/joytunes/simplyguitar/model/cheats/EmptyCheatSheet;",
    name = "getEnableSongLibrary",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC)
)
