package com.tatsuyafujisaki.extension

import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.time.Clock
import kotlin.time.toJavaInstant

private val japaneseDateFormatter = DateTimeFormatter.ofPattern("y年M月d日", Locale.JAPAN)

fun LocalDate.isLessThanDaysOld(
    days: Long,
    clock: Clock = Clock.System,
    zoneId: ZoneId = ZoneId.systemDefault(),
): Boolean = isAfter(LocalDate.ofInstant(clock.now().toJavaInstant(), zoneId).minusDays(days))

fun LocalDate.formatJapaneseDate(): String = format(japaneseDateFormatter)
