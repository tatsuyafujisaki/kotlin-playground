package com.tatsuyafujisaki.util.text

import java.math.BigInteger

object JapaneseUtil {
    private const val ZERO = "零"
    private const val NUMERALS = "一二三四五六七八九"
    private val smallUnits = listOf("", "十", "百", "千")
    private val largeUnits = listOf(
        "",
        "万",
        "億",
        "兆",
        "京",
        "垓",
        "𥝱",
        "穣",
        "溝",
        "澗",
        "正",
        "載",
        "極",
        "恒河沙",
        "阿僧祇",
        "那由他",
        "不可思議",
        "無量大数",
    )
    private val maxValue = BigInteger.TEN.pow(largeUnits.size * 4) - BigInteger.ONE

    fun japaneseNumerals(n: Int): String = japaneseNumerals(n.toBigInteger())

    fun japaneseNumerals(n: Long): String = japaneseNumerals(n.toBigInteger())

    fun japaneseNumerals(n: BigInteger): String {
        require(n in BigInteger.ZERO..maxValue) { "Value must be in 0..$maxValue: $n" }
        if (n == BigInteger.ZERO) return ZERO

        val digits = n.toString()
        val remainder = digits.length % 4
        val groupCount = (digits.length + 3) / 4
        return buildString {
            var start = 0
            for (unitIndex in groupCount - 1 downTo 0) {
                val end = if (start == 0 && remainder != 0) remainder else start + 4
                val group = formatFourDigits(digits.substring(start, end), hasLargeUnit = unitIndex > 0)
                if (group.isNotEmpty()) {
                    append(group)
                    append(largeUnits[unitIndex])
                }
                start = end
            }
        }
    }

    private fun formatFourDigits(chunk: String, hasLargeUnit: Boolean): String = buildString {
        for ((i, ch) in chunk.withIndex()) {
            val digit = ch.digitToInt()
            if (digit == 0) continue
            val unitIndex = chunk.lastIndex - i
            // Write 一千 rather than 千 before a large unit, such as 一千万.
            if (digit > 1 || unitIndex == 0 || (unitIndex == 3 && hasLargeUnit)) {
                append(NUMERALS[digit - 1])
            }
            append(smallUnits[unitIndex])
        }
    }
}
