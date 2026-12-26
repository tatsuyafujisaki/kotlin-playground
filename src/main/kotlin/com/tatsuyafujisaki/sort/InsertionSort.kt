package com.tatsuyafujisaki.sort

object InsertionSort {
    fun sort(xs: IntArray) {
        for (i in 1..<xs.size) {
            val x = xs[i]
            var j = i - 1
            while (j >= 0 && xs[j] > x) {
                xs[j + 1] = xs[j]
                j--
            }
            xs[j + 1] = x
        }
    }

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)
}
