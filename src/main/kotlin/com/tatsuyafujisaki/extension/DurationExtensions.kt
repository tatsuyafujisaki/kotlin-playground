package com.tatsuyafujisaki.extension

import kotlin.time.Duration

fun Duration.hhMmSs(): String = toComponents { hours, minutes, seconds, _ ->
    "${hours.padTwoDigits()}:${minutes.padTwoDigits()}:${seconds.padTwoDigits()}"
}

fun Duration.mmSs(): String = toComponents { minutes, seconds, _ ->
    "${minutes.padTwoDigits()}:${seconds.padTwoDigits()}"
}

fun Duration.hhMmSsOrMmSs(): String = if (inWholeHours > 0) hhMmSs() else mmSs()

private fun Number.padTwoDigits(): String = toString().padStart(2, '0')
