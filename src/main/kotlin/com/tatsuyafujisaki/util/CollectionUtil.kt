package com.tatsuyafujisaki.util

object CollectionUtil {
    fun <T> Collection<T>.permute(): List<List<T>> {
        fun permute(remaining: Collection<T>, prefix: List<T>): List<List<T>> = if (remaining.isEmpty()) {
            listOf(prefix)
        } else {
            remaining.flatMap { element ->
                permute(remaining - element, prefix + element)
            }
        }
        return permute(this, emptyList())
    }

    fun <T> Collection<T>.permuteWithoutDuplicates(): List<List<T>> = permute().distinct()
}
