package com.tatsuyafujisaki.enums

enum class Animal(val emoji: String) {
    CAT(emoji = "🐈") {
        override val face = "🐱"
        override fun cry() {
            println("Meow!")
        }
    },
    DOG(emoji = "🐕") {
        override val face = "🐶"
        override fun cry() {
            println("Bark!")
        }
    };

    abstract val face: String
    abstract fun cry()
}
