package com.tatsuyafujisaki.sort

interface IntArraySorter {
    fun sort(xs: IntArray)

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)
}
