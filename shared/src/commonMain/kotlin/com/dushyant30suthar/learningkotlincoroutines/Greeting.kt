package com.dushyant30suthar.learningkotlincoroutines

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}