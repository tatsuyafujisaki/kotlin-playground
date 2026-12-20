package com.tatsuyafujisaki.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.job
import java.time.LocalTime
import kotlin.time.Duration.Companion.seconds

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

    timer1.cancel() // only cancels timer1, while timer2 continues to work.
    timer2.cancel() // only cancels timer2, while timer1 continues to work.

    // Cancels all timers launched in timerScope.
    // Subsequent schedule() calls on a canceled scope will not execute.
    timerScope.cancel()

    println("Done!")
}
