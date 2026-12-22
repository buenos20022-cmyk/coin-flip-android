package com.example.coinflip

import kotlin.random.Random

enum class CoinSide(val label: String) {
    HEADS("Орёл"), TAILS("Решка")
}

/** Stateless coin toss: inject a random source in tests. */
fun tossCoin(random: Random = Random.Default): CoinSide =
    if (random.nextBoolean()) CoinSide.HEADS else CoinSide.TAILS
