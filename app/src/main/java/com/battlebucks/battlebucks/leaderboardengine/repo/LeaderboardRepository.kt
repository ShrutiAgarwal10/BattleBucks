package com.battlebucks.battlebucks.leaderboardengine.repo

import com.battlebucks.battlebucks.leaderboardengine.engine.LeaderboardEngine

import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardUiState
import kotlinx.coroutines.flow.StateFlow

class LeaderboardRepository(
    private val engine: LeaderboardEngine
) {

    val leaderboard: StateFlow<LeaderboardUiState> = engine.leaderboard
    suspend fun start() = engine.start()
    suspend fun stop() = engine.stop()
}