package com.battlebucks.battlebucks.di

import com.battlebucks.battlebucks.gameengine.generator.RandomScoreGenerator
import com.battlebucks.battlebucks.gameengine.model.Player
import com.battlebucks.battlebucks.leaderboardengine.engine.LeaderboardEngineImpl
import com.battlebucks.battlebucks.leaderboardengine.ranking.RankingCalculator
import com.battlebucks.battlebucks.leaderboardengine.repo.LeaderboardRepository

object AppModule {

    private val players = listOf(
        Player("1", "Alice"),
        Player("2","Bob"),
        Player("3","John"),
        Player("4","Emily"),
        Player("5","David"),
        Player("6","Sara")
    )

    private val scoreGenerator =
        RandomScoreGenerator(players)

    private val rankingCalculator =
        RankingCalculator()

    private val leaderboardEngine =
        LeaderboardEngineImpl(
            players,
            scoreGenerator,
            rankingCalculator
        )

    val repository =
        LeaderboardRepository(
            leaderboardEngine
        )
}