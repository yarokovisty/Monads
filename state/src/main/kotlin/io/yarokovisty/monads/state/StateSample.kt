package io.yarokovisty.monads.state

data class CounterState(val count: Int)

fun incrementCounter(): State<CounterState, Unit> = State { state ->
    Pair(Unit, state.copy(count = state.count + 1))
}

fun doubleCounter(): State<CounterState, Unit> = State { state ->
    Pair(Unit, state.copy(count = state.count * 2))
}

fun sample() {
    val result: Pair<Unit, CounterState> =
        incrementCounter()
            .flatMap { doubleCounter() }
            .run(CounterState(0))

    println(result)
}