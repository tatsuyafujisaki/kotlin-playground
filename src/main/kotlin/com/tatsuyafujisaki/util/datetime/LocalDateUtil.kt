package com.tatsuyafujisaki.util.datetime

import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale
import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.time.toJavaInstant

object LocalDateUtil {
    private val japaneseDateFormatter = DateTimeFormatter.ofPattern("y年M月d日", Locale.JAPAN)

    fun create(instant: Instant, zoneId: ZoneId = ZoneId.systemDefault()): LocalDate =
        LocalDate.ofInstant(instant.toJavaInstant(), zoneId)

    /** @param date date in yyyy-MM-dd format. */
    fun parseOrNull(date: String) = runCatching { LocalDate.parse(date) }.getOrNull()
    fun isLessThanDaysOld(
        pastDate: LocalDate,
        days: Long,
        clock: Clock = Clock.System,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): Boolean = pastDate.isAfter(create(clock.now(), zoneId).minusDays(days))
    fun formatJapaneseDate(date: LocalDate): String = date.format(japaneseDateFormatter)
    fun formatJapaneseDate(
        clock: Clock = Clock.System,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): String = formatJapaneseDate(create(clock.now(), zoneId))
    fun formatJapanesePassedDate(date1: LocalDate, date2: LocalDate): String {
        val diffInDays = ChronoUnit.DAYS.between(date1, date2)
        return if (diffInDays > 0) "${diffInDays}日前" else "本日"
    }
}

private fun main() {
    val today = LocalDateUtil.create(Clock.System.now())
    println(today)
    println("Previous month: ${today.minusMonths(1).monthValue}")
    println("Current month: ${today.monthValue}")
    println("Next month: ${today.plusMonths(1).monthValue}")
}
