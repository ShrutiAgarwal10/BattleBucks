package com.battlebucks.battlebucks.leaderboardengine.engine

import com.battlebucks.battlebucks.gameengine.generator.ScoreGenerator
import com.battlebucks.battlebucks.gameengine.model.Player
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardUiState
import com.battlebucks.battlebucks.leaderboardengine.ranking.RankingCalculator

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest

class LeaderboardEngineImpl(

    players: List<Player>,
    private val generator: ScoreGenerator,
    private val rankingCalculator: RankingCalculator

) : LeaderboardEngine {

    private val scope =
        CoroutineScope(
            SupervisorJob() + Dispatchers.Default
        )

    private val mutablePlayers =
        players.associateBy { it.id }
            .mapValues { it.value.copy() }
            .toMutableMap()

    private val _leaderboard =
        MutableStateFlow(LeaderboardUiState())

    override val leaderboard: StateFlow<LeaderboardUiState>
            = _leaderboard

    private var job: Job? = null

    override suspend fun start() {

        generator.start()

        job = scope.launch {

            generator.updates.collectLatest {

                val player =
                    mutablePlayers[it.playerId] ?: return@collectLatest

                mutablePlayers[it.playerId] =
                    player.copy(score = it.newScore)

                _leaderboard.value =
                    LeaderboardUiState(

                        players = rankingCalculator.calculate(
                            mutablePlayers.values
                        ),

                        lastUpdatedPlayerId = it.playerId

                    )
            }
        }
    }

    override suspend fun stop() {

        generator.stop()

        job?.cancel()
    }
}