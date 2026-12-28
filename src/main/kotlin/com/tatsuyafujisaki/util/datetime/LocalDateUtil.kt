package com.tatsuyafujisaki.util.datetime

import com.tatsuyafujisaki.extension.formatJapaneseDate
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.time.toJavaInstant

object LocalDateUtil {
    fun create(instant: Instant, zoneId: ZoneId = ZoneId.systemDefault()): LocalDate =
        LocalDate.ofInstant(instant.toJavaInstant(), zoneId)

    /** @param date date in yyyy-MM-dd format. */
    fun parseOrNull(date: String) = runCatching { LocalDate.parse(date) }.getOrNull()

    fun formatJapaneseDate(
        clock: Clock = Clock.System,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): String = create(clock.now(), zoneId).formatJapaneseDate()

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
