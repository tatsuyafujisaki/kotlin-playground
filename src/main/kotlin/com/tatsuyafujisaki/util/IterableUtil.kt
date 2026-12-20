package com.tatsuyafujisaki.util

object IterableUtil {
    fun <T> tail(xs: Iterable<T>) = xs.drop(1)
    fun <T> addOrRemove(xs: Iterable<T>, x: T) = if (x in xs) xs - x else xs + x

    fun <T> hasDuplicates(xs: Iterable<T>): Boolean {
        val seen = mutableSetOf<T>()
        return xs.any { !seen.add(it) }
    }
    fun toZeroBased(xs: Iterable<Int>) = xs.map { it - 1 }
    fun prefixSum(xs: Iterable<Int>) = xs.scan(0) { acc, x -> acc + x }

    /**
     * Refer to [ListUtil.rotateRight] for rotating right.
     *
     * @param distance must be less than or equal to the length of the list. Otherwise, the output list will be the same as the input list.
     */
    fun <T> rotateLeft(xs: Iterable<T>, distance: Int): List<T> = xs.drop(distance) + xs.take(distance)
}
