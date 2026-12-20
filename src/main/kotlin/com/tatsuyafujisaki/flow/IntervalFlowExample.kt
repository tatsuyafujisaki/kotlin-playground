package com.tatsuyafujisaki.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.take
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

private fun interval(period: Duration, delay: Duration = period) = flow {
    delay(delay)
    while (true) {
        emit(Unit)
        delay(period)
    }
}

private fun countUp(period: Duration, delay: Duration = period) = flow {
    delay(delay)
    var count = 0L
    while (true) {
        emit(count++)
        delay(period)
    }
}

private fun countDown(
    period: Duration,
    interval: Duration,
    delay: Duration = Duration.ZERO,
) = flow {
    require(interval > Duration.ZERO) { "interval must be positive: $interval" }
    delay(delay)
    var remaining = period
    while (remaining >= Duration.ZERO) {
        emit(remaining)
        remaining -= interval
        if (remaining >= Duration.ZERO) {
            delay(interval)
        }
    }
}

private suspend fun main() {
    interval(1.seconds).take(3).collect {
        println("collect: $it")
    }

    countUp(1.seconds).take(3).collect {
        println("collect: $it")
    }

    countDown(
        period = 3.seconds,
        interval = 1.seconds
    ).onCompletion { println("onCompletion") }
        .collect {
            println("collect: $it")
        }
}
