package com.tatsuyafujisaki.extension

import java.util.Collections

fun <T> List<T>.splitAt(index: Int): Pair<List<T>, List<T>> = subList(0, index) to subList(index, size)

fun <T> List<T>.splitLast(): Pair<List<T>, T?> = dropLast(1) to lastOrNull()

/** Rotates elements right by [distance] (or left when negative), returning a new list. */
fun <T> List<T>.rotate(distance: Int): List<T> = toMutableList().also { // Copy into a MutableList to avoid mutating the original list.
    Collections.rotate(it, distance)
}

fun <T> List<T>.createPairs(): Sequence<Pair<T, T>> = sequence {
    for (i in indices) {
        for (j in i + 1..<size) yield(this@createPairs[i] to this@createPairs[j])
    }
}

/** @receiver must not be empty. */
fun List<Int>.minMax(): Pair<Int, Int> {
    var min = this[0]
    var max = this[0]
    for (i in 1..<size) {
        if (this[i] < min) {
            min = this[i]
        } else if (this[i] > max) {
            max = this[i]
        }
    }
    return min to max
}

/** @return the number of occurrences of [element] in a sorted list. */
fun <T : Comparable<T>> List<T>.countInSorted(element: T): Int {
    var i = binarySearch(element)
    if (i < 0) return 0
    var count = 1
    var j = i
    while (getOrNull(--i) == element) count++
    while (getOrNull(++j) == element) count++
    return count
}
