package com.tatsuyafujisaki.sort

import com.tatsuyafujisaki.extension.swap

object Quicksort {
    fun sort(xs: IntArray) {
        sort(xs, 0, xs.lastIndex)
    }

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)

    private fun sort(xs: IntArray, low: Int, high: Int) {
        if (low < high) {
            val p = partition(xs, low, high)
            sort(xs, low, p - 1)
            sort(xs, p, high)
        }
    }

    private fun partition(xs: IntArray, low: Int, high: Int): Int {
        var i = low
        var j = high
        val pivot = xs[(i + j) ushr 1]
        while (i <= j) {
            while (xs[i] < pivot) i++
            while (xs[j] > pivot) j--
            if (i <= j) xs.swap(i++, j--)
        }
        return i
    }
}
