package com.tatsuyafujisaki.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.job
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
    val timerScope = CoroutineScope(coroutineContext + SupervisorJob(coroutineContext.job))
    val timer1 = TimerUtil.PeriodicTimer(timerScope)
    val timer2 = TimerUtil.PeriodicTimer(timerScope)

    timer1.schedule(
        period = 1.seconds,
        delay = 1.seconds,
    ) {
        println("🍎${LocalTime.now()}")
    }
    timer2.schedule(
        period = 1.seconds,
        delay = 1.seconds,
    ) {
        println("🍊${LocalTime.now()}")
    }

    delay(2.5.seconds)
    timer1.cancel() // only cancels timer1, while timer2 continues to work.
    delay(2.seconds)
    timer2.cancel() // cancels timer2.

    // Cancels all timers launched in timerScope.
    // Subsequent schedule() calls on a canceled scope will not execute.
    timerScope.cancel()

    println("Done!")
}
