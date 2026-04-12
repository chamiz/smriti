package com.testtactix.smriti.listeners

import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.ProjectManagerListener
import com.testtactix.smriti.services.MemoryBankService

class ProjectOpenListener : ProjectManagerListener {
    override fun projectOpened(project: Project) {
        project.service<MemoryBankService>().loadFromDisk()
    }
}
