package com.testtactix.smriti.services

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.intellij.openapi.components.Service
import com.intellij.openapi.diagnostic.Logger
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.LocalFileSystem
import com.testtactix.smriti.io.SmritiPaths
import com.testtactix.smriti.model.MemoryBank
import com.testtactix.smriti.util.SmritiNotifications
import java.io.File

@Service(Service.Level.PROJECT)
class MemoryFileService(private val project: Project) {

    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    companion object {
        private val LOG = Logger.getInstance(MemoryFileService::class.java)
        /** Guard against corrupted/huge JSON; normal banks are far below this. */
        private const val MAX_STATE_JSON_BYTES = 50L * 1024 * 1024
    }

    private fun stateFile(): File {
        val base = project.basePath
        if (base != null) {
            val root = File(base)
            SmritiPaths.smritiDir(root).mkdirs()
            return SmritiPaths.stateJson(root)
        }
        val tmp = System.getProperty("java.io.tmpdir")
        val id = noBasePathStateDirId()
        val dir = File(File(tmp, "smriti"), id).also { it.mkdirs() }
        val file = File(dir, SmritiPaths.STATE_FILE)
        migrateLegacyNoBasePathState(file)
        return file
    }

    private fun noBasePathStateDirId(): String {
        val h = project.locationHash.trim()
        val safe = h.filter { it.isLetterOrDigit() || it == '-' || it == '_' }.take(64)
        if (safe.isNotEmpty()) return safe
        val n = project.name.ifBlank { "project" }
        return "n-${n.hashCode() and Int.MAX_VALUE}"
    }

    /** Older builds used a single temp file for all no-base-path projects; copy once per new path. */
    private fun migrateLegacyNoBasePathState(target: File) {
        if (target.exists()) return
        val legacy = File(System.getProperty("java.io.tmpdir"), "smriti-state.json")
        if (!legacy.exists()) return
        try {
            legacy.copyTo(target, overwrite = false)
        } catch (_: Exception) {
            // ignore; a later save will write a fresh file
        }
    }

    fun readMemoryBank(): MemoryBank {
        val file = stateFile()
        if (!file.exists()) return MemoryBank()
        val len = file.length()
        if (len > MAX_STATE_JSON_BYTES) {
            val msg = "state.json is ${len} bytes (max ${MAX_STATE_JSON_BYTES}). Using an empty bank."
            LOG.warn("Smriti: $msg")
            SmritiNotifications.warn(project, "Smriti memory reset", msg)
            return MemoryBank()
        }
        return try {
            gson.fromJson(file.readText(), MemoryBank::class.java) ?: MemoryBank()
        } catch (e: Exception) {
            LOG.warn("Smriti: failed to parse state.json", e)
            SmritiNotifications.warn(
                project,
                "Smriti could not read state",
                e.message ?: "Invalid JSON in .smriti/state.json â€” starting with an empty bank."
            )
            MemoryBank()
        }
    }

    fun writeMemoryBank(bank: MemoryBank) {
        writeMemoryBankSync(bank)
    }

    fun writeMemoryBankSync(bank: MemoryBank) {
        val file = stateFile()
        val json = gson.toJson(bank)
        try {
            file.writeText(json)
            LocalFileSystem.getInstance().refreshAndFindFileByIoFile(file)
            writeHumanReadableFilesSync(bank)
        } catch (e: Exception) {
            LOG.error("Smriti: failed to write memory files", e)
            SmritiNotifications.error(
                project,
                "Smriti could not save memory",
                e.message ?: "Check disk space and file permissions for .smriti/ and memory-bank/."
            )
        }
    }

    private fun writeHumanReadableFilesSync(bank: MemoryBank) {
        val base = project.basePath ?: return
        val root = File(base)
        val memDir = SmritiPaths.memoryBankDir(root).also { it.mkdirs() }

        File(memDir, "activeContext.md").writeText(buildActiveContext(bank))
        File(memDir, "decisionLog.md").writeText(buildDecisionLog(bank))
        File(memDir, "systemPatterns.md").writeText(buildPatterns(bank))
        File(memDir, "progress.md").writeText(buildProgress(bank))
        if (bank.projectBrief.isNotBlank()) {
            File(memDir, "projectBrief.md").writeText(bank.projectBrief)
        }

        LocalFileSystem.getInstance().refreshAndFindFileByPath(memDir.path)
    }

    private fun buildActiveContext(bank: MemoryBank) = buildString {
        appendLine("# Active Context")
        appendLine()
        appendLine("## Current Focus")
        appendLine(bank.activeContext.ifBlank { "_No focus set._" })
        appendLine()
        appendLine("## Architecture Notes")
        appendLine(bank.architectureNotes.ifBlank { "_No notes yet._" })
    }

    private fun buildDecisionLog(bank: MemoryBank) = buildString {
        appendLine("# Decision Log")
        appendLine()
        if (bank.decisions.isEmpty()) {
            appendLine("_No decisions logged yet._")
        } else {
            bank.decisions.sortedByDescending { it.date }.forEach { d ->
                appendLine("## [${d.date}] ${d.summary}")
                if (d.detail.isNotBlank()) { appendLine(); appendLine(d.detail) }
                if (d.tags.isNotEmpty()) { appendLine(); appendLine("**Tags**: ${d.tags.joinToString(", ")}") }
                appendLine()
            }
        }
    }

    private fun buildPatterns(bank: MemoryBank) = buildString {
        appendLine("# System Patterns")
        appendLine()
        val active = bank.patterns.filter { !it.archived }
        if (active.isEmpty()) {
            appendLine("_No patterns defined yet._")
        } else {
            active.forEach { p ->
                appendLine("- **${p.name}**: ${p.description}")
            }
        }
    }

    private fun buildProgress(bank: MemoryBank) = buildString {
        appendLine("# Progress")
        appendLine()
        appendLine("## Done")
        bank.progress.done.forEach { appendLine("- $it") }
        if (bank.progress.done.isEmpty()) appendLine("_Nothing yet._")
        appendLine()
        appendLine("## Doing")
        bank.progress.doing.forEach { appendLine("- $it") }
        if (bank.progress.doing.isEmpty()) appendLine("_Nothing in progress._")
        appendLine()
        appendLine("## Next")
        bank.progress.next.forEach { appendLine("- $it") }
        if (bank.progress.next.isEmpty()) appendLine("_Nothing queued._")
    }
}
