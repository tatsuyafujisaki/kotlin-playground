package com.tatsuyafujisaki.util

import com.tatsuyafujisaki.util.CollectionUtil.permute
import kotlin.math.absoluteValue
import kotlin.math.sqrt

object NumberUtil {
    object Bit {
        fun getBits(x: Int) = x.toUInt().toString(2).padStart(Int.SIZE_BITS, '0')
        fun getBitAt(x: Int, index: Int) = (x shr index) and 1
    }

    fun isEven(x: Int) = x % 2 == 0
    fun isOdd(x: Int) = x % 2 != 0

    fun isPerfectSquare(x: Int) = sqrtInt(x).let {
        x == it * it
    }

    /** Checks primality in O(sqrt(n)) time. */
    fun isPrime(x: Int) = when {
        x == 2 -> true
        x < 2 || x % 2 == 0 -> false
        else -> (3..sqrt(x.toDouble()).toInt() step 2).none { x % it == 0 }
    }

    private fun sqrtInt(x: Int) = sqrt(x.toDouble()).toInt()

    val Int.largestDivisor: Int
        get() {
            for (i in 2..sqrtInt(this)) {
                if (this % i == 0) return this / i
            }
            return 1
        }

    val Int.nth: String
        get() {
            val lastTwoDigits = (this % 100).absoluteValue
            val suffix = if (lastTwoDigits in 11..13) {
                "th"
            } else {
                when (lastTwoDigits % 10) {
                    1 -> "st"
                    2 -> "nd"
                    3 -> "rd"
                    else -> "th"
                }
            }
            return "$this$suffix"
        }

    fun Int.permute() = (1..this).toList().permute()
    fun Int.pow(n: Int): Int = toLong().pow(n.toLong()).toInt()
    fun Int.pow(n: Long): Long = toLong().pow(n)
    fun Long.pow(n: Int): Long = pow(n.toLong())

    fun Long.pow(n: Long): Long {
        require(n >= 0) { "Exponent must be non-negative: $n" }
        var result = 1L
        var base = this
        var exponent = n
        while (exponent > 0) {
            if (exponent and 1L == 1L) result *= base
            exponent = exponent shr 1
            if (exponent > 0) base *= base
        }
        return result
    }
    fun divMod(a: Int, b: Int) = a / b to a % b

    /**
     * Returns 2 raised to the power of [n].
     *
     * @param n the exponent.
     */
    fun pow2(n: Int) = 1 shl n

    /**
     * Computes the factorial iteratively.
     *
     * @receiver must be greater than or equal to 0.
     */
    fun Int.factorial() = if (this <= 1) 1 else (2..this).reduce(Int::times)

    /**
     * Computes the factorial using tail recursion.
     *
     * @receiver must be greater than or equal to 0.
     */
    tailrec fun Int.factorialRecursive(acc: Int = 1): Int = if (this <= 1) acc else (this - 1).factorialRecursive(acc * this)

    fun nPr(n: Int, r: Int) = n.factorial().toDouble() / (n - r).factorial()
    fun nCr(n: Int, r: Int) = nPr(n, r) / r.factorial()

    /** @return 1, 2, ..., or 6 when [sides] is 6. */
    fun rollDice(sides: Int = 6) = (1..sides).random()
}
