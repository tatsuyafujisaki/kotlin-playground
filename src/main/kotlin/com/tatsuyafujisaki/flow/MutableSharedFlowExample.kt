package com.tatsuyafujisaki.flow

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

private suspend fun main() = coroutineScope {
    val mutableFlow = MutableSharedFlow<String>()
    val flow: Flow<String> = mutableFlow.asSharedFlow()

    val job = launch {
        flow.collect {
            println("Collect: $it")
        }
    }

    // Wait for a collector to subscribe because MutableSharedFlow drops values emitted before collection starts.
    val _ = mutableFlow.subscriptionCount.first { it > 0 }
    mutableFlow.emit("a")
    mutableFlow.emit("a") // MutableSharedFlow can collect the same value as the previous one.
    delay(100.milliseconds)
    job.cancel()
}
