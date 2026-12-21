package com.tatsuyafujisaki.json.kotlinserialization.datetime

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.time.LocalDateTime

@Serializable
private data class MySerializable(
    @Serializable(with = LocalDateTimeSerializer::class) val dateTime1: LocalDateTime,
    @Serializable(with = NullableLocalDateTimeSerializer::class) val dateTime2: LocalDateTime?,
    @Serializable(with = NullableLocalDateTimeSerializer::class) val dateTime3: LocalDateTime?,
    @Serializable(with = NullableLocalDateTimeSerializer::class) val dateTime4: LocalDateTime?,
)

private fun main() {
    val json = """
        {
            "dateTime1": "2025-01-02 12:34:56",
            "dateTime2": "2025-01-02 12:34:56",
            "dateTime3": "",
            "dateTime4": null
        }
    """.trimIndent()

    val serializable = Json.decodeFromString<MySerializable>(string = json)
    println(serializable)
    println(Json.encodeToString(serializable))
}
