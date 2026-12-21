package com.tatsuyafujisaki.extension

import kotlinx.serialization.json.Json
import java.io.BufferedWriter
import java.nio.file.Path
import kotlin.io.path.bufferedWriter
import kotlin.io.path.readText
import kotlin.io.path.writeLines
import kotlin.io.path.writeText

fun <T> Path.readAndPrint(block: (String) -> T) {
    println(block(readText()))
}

fun Path.writeLines(block: (BufferedWriter) -> Unit) {
    bufferedWriter().use(block)
}

fun Path.writeLines(times: Int, x: String) {
    writeLines(generateSequence { x }.take(times))
}

inline fun <reified T> Path.readJson(json: Json = Json): T = json.decodeFromString(readText())

inline fun <reified T> Path.writeJson(value: T, json: Json = Json) {
    writeText(json.encodeToString(value))
}
