package com.testtactix.smriti.ui

import com.intellij.openapi.Disposable
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.util.Disposer
import com.intellij.ui.components.JBScrollPane
import com.intellij.ui.components.JBTabbedPane
import com.testtactix.smriti.actions.LogDecisionAction
import com.testtactix.smriti.services.MemoryBankService
import com.testtactix.smriti.util.SmritiEvents
import com.testtactix.smriti.util.MemoryChangedListener
import java.awt.*
import java.awt.event.ActionListener
import javax.swing.*
import javax.swing.border.EmptyBorder

class SmritiToolWindow(
    private val project: Project,
    private val parentDisposable: Disposable,
) {

    private val svc = project.service<MemoryBankService>()
    private val root = JPanel(BorderLayout())
    private var tabbedPane: JBTabbedPane? = null

    init {
        buildUi()
        
        // Subscribe to memory changes and refresh tabs
        project.messageBus.connect(parentDisposable).subscribe(
            SmritiEvents.MEMORY_CHANGED,
            object : MemoryChangedListener {
                override fun onMemoryChanged() {
                    SwingUtilities.invokeLater {
                        rebuildTabs()
                    }
                }
            }
        )
    }

    fun getContent(): JPanel = root

    private fun buildUi() {
        root.add(buildHeader(), BorderLayout.NORTH)
        tabbedPane = JBTabbedPane()
        tabbedPane!!.addTab("Focus", buildFocusTab())
        tabbedPane!!.addTab("Decisions", buildDecisionsTab())
        tabbedPane!!.addTab("Progress", buildProgressTab())
        tabbedPane!!.addTab("Patterns", buildPatternsTab())
        root.add(tabbedPane, BorderLayout.CENTER)
    }

    private fun rebuildTabs() {
        if (tabbedPane == null) return
        tabbedPane!!.removeAll()
        tabbedPane!!.addTab("Focus", buildFocusTab())
        tabbedPane!!.addTab("Decisions", buildDecisionsTab())
        tabbedPane!!.addTab("Progress", buildProgressTab())
        tabbedPane!!.addTab("Patterns", buildPatternsTab())
        tabbedPane!!.revalidate()
        tabbedPane!!.repaint()
    }

    private fun buildHeader(): JPanel {
        val panel = JPanel(BorderLayout(8, 4))
        panel.border = EmptyBorder(8, 8, 4, 8)

        val title = JLabel("ðŸ§  Smriti").apply { font = font.deriveFont(Font.BOLD, 14f) }
        panel.add(title, BorderLayout.WEST)

        return panel
    }

    private fun buildFocusTab(): JComponent {
        val panel = JPanel()
        panel.layout = BoxLayout(panel, BoxLayout.Y_AXIS)
        panel.border = EmptyBorder(8, 8, 8, 8)

        val area = JTextArea(svc.getBank().activeContext, 5, 30).apply {
            lineWrap = true
            wrapStyleWord = true
        }
        panel.add(JLabel("Current Focus:").apply { alignmentX = Component.LEFT_ALIGNMENT })
        panel.add(Box.createVerticalStrut(4))
        panel.add(JBScrollPane(area).apply { alignmentX = Component.LEFT_ALIGNMENT })
        panel.add(Box.createVerticalStrut(8))

        val saveBtn = JButton("Save & Inject to Copilot")
        saveBtn.addActionListener {
            svc.updateActiveContext(area.text.trim())
            Messages.showInfoMessage(project, "Context injected into copilot-instructions.md", "Smriti")
        }
        saveBtn.alignmentX = Component.LEFT_ALIGNMENT
        panel.add(saveBtn)

        return JBScrollPane(panel)
    }

    private fun buildDecisionsTab(): JComponent {
        val panel = JPanel()
        panel.layout = BoxLayout(panel, BoxLayout.Y_AXIS)
        panel.border = EmptyBorder(8, 8, 8, 8)

        val decisions = svc.recentDecisions(10)
        if (decisions.isEmpty()) {
            panel.add(JLabel("No decisions logged yet."))
        } else {
            decisions.forEach { d ->
                val card = JPanel(BorderLayout()).apply {
                    border = BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        EmptyBorder(4, 6, 4, 6)
                    )
                    maximumSize = Dimension(Int.MAX_VALUE, 60)
                }
                card.add(JLabel("[${d.date}] ${d.summary}").apply { font = font.deriveFont(Font.BOLD) }, BorderLayout.NORTH)
                if (d.detail.isNotBlank()) card.add(JLabel(d.detail.take(80)), BorderLayout.CENTER)
                panel.add(card)
                panel.add(Box.createVerticalStrut(4))
            }
        }

        panel.add(Box.createVerticalStrut(8))
        val logBtn = JButton("+ Log New Decision").apply { alignmentX = Component.LEFT_ALIGNMENT }
        logBtn.addActionListener {
            LogDecisionAction.showLogDecisionDialog(project)
        }
        panel.add(logBtn)
        return JBScrollPane(panel)
    }

    private fun buildProgressTab(): JComponent {
        val panel = JPanel()
        panel.layout = BoxLayout(panel, BoxLayout.Y_AXIS)
        panel.border = EmptyBorder(8, 8, 8, 8)
        val bank = svc.getBank()

        fun textAreaSection(title: String, items: List<String>): JTextArea {
            val area = JTextArea(5, 30).apply {
                lineWrap = true
                wrapStyleWord = true
                text = items.joinToString("\n")
            }
            panel.add(JLabel(title).apply { 
                font = font.deriveFont(Font.BOLD)
                alignmentX = Component.LEFT_ALIGNMENT 
            })
            panel.add(Box.createVerticalStrut(2))
            panel.add(JBScrollPane(area).apply { alignmentX = Component.LEFT_ALIGNMENT })
            panel.add(Box.createVerticalStrut(6))
            return area
        }

        val doneArea = textAreaSection("âœ… Done:", bank.progress.done)
        val doingArea = textAreaSection("âš™ï¸ In Progress:", bank.progress.doing)
        val nextArea = textAreaSection("ðŸ“‹ Next:", bank.progress.next)

        val saveBtn = JButton("Save Progress")
        saveBtn.addActionListener {
            val done = doneArea.text.split("\n").map { it.trim() }.filter { it.isNotBlank() }
            val doing = doingArea.text.split("\n").map { it.trim() }.filter { it.isNotBlank() }
            val next = nextArea.text.split("\n").map { it.trim() }.filter { it.isNotBlank() }
            
            svc.updateProgress(done, doing, next)
            Messages.showInfoMessage(project, "Progress saved", "Smriti")
        }
        saveBtn.alignmentX = Component.LEFT_ALIGNMENT
        panel.add(saveBtn)

        return JBScrollPane(panel)
    }

    private fun buildPatternsTab(): JComponent {
        val panel = JPanel()
        panel.layout = BoxLayout(panel, BoxLayout.Y_AXIS)
        panel.border = EmptyBorder(8, 8, 8, 8)
        val patterns = svc.getBank().patterns.filter { !it.archived }

        if (patterns.isEmpty()) {
            panel.add(JLabel("No patterns defined yet."))
        } else {
            patterns.forEach { p ->
                panel.add(JLabel("â€¢ ${p.name}: ${p.description}"))
                panel.add(Box.createVerticalStrut(4))
            }
        }

        panel.add(Box.createVerticalStrut(8))
        val addBtn = JButton("+ Add Pattern").apply { alignmentX = Component.LEFT_ALIGNMENT }
        addBtn.addActionListener {
            val name = Messages.showInputDialog(project, "Pattern name:", "Smriti", null) ?: return@addActionListener
            val desc = Messages.showInputDialog(project, "Description:", "Smriti", null) ?: return@addActionListener
            if (name.isNotBlank() && desc.isNotBlank()) svc.addPattern(name.trim(), desc.trim())
        }
        panel.add(addBtn)
        return JBScrollPane(panel)
    }
}
