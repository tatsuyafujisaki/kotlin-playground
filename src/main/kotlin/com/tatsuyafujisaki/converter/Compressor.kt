package com.tatsuyafujisaki.converter

import java.util.SortedSet

class Compressor<T : Comparable<T>>(set: SortedSet<T>) {
    private val compressed = set.withIndex().associate { (i, x) -> x to i }
    private val decompressed = set.toList()
    fun getCompressedIndex(x: T) = compressed.getValue(x)
    fun getItem(compressedIndex: Int) = decompressed[compressedIndex]
}
