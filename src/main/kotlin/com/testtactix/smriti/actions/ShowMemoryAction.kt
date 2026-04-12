package com.testtactix.smriti.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.LocalFileSystem
import com.testtactix.smriti.io.SmritiPaths
import java.io.File

class ShowMemoryAction : AnAction() {
    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        openInstructionsFile(project)
    }

    private fun openInstructionsFile(project: Project) {
        val basePath = project.basePath ?: return
        val file = SmritiPaths.copilotInstructionsFile(File(basePath))
        if (!file.exists()) { return }
        val vFile = LocalFileSystem.getInstance().refreshAndFindFileByIoFile(file) ?: return
        FileEditorManager.getInstance(project).openFile(vFile, true)
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabled = e.project != null
    }
}
