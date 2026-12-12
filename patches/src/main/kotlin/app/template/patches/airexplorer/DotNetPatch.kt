package app.template.patches.airexplorer

import app.morphe.patcher.patch.PatchException

internal const val ASSEMBLY_STORE_LIBRARY = "lib/arm64-v8a/libassembly-store.so"
internal const val AOT_LIBRARY = "lib/arm64-v8a/libaot-AirExplorer.dll.so"

private const val ASSEMBLY_NAME = "AirExplorer.dll"
private const val STORE_MAGIC = 0x41424158
private const val STORE_HEADER_SIZE = 20
private const val STORE_ENTRY_COUNT_OFFSET = 8
private const val STORE_INDEX_SIZE_OFFSET = 16
private const val STORE_DESCRIPTOR_SIZE = 28
private const val STORE_DESCRIPTOR_DATA_OFFSET = 4
private const val STORE_DESCRIPTOR_DATA_SIZE = 8
private const val ASSEMBLY_ALIGNMENT = 16
private const val SECTION_TABLE_ALIGNMENT = 8
private const val PAYLOAD_SECTION = "payload"

private const val LZ4_MAGIC = 0x5A4C4158
private const val LZ4_HEADER_SIZE = 12
private const val LZ4_DECOMPRESSED_SIZE_OFFSET = 8
private const val MIN_MATCH_LENGTH = 4
private const val EXTENDED_LENGTH = 15
private const val LENGTH_MASK = 0x0F
private const val LITERAL_LENGTH_SHIFT = 4

private const val PE_SECTION_HEADER_SIZE = 40
private const val PE_SECTION_VIRTUAL_SIZE = 8
private const val PE_SECTION_VIRTUAL_ADDRESS = 12
private const val PE_SECTION_RAW_SIZE = 16
private const val PE_SECTION_RAW_POINTER = 20
private const val TINY_METHOD_HEADER = 2
private const val FAT_METHOD_HEADER = 3
private const val TINY_CODE_SIZE_SHIFT = 2
private const val FAT_HEADER_SIZE_SHIFT = 12
private const val FAT_CODE_SIZE_OFFSET = 4

private const val AOT_FILE_VERSION = 187
private const val AOT_METHOD_ADDRESSES_POINTER_OFFSET = 0x40L
private const val AOT_METHOD_COUNT_OFFSET = 0x154
private const val AOT_CALL_TABLE_ENTRY_SIZE_OFFSET = 0x188
private const val AARCH64_INSTRUCTION_SIZE = 4
private const val AARCH64_BRANCH_LINK_MASK = 0xFC000000.toInt()
private const val AARCH64_BRANCH_LINK_OPCODE = 0x94000000.toInt()
private const val AARCH64_RELATIVE_RELOCATION = 0x403L
private const val EXPECTED_METHOD_PROLOGUE = 0xA9BE7BFD.toInt()
private const val EXPECTED_FRAME_POINTER_SETUP = 0x910003FD.toInt()
private const val RETURN_FALSE = 0x52800000
private const val RETURN = 0xD65F03C0.toInt()

