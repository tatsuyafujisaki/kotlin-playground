package com.tatsuyafujisaki.util

import kotlin.time.measureTime

inline fun printTime(times: Int = 1, action: () -> Unit) {
    println(
        measureTime {
            repeat(times) {
                action()
            }
        }
    )
}
