package com.tatsuyafujisaki.extension

/** Returns a set without [element] if this set contains it, or with [element] added otherwise. */
fun <E> Set<E>.addOrRemove(element: E): Set<E> =
    if (element in this) this - element else this + element
