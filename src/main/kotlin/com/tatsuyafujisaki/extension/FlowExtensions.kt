package com.tatsuyafujisaki.extension

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration
import kotlin.time.TimeMark
import kotlin.time.TimeSource

/**
 * @see <a href="https://github.com/Kotlin/kotlinx.coroutines/issues/1446#issuecomment-525565729">throttleFirst</a>
 */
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
