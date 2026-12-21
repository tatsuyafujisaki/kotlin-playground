package com.tatsuyafujisaki.json.kotlinserialization.datetime

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.nullable
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.time.LocalDateTime

@OptIn(ExperimentalSerializationApi::class)
object NullableLocalDateTimeSerializer : KSerializer<LocalDateTime?> {
    override val descriptor: SerialDescriptor = LocalDateTimeSerializer.descriptor.nullable

    override fun serialize(encoder: Encoder, value: LocalDateTime?) {
        if (value != null) {
            encoder.encodeNotNullMark()
            LocalDateTimeSerializer.serialize(encoder, value)
        } else {
            encoder.encodeNull()
        }
    }

    override fun deserialize(decoder: Decoder): LocalDateTime? =
        if (decoder.decodeNotNullMark()) {
            decoder.decodeString().takeIf(String::isNotBlank)?.let {
                LocalDateTime.parse(it, LocalDateTimeSerializer.formatter)
            }
        } else {
            decoder.decodeNull()
        }
}
