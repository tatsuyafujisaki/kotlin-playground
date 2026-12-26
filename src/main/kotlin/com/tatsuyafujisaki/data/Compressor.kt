package com.tatsuyafujisaki.data

class Compressor<T : Comparable<T>>(items: Iterable<T>) {
    private val decompressed: List<T> = items.distinct().sorted()
    private val compressed: Map<T, Int> = decompressed.withIndex().associate { (i, x) -> x to i }
    fun getCompressedIndex(x: T): Int = compressed.getValue(x)
    fun getItem(compressedIndex: Int): T = decompressed[compressedIndex]
}
