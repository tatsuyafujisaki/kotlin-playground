package com.tatsuyafujisaki.extension

fun <T> Iterable<T>.hasDuplicates(): Boolean {
    val seen = mutableSetOf<T>()
    return any { !seen.add(it) }
}

fun Iterable<Int>.toZeroBased(): List<Int> = map { it - 1 }

fun Iterable<Int>.prefixSum(): List<Int> = scan(0) { acc, x -> acc + x }

fun <T : Comparable<T>> Iterable<T>.minMax(): Pair<T, T> {
    val iterator = iterator()
    require(iterator.hasNext()) { "Iterable must not be empty." }
    var min = iterator.next()
    var max = min
    while (iterator.hasNext()) {
        val value = iterator.next()
        if (value < min) {
            min = value
        } else if (value > max) {
            max = value
        }
    }
    return min to max
}

fun Iterable<*>.printVertically() {
    forEach(::println)
}

fun Iterable<*>.printHorizontally() {
    println(joinToString(" "))
}
