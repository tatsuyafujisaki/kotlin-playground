package com.tatsuyafujisaki.sort

import com.tatsuyafujisaki.util.ArrayUtil.swap

object BubbleSort {
    fun sort(xs: IntArray) {
        var n = xs.size
        while (1 < n) {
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
}
