package com.tatsuyafujisaki.util.datetime

import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.time.toJavaInstant
import kotlin.time.toKotlinInstant

object LocalDateTimeUtil {
    fun create(year: Int, month: Int, day: Int, hour: Int, minute: Int, second: Int): LocalDateTime = LocalDateTime.of(year, month, day, hour, minute, second)
    fun create(epochSecond: Long, zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime =
        create(Instant.fromEpochSeconds(epochSecond), zoneId)
    fun create(instant: Instant, zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime =
        LocalDateTime.ofInstant(instant.toJavaInstant(), zoneId)
    fun convertToEpochSecond(dateTime: LocalDateTime, zoneId: ZoneId = ZoneId.systemDefault()): Long =
        dateTime.atZone(zoneId).toEpochSecond()
    fun isLessThanHoursOld(pastDateTime: LocalDateTime, hours: Long) = pastDateTime.isAfter(LocalDateTime.now().minusHours(hours))
    fun formatJapanesePassedDateTime(dateTime1: LocalDateTime, dateTime2: LocalDateTime): String {
        val duration = dateTime2.toInstant(ZoneOffset.UTC).toKotlinInstant() - dateTime1.toInstant(ZoneOffset.UTC).toKotlinInstant()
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
    println(LocalDateTimeUtil.create(2025, 1, 2, 3, 4, 5))
    println(LocalDateTimeUtil.create(LocalDateTimeUtil.convertToEpochSecond(LocalDateTime.now())))
    println(LocalDateTimeUtil.create(Clock.System.now()))
}
