package com.testtactix.smriti.io

import java.io.File

/**
 * Single place for on-disk layout under a project root. Keeps services and actions aligned.
 */
object SmritiPaths {
    const val SMRITI_DIR = ".smriti"
    const val STATE_FILE = "state.json"
    const val MEMORY_BANK_DIR = "memory-bank"
    const val GITHUB_DIR = ".github"
    const val COPILOT_INSTRUCTIONS = "copilot-instructions.md"

    fun smritiDir(projectRoot: File): File = File(projectRoot, SMRITI_DIR)

    fun stateJson(projectRoot: File): File = File(smritiDir(projectRoot), STATE_FILE)

    fun memoryBankDir(projectRoot: File): File = File(projectRoot, MEMORY_BANK_DIR)

    fun copilotInstructionsFile(projectRoot: File): File =
        File(File(projectRoot, GITHUB_DIR), COPILOT_INSTRUCTIONS)
}
