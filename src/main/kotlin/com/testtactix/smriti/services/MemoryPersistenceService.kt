package com.testtactix.smriti.services

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.util.Alarm
import com.testtactix.smriti.io.SmritiPaths
import com.testtactix.smriti.model.MemoryBank
import com.testtactix.smriti.util.SmritiEvents
import java.io.File
import java.util.concurrent.atomic.AtomicLong
import java.util.concurrent.atomic.AtomicReference

@Service(Service.Level.PROJECT)
class MemoryPersistenceService(private val project: Project) {

    private val alarm = Alarm(Alarm.ThreadToUse.POOLED_THREAD, project)
    private val latest = AtomicReference(MemoryBank())
    private val revision = AtomicLong(0L)

    fun persist(bankSnapshot: MemoryBank, debounceMs: Int = 250) {
        latest.set(bankSnapshot)
        val scheduledRevision = revision.incrementAndGet()

        alarm.cancelAllRequests()
        alarm.addRequest(
            {
                if (revision.get() != scheduledRevision) return@addRequest
                writeAll(latest.get())
            },
            debounceMs
        )
    }

    private fun writeAll(bank: MemoryBank) {
        val basePath = project.basePath ?: return
        val root = File(basePath)

        project.service<MemoryFileService>().writeMemoryBankSync(bank)
        project.service<ContextInjectorService>().injectMemory(bank)

        val toRefresh = listOf(
            SmritiPaths.smritiDir(root),
            SmritiPaths.memoryBankDir(root),
            SmritiPaths.copilotInstructionsFile(root),
        ).filter { it.exists() }

        if (toRefresh.isNotEmpty()) {
            VfsUtil.markDirtyAndRefresh(true, true, true, *toRefresh.toTypedArray())
            toRefresh.forEach { LocalFileSystem.getInstance().refreshAndFindFileByIoFile(it) }
        }

        // Publish memory changed event to notify UI components
        ApplicationManager.getApplication().messageBus
            .syncPublisher(SmritiEvents.MEMORY_CHANGED)
            .onMemoryChanged()
    }
}
