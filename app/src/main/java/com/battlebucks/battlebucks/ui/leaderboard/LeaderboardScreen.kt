package com.battlebucks.battlebucks.ui.leaderboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardUiState
import com.battlebucks.battlebucks.viewmodel.LeaderboardViewModel


/*
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardScreen(

    viewModel: LeaderboardViewModel

) {

    val players by
    viewModel.leaderboard
        .collectAsStateWithLifecycle()


    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Live Leaderboard")
                }
            )
        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .padding(padding)

        ) {

            items(
                items = players,
                key = { it.id }
            ) {
                PlayerRow(it)
            }
        }
    }
}*/


@Composable
fun LeaderboardScreen(

    viewModel: LeaderboardViewModel

) {

    val uiState by
    viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(

        topBar = {

            LeaderboardTopBar()

        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(12.dp),

            verticalArrangement = Arrangement.spacedBy(8.dp)

        ) {

            items(

                items = uiState.players,

                key = { it.id }

            ) { player ->

                PlayerRow(

                    player = player,

                    isHighlighted =
                        player.id == uiState.lastUpdatedPlayerId,

                    )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardTopBar() {

    TopAppBar(

        title = {

            Text(

                text = "🏆 Live Leaderboard",

                fontWeight = FontWeight.Bold

            )

        }

    )

}