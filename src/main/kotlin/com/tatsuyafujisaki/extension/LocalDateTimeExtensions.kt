package com.tatsuyafujisaki.extension

import java.time.LocalDateTime
import java.time.ZoneId
import kotlin.time.Clock

fun LocalDateTime.isLessThanHoursOld(
    hours: Long,
    clock: Clock = Clock.System,
    zoneId: ZoneId = ZoneId.systemDefault(),
): Boolean = isAfter(clock.now().toLocalDateTime(zoneId).minusHours(hours))
