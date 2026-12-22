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
    fun createOrNull(date: String) = runCatching { LocalDate.parse(date) }.getOrNull()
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

    private fun getMonth(date: LocalDate, monthDelta: Long = 0): Int = date.plusMonths(monthDelta).monthValue

    fun getMonthExample(
        clock: Clock = Clock.System,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ) {
        val today = create(clock.now(), zoneId)
        println("Previous month: ${getMonth(date = today, monthDelta = -1)}")
        println("Current month: ${getMonth(date = today)}")
        println("Next month: ${getMonth(date = today, monthDelta = 1)}")
    }
}

private fun main() {
    println(LocalDateUtil.create(Clock.System.now()))
}
