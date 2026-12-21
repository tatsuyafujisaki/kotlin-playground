package com.tatsuyafujisaki.extension

fun <K, V : Comparable<V>> Map<K, V>.sortedByValue(): Map<K, V> =
    toList().sortedBy { (_, value) -> value }.toMap()

fun <K, V : Comparable<V>> Map<K, V>.sortedByValueDescending(): Map<K, V> =
    toList().sortedByDescending { (_, value) -> value }.toMap()
