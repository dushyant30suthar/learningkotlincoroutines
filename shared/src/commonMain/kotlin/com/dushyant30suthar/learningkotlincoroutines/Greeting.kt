package com.dushyant30suthar.learningkotlincoroutines

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll

class Greeting {
    private val platform = getPlatform()

    suspend fun greet(): String {
        return generateGreeting().await()
    }

    // Blocking operation
    private fun generatePlatformName(): String {
        println("Started : generatePlatformName")
        // This is a simple blocking operation that is CPU intensive.
        // The number of iterations is a guess to make it last around some seconds.
        // It's not precise and depends on the machine's performance.
        var dummy = 0.0
        for (i in 1..300_000_00) {
            dummy += kotlin.math.sin(i.toDouble())
        }
        println("Completed : generatePlatformName")
        return platform.name
    }

    private fun generateUserName(): String {
        println("Started : generateUserName")
        // This is a simple blocking operation that is CPU intensive.
        // The number of iterations is a guess to make it last around some seconds.
        // It's not precise and depends on the machine's performance.
        var dummy = 0.0
        for (i in 1..300_000_00) {
            dummy += kotlin.math.sin(i.toDouble())
        }
        println("Completed : generateUserName")
        return "Dushyant"
    }

    private fun generateIntegerSequence() = sequence {
        println("Started : generateSequence")
        for (i in 1..90) {
            yield(i)
            //This statement is not executed as yield has been called,
            //It is suspended here (compiler supported mechanism)
            //The following sentence gets called on invocation/iteration
            println("Generating next sequence")
        }
        println("Completed : generateSequence")
    }

    /**
     *
     * Will be introduced later.
     *
     * */
    val scope = CoroutineScope(Dispatchers.Default)

    private fun generateGreeting() = scope.async {
        // starts both operations in parallel.
        val platformName = async { generatePlatformName() }
        val userName = async { generateUserName() }
        // waits till all operations complete in parallel not one after another
        println("Started : Awaiting all")
        val results = awaitAll(userName, platformName)
        println("Completed : Awaiting all")
        generateIntegerSequence().take(10).map {
            println("Generated sequence $it")
            "Greeting $it Hello! ${results[0]} on ${results[1]}"
        }.joinToString("\n") { it }
    }


}