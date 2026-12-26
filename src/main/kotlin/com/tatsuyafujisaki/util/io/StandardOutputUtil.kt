package com.tatsuyafujisaki.util.io

import kotlin.time.measureTime

object StandardOutputUtil {
    fun printTime(times: Int = 1, action: () -> Unit) {
        println(
            measureTime {
                repeat(times) {
                    action()
                }
            }
        )
    }
}
