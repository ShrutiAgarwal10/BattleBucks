package com.battlebucks.battlebucks.gameengine.generator

import com.battlebucks.battlebucks.gameengine.model.ScoreUpdate
import kotlinx.coroutines.flow.SharedFlow

interface ScoreGenerator {

    val updates: SharedFlow<ScoreUpdate>

    suspend fun start()

    suspend fun stop()
}