package com.tatsuyafujisaki.util.datetime

import com.tatsuyafujisaki.extension.toEpochSecond
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.time.Clock
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant
import kotlin.time.toJavaInstant

object LocalDateTimeUtil {
    fun create(epochSecond: Long, zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime =
        create(Instant.fromEpochSeconds(epochSecond), zoneId)

    fun create(instant: Instant, zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime =
        LocalDateTime.ofInstant(instant.toJavaInstant(), zoneId)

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
    println(LocalDateTimeUtil.create(LocalDateTimeUtil.create(now).toEpochSecond()))
    println(LocalDateTimeUtil.create(now))
}
