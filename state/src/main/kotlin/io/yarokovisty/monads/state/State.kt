package io.yarokovisty.monads.state

data class State<S, out A>(val run: (S) -> Pair<A, S>) {
    fun <B> flatMap(f: (A) -> State<S, B>): State<S, B> =
        State { s0 ->
            val (a, s1) = run(s0)
            f(a).run(s1)
        }

    fun <B> map(f: (A) -> B): State<S, B> =
        flatMap { a -> State { s -> Pair(f(a), s) } }
}