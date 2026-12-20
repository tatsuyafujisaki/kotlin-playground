package com.tatsuyafujisaki.util

object MapUtil {
    fun <K, V : Comparable<V>> sortedByValue(map: Map<K, V>) = map.toList().sortedBy { (_, value) -> value }.toMap()

    fun <K, V : Comparable<V>> sortedByValueDescending(map: Map<K, V>) =
        map.toList().sortedByDescending { (_, value) -> value }.toMap()

    fun <K, V : Comparable<V>> getEntryOfMaxValue(map: Map<K, V>) = map.maxByOrNull { it.value }
}
