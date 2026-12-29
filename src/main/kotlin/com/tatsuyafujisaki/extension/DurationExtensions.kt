package com.tatsuyafujisaki.extension

import java.util.Locale
import kotlin.time.Duration

fun Duration.hhMmSs(): String = toComponents { hours, minutes, seconds, _ ->
    "%02d:%02d:%02d".format(Locale.ROOT, hours, minutes, seconds)
}

fun Duration.mmSs(): String = toComponents { minutes, seconds, _ ->
    "%02d:%02d".format(Locale.ROOT, minutes, seconds)
}

fun Duration.hhMmSsOrMmSs(): String = if (inWholeHours > 0) hhMmSs() else mmSs()
