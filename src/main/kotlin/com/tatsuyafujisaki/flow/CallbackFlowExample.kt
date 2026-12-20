package com.tatsuyafujisaki.flow

import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

private class CountDownTimer(
        val total: Duration,
        val interval: Duration,
        val onFinish: () -> Unit,
) {
    private var onTick: ((remaining: Duration) -> Unit)? = null

    val flow = callbackFlow {
        onTick = {
            if (trySend(it).isFailure) {
                println("Failed to send $it")
            }
        }
        awaitClose { onTick = null }
    }

    suspend fun start() {
        var remaining = total
        while (remaining >= Duration.ZERO) {
            onTick?.invoke(remaining)
            delay(interval)
            remaining -= interval
        }
        onFinish()
    }
}

private suspend fun main() {
    coroutineScope {
        val countDownTimer = CountDownTimer(total = 3.seconds, interval = 1.seconds, ::cancel)

        launch {
            countDownTimer
                    .flow
                    .onCompletion {
                        println("onCompletion")
                    }.collect {
                        println("collect: $it")
                    }
        }

        countDownTimer.start()
    }
}
