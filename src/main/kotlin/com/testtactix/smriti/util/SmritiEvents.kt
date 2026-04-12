package com.testtactix.smriti.util

import com.intellij.util.messages.Topic

interface MemoryChangedListener {
    fun onMemoryChanged()
}

object SmritiEvents {
    val MEMORY_CHANGED: Topic<MemoryChangedListener> = Topic.create("Smriti.MemoryChanged", MemoryChangedListener::class.java)
}
