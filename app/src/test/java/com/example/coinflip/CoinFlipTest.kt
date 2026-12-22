package com.example.coinflip

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Test

class CoinFlipTest {
    @Test fun trueProducesHeads() {
        assertEquals(CoinSide.HEADS, tossCoin(FixedRandom(true)))
    }

    @Test fun falseProducesTails() {
        assertEquals(CoinSide.TAILS, tossCoin(FixedRandom(false)))
    }

    private class FixedRandom(private val value: Boolean) : Random() {
        override fun nextBits(bitCount: Int): Int = if (value) 1 else 0
    }
}
