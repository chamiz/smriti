package com.testtactix.smriti.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.components.service
import com.intellij.openapi.ui.Messages
import com.testtactix.smriti.services.MemoryBankService

class UpdateContextAction : AnAction() {
    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val svc = project.service<MemoryBankService>()
        val current = svc.getBank().activeContext

        val input = Messages.showInputDialog(
            project,
            "What are you working on right now?",
            "Smriti â€” Update Focus",
            Messages.getInformationIcon(),
            current,
            null
        ) ?: return

        if (input.isNotBlank()) {
            svc.updateActiveContext(input)
            Messages.showInfoMessage(project, "Copilot context updated.", "Smriti")
        }
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabled = e.project != null
    }
}
