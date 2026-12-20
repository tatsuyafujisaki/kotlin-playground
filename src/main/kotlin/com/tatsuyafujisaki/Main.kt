package com.tatsuyafujisaki

import kotlinx.coroutines.coroutineScope

private suspend fun main() = coroutineScope {
    println(KotlinVersion.CURRENT)
}
