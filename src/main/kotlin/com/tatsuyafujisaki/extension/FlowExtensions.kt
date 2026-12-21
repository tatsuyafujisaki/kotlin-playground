package com.tatsuyafujisaki.extension

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onEmpty
import kotlinx.coroutines.flow.onStart
import kotlin.time.Duration
import kotlin.time.TimeMark
import kotlin.time.TimeSource

/** See [throttleFirst](https://github.com/Kotlin/kotlinx.coroutines/issues/1446#issuecomment-525565729). */
fun <T> Flow<T>.throttleFirst(
    windowDuration: Duration,
    timeSource: TimeSource = TimeSource.Monotonic,
): Flow<T> = flow {
    var lastEmissionMark: TimeMark? = null
    collect { value ->
        val mark = lastEmissionMark
        if (mark == null || mark.elapsedNow() > windowDuration) {
            lastEmissionMark = timeSource.markNow()
            emit(value)
        }
    }
}

fun <T> Flow<T>.onMisc(): Flow<T> = onStart {
    println("👀onStart")
}.onEach {
    println("👀onEach: $it")
}.onEmpty {
    println("👀onEmpty") // completes without emitting any elements.
}.onCompletion {
    println("👀onCompletion: $it")
}
