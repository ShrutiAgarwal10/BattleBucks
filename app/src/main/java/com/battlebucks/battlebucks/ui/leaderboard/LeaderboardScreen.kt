package com.battlebucks.battlebucks.ui.leaderboard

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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.battlebucks.battlebucks.viewmodel.LeaderboardViewModel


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
}