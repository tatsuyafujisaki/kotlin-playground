package com.tatsuyafujisaki.sort

object CountingSort {
    fun sort(xs: IntArray) {
        if (xs.size < 2) return
        sort(xs, xs.max())
    }

    fun sort(xs: IntArray, max: Int) {
        if (xs.size < 2) return
        val counts = IntArray(max + 1)
        for (x in xs) counts[x]++
        var i = 0
        counts.forEachIndexed { j, x ->
            repeat(x) {
                xs[i++] = j
            }
        }
    }
}
