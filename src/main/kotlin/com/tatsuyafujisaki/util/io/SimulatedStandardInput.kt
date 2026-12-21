package com.tatsuyafujisaki.util.io

import kotlin.io.path.Path
import kotlin.io.path.readLines

/** @param pathname a sibling of the src folder. */
class SimulatedStandardInput(pathname: String) {
    private val iterator = Path(pathname).readLines().iterator()
    fun readln() = iterator.next()
    fun readlnOrNull() = if (iterator.hasNext()) iterator.next() else null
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
