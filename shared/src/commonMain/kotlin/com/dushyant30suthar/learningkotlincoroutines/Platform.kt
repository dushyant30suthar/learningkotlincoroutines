package com.dushyant30suthar.learningkotlincoroutines

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform