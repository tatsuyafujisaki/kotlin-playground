package com.tatsuyafujisaki.util.io

object StandardInputUtil {
    fun readInt(readLine: () -> String = ::readln) = readLine().toInt()
    fun readIntegers(readLine: () -> String = ::readln) = readLine().split(' ').map(String::toInt)
    fun readZeroBasedIntegers(readLine: () -> String = ::readln) = readIntegers(readLine).map { it - 1 }

    fun safeReadIntegers(readLine: () -> String = ::readln) =
        readLine().split(' ').filterNot(String::isEmpty).map(String::toInt)

    /**
     * Read a matrix when the standard input is as follows.
     * 3 <- number of rows
     * a00 a01 a02 a03
     * a10 a11 a12 a13
     * a20 a21 a22 a23
     */
    fun readMatrix(readLine: () -> String = ::readln) = List(readInt(readLine)) {
        readIntegers(readLine).toIntArray()
    }

    /**
     * Read all the lines from standard input (stdin).
     */
    fun readLines() = generateSequence(::readlnOrNull)
}
