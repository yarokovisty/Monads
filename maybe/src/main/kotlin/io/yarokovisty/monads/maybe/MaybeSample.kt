package io.yarokovisty.monads.maybe

data class Address(val city: String?)

data class User(val address: Address?)

fun getCity(user: User?): Maybe<String> =
    Maybe.of(user)
        .flatMap { Maybe.of(it.address) }
        .flatMap { Maybe.of(it.city) }
        .map { it.uppercase() }

fun sample() {
    val user = User(Address("Tomsk"))
    val result = getCity(user).getOrElse { "Unknown city" }
    println(result)
}
