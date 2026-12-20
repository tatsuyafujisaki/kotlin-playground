package com.tatsuyafujisaki.enum

enum class Animal(val emoji: String) {
    Cat(emoji = "🐈") {
        override val face = "🐱"
        override fun cry() {
            println("Meow!")
        }
    },
    Dog(emoji = "🐕") {
        override val face = "🐶"
        override fun cry() {
            println("Bark!")
        }
    };

    abstract val face: String
    abstract fun cry()
}
