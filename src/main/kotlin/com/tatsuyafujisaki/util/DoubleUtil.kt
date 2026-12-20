package com.tatsuyafujisaki.util

import java.util.Locale

object DoubleUtil {
    fun getBigInteger(x: Double) = x.toBigDecimal().toBigInteger()
    fun roundFormat(x: Double, decimals: Int) = "%.${decimals}f".format(Locale.ROOT, x)
}
