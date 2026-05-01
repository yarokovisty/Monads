package io.yarokovisty.monads.reader

typealias Reader<E, A> = (E) -> A

fun <E, A, B> Reader<E, A>.flatMap(transform: (A) -> Reader<E, B>): Reader<E, B> =
    { env -> transform(this(env))(env) }

fun <E, A, B> Reader<E, A>.map(transform: (A) -> B): Reader<E, B> =
    { env -> transform(this(env)) }