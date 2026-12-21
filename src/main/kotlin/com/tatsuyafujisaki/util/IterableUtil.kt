package com.tatsuyafujisaki.util

object IterableUtil {
    fun <T> addOrRemove(xs: Iterable<T>, x: T) = if (x in xs) xs - x else xs + x

    fun <T> hasDuplicates(xs: Iterable<T>): Boolean {
        val seen = mutableSetOf<T>()
        return xs.any { !seen.add(it) }
    }
    fun toZeroBased(xs: Iterable<Int>) = xs.map { it - 1 }
    fun prefixSum(xs: Iterable<Int>) = xs.scan(0) { acc, x -> acc + x }
}
