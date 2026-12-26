package com.tatsuyafujisaki.json.datetime

import kotlinx.serialization.builtins.nullable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonTransformingSerializer
import java.time.LocalDateTime

object NullableLocalDateTimeSerializer : JsonTransformingSerializer<LocalDateTime?>(LocalDateTimeSerializer.nullable) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        if (element is JsonPrimitive && element.isString && element.content.isBlank()) JsonNull else element
}
