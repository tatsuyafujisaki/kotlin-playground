package com.tatsuyafujisaki.sort

object MergeSort {
    fun sort(xs: IntArray) {
        if (xs.size < 2) return
        sort(xs, IntArray(xs.size), 0, xs.size)
    }

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)

    private fun sort(xs: IntArray, buffer: IntArray, start: Int, end: Int) {
        if (end - start < 2) return
        val middle = (start + end) ushr 1
        sort(xs, buffer, start, middle)
        sort(xs, buffer, middle, end)
        merge(xs, buffer, start, middle, end)
    }

    private fun merge(xs: IntArray, buffer: IntArray, start: Int, middle: Int, end: Int) {
        var leftIndex = start
        var rightIndex = middle
        var mergedIndex = start
        while (leftIndex < middle && rightIndex < end) {
            buffer[mergedIndex++] = if (xs[leftIndex] <= xs[rightIndex]) {
                xs[leftIndex++]
            } else {
                xs[rightIndex++]
            }
        }
        if (leftIndex < middle) {
            xs.copyInto(buffer, destinationOffset = mergedIndex, startIndex = leftIndex, endIndex = middle)
        } else if (rightIndex < end) {
            xs.copyInto(buffer, destinationOffset = mergedIndex, startIndex = rightIndex, endIndex = end)
        }
        buffer.copyInto(xs, destinationOffset = start, startIndex = start, endIndex = end)
    }
}
