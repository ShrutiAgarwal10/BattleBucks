package com.battlebucks.battlebucks.leaderboardengine.ranking

import com.battlebucks.battlebucks.gameengine.model.Player
import org.junit.Assert.assertEquals
import org.junit.Test

class RankingCalculatorTest {

    private val calculator = RankingCalculator()

    @Test
    fun `calculate returns empty list when input is empty`() {
        val result = calculator.calculate(emptyList())
        assertEquals(0, result.size)
    }

    @Test
    fun `calculate sorts players by score descending`() {
        val players = listOf(
            Player("1", "Alice", 10),
            Player("2", "Bob", 30),
            Player("3", "Charlie", 20)
        )

        val result = calculator.calculate(players)

        assertEquals("2", result[0].id)
        assertEquals(30, result[0].score)
        assertEquals(1, result[0].rank)

        assertEquals("3", result[1].id)
        assertEquals(20, result[1].score)
        assertEquals(2, result[1].rank)

        assertEquals("1", result[2].id)
        assertEquals(10, result[2].score)
        assertEquals(3, result[2].rank)
    }

    @Test
    fun `calculate handles ties correctly`() {
        val players = listOf(
            Player("1", "Alice", 100),
            Player("2", "Bob", 100),
            Player("3", "Charlie", 80),
            Player("4", "David", 80),
            Player("5", "Eve", 50)
        )

        val result = calculator.calculate(players)

        // Ties for 1st place
        assertEquals(1, result[0].rank)
        assertEquals(1, result[1].rank)

        // Next should be 3rd place
        assertEquals(3, result[2].rank)
        assertEquals(3, result[3].rank)

        // Next should be 5th place
        assertEquals(5, result[4].rank)
    }

    @Test
    fun `calculate assigns rank 1 to all players with same score`() {
        val players = listOf(
            Player("1", "Alice", 50),
            Player("2", "Bob", 50),
            Player("3", "Charlie", 50)
        )

        val result = calculator.calculate(players)

        assertEquals(1, result[0].rank)
        assertEquals(1, result[1].rank)
        assertEquals(1, result[2].rank)
    }
}
