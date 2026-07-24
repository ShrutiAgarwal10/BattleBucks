package com.battlebucks.battlebucks.leaderboardengine.model

data class LeaderboardUiState(
    val players: List<LeaderboardPlayer> = emptyList(),
    val lastUpdatedPlayerId: String? = null
)
