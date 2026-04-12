package com.testtactix.smriti.model

data class MemoryEntry(
    val id: String,
    val date: String,
    val summary: String,
    val detail: String = "",
    val tags: List<String> = emptyList()
)
