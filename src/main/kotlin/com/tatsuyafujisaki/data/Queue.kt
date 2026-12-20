package com.tatsuyafujisaki.data

class Queue<T> {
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
