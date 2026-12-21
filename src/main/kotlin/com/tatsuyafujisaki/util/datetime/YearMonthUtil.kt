package com.tatsuyafujisaki.util.datetime

import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.time.Clock
import kotlin.time.toJavaInstant

object YearMonthUtil {
    fun parseOrNull(text: String, pattern: String, locale: Locale = Locale.ROOT) = runCatching {
        YearMonth.parse(text, DateTimeFormatter.ofPattern(pattern, locale))
    }.getOrNull()

    /** @return an empty list if n = 0. Last month if n = 1. Last two months if n = 2. */
    fun getPastMonths(
        n: Int = 0,
        clock: Clock = Clock.System,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): List<YearMonth> {
        val now = currentYearMonth(clock, zoneId)
        return List(n) {
            now.minusMonths(it + 1L)
        }
    }

    /** @return the current month if n = 0. Last month if n = 1. Second last month if n = 2. */
    fun getPastMonth(
        n: Int = 0,
        clock: Clock = Clock.System,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): YearMonth = currentYearMonth(clock, zoneId).minusMonths(n.toLong())

    private fun currentYearMonth(clock: Clock, zoneId: ZoneId): YearMonth =
        YearMonth.from(clock.now().toJavaInstant().atZone(zoneId))
}

private fun main() {
    println(YearMonthUtil.getPastMonths(6))
    println(YearMonthUtil.getPastMonth(6))
}
