package com.tatsuyafujisaki.util

import com.tatsuyafujisaki.util.CollectionUtil.isNeitherNullNorEmpty

object CollectionUtil {
    fun <T> Collection<T>?.isNeitherNullNorEmpty() = !isNullOrEmpty()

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

private fun main() {
    val xs: List<String> = listOf("a")
    val ys: List<String> = emptyList()
    val zs: List<String>? = null

    println(xs.isNeitherNullNorEmpty()) // true
    println(ys.isNeitherNullNorEmpty()) // false
    println(zs.isNeitherNullNorEmpty()) // false
}
