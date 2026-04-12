package com.testtactix.smriti.model

data class Progress(
    val done: List<String> = emptyList(),
    val doing: List<String> = emptyList(),
    val next: List<String> = emptyList()
)

data class Pattern(
    val name: String,
    val description: String,
    val archived: Boolean = false
)

data class MemoryBank(
    val activeContext: String = "",
    val projectBrief: String = "",
    val architectureNotes: String = "",
    val decisions: List<MemoryEntry> = emptyList(),
    val patterns: List<Pattern> = emptyList(),
    val progress: Progress = Progress()
)
