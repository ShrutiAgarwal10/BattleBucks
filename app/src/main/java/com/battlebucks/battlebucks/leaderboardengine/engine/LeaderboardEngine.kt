package com.battlebucks.battlebucks.leaderboardengine.engine

import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardUiState
import kotlinx.coroutines.flow.StateFlow

interface LeaderboardEngine {

    val leaderboard: StateFlow<LeaderboardUiState>
    suspend fun start()
    suspend fun stop()

}