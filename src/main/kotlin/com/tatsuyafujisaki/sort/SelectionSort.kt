package com.tatsuyafujisaki.sort

import com.tatsuyafujisaki.extension.swap

object SelectionSort : IntArraySorter {
    override fun sort(xs: IntArray) {
        for (i in xs.indices) {
            var indexOfMin = i
            for (j in i + 1..<xs.size) {
                if (xs[j] < xs[indexOfMin]) indexOfMin = j
            }
            if (i != indexOfMin) xs.swap(i, indexOfMin)
        }
    }
}
