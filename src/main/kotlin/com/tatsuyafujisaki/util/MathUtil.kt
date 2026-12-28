package com.tatsuyafujisaki.util

import com.tatsuyafujisaki.extension.factorial
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sqrt

object MathUtil {
    val fibonacci = generateSequence(0L to 1L) { (a, b) -> b to a + b }.map { (a, _) -> a }
    fun mode(xs: Iterable<Int>) = xs.groupingBy { it }.eachCount().maxByOrNull { (_, count) -> count }?.key
    fun weightedMean(xs: Iterable<Int>, weights: Iterable<Int>) =
        xs.zipSumOf(weights) { x, weight -> x.toDouble() * weight } / weights.sumOf(Int::toDouble)

    /** @param xs must be sorted. */
    fun getMedian(xs: List<Int>): Double {
        val i = xs.size / 2
        return if (xs.size % 2 == 0) (xs[i - 1].toDouble() + xs[i]) / 2.0 else xs[i].toDouble()
    }

    fun medianByCountingSort(xs: IntArray): Double {
        require(xs.isNotEmpty()) { "Array must not be empty." }
        require(xs.all { it >= 0 }) { "Elements must be non-negative." }

        val counts = IntArray(xs.max() + 1)
        for (x in xs) counts[x]++

        val lowerMid = (xs.size - 1) / 2
        val upperMid = xs.size / 2
        var seen = 0
        var lowerValue = -1
        for (value in counts.indices) {
            seen += counts[value]
            if (lowerValue == -1 && seen > lowerMid) lowerValue = value
            if (seen > upperMid) return (lowerValue.toDouble() + value) / 2.0
        }
        error("Unreachable")
    }

    fun getStandardDeviation(xs: Collection<Number>): Double {
        val mean = xs.average()
        return sqrt(xs.sumOf { (it.toDouble() - mean).pow(2) } / xs.size)
    }

    fun getCovariance(xs: Collection<Number>, ys: Collection<Number>): Double {
        val meanX = xs.average()
        val meanY = ys.average()
        return xs.zipSumOf(ys) { x, y -> (x.toDouble() - meanX) * (y.toDouble() - meanY) } / xs.size
    }

    fun correlationCoefficient(xs: Collection<Number>, ys: Collection<Number>): Double =
        getCovariance(xs, ys) / (getStandardDeviation(xs) * getStandardDeviation(ys))

    /**
     * @param p probability of success.
     * @param n number of trials.
     * @param k number of successes.
     * @return probability of [k] successes in [n] trials.
     */
    fun binomialProbability(p: Double, n: Int, k: Int) = nCr(n, k) * p.pow(k) * (1 - p).pow(n - k)

    /**
     * @param p probability of success.
     * @param n number of trials.
     * @param ks range of success counts.
     * @return probability of [ks] successes in [n] trials. For example, if [n] is 6 and [ks] is `4..6`, returns the probability of at least 4 successes.
     */
    fun cumulativeBinomialProbability(p: Double, n: Int, ks: IntRange) = ks.sumOf { binomialProbability(p, n, it) }

    /**
     * @param p probability of success.
     * @param k number of trials.
     * @return probability of the first success on the [k]th trial.
     */
    fun firstSuccessOnKthTrialProbability(p: Double, k: Int) = (1 - p).pow(k - 1) * p

    /**
     * @param p probability of success.
     * @param k number of trials.
     * @return probability that all trials fail.
     */
    fun allTrialsFailProbability(p: Double, k: Int) = (1 - p).pow(k)

    /**
     * @param mean average number of successes.
     * @param k actual number of successes.
     */
    fun poissonProbability(mean: Double, k: Int) = mean.pow(k) * exp(-mean) / k.factorial()

    /**
     * Computes `E[X^2]` for a Poisson distribution with mean [mean].
     *
     * Since `E[X] = mean` and `Var(X) = mean`,
     * `Var(X) = E[X^2] - E[X]^2` gives `E[X^2] = mean + mean^2`.
     */
    fun squaredPoissonProbability(mean: Double) = mean + mean.pow(2)

    /**
     * Excludes the median element when the number of elements is odd.
     *
     * @param xs must be sorted.
     */
    fun firstQuartile(xs: Collection<Int>) = getMedian(xs.take(xs.size / 2))

    /**
     * Excludes the median element when the number of elements is odd.
     *
     * @param xs must be sorted.
     */
    fun thirdQuartile(xs: Collection<Int>) = getMedian(xs.drop((xs.size + 1) / 2))

    /** @param xs must be sorted. */
    fun interquartileRange(xs: Collection<Int>) = thirdQuartile(xs) - firstQuartile(xs)

    /** Returns Spearman's rank correlation coefficient. */
    fun spearman(xs: List<Double>, ys: List<Double>): Double {
        fun List<Double>.rank(): List<Int> {
            val sorted = sorted()
            return map { sorted.indexOf(it) + 1 }
        }

        val n = xs.size.toDouble()
        return 1 - (6 * xs.rank().zipSumOf(ys.rank()) { rankX, rankY -> (rankX - rankY).toDouble().pow(2) } / (n * (n * n - 1)))
    }

    private fun Collection<Number>.average(): Double = sumOf(Number::toDouble) / size

    private inline fun <A, B> Iterable<A>.zipSumOf(other: Iterable<B>, selector: (A, B) -> Double): Double {
        val first = iterator()
        val second = other.iterator()
        var sum = 0.0
        while (first.hasNext() && second.hasNext()) {
            sum += selector(first.next(), second.next())
        }
        return sum
    }

    fun <T> cartesianProduct(vararg sets: Set<T>): Set<List<T>> {
        require(sets.size >= 2) { "Cartesian product requires at least two sets." }
        return sets.fold(setOf(emptyList())) { acc, value ->
            acc.flatMap { set -> value.map { set + it } }.toSet()
        }
    }

    /**
     * Returns 2 raised to the power of [n].
     *
     * @param n the exponent.
     */
    fun pow2(n: Int) = 1 shl n

    fun nPr(n: Int, r: Int): Long = n.factorial() / (n - r).factorial()
    fun nCr(n: Int, r: Int): Long = nPr(n, r) / r.factorial()

    /** @return 1, 2, ..., or 6 when [sides] is 6. */
    fun rollDice(sides: Int = 6) = (1..sides).random()
}

private fun main() {
    val set1 = setOf(1, 2)
    val set2 = setOf("a", "b")
    val set3 = setOf(true, false)
    val result = MathUtil.cartesianProduct(set1, set2, set3)
    println(result) // [[1, a, true], [1, a, false], [1, b, true], [1, b, false], [2, a, true], [2, a, false], [2, b, true], [2, b, false]]
}
