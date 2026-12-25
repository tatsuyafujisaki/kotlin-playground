package com.tatsuyafujisaki.extension

fun IntArray.swap(i: Int, j: Int) {
    val temp = this[i]
    this[i] = this[j]
    this[j] = temp
}

fun IntArray.indexOfMin(): Int = indices.minBy { this[it] }

fun IntArray.indexOfMax(): Int = indices.maxBy { this[it] }

fun IntArray.medianByCountingSort(): Double {
    require(isNotEmpty()) { "Array must not be empty." }
    require(all { it >= 0 }) { "Elements must be non-negative." }

    val counts = IntArray(max() + 1)
    for (x in this) counts[x]++

    val lowerMid = (size - 1) / 2
    val upperMid = size / 2
    var seen = 0
    var lowerValue = -1
    for (value in counts.indices) {
        seen += counts[value]
        if (lowerValue == -1 && seen > lowerMid) lowerValue = value
        if (seen > upperMid) return (lowerValue.toDouble() + value) / 2.0
    }
    error("Unreachable")
}

fun IntArray.permute(): List<List<Int>> = toList().permute()

fun IntArray.permuteWithoutDuplicates(): List<List<Int>> = toList().permuteWithoutDuplicates()
