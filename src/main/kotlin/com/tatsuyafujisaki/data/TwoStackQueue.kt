package com.tatsuyafujisaki.data

/**
 * Demonstrates a two-stack FIFO queue with amortized O(1) operations.
 * For general use, prefer [ArrayDeque] directly.
 */
class TwoStackQueue<T> {
    private val inbox = ArrayDeque<T>()
    private val outbox = ArrayDeque<T>()

    fun enqueue(item: T) {
        inbox.addLast(item)
    }

    fun dequeue(): T {
        prepare()
        return outbox.removeLast()
    }

    fun peek(): T {
        prepare()
        return outbox.last()
    }

    private fun prepare() {
        if (outbox.isEmpty()) {
            while (inbox.isNotEmpty()) outbox.addLast(inbox.removeLast())
        }
    }
}
