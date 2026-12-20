package com.tatsuyafujisaki.util.io

import java.io.BufferedReader
import java.io.PrintWriter
import java.util.StringTokenizer

class FastScanner(
    private val br: BufferedReader = System.`in`.bufferedReader(),
) {
    private var st = StringTokenizer("")

    private fun next(): String {
        while (!st.hasMoreTokens()) {
            val line = br.readLine() ?: error("Unexpected end of input")
            st = StringTokenizer(line)
        }
        return st.nextToken()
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
    val pw = PrintWriter(System.out, false /* writes at once */)
    val n = fs.nextInt()
    val xs = fs.nextIntegers(n)
    pw.println(xs.contentToString())
    pw.flush()
}
