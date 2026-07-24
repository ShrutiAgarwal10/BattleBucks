package com.battlebucks.battlebucks.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardUiState
import com.battlebucks.battlebucks.leaderboardengine.repo.LeaderboardRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LeaderboardViewModel(
    private val repository: LeaderboardRepository
) : ViewModel() {

    val uiState: StateFlow<LeaderboardUiState> = repository.leaderboard

    init {
        viewModelScope.launch {
            repository.start()
        }
    }

    override fun onCleared() {
        viewModelScope.launch {
            repository.stop()
        }
    }
}