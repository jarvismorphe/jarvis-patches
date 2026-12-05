package app.template.patches.mytalkingtom2

import app.morphe.patcher.patch.PatchException
import java.io.File

internal const val LIBAPP_ARM64 = "lib/arm64-v8a/libapp.so"

/** The only libapp.so build this patch was written for (26.3.1.24748). */
internal const val LIBAPP_ARM64_LENGTH = 36_056_088

internal class NativeSite(
    val label: String,
    val bytes: ByteArray,
    val patchAt: Int,
    val replacement: ByteArray,
    val fileOffset: Int,
) {
    init {
        require(patchAt >= 0 && patchAt + replacement.size <= bytes.size) {
            "$label: patch lies outside the match window"
        }
    }
}

internal fun hexBytes(hex: String): ByteArray {
    val clean = hex.filterNot(Char::isWhitespace)
    require(clean.length % 2 == 0) { "Odd-length hex string" }
    return ByteArray(clean.length / 2) {
        clean.substring(it * 2, it * 2 + 2).toInt(16).toByte()
    }
}

internal fun site(
    label: String,
    instructions: String,
    replacement: String,
    fileOffset: Int,
    patchInstruction: Int = 0,
) = NativeSite(
    label = label,
    bytes = hexBytes(instructions),
    patchAt = patchInstruction * 4,
    replacement = hexBytes(replacement),
    fileOffset = fileOffset,
)

/**
 * MTTCurrencyAccount.CanDebit and Debit in the arm64 libapp.so for 26.3.1.24748.
 *
 * Debit subtracts from the balance at +0x18 and increments cumulative debit at +0x28.
 * Returning immediately prevents the deduction, while forcing CanDebit to true also permits a
 * purchase when the current balance is lower than its price.
 */
internal val FREE_PURCHASE_SITES = listOf(
    site(
        label = "MTTCurrencyAccount.Debit",
        instructions = "080c40f9091440f9080101cb2901018b080c00f9091400f9",
        replacement = "c0035fd6",
        fileOffset = 0x1ab7cec,
    ),
    site(
        label = "MTTCurrencyAccount.CanDebit",
        instructions = "c100f8b7080c40f93f0000f1001141fae0b79f1ac0035fd6",
        replacement = "20008052c0035fd6",
        fileOffset = 0x1ab7d08,
    ),
)

internal fun findSites(bytes: ByteArray, site: NativeSite): List<Int> {
    val hits = ArrayList<Int>(2)
    var offset = 0
    val last = bytes.size - site.bytes.size
    while (offset <= last) {
        var matches = true
        for (index in site.bytes.indices) {
            if (bytes[offset + index] != site.bytes[index]) {
                matches = false
                break
            }
        }
        if (matches) hits.add(offset)
        offset += 4
    }
    return hits
}

internal fun patchLibapp(lib: File) {
    if (!lib.exists()) {
        throw PatchException("$LIBAPP_ARM64 was not found in the APK.")
    }

    val original = lib.readBytes()
    if (original.size != LIBAPP_ARM64_LENGTH) {
        throw PatchException(
            "$LIBAPP_ARM64 has ${original.size} bytes, expected $LIBAPP_ARM64_LENGTH. " +
                "This is not the supported game build.",
        )
    }

    val patchOffsets = FREE_PURCHASE_SITES.map { site ->
        val hits = findSites(original, site)
        if (hits.size != 1 || hits.single() != site.fileOffset) {
            throw PatchException(
                "${site.label} did not match the supported game build: " +
                    "found ${hits.joinToString { "0x${it.toString(16)}" }}.",
            )
        }
        site.fileOffset + site.patchAt
    }

    val patched = original.copyOf()
    FREE_PURCHASE_SITES.forEachIndexed { index, site ->
        site.replacement.copyInto(patched, patchOffsets[index])
    }
    lib.writeBytes(patched)
}
