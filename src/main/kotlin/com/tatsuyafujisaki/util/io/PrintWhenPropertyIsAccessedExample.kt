package com.tatsuyafujisaki.util.io

import com.tatsuyafujisaki.util.MiscUtil

class PrintWhenPropertyIsAccessedExample {
    var x = ""
        get() {
            println("${MiscUtil.currentMethodName()}: $field")
            return field
        }
        set(value) {
            println("${MiscUtil.currentMethodName()}: $value")
            field = value
        }
}