internal fun patchAssemblyStore(bytes: ByteArray): ByteArray {
    val sectionTableOffset = bytes.u64(0x28).toInt()
    val sectionEntrySize = bytes.u16(0x3A)
    val sectionCount = bytes.u16(0x3C)
    val sectionNamesIndex = bytes.u16(0x3E)
    val payloadIndex = (0 until sectionCount).firstOrNull {
        bytes.sectionName(it, sectionTableOffset, sectionEntrySize, sectionNamesIndex) == PAYLOAD_SECTION
    } ?: throw PatchException("$ASSEMBLY_STORE_LIBRARY has no $PAYLOAD_SECTION section.")
    val payloadOffset = bytes.sectionOffset(payloadIndex, sectionTableOffset, sectionEntrySize)
    val payloadSize = bytes.sectionSize(payloadIndex, sectionTableOffset, sectionEntrySize)
    val payloadEnd = payloadOffset + payloadSize

    if (bytes.u32(payloadOffset) != STORE_MAGIC) {
        throw PatchException("$ASSEMBLY_STORE_LIBRARY has an invalid assembly store header.")
    }

    val entryCount = bytes.u32(payloadOffset + STORE_ENTRY_COUNT_OFFSET)
    val descriptorsOffset = payloadOffset + STORE_HEADER_SIZE +
        bytes.u32(payloadOffset + STORE_INDEX_SIZE_OFFSET)
    val assemblyIndex = assemblyIndex(
        bytes,
        entryCount,
        descriptorsOffset
    ) ?: throw PatchException("$ASSEMBLY_STORE_LIBRARY has no $ASSEMBLY_NAME.")
    val descriptor = descriptorsOffset + assemblyIndex * STORE_DESCRIPTOR_SIZE
    val dataOffset = bytes.u32(descriptor + STORE_DESCRIPTOR_DATA_OFFSET)
    val dataSize = bytes.u32(descriptor + STORE_DESCRIPTOR_DATA_SIZE)
    val dataStart = payloadOffset + dataOffset
    val dataEnd = dataStart + dataSize

    val assembly = if (bytes.u32(dataStart) == LZ4_MAGIC) {
        decompressLz4Block(
            bytes,
            dataStart + LZ4_HEADER_SIZE,
            dataEnd,
            bytes.u32(dataStart + LZ4_DECOMPRESSED_SIZE_OFFSET)
        )
    } else {
        bytes.copyOfRange(dataStart, dataEnd)
    }
    patchManagedAssembly(assembly)

    val sectionTableSize = sectionCount * sectionEntrySize
    if (sectionTableOffset < payloadEnd || sectionTableOffset + sectionTableSize != bytes.size) {
        throw PatchException("$ASSEMBLY_STORE_LIBRARY does not end with its $PAYLOAD_SECTION section.")
    }
    val imageOffset = align(payloadSize, ASSEMBLY_ALIGNMENT)
    val newPayloadSize = imageOffset + assembly.size
    val newSectionTableOffset = align(payloadOffset + newPayloadSize, SECTION_TABLE_ALIGNMENT)
    val result = ByteArray(newSectionTableOffset + sectionTableSize)
    bytes.copyInto(result, endIndex = payloadEnd)

    result.putU32(descriptor + STORE_DESCRIPTOR_DATA_OFFSET, imageOffset)
    result.putU32(descriptor + STORE_DESCRIPTOR_DATA_SIZE, assembly.size)
    assembly.copyInto(result, payloadOffset + imageOffset)

    val sectionTable = bytes.copyOfRange(sectionTableOffset, sectionTableOffset + sectionTableSize)
    sectionTable.putU64(payloadIndex * sectionEntrySize + 32, newPayloadSize.toLong())
    sectionTable.copyInto(result, newSectionTableOffset)
    result.putU64(0x28, newSectionTableOffset.toLong())
    return result
}

internal fun patchAotImage(bytes: ByteArray): ByteArray {
    val infoAddress = bytes.dynamicSymbolAddress("mono_aot_file_info", AOT_LIBRARY)
    val infoOffset = bytes.virtualAddressToFileOffset(infoAddress, AOT_LIBRARY)
    val version = bytes.u32(infoOffset)
    if (version != AOT_FILE_VERSION) {
        throw PatchException("Unexpected Mono AOT version $version.")
    }
    val methodCount = bytes.u32(infoOffset + AOT_METHOD_COUNT_OFFSET)
    val callEntrySize = bytes.u32(infoOffset + AOT_CALL_TABLE_ENTRY_SIZE_OFFSET)
    if (callEntrySize != AARCH64_INSTRUCTION_SIZE) {
        throw PatchException("Unexpected Mono AOT call table entry size $callEntrySize.")
    }

    val callTableAddress = bytes.relativeRelocationAddend(
        infoAddress + AOT_METHOD_ADDRESSES_POINTER_OFFSET,
        AOT_LIBRARY
    )
    FREE_FEATURE_TARGETS.forEach { target ->
        val methodIndex = target.methodRow - 1
        if (methodIndex !in 0 until methodCount) {
            throw PatchException("${target.type}.get_IsFree is outside the Mono AOT method table.")
        }

        val callInstructionAddress = callTableAddress + methodIndex.toLong() * callEntrySize
        val callInstructionOffset = bytes.virtualAddressToFileOffset(callInstructionAddress, AOT_LIBRARY)
        val callInstruction = bytes.u32(callInstructionOffset)
        if ((callInstruction and AARCH64_BRANCH_LINK_MASK) != AARCH64_BRANCH_LINK_OPCODE) {
            throw PatchException("${target.type}.get_IsFree AOT entry is not a branch with link.")
        }

        val methodAddress = bytes.branchLinkTarget(callInstruction, callInstructionAddress)
        val methodOffset = bytes.virtualAddressToFileOffset(methodAddress, AOT_LIBRARY)
        if (bytes.u32(methodOffset) != EXPECTED_METHOD_PROLOGUE ||
            bytes.u32(methodOffset + AARCH64_INSTRUCTION_SIZE) != EXPECTED_FRAME_POINTER_SETUP
        ) {
            throw PatchException("${target.type}.get_IsFree does not start with the expected AOT prologue.")
        }
        bytes.putU32(methodOffset, RETURN_FALSE)
        bytes.putU32(methodOffset + AARCH64_INSTRUCTION_SIZE, RETURN)
    }
    return bytes
}

private fun patchManagedAssembly(assembly: ByteArray) {
    FREE_FEATURE_TARGETS.forEach { target ->
        val bodyOffset = assembly.rvaToFileOffset(target.rva)
        val header = assembly[bodyOffset].toInt() and 0xFF
        val codeOffset = when (header and 0x3) {
            TINY_METHOD_HEADER -> bodyOffset + 1
            FAT_METHOD_HEADER -> bodyOffset + (assembly.u16(bodyOffset) ushr FAT_HEADER_SIZE_SHIFT) * Int.SIZE_BYTES
            else -> throw PatchException("${target.type}.get_IsFree has an unknown managed method header.")
        }
        val codeSize = when (header and 0x3) {
            TINY_METHOD_HEADER -> header ushr TINY_CODE_SIZE_SHIFT
            else -> assembly.u32(bodyOffset + FAT_CODE_SIZE_OFFSET)
        }
        if (codeSize != target.expectedIl.size) {
            throw PatchException("${target.type}.get_IsFree has an unexpected managed code size.")
        }
        val code = assembly.copyOfRange(
            codeOffset,
            codeOffset + target.expectedIl.size
        )
        if (!code.contentEquals(target.expectedIl)) {
            throw PatchException("${target.type}.get_IsFree has unexpected managed bytecode.")
        }
        assembly[bodyOffset] = ((2 shl TINY_CODE_SIZE_SHIFT) or TINY_METHOD_HEADER).toByte()
        assembly[bodyOffset + 1] = 0x16
        assembly[bodyOffset + 2] = 0x2A
    }
}

private fun assemblyIndex(
    bytes: ByteArray,
    entryCount: Int,
    descriptorsOffset: Int
): Int? {
    var nameOffset = descriptorsOffset + entryCount * STORE_DESCRIPTOR_SIZE
    repeat(entryCount) { index ->
        val length = bytes.u32(nameOffset)
        val nameStart = nameOffset + Int.SIZE_BYTES
        val name = String(bytes, nameStart, length, Charsets.UTF_8)
        if (name == ASSEMBLY_NAME) return index
        nameOffset = nameStart + length
    }
    return null
}

private fun decompressLz4Block(
    source: ByteArray,
    start: Int,
    end: Int,
    decompressedSize: Int
): ByteArray {
    if (start < 0 || end < start || end > source.size || decompressedSize < 0) {
        throw PatchException("Invalid LZ4 assembly block bounds.")
    }
    val output = ByteArray(decompressedSize)
    var input = start
    var written = 0

    fun readLength(initial: Int): Int {
        var length = initial
        if (initial == EXTENDED_LENGTH) {
            do {
                if (input >= end) throw PatchException("Truncated LZ4 assembly length.")
                val next = source[input++].toInt() and 0xFF
                length += next
            } while (next == 255)
        }
        return length
    }

    while (input < end) {
        val token = source[input++].toInt() and 0xFF
        val literalLength = readLength(token ushr LITERAL_LENGTH_SHIFT)
        if (literalLength > end - input || literalLength > decompressedSize - written) {
            throw PatchException("Invalid LZ4 assembly literals.")
        }
        source.copyInto(output, written, input, input + literalLength)
        input += literalLength
        written += literalLength
        if (input >= end) break

        if (end - input < Short.SIZE_BYTES) {
            throw PatchException("Truncated LZ4 assembly match offset.")
        }
        val matchOffset = source.u16(input)
        input += Short.SIZE_BYTES
        if (matchOffset == 0 || matchOffset > written) {
            throw PatchException("Invalid LZ4 assembly match offset.")
        }
        val matchLength = readLength(token and LENGTH_MASK)
        if (matchLength > decompressedSize - written - MIN_MATCH_LENGTH) {
            throw PatchException("Invalid LZ4 assembly match length.")
        }
        repeat(matchLength + MIN_MATCH_LENGTH) {
            output[written] = output[written - matchOffset]
            written++
        }
    }
    if (written != decompressedSize) {
        throw PatchException("LZ4 assembly decompressed to $written bytes, expected $decompressedSize.")
    }
    return output
}

