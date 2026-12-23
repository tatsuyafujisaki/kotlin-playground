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
    val dp = longestCommonSubsequenceTable(other)
    val result = CharArray(dp[length][other.length])
    var i = length
    var j = other.length
    var k = result.lastIndex
    while (i > 0 && j > 0) {
        when {
            this[i - 1] == other[j - 1] -> {
                result[k--] = this[i - 1]
                i--
                j--
            }
            dp[i - 1][j] >= dp[i][j - 1] -> i--
            else -> j--
        }
    }
    return result.concatToString()
}

/** See [Longest common subsequence problem](https://en.wikipedia.org/wiki/Longest_common_subsequence_problem). */
fun String.longestCommonSubsequenceLength(other: String): Int =
    longestCommonSubsequenceTable(other)[length][other.length]

private fun String.longestCommonSubsequenceTable(other: String): Array<IntArray> =
    Array(length + 1) { IntArray(other.length + 1) }.also { dp ->
        for (i in indices) {
            for (j in other.indices) {
                dp[i + 1][j + 1] = if (this[i] == other[j]) dp[i][j] + 1 else maxOf(dp[i + 1][j], dp[i][j + 1])
            }
        }
    }

fun String.permute(): List<String> = toList().permute().map { it.joinToString("") }
