package com.tatsuyafujisaki.util.io

import java.io.BufferedReader
import java.io.PrintWriter

class FastScanner(
    private val br: BufferedReader = System.`in`.bufferedReader(),
) {
    private var line = ""
    private var index = 0

    private fun next(): String {
        while (true) {
            while (index < line.length && line[index].isWhitespace()) index++
            if (index < line.length) break
            line = br.readLine() ?: error("Unexpected end of input")
            index = 0
        }
        val start = index
        while (index < line.length && !line[index].isWhitespace()) index++
        return line.substring(start, index)
    }

    fun nextInt() = next().toInt()
    fun nextZeroBasedInt() = next().toInt() - 1

    fun nextIntegers(n: Int) = IntArray(n) {
        nextInt()
    }

    fun nextZeroBasedIntegers(n: Int) = IntArray(n) {
        nextZeroBasedInt()
    }
}

// Usage of FastScanner
private fun main() {
    val fs = FastScanner()
    val pw = PrintWriter(System.out, false /* buffers until flush() */)
    val n = fs.nextInt()
    val xs = fs.nextIntegers(n)
    pw.println(xs.contentToString())
    pw.flush()
}
