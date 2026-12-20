package com.tatsuyafujisaki.flow

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds
import kotlin.time.measureTime

private suspend fun main() {
    measureTime {
        coroutineScope {
            launch {
                flowOf(Unit)
                        .onEach { delay(1.seconds) }
                        .collect()
                flowOf(Unit)
                        .onEach { delay(1.seconds) }
                        .collect()
            }
        }
    }.let {
        println(it) // prints almost 2 seconds because the two flows run in sequence.
    }

    measureTime {
        coroutineScope {
            flowOf(Unit)
                    .onEach { delay(1.seconds) }
                    .launchIn(this)
            flowOf(Unit)
                    .onEach { delay(1.seconds) }
                    .launchIn(this)
        }
    }.let {
        println(it) // prints almost 1 second because the two flows run in parallel.
    }
}
