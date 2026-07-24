package com.battlebucks.battlebucks.ui.leaderboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer

@Composable
fun PlayerRow(

    player: LeaderboardPlayer

) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),

        horizontalArrangement =
            Arrangement.SpaceBetween

    ) {

        Text("#${player.rank}")

        Text(player.username)

        Text("${player.score}")
    }
}