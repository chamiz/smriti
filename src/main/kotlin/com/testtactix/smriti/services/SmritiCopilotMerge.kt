package com.testtactix.smriti.services

/** Pure merge of the Smriti block into existing Copilot instructions (file I/O lives in [ContextInjectorService]). */
object SmritiCopilotMerge {
    const val BLOCK_START = "<!-- SMRITI:START -->"
    const val BLOCK_END = "<!-- SMRITI:END -->"

    fun merge(currentContent: String, smritiBlock: String): String =
        if (currentContent.contains(BLOCK_START)) {
            val before = currentContent.substringBefore(BLOCK_START)
            val after = currentContent.substringAfter(BLOCK_END)
            before + smritiBlock + after
        } else {
            if (currentContent.isBlank()) smritiBlock
            else currentContent + "\n\n" + smritiBlock
        }
}
