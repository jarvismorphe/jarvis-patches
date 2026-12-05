package app.template.patches.airexplorer

internal data class FreeFeatureTarget(
    val namespace: String,
    val type: String,
    val methodRow: Int,
    val rva: Int,
    val expectedIl: ByteArray
)

private val FREE_FEATURE_IL = byteArrayOf(
    0x28, 0xFB.toByte(), 0x1D, 0x00, 0x06,
    0x6F, 0xFD.toByte(), 0x1D, 0x00, 0x06,
    0x16, 0xFE.toByte(), 0x01, 0x2A
)

internal val FREE_FEATURE_TARGETS = listOf(
    FreeFeatureTarget(
        namespace = "AirExplorer.ViewModels",
        type = "AccountsViewModel",
        methodRow = 8494,
        rva = 2865756,
        expectedIl = FREE_FEATURE_IL
    ),
    FreeFeatureTarget(
        namespace = "AirExplorer.ViewModels",
        type = "ExplorerPageViewModel",
        methodRow = 8798,
        rva = 2916512,
        expectedIl = FREE_FEATURE_IL
    ),
    FreeFeatureTarget(
        namespace = "AirExplorer.ViewModels",
        type = "SynchronizationsPageViewModel",
        methodRow = 9052,
        rva = 2941880,
        expectedIl = FREE_FEATURE_IL
    ),
    FreeFeatureTarget(
        namespace = "AirExplorer.ViewModels",
        type = "TasksPageViewModel",
        methodRow = 9193,
        rva = 2966496,
        expectedIl = FREE_FEATURE_IL
    )
)
