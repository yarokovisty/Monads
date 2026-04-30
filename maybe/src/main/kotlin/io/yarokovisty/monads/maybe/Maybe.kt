package io.yarokovisty.monads.maybe

class Maybe<T> private constructor(private val value: T?) {

    companion object {

        fun <T> of(value: T?): Maybe<T> =
            Maybe(value)
    }

    fun <R> map(transform: (T) -> R): Maybe<R> {
        return if (value != null) Maybe(transform(value)) else Maybe(null)
    }

    fun <R> flatMap(transform: (T) -> Maybe<R>): Maybe<R> {
        return if (value != null) transform(value) else Maybe(null)
    }

    fun join(): T? =
        value

    fun getOrElse(default: () -> T): T =
        value ?: default()
}