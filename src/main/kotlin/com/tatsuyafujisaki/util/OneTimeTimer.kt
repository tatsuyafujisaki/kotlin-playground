package com.tatsuyafujisaki.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration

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
