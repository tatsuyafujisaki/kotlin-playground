package com.tatsuyafujisaki.util.text

object JapaneseUtil {
    private const val NUMERALS = "一二三四五六七八九"
    private val largeNumbers = listOf("", "十", "百", "千")

    private fun japaneseNumeral(n: Int, isOnesPlace: Boolean): String = when {
        n == 1 && !isOnesPlace -> ""
        n in 1..9 -> NUMERALS[n - 1].toString()
        else -> ""
    }

    fun japaneseNumerals(n: Int): String {
        val s = n.toString()
        return buildString {
            for (i in s.indices) {
                append(japaneseNumeral(s[i].digitToInt(), i == s.lastIndex))
                if (s[i] != '0') append(largeNumbers[s.lastIndex - i])
            }
        }
    }
}
