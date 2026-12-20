package com.tatsuyafujisaki.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.LocalTime
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

object TimerUtil {
    class OneTimeTimer(private val scope: CoroutineScope) {
        private var job: Job? = null

        fun schedule(delay: Duration, action: suspend () -> Unit) {
            require(delay >= Duration.ZERO) { "delay must be non-negative: $delay" }
            job?.cancel()
            job = scope.launch {
                delay(delay)
                action()
            }
        }

        fun cancel() {
            job?.cancel()
            job = null
        }
    }

    class PeriodicTimer(private val scope: CoroutineScope) {
        private var job: Job? = null

        fun schedule(
            period: Duration,
            delay: Duration = period,
            action: suspend () -> Unit,
        ) {
            require(period > Duration.ZERO) { "period must be positive: $period" }
            require(delay >= Duration.ZERO) { "delay must be non-negative: $delay" }
            job?.cancel()
            job = scope.launch {
                delay(delay)
                while (isActive) {
                    action()
                    delay(period)
                }
            }
        }

        fun cancel() {
            job?.cancel()
            job = null
        }
    }
}

private suspend fun main() = coroutineScope {
    val timer = TimerUtil.PeriodicTimer(this)
    timer.schedule(period = 1.seconds) { println(LocalTime.now()) }
}
