package com.tatsuyafujisaki.util

import com.tatsuyafujisaki.util.CollectionUtil.permute
import com.tatsuyafujisaki.util.CollectionUtil.permuteWithoutDuplicates

object ArrayUtil {
    fun IntArray.swap(i: Int, j: Int) {
        val temp = this[i]
        this[i] = this[j]
        this[j] = temp
    }

    fun IntArray.indexOfMin(): Int = indices.minBy { this[it] }

    fun IntArray.indexOfMax(): Int = indices.maxBy { this[it] }

    fun IntArray.medianByCountingSort(): Double {
        fun median(onMiddleIndex: (IntArray, Int) -> Double): Double {
            val counts = IntArray(max() + 1)
            for (x in this) {
                counts[x]++
            }
            val indexOfMedian = size / 2
            var i = 0
            counts.forEachIndexed { j, x ->
                repeat(x) {
                    this[i] = j
                    if (i == indexOfMedian) return onMiddleIndex(this, i)
                    i++
                }
            }
            error("Unexpected to reach here.")
        }
        return if (size % 2 == 0) {
            median { xs, i -> (xs[i - 1].toDouble() + xs[i]) / 2.0 }
        } else {
            median { xs, j -> xs[j].toDouble() }
        }
    }

    fun IntArray.permute(): List<List<Int>> = toList().permute()

    fun IntArray.permuteWithoutDuplicates(): List<List<Int>> = toList().permuteWithoutDuplicates()
}
