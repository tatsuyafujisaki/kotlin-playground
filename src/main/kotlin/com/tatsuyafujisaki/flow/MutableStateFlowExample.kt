package com.tatsuyafujisaki.flow

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private suspend fun main() = coroutineScope {
    val mutableFlow = MutableStateFlow("a")
    val flow: StateFlow<String> = mutableFlow.asStateFlow()

    launch {
        flow.collect {
            println("Collect: $it")
        }
    }

    // No need to get delayed to ensure that a collector starts
    // because the collector can collect a value emitted before the collector starts.
    mutableFlow.value = "a"
    mutableFlow.value = "a" // MutableStateFlow CANNOT collect the same value as the previous one.
}
