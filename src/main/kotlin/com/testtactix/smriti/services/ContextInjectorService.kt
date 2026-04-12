package com.testtactix.smriti.services

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.service
import com.intellij.openapi.diagnostic.Logger
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.LocalFileSystem
import com.testtactix.smriti.io.SmritiPaths
import com.testtactix.smriti.model.MemoryBank
import com.testtactix.smriti.util.SmritiNotifications
import java.io.File

@Service(Service.Level.PROJECT)
class ContextInjectorService(private val project: Project) {

    companion object {
        private val LOG = Logger.getInstance(ContextInjectorService::class.java)
    }

    fun injectMemory() {
        if (project.basePath == null) return
        val bank = project.service<MemoryBankService>().getBank()
        injectMemory(bank)
    }

    fun injectMemory(bankSnapshot: MemoryBank) {
        val basePath = project.basePath ?: return
        val compressor = ApplicationManager.getApplication().service<MemoryCompressorService>()
        val compressed = compressor.compress(bankSnapshot)

        val root = File(basePath)
        val instructionsFile = SmritiPaths.copilotInstructionsFile(root)
        instructionsFile.parentFile?.mkdirs()

        val block = buildMemoryBlock(compressed)
        val current = if (instructionsFile.exists()) instructionsFile.readText() else ""
        val updated = SmritiCopilotMerge.merge(current, block)

        try {
            instructionsFile.writeText(updated)
            LocalFileSystem.getInstance().refreshAndFindFileByIoFile(instructionsFile)
        } catch (e: Exception) {
            LOG.error("Smriti: failed to update copilot-instructions.md", e)
            SmritiNotifications.error(
                project,
                "Smriti could not update Copilot instructions",
                e.message ?: "Check that .github/copilot-instructions.md is writable."
            )
        }
    }

    private fun buildMemoryBlock(bank: MemoryBank): String {
        val decisions = bank.decisions
            .sortedByDescending { it.date }.take(5)
            .joinToString("\n") { "- [${it.date}] ${it.summary}" }
            .ifBlank { "- None yet" }

        val patterns = bank.patterns
            .filter { !it.archived }
            .joinToString("\n") { "- **${it.name}**: ${it.description}" }
            .ifBlank { "- None defined" }

        val doing = bank.progress.doing.joinToString(", ").ifBlank { "â€”" }
        val next = bank.progress.next.take(3).joinToString(", ").ifBlank { "â€”" }

        return """
${SmritiCopilotMerge.BLOCK_START}
## Smriti â€” Active Project Memory

**Current Focus**: ${bank.activeContext.ifBlank { "Not set" }}

### Recent Decisions
$decisions

### System Patterns in Use
$patterns

### Progress
- In Progress: $doing
- Up Next: $next

### Architecture Notes
${bank.architectureNotes.lines().take(8).joinToString("\n").ifBlank { "Not set" }}
${SmritiCopilotMerge.BLOCK_END}
""".trimIndent()
    }
}
