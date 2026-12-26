package com.tatsuyafujisaki.util

object Array2dUtil {
    fun create2dIntArray(rowCount: Int, columnCount: Int) = Array(rowCount) { IntArray(columnCount) }
    fun create2dDoubleArray(rowCount: Int, columnCount: Int) = Array(rowCount) { DoubleArray(columnCount) }
}
