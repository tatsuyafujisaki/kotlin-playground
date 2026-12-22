package com.tatsuyafujisaki.extension

fun <T> Iterable<T>.hasDuplicates(): Boolean {
    val seen = mutableSetOf<T>()
    return any { !seen.add(it) }
}

fun Iterable<Int>.toZeroBased(): List<Int> = map { it - 1 }

fun Iterable<Int>.prefixSum(): List<Int> = scan(0) { acc, x -> acc + x }
