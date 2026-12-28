package com.tatsuyafujisaki.util.datetime

import com.tatsuyafujisaki.extension.toLocalDateTime
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.time.Clock
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant

object LocalDateTimeUtil {
    fun create(epochSecond: Long, zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime =
        Instant.fromEpochSeconds(epochSecond).toLocalDateTime(zoneId)

    fun formatJapanesePassedDateTime(dateTime1: LocalDateTime, dateTime2: LocalDateTime): String {
        val duration = ChronoUnit.SECONDS.between(dateTime1, dateTime2).seconds
        return when {
            duration.inWholeDays > 0 -> "${duration.inWholeDays}日前"
            duration.inWholeHours > 0 -> "${duration.inWholeHours}時間前"
            duration.inWholeMinutes > 0 -> "${duration.inWholeMinutes}分前"
            duration.inWholeSeconds > 0 -> "${duration.inWholeSeconds}秒前"
            else -> ""
        }
    }
}

private fun main() {
    val now = Clock.System.now()
    println(LocalDateTimeUtil.create(now.toLocalDateTime().atZone(ZoneId.systemDefault()).toEpochSecond()))
    println(now.toLocalDateTime())
}
