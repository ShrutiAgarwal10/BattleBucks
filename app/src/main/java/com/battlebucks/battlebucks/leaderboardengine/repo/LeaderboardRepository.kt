package com.battlebucks.battlebucks.leaderboardengine.repo

import com.battlebucks.battlebucks.leaderboardengine.engine.LeaderboardEngine

class LeaderboardRepository(
    private val engine: LeaderboardEngine
) {

    val leaderboard = engine.leaderboard
    suspend fun start() = engine.start()
    suspend fun stop() = engine.stop()
}