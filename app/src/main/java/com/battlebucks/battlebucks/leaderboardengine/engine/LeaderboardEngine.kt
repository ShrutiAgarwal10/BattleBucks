package com.battlebucks.battlebucks.leaderboardengine.engine

import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer
import kotlinx.coroutines.flow.StateFlow

interface LeaderboardEngine {

    val leaderboard: StateFlow<List<LeaderboardPlayer>>
    suspend fun start()
    suspend fun stop()

}