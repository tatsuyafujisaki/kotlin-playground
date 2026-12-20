package com.tatsuyafujisaki.util.io

private val stackWalker = StackWalker.getInstance()

class PrintWhenPropertyIsAccessedExample {
    var x = ""
        get() {
            println("${currentMethodName()}: $field")
            return field
        }
        set(value) {
            println("${currentMethodName()}: $value")
            field = value
        }

    private fun currentMethodName(): String = stackWalker.walk { frames ->
        frames.skip(1).findFirst().orElseThrow().methodName
    }
}
