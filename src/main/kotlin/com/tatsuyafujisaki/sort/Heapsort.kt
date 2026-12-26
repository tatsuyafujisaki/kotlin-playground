package com.tatsuyafujisaki.sort

import com.tatsuyafujisaki.extension.swap

object Heapsort {
    fun sort(xs: IntArray) {
        // Build a binary max heap. i.e. Create a binary max heap except the deepest nodes.
        for (i in xs.size / 2 - 1 downTo 0) heapify(xs, xs.size, i)

        for (lastIndex in xs.lastIndex downTo 1) {
            // Move the largest node, which is at the first element of the array, to the end of the array.
            xs.swap(0, lastIndex)

            // Create a binary max heap using all the nodes before the last index.
            heapify(xs, lastIndex, 0)
        }
    }

    fun sorted(xs: IntArray): IntArray = xs.copyOf().also(::sort)

    /** Creates a binary max heap. */
    private tailrec fun heapify(xs: IntArray, nodeCount: Int, currentNodeIndex: Int) {
        var indexOfMax = currentNodeIndex
        val leftChildIndex = 2 * currentNodeIndex + 1
        val rightChildIndex = 2 * currentNodeIndex + 2
        if (leftChildIndex < nodeCount) {
            if (xs[indexOfMax] < xs[leftChildIndex]) indexOfMax = leftChildIndex
            if (rightChildIndex < nodeCount && xs[indexOfMax] < xs[rightChildIndex]) indexOfMax = rightChildIndex
            if (currentNodeIndex != indexOfMax) {
                xs.swap(currentNodeIndex, indexOfMax)
                heapify(xs, nodeCount, indexOfMax)
            }
        }
    }
}
