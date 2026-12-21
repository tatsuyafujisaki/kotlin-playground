package com.tatsuyafujisaki.util

import kotlinx.serialization.json.Json
import java.io.BufferedWriter
import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.bufferedWriter
import kotlin.io.path.readLines
import kotlin.io.path.readText
import kotlin.io.path.writeText

object FileUtil {
    /** @param pathname a sibling of the src folder. */
    fun readText(pathname: String) = Path(pathname).readText()

    /** @param pathname a sibling of the src folder. */
    fun readLines(pathname: String) = Path(pathname).readLines()

    fun <T> readAndPrint(pathname: String, block: (String) -> T) {
        println(block(Path(pathname).readText()))
    }

    /** @param pathname a sibling of the src folder. */
    fun writeLines(pathname: String, block: (BufferedWriter) -> Unit) = Path(pathname).bufferedWriter().use(block)

    /** @param pathname a sibling of the src folder. */
    fun writeLines(pathname: String, times: Int, x: String) {
        writeLines(pathname) { bw ->
            repeat(times) {
                bw.appendLine(x)
            }
        }
    }

    inline fun <reified T> Path.readJson(json: Json = Json): T = json.decodeFromString(readText())

    inline fun <reified T> Path.writeJson(value: T, json: Json = Json) {
        writeText(json.encodeToString(value))
    }
}
