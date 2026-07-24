package com.battlebucks.battlebucks.leaderboardengine.engine

import com.battlebucks.battlebucks.gameengine.generator.ScoreGenerator
import com.battlebucks.battlebucks.gameengine.model.Player
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer
import com.battlebucks.battlebucks.leaderboardengine.ranking.RankingCalculator

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest

class LeaderboardEngineImpl(

    private val players: List<Player>,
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
        MutableStateFlow<List<LeaderboardPlayer>>(emptyList())

    override val leaderboard: StateFlow<List<LeaderboardPlayer>>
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
                    rankingCalculator.calculate(
                        mutablePlayers.values
                    )
            }
        }
    }

    override suspend fun stop() {

        generator.stop()

        job?.cancel()
    }
}