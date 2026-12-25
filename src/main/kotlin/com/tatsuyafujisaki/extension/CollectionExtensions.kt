package com.tatsuyafujisaki.extension

fun <T> Collection<T>.permute(): List<List<T>> = permute(remaining = this, prefix = emptyList(), distinct = false)

fun <T> Collection<T>.permuteWithoutDuplicates(): List<List<T>> =
    permute(remaining = this, prefix = emptyList(), distinct = true)

private fun <T> permute(remaining: Collection<T>, prefix: List<T>, distinct: Boolean): List<List<T>> =
    if (remaining.isEmpty()) {
        listOf(prefix)
    } else {
        val candidates = if (distinct) remaining.distinct() else remaining
        candidates.flatMap { element ->
            permute(remaining - element, prefix + element, distinct)
        }
    }
