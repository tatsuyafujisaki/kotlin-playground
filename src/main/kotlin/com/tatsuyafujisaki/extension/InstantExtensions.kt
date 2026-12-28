package com.tatsuyafujisaki.extension

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import kotlin.time.Instant
import kotlin.time.toJavaInstant

fun Instant.toLocalDate(zoneId: ZoneId = ZoneId.systemDefault()): LocalDate =
    LocalDate.ofInstant(toJavaInstant(), zoneId)

fun Instant.toLocalDateTime(zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime =
    LocalDateTime.ofInstant(toJavaInstant(), zoneId)
