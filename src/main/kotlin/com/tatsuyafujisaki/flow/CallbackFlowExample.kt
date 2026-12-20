package com.tatsuyafujisaki.flow

import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

private class CountDownTimer(
    val total: Duration,
    val interval: Duration,
) {
    private var onTick: ((remaining: Duration) -> Unit)? = null
    private var onFinish: (() -> Unit)? = null

    val flow = callbackFlow {
        onTick = {
            if (trySend(it).isFailure) {
                println("Failed to send $it")
            }
        }
        onFinish = {
            close()
        }
        val job = launch {
            start()
        }
        awaitClose {
            job.cancel()
            onTick = null
            onFinish = null
        }
    }

    private suspend fun start() {
        var remaining = total
        while (remaining >= Duration.ZERO) {
            onTick?.invoke(remaining)
            remaining -= interval
            if (remaining >= Duration.ZERO) {
                delay(interval)
            }
        }
        onFinish?.invoke()
    }
}

private suspend fun main() {
    val countDownTimer = CountDownTimer(total = 3.seconds, interval = 1.seconds)

    countDownTimer
        .flow
        .onCompletion {
            println("onCompletion")
        }.collect {
            println("collect: $it")
        }
}
