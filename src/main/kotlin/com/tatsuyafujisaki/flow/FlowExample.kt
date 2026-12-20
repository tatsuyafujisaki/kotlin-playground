package com.tatsuyafujisaki.flow

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.takeWhile
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

private suspend fun main() = coroutineScope {
    val mutableFlow = MutableSharedFlow<String>()
    val flow: Flow<String> = mutableFlow.asSharedFlow()

    val caught = CompletableDeferred<Unit>()
    val job = launch {
        flow.map {
            if (it == "b") throw Throwable() else it
        }.catch {
            println("catch")
            emit("catch")
            caught.complete(Unit)
            // Prevent the flow from completing.
            emitAll(flow)
        }.collect {
            println("collect: $it")
        }
    }

    mutableFlow.subscriptionCount.takeWhile { it == 0 }.collect()
    mutableFlow.emit("a")
    mutableFlow.emit("b")
    caught.await()
    mutableFlow.subscriptionCount.takeWhile { it == 0 }.collect()
    mutableFlow.emit("c")
    delay(100.milliseconds)
    job.cancel()
}
