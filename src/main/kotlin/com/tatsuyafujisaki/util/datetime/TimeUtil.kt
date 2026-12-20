package com.tatsuyafujisaki.util.datetime

import kotlin.time.Duration

object TimeUtil {
    fun hhMmSs(duration: Duration): String = duration.toComponents { hours, minutes, seconds, _ ->
        "${hours.padTwoDigits()}:${minutes.padTwoDigits()}:${seconds.padTwoDigits()}"
    }

    fun mmSs(duration: Duration): String = duration.toComponents { minutes, seconds, _ ->
        "${minutes.padTwoDigits()}:${seconds.padTwoDigits()}"
    }

    fun hhMmSsOrMmSs(duration: Duration): String =
        if (duration.inWholeHours > 0) hhMmSs(duration) else mmSs(duration)

    private fun Long.padTwoDigits(): String = toString().padStart(2, '0')
    private fun Int.padTwoDigits(): String = toString().padStart(2, '0')
}
