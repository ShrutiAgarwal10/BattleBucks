package com.battlebucks.battlebucks.ui.leaderboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun RankBadge(

    rank: Int

) {

    Surface(

        shape = CircleShape,

        tonalElevation = 4.dp,

        modifier = Modifier.size(42.dp)

    ) {

        Box(

            contentAlignment = Alignment.Center

        ) {

            Text(

                text = "#$rank",

                fontWeight = FontWeight.Bold

            )

        }

    }

}