package com.tatsuyafujisaki.extension

fun String.alphabetize(): String = toCharArray().apply { sort() }.concatToString()

fun String.replaceAt(index: Int, replacement: Char): String =
    replaceRange(startIndex = index, endIndex = index + 1, replacement = replacement.toString())

fun String.substrings(): Sequence<String> = sequence {
    for (i in indices) {
        for (j in i + 1..length) yield(substring(i, j))
    }
}

fun String.isAllSameChars(): Boolean = all { it == this[0] }

/** See [Longest common subsequence problem](https://en.wikipedia.org/wiki/Longest_common_subsequence_problem). */
fun String.longestCommonSubsequence(other: String): String {
    fun splitLast(s: String): Pair<String, Char> = s.dropLast(1) to s.last()

    if (isEmpty() || other.isEmpty()) return ""
    val (s1a, s1last) = splitLast(this)
    val (s2a, s2last) = splitLast(other)
    if (s1last == s2last) return s1a.longestCommonSubsequence(s2a) + s1last
    val lcs1 = longestCommonSubsequence(s2a)
    val lcs2 = s1a.longestCommonSubsequence(other)
    return if (lcs1.length > lcs2.length) lcs1 else lcs2
}

/** See [Longest common subsequence problem](https://en.wikipedia.org/wiki/Longest_common_subsequence_problem). */
fun String.longestCommonSubsequenceLength(other: String): Int = List(length + 1) {
    IntArray(other.length + 1)
}.also {
    for (i in indices) {
        for (j in other.indices) {
            it[i + 1][j + 1] = if (this[i] == other[j]) it[i][j] + 1 else maxOf(it[i + 1][j], it[i][j + 1])
        }
    }
}[length][other.length]

fun String.permute(): List<String> = toList().permute().map { it.joinToString("") }
