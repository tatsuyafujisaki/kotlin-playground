package util

import kotlinx.serialization.json.Json
import java.io.File
import java.io.PrintWriter

object FileUtil {
    /** @param pathname a sibling of the src folder */
    fun readText(pathname: String) = File(pathname).readText()

    /** @param pathname a sibling of the src folder */
    fun readLines(pathname: String) = File(pathname).readLines()

    fun <T> readAndPrint(pathname: String, block: (String) -> T) {
        println(block(File(pathname).readText()))
    }

    /** @param pathname a sibling of the src folder */
    fun writeLines(pathname: String, block: (PrintWriter) -> Unit) = File(pathname).printWriter().use {
        block(it)
    }

    /** @param pathname a sibling of the src folder */
    fun writeLines(pathname: String, times: Int, x: String) {
        writeLines(pathname) { pw ->
            repeat(times) {
                pw.println(x)
            }
        }
    }

    inline fun <reified T> File.readJson(json: Json = Json): T = json.decodeFromString(readText())

    inline fun <reified T> File.writeJson(value: T, json: Json = Json) {
        writeText(json.encodeToString(value))
    }
}
