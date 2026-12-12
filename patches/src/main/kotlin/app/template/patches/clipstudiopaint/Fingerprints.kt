package app.template.patches.clipstudiopaint

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.resourceFile
import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

private const val SETTINGS_ARCHIVE = "assets/Settings.zip"
private const val TRIAL_SCRIPT =
    "Settings/PAINT/Purchase/HTML/Global/common/view/js/freetrial/SetIsPortrait.js"

private val AUTO_START_DOODLE_MODE = """
    (function () {
        document.documentElement.style.display = 'none';
        function startDoodleMode() {
            if (typeof CustomEvent === 'function') {
                window.dispatchEvent(new CustomEvent('callIce'));
            }
            location.href = 'callice://runTrial/skip/0';
        }
        if (document.readyState === 'complete') {
            startDoodleMode();
        } else {
            window.addEventListener('load', startDoodleMode, false);
        }
    })();
""".trimIndent()

internal fun hidePremiumUpsells() {
    val archive = resourceFile(SETTINGS_ARCHIVE)
    if (!archive.isFile) {
        throw PatchException("$SETTINGS_ARCHIVE was not found in the APK.")
    }

    val patchedArchive = File(archive.parentFile, "${archive.name}.premium-upsells.tmp")
    var replacements = 0

    try {
        ZipInputStream(archive.inputStream().buffered()).use { input ->
            ZipOutputStream(patchedArchive.outputStream().buffered()).use { output ->
                while (true) {
                    val entry = input.nextEntry ?: break
                    val outputEntry = ZipEntry(entry.name).apply {
                        time = entry.time
                        comment = entry.comment
                        extra = entry.extra
                    }
                    output.putNextEntry(outputEntry)

                    if (entry.name == TRIAL_SCRIPT) {
                        input.copyTo(output)
                        output.write("\n$AUTO_START_DOODLE_MODE\n".toByteArray(Charsets.UTF_8))
                        replacements++
                    } else {
                        input.copyTo(output)
                    }

                    output.closeEntry()
                    input.closeEntry()
                }
            }
        }

        if (replacements != 1) {
            throw PatchException("Expected one $TRIAL_SCRIPT, found $replacements.")
        }

        Files.move(
            patchedArchive.toPath(),
            archive.toPath(),
            StandardCopyOption.REPLACE_EXISTING,
        )
    } catch (throwable: Throwable) {
        patchedArchive.delete()
        throw throwable
    }
}
