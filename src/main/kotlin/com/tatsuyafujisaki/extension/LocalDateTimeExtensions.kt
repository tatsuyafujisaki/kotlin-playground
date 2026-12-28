package com.tatsuyafujisaki.extension

import java.time.LocalDateTime
import java.time.ZoneId
import kotlin.time.Clock
import kotlin.time.toJavaInstant

fun LocalDateTime.toEpochSecond(zoneId: ZoneId = ZoneId.systemDefault()): Long =
    atZone(zoneId).toEpochSecond()

fun LocalDateTime.isLessThanHoursOld(
    hours: Long,
    clock: Clock = Clock.System,
    zoneId: ZoneId = ZoneId.systemDefault(),
): Boolean = isAfter(LocalDateTime.ofInstant(clock.now().toJavaInstant(), zoneId).minusHours(hours))