private fun ByteArray.rvaToFileOffset(rva: Int): Int {
    val peOffset = u32(0x3C)
    val sectionCount = u16(peOffset + 6)
    val optionalHeaderSize = u16(peOffset + 20)
    val sectionsOffset = peOffset + 24 + optionalHeaderSize

    repeat(sectionCount) { index ->
        val section = sectionsOffset + index * PE_SECTION_HEADER_SIZE
        val virtualSize = u32(section + PE_SECTION_VIRTUAL_SIZE)
        val virtualAddress = u32(section + PE_SECTION_VIRTUAL_ADDRESS)
        val rawSize = u32(section + PE_SECTION_RAW_SIZE)
        val rawPointer = u32(section + PE_SECTION_RAW_POINTER)
        val mappedSize = maxOf(virtualSize, rawSize)
        if (rva >= virtualAddress && rva < virtualAddress + mappedSize) {
            return rawPointer + rva - virtualAddress
        }
    }
    throw PatchException("Could not map managed method RVA $rva in $ASSEMBLY_NAME.")
}

private fun ByteArray.dynamicSymbolAddress(symbol: String, path: String): Long {
    requireElf(path)
    val sectionTable = u64(0x28)
    val sectionEntrySize = u16(0x3A)
    val sectionCount = u16(0x3C)
    var dynamicSymbolsOffset = -1L
    var dynamicSymbolsSize = 0
    var dynamicSymbolsEntrySize = 0
    var dynamicSymbolsLink = -1
    var dynamicStringsOffset = -1L

    repeat(sectionCount) { index ->
        val section = sectionTable + index.toLong() * sectionEntrySize
        when (u32(section + 4)) {
            3 -> if (index == dynamicSymbolsLink) {
                dynamicStringsOffset = u64(section + 24)
            }
            11 -> {
                dynamicSymbolsOffset = u64(section + 24)
                dynamicSymbolsSize = u64(section + 32).toInt()
                dynamicSymbolsEntrySize = u64(section + 56).toInt()
                dynamicSymbolsLink = u32(section + 40)
            }
        }
    }
    if (dynamicSymbolsOffset < 0 || dynamicStringsOffset < 0 || dynamicSymbolsEntrySize == 0) {
        throw PatchException("Could not locate dynamic symbols in $path.")
    }

    val symbolBytes = symbol.encodeToByteArray()
    repeat(dynamicSymbolsSize / dynamicSymbolsEntrySize) { index ->
        val entry = dynamicSymbolsOffset + index.toLong() * dynamicSymbolsEntrySize
        val nameOffset = u32(entry)
        val nameStart = (dynamicStringsOffset + nameOffset).toInt()
        val candidate = copyOfRange(nameStart, nameStart + symbolBytes.size)
        if (candidate.contentEquals(symbolBytes)) return u64(entry + 8)
    }
    throw PatchException("Could not find native symbol $symbol in $path.")
}

