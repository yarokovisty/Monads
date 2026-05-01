package io.yarokovisty.monads.reader

data class AppConfig(val apiUrl: String)

fun fetchUser(userId: String): Reader<AppConfig, String> =
    { config -> "User $userId fetched from ${config.apiUrl}" }

fun logUser(user: String): Reader<AppConfig, Unit> =
    { config -> println("Logging user: $user to ${config.apiUrl}") }

val program: Reader<AppConfig, Unit> =
    fetchUser("123").flatMap { user ->
        logUser(user)
    }

fun sample() {
    val config = AppConfig("https://api.example.com")
    program(config)
}
