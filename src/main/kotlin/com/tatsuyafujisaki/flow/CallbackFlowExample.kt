package com.tatsuyafujisaki.flow

import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.onCompletion
import java.util.Timer
import kotlin.concurrent.scheduleAtFixedRate
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

private class CountDownTimer(
    private val total: Duration,
    private val interval: Duration,
) {
    init {
        require(total >= Duration.ZERO) { "total must be non-negative: $total" }
        require(interval >= 1.milliseconds) { "interval must be at least 1ms: $interval" }
    }

    @Volatile
    private var timer: Timer? = null

    fun start(
        onTick: (remaining: Duration) -> Unit,
        onFinish: () -> Unit,
    ) {
        cancel()
        var remaining = total
        val newTimer = Timer(/* isDaemon = */ true)
        timer = newTimer
        val _ = newTimer.scheduleAtFixedRate(delay = 0L, period = interval.inWholeMilliseconds) {
            onTick(remaining)
            remaining -= interval
            if (remaining < Duration.ZERO) {
                this@CountDownTimer.cancel()
                onFinish()
            }
        }
    }

    fun cancel() {
        timer?.cancel()
        timer = null
    }
}

private fun CountDownTimer.asFlow(): Flow<Duration> = callbackFlow {
    start(
        onTick = { remaining ->
            if (trySend(remaining).isFailure) {
                println("Failed to send $remaining")
            }
        },
        onFinish = {
            close()
        },
    )
    awaitClose {
        cancel()
    }
}

private suspend fun main() {
    val countDownTimer = CountDownTimer(total = 3.seconds, interval = 1.seconds)

    countDownTimer
        .asFlow()
        .onCompletion {
            println("onCompletion")
        }.collect {
            println("collect: $it")
        }
}
