package com.tatsuyafujisaki.util.io

import kotlin.io.path.Path
import kotlin.io.path.readLines

/** @param pathname a sibling of the src folder. */
class SimulatedStandardInput(pathname: String) {
    private val lines = Path(pathname).readLines()
    private var i = 0
    fun readln() = lines[i++]
    fun readlnOrNull() = if (i < lines.size) lines[i++] else null
}

// Usage of SimulatedStandardInput
private fun main() {
    val stdin = SimulatedStandardInput("input.txt")
    fun readln() = stdin.readln()
    fun readlnOrNull() = stdin.readlnOrNull()

    println(readln())
    while (true) {
        val line = readlnOrNull() ?: break
        println(line)
    }
}
