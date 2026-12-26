package com.tatsuyafujisaki.extension

import com.tatsuyafujisaki.util.io.StandardInputUtil
import java.io.BufferedReader

private fun BufferedReader.nextLine(): String = readLine() ?: error("Unexpected end of input")

fun BufferedReader.readInt(): Int = StandardInputUtil.readInt(::nextLine)

fun BufferedReader.readIntegers(): List<Int> = StandardInputUtil.readIntegers(::nextLine)

fun BufferedReader.readZeroBasedIntegers(): List<Int> = StandardInputUtil.readZeroBasedIntegers(::nextLine)

fun BufferedReader.safeReadIntegers(): List<Int> = StandardInputUtil.safeReadIntegers(::nextLine)

/**
 * Reads a matrix when the standard input is as follows:
 * 3 <- number of rows
 * a00 a01 a02 a03
 * a10 a11 a12 a13
 * a20 a21 a22 a23
 */
fun BufferedReader.readMatrix(): List<IntArray> = StandardInputUtil.readMatrix(::nextLine)
