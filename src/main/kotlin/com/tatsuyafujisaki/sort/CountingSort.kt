package com.tatsuyafujisaki.sort

object CountingSort {
    fun sort(xs: IntArray) {
        require(xs.all { it >= 0 }) { "Elements must be non-negative." }
        if (xs.size < 2) return
        sort(xs, xs.max())
    }

    fun sort(xs: IntArray, max: Int) {
        require(max >= 0) { "Max must be non-negative: $max" }
        require(xs.all { it in 0..max }) { "Elements must be in 0..$max." }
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

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)

    fun sorted(xs: IntArray, max: Int): IntArray = xs.copyOf().also { sort(it, max) }
}
