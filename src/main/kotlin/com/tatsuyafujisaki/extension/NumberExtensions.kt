package com.tatsuyafujisaki.extension

import java.math.BigInteger
import java.util.Locale
import kotlin.math.absoluteValue
import kotlin.math.sqrt

fun Int.toBitString(): String = toUInt().toString(2).padStart(Int.SIZE_BITS, '0')

fun Int.bitAt(index: Int): Int = (this shr index) and 1

val Int.isEven: Boolean
    get() = this % 2 == 0

val Int.isOdd: Boolean
    get() = this % 2 != 0

fun Int.isPerfectSquare(): Boolean = sqrtInt(this).let {
    this == it * it
}

/** Checks primality in O(sqrt(n)) time. */
fun Int.isPrime(): Boolean = when {
    this == 2 -> true
    this < 2 || this % 2 == 0 -> false
    else -> (3..sqrtInt(this) step 2).none { this % it == 0 }
}

private fun sqrtInt(x: Int): Int = sqrt(x.toDouble()).toInt()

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

fun Int.permute(): List<List<Int>> = (1..this).toList().permute()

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

fun Int.divMod(divisor: Int): Pair<Int, Int> = this / divisor to this % divisor

private const val MAX_FACTORIAL_INPUT = 20

/**
 * Computes the factorial iteratively.
 *
 * @receiver must be in `0..20` to fit in a [Long].
 */
fun Int.factorial(): Long {
    require(this in 0..MAX_FACTORIAL_INPUT) { "Value must be in 0..$MAX_FACTORIAL_INPUT: $this" }
    return (2L..this).fold(1L, Long::times)
}

/**
 * Computes the factorial using tail recursion.
 *
 * @receiver must be in `0..20` to fit in a [Long].
 */
tailrec fun Int.factorialRecursive(acc: Long = 1L): Long {
    require(this in 0..MAX_FACTORIAL_INPUT) { "Value must be in 0..$MAX_FACTORIAL_INPUT: $this" }
    return if (this <= 1) acc else (this - 1).factorialRecursive(acc * this)
}

fun Double.toBigInteger(): BigInteger = toBigDecimal().toBigInteger()

fun Double.roundFormat(decimals: Int): String = "%.${decimals}f".format(Locale.ROOT, this)
