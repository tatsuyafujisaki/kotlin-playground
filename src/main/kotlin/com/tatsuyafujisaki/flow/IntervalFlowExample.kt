package com.tatsuyafujisaki.flow

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.take
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

/**
 * Notice the order of [delay] and [FlowCollector.emit]. i.e. The initial delay is the same as the periodic delay.
 */
private fun interval(period: Duration) = flow {
    while (true) {
        delay(period)
        emit(Unit)
    }
}

private fun interval(period: Duration, delay: Duration = Duration.ZERO) = flow {
    delay(delay)
    while (true) {
        emit(Unit)
        delay(period)
    }
}

private fun countUp(period: Duration, delay: Duration = period) =
        generateSequence(0, Long::inc).asFlow().onStart { delay(delay) }.onEach { delay(period) }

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
        delay(interval)
        remaining -= interval
    }
}

private suspend fun main() = coroutineScope {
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
