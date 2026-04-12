package com.testtactix.smriti.services

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SmritiCopilotMergeTest {

    private val block =
        """
        ${SmritiCopilotMerge.BLOCK_START}
        test
        ${SmritiCopilotMerge.BLOCK_END}
        """.trimIndent()

    @Test
    fun `empty file gets only smriti block`() {
        assertEquals(block, SmritiCopilotMerge.merge("", block))
    }

    @Test
    fun `blank file gets only smriti block`() {
        assertEquals(block, SmritiCopilotMerge.merge("   \n", block))
    }

    @Test
    fun `existing content without markers appends block`() {
        val current = "# Repo rules\n\nBe nice."
        val merged = SmritiCopilotMerge.merge(current, block)
        assertTrue(merged.startsWith(current))
        assertTrue(merged.endsWith(block))
        assertTrue(merged.contains("\n\n${SmritiCopilotMerge.BLOCK_START}"))
    }

    @Test
    fun `replaces existing smriti markers`() {
        val oldBlock =
            """
            ${SmritiCopilotMerge.BLOCK_START}
            OLD
            ${SmritiCopilotMerge.BLOCK_END}
            """.trimIndent()
        val current = "before\n\n$oldBlock\n\nafter"
        val merged = SmritiCopilotMerge.merge(current, block)
        assertTrue(merged.contains("before"))
        assertTrue(merged.contains("after"))
        assertTrue(merged.contains("test"))
        assertTrue(merged.indexOf("OLD") < 0)
    }
}
