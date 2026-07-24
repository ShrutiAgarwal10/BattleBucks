package com.battlebucks.battlebucks.gameengine.generator


import com.battlebucks.battlebucks.gameengine.model.Player
import com.battlebucks.battlebucks.gameengine.model.ScoreUpdate
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlin.random.Random

class RandomScoreGenerator(
    players: List<Player>,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : ScoreGenerator {

    private val scope = CoroutineScope(SupervisorJob() + dispatcher)

    private val mutablePlayers = players.associateBy { it.id }
        .mapValues { it.value.copy() }
        .toMutableMap()

    private val _updates = MutableSharedFlow<ScoreUpdate>(
        extraBufferCapacity = 100
    )

    override val updates: SharedFlow<ScoreUpdate> = _updates

    private var job: Job? = null

    override suspend fun start() {

        if (job != null) return

        job = scope.launch {

            while (isActive) {

                delay(Random.nextLong(500, 2000))

                val randomPlayer =
                    mutablePlayers.values.random()

                val increment =
                    Random.nextInt(5, 30)

                val updated =
                    randomPlayer.copy(
                        score = randomPlayer.score + increment
                    )

                mutablePlayers[updated.id] = updated

                _updates.emit(
                    ScoreUpdate(
                        updated.id,
                        updated.score
                    )
                )
            }
        }
    }

    override suspend fun stop() {

        job?.cancel()

        job = null
    }
}