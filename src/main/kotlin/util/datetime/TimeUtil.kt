package util.datetime

import kotlin.time.Duration

object TimeUtil {
    fun hhMmSs(duration: Duration): String = duration.toComponents { hours, minutes, seconds, _ ->
        "%02d:%02d:%02d".format(hours, minutes, seconds)
    }

    fun mmSs(duration: Duration): String = duration.toComponents { minutes, seconds, _ ->
        "%02d:%02d".format(minutes, seconds)
    }

    fun hhMmSsOrMmSs(duration: Duration): String = duration.toComponents { hours, minutes, seconds, _ ->
        if (hours > 0) {
            "%02d:%02d:%02d".format(hours, minutes, seconds)
        } else {
            "%02d:%02d".format(minutes, seconds)
        }
    }
}