private fun ByteArray.relativeRelocationAddend(target: Long, path: String): Long {
    val sectionTable = u64(0x28)
    val sectionEntrySize = u16(0x3A)
    val sectionCount = u16(0x3C)

    repeat(sectionCount) { index ->
        val section = sectionTable + index.toLong() * sectionEntrySize
        if (u32(section + 4) != 4) return@repeat
        val offset = u64(section + 24)
        val size = u64(section + 32)
        val entrySize = u64(section + 56)
        if (entrySize == 0L) return@repeat
        repeat((size / entrySize).toInt()) { relocationIndex ->
            val entry = offset + relocationIndex * entrySize
            val relocationTarget = u64(entry)
            val type = u64(entry + 8) and 0xFFFFFFFFL
            if (relocationTarget == target && type == AARCH64_RELATIVE_RELOCATION) {
                return u64(entry + 16)
            }
        }
    }
    throw PatchException("Could not resolve native pointer at 0x${target.toString(16)} in $path.")
}

private fun ByteArray.virtualAddressToFileOffset(address: Long, path: String): Int {
    requireElf(path)
    val programOffset = u64(0x20)
    val programEntrySize = u16(0x36)
    val programCount = u16(0x38)

    repeat(programCount) { index ->
        val program = programOffset + index.toLong() * programEntrySize
        if (u32(program) != 1) return@repeat
        val offset = u64(program + 8)
        val virtualAddress = u64(program + 16)
        val fileSize = u64(program + 32)
        if (address >= virtualAddress && address < virtualAddress + fileSize) {
            return (offset + address - virtualAddress).toInt()
        }
    }
    throw PatchException("Could not map native address 0x${address.toString(16)} in $path.")
}

private fun ByteArray.branchLinkTarget(instruction: Int, address: Long): Long {
    if ((instruction and AARCH64_BRANCH_LINK_MASK) != AARCH64_BRANCH_LINK_OPCODE) {
        throw PatchException("Native AOT call table entry is not a branch with link.")
    }
    val displacement = ((instruction and 0x03FFFFFF) shl 6) shr 6
    return address + displacement.toLong() * AARCH64_INSTRUCTION_SIZE
}

private fun ByteArray.sectionOffset(section: Int, table: Int, entrySize: Int) =
    u64(table + section * entrySize + 24).toInt()

private fun ByteArray.sectionSize(section: Int, table: Int, entrySize: Int) =
    u64(table + section * entrySize + 32).toInt()

private fun ByteArray.sectionName(
    section: Int,
    table: Int,
    entrySize: Int,
    namesSection: Int
): String {
    val sectionHeader = table + section * entrySize
    val namesOffset = sectionOffset(namesSection, table, entrySize)
    val start = namesOffset + u32(sectionHeader)
    var end = start
    while (this[end] != 0.toByte()) end++
    return String(this, start, end - start, Charsets.US_ASCII)
}

private fun ByteArray.requireElf(path: String) {
    if (size < 4 || this[0] != 0x7F.toByte() || this[1] != 'E'.code.toByte() ||
        this[2] != 'L'.code.toByte() || this[3] != 'F'.code.toByte()
    ) {
        throw PatchException("$path is not an ELF library.")
    }
}

private fun ByteArray.u16(offset: Int): Int =
    (this[offset].toInt() and 0xFF) or ((this[offset + 1].toInt() and 0xFF) shl 8)

private fun ByteArray.u16(offset: Long): Int = u16(offset.toInt())

private fun ByteArray.u32(offset: Int): Int =
    (this[offset].toInt() and 0xFF) or
        ((this[offset + 1].toInt() and 0xFF) shl 8) or
        ((this[offset + 2].toInt() and 0xFF) shl 16) or
        ((this[offset + 3].toInt() and 0xFF) shl 24)

private fun ByteArray.u32(offset: Long): Int = u32(offset.toInt())

private fun ByteArray.u64(offset: Int): Long =
    (u32(offset).toLong() and 0xFFFFFFFFL) or
        (u32(offset + 4).toLong() shl 32)

private fun ByteArray.u64(offset: Long): Long = u64(offset.toInt())

private fun ByteArray.putU32(offset: Int, value: Int) {
    this[offset] = value.toByte()
    this[offset + 1] = (value ushr 8).toByte()
    this[offset + 2] = (value ushr 16).toByte()
    this[offset + 3] = (value ushr 24).toByte()
}

private fun ByteArray.putU64(offset: Int, value: Long) {
    putU32(offset, value.toInt())
    putU32(offset + 4, (value ushr 32).toInt())
}

private fun align(value: Int, alignment: Int) =
    (value + alignment - 1) / alignment * alignment
