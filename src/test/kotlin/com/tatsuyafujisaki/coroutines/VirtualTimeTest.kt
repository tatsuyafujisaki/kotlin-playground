package com.tatsuyafujisaki.coroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.measureTime

@OptIn(ExperimentalCoroutinesApi::class)
class VirtualTimeTest {
    @Test
    fun test1() = runTest {
        var x = "a"
        launch {
            x = "b"
            delay(1.seconds) // not skipped because this delay(...) is inside launch.
            x = "c"
        }
        assertEquals("a", x)
        advanceTimeBy(1.milliseconds)
        assertEquals("b", x)
        advanceTimeBy(1.seconds)
        assertEquals("c", x)
    }

    @Test
    fun test2() = runTest {
        val flow = flow {
            emit("a")
            delay(1.minutes) // skipped because this delay(...) is not inside launch.
            emit("b")
        }
        assertEquals("a", flow.first())
        assertEquals("b", flow.drop(1).first())
    }

    /**
     * [Delay-skipping](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/kotlinx.coroutines.test/run-test.html)
     */
    @Test
    fun measureTimeTest() = runTest {
        val elapsed = measureTime {
            val job = launch {
                delay(1.minutes) // skipped because this delay(...) is inside launch.
                withContext(Dispatchers.Default) {
                    delay(5.seconds) // not skipped because this delay(...) is in a dispatcher that doesn't use TestCoroutineScheduler.
                }
            }
            job.join()
        }
        println(elapsed) // about five seconds
    }
}
