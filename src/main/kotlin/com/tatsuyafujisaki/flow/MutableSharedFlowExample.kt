package com.tatsuyafujisaki.flow

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

private suspend fun main() = coroutineScope {
    val mutableFlow = MutableSharedFlow<String>()
    val flow: Flow<String> = mutableFlow.asSharedFlow()

    val job = launch {
        flow.collect {
            println("Collect: $it")
        }
    }

    // Purposefully get delayed to ensure that a collector starts
    // because the collector cannot collect a value emitted before the collector starts.
    delay(1.seconds)
    mutableFlow.emit("a")
    mutableFlow.emit("a") // MutableSharedFlow can collect the same value as the previous one.
    delay(100.milliseconds)
    job.cancel()
}
