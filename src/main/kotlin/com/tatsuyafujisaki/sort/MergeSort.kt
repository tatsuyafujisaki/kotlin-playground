package com.tatsuyafujisaki.sort

object MergeSort {
    fun sorted(xs: IntArray): IntArray {
        if (xs.size < 2) return xs.copyOf()
        val middle = xs.size / 2
        return merge(sorted(xs.copyOfRange(0, middle)), sorted(xs.copyOfRange(middle, xs.size)))
    }

    private fun merge(left: IntArray, right: IntArray): IntArray {
        val merged = IntArray(left.size + right.size)
        var leftIndex = 0
        var rightIndex = 0
        var mergedIndex = 0
        while (leftIndex < left.size && rightIndex < right.size) {
            merged[mergedIndex++] = if (left[leftIndex] <= right[rightIndex]) {
                left[leftIndex++]
            } else {
                right[rightIndex++]
            }
        }
        if (leftIndex < left.size) {
            left.copyInto(merged, destinationOffset = mergedIndex, startIndex = leftIndex)
        } else if (rightIndex < right.size) {
            right.copyInto(merged, destinationOffset = mergedIndex, startIndex = rightIndex)
        }
        return merged
    }
}
