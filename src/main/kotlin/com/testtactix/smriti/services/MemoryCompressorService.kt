package com.testtactix.smriti.services

import com.intellij.openapi.components.Service
import com.testtactix.smriti.model.MemoryBank

@Service(Service.Level.APP)
class MemoryCompressorService {

    private val MAX_DECISIONS      = 5
    private val MAX_ARCH_LINES     = 8
    private val MAX_PROGRESS_ITEMS = 3

    fun compress(bank: MemoryBank): MemoryBank {
        return bank.copy(
            decisions = bank.decisions
                .sortedByDescending { it.date }
                .take(MAX_DECISIONS),
            patterns = bank.patterns.filter { !it.archived },
            architectureNotes = bank.architectureNotes
                .lines().take(MAX_ARCH_LINES).joinToString("\n"),
            progress = bank.progress.copy(
                done  = bank.progress.done.takeLast(MAX_PROGRESS_ITEMS),
                doing = bank.progress.doing.take(MAX_PROGRESS_ITEMS),
                next  = bank.progress.next.take(MAX_PROGRESS_ITEMS)
            )
        )
    }
}
