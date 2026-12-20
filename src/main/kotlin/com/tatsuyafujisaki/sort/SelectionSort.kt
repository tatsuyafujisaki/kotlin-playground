package com.tatsuyafujisaki.sort

import com.tatsuyafujisaki.util.ArrayUtil.swap

object SelectionSort {
    fun sort(xs: IntArray) {
        for (i in xs.indices) {
            var indexOfMin = i
            for (j in i + 1..<xs.size) {
                if (xs[j] < xs[indexOfMin]) indexOfMin = j
            }
            if (i != indexOfMin) xs.swap(i, indexOfMin)
        }
    }
}
