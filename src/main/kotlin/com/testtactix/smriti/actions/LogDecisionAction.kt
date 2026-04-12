package com.testtactix.smriti.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.DialogWrapper
import com.intellij.openapi.ui.Messages
import com.testtactix.smriti.services.MemoryBankService
import java.awt.BorderLayout
import java.awt.Dimension
import javax.swing.*

class LogDecisionAction : AnAction() {
    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        showLogDecisionDialog(project)
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabled = e.project != null
    }

    companion object {
        /** Use from UI (tool window) without synthesizing [AnActionEvent]. */
        fun showLogDecisionDialog(project: Project) {
            val dialog = object : DialogWrapper(project) {
                val summaryField = JTextField(40)
                val detailArea = JTextArea(5, 40).apply { lineWrap = true; wrapStyleWord = true }
                val tagsField = JTextField(40)

                init {
                    title = "Smriti â€” Log Architectural Decision"
                    init()
                }

                override fun createCenterPanel(): JComponent {
                    val panel = JPanel(BorderLayout(8, 8))
                    val form = JPanel().apply { layout = BoxLayout(this, BoxLayout.Y_AXIS) }

                    form.add(JLabel("Summary *"))
                    form.add(summaryField)
                    form.add(Box.createVerticalStrut(8))
                    form.add(JLabel("Detail (optional)"))
                    form.add(JScrollPane(detailArea).apply { preferredSize = Dimension(400, 120) })
                    form.add(Box.createVerticalStrut(8))
                    form.add(JLabel("Tags (comma-separated, optional)"))
                    form.add(tagsField)

                    panel.add(form, BorderLayout.CENTER)
                    return panel
                }
            }

            if (!dialog.showAndGet()) return

            val summary = dialog.summaryField.text.trim()
            if (summary.isBlank()) {
                Messages.showWarningDialog(project, "Summary is required.", "Smriti")
                return
            }

            val detail = dialog.detailArea.text.trim()
            val tags = dialog.tagsField.text.split(",").map { it.trim() }.filter { it.isNotBlank() }

            project.service<MemoryBankService>().logDecision(summary, detail, tags)
            Messages.showInfoMessage(project, "Decision logged to memory bank.", "Smriti")
        }
    }
}
