package com.tatsuyafujisaki.coroutine

import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds

private suspend fun main() = coroutineScope {
    val job = launch {
        try {
            println("try started!")
            delay(100.milliseconds) // waits to avoid completing before being cancelled.
            println("try ended!")
        } catch (e: CancellationException) {
            println("catch started!")
            println(e)
            println("catch ended!")
            throw e
        }
    }
    job.cancelAndJoin()
    println("Done!")
}
