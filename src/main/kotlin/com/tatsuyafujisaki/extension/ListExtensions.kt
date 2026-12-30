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

/** @return the number of occurrences of [element] in a sorted list. */
fun <T : Comparable<T>> List<T>.countInSorted(element: T): Int {
    // The comparisons never return 0, so binarySearch always returns the inverted insertion point.
    val lowerBound = binarySearch { if (it < element) -1 else 1 }.inv()
    val upperBound = binarySearch { if (it <= element) -1 else 1 }.inv()
    return upperBound - lowerBound
}
