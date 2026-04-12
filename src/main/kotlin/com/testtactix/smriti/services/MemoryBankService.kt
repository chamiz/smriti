package com.testtactix.smriti.services

import com.intellij.openapi.components.Service
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.testtactix.smriti.model.MemoryBank
import com.testtactix.smriti.model.MemoryEntry
import com.testtactix.smriti.model.Pattern
import com.testtactix.smriti.model.Progress
import java.time.LocalDate

@Service(Service.Level.PROJECT)
class MemoryBankService(private val project: Project) {

    private var bank: MemoryBank = MemoryBank()

    companion object {
        fun getInstance(project: Project): MemoryBankService = project.service()
    }

    fun getBank(): MemoryBank = bank

    fun loadFromDisk() {
        bank = project.service<MemoryFileService>().readMemoryBank()
        project.service<ContextInjectorService>().injectMemory()
    }

    fun updateActiveContext(context: String) {
        bank = bank.copy(activeContext = context)
        persist()
    }

    fun updateProjectBrief(brief: String) {
        bank = bank.copy(projectBrief = brief)
        persist()
    }

    fun updateArchitectureNotes(notes: String) {
        bank = bank.copy(architectureNotes = notes)
        persist()
    }

    fun logDecision(summary: String, detail: String = "", tags: List<String> = emptyList()) {
        val entry = MemoryEntry(
            id = System.currentTimeMillis().toString(),
            date = LocalDate.now().toString(),
            summary = summary,
            detail = detail,
            tags = tags
        )
        bank = bank.copy(decisions = bank.decisions + entry)
        persist()
    }

    fun addPattern(name: String, description: String) {
        bank = bank.copy(patterns = bank.patterns + Pattern(name, description))
        persist()
    }

    fun archivePattern(name: String) {
        bank = bank.copy(
            patterns = bank.patterns.map { if (it.name == name) it.copy(archived = true) else it }
        )
        persist()
    }

    fun updateProgress(
        done: List<String>? = null,
        doing: List<String>? = null,
        next: List<String>? = null
    ) {
        bank = bank.copy(
            progress = bank.progress.copy(
                done  = done  ?: bank.progress.done,
                doing = doing ?: bank.progress.doing,
                next  = next  ?: bank.progress.next
            )
        )
        persist()
    }

    fun recentDecisions(limit: Int = 5): List<MemoryEntry> =
        bank.decisions.sortedByDescending { it.date }.take(limit)

    private fun persist() {
        project.service<MemoryPersistenceService>().persist(bank)
    }
}
