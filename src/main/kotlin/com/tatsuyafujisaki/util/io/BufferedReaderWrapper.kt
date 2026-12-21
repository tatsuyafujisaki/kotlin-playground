package com.tatsuyafujisaki.util.io

import java.io.BufferedReader
import java.io.PrintWriter

class BufferedReaderWrapper(
    private val br: BufferedReader = System.`in`.bufferedReader(),
) {
    private fun nextLine(): String = br.readLine() ?: error("Unexpected end of input")

    fun readInt() = StandardInputUtil.readInt(::nextLine)
    fun readIntegers() = StandardInputUtil.readIntegers(::nextLine)
    fun readZeroBasedIntegers() = StandardInputUtil.readZeroBasedIntegers(::nextLine)

    fun safeReadIntegers() = StandardInputUtil.safeReadIntegers(::nextLine)

    /**
     * Reads a matrix when the standard input is as follows:
     * 3 <- number of rows
     * a00 a01 a02 a03
     * a10 a11 a12 a13
     * a20 a21 a22 a23
     */
    fun readMatrix() = StandardInputUtil.readMatrix(::nextLine)
}

private fun main() {
    val br = BufferedReaderWrapper()
    val pw = PrintWriter(System.out, false /* buffers until flush() */)
    pw.println(br.readInt())
    pw.flush()
}
