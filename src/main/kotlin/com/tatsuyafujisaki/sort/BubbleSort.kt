package com.tatsuyafujisaki.sort

import com.tatsuyafujisaki.extension.swap

object BubbleSort {
    fun sort(xs: IntArray) {
        var n = xs.size
        while (n > 1) {
            var lastSwappedIndex = 0
            repeat(n - 1) {
                if (xs[it] > xs[it + 1]) {
                    xs.swap(it, it + 1)
                    lastSwappedIndex = it + 1
                }
            }
            n = lastSwappedIndex
        }
    }

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)
}
