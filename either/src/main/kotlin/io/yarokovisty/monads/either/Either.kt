package io.yarokovisty.monads.either

sealed class Either<out L, out R> {

    data class Left<out L>(val value: L) : Either<L, Nothing>()
    data class Right<out R>(val value: R) : Either<Nothing, R>()

    companion object {
        fun <R> right(value: R): Either<Nothing, R> = Right(value)
        fun <L> left(value: L): Either<L, Nothing> = Left(value)
    }

    fun <T> map(f: (R) -> T): Either<L, T> = when (this) {
        is Left -> this
        is Right -> Right(f(value))
    }

    fun <T> flatMap(f: (R) -> Either<@UnsafeVariance L, T>): Either<L, T> =
        when (this) {
            is Left -> this
            is Right -> f(value)
        }

    fun <T> fold(
        onLeft: (L) -> T,
        onRight: (R) -> T
    ): T = when (this) {
        is Left -> onLeft(value)
        is Right -> onRight(value)
    }

    fun fold(
        onLeft: (L) -> Unit,
        onRight: (R) -> Unit,
    ) = when (this) {
        is Left -> onLeft(value)
        is Right -> onRight(value)
    }
}
