package com.battlebucks.battlebucks.ui.leaderboard

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer

/*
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
}*/


@Composable
fun PlayerRow(

    player: LeaderboardPlayer,

    isHighlighted: Boolean,

) {

    val backgroundColor by animateColorAsState(

        targetValue =

            if (isHighlighted)

                Color(0xFFFFF59D)

            else

                MaterialTheme.colorScheme.surface,

        label = ""

    )

    val scale by animateFloatAsState(

        targetValue =

            if (isHighlighted)

                1.03f

            else

                1f,

        label = ""

    )

    Card(

        modifier = Modifier

            .fillMaxWidth()

            .graphicsLayer {

                scaleX = scale

                scaleY = scale

            }

            /*.animateItem()*/,

        colors = CardDefaults.cardColors(

            containerColor = backgroundColor

        )

    ) {

        Row(

            modifier = Modifier

                .fillMaxWidth()

                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            RankBadge(player.rank)

            Spacer(Modifier.width(16.dp))

            Text(

                player.username,

                modifier = Modifier.weight(1f)

            )

            AnimatedScore(player.score)

        }
    }
}


@Composable
fun AnimatedScore(

    score: Int

) {

    val animatedScore by animateIntAsState(

        targetValue = score,

        animationSpec = tween(400),

        label = ""

    )

    Text(

        text = animatedScore.toString(),

        fontWeight = FontWeight.Bold

    )

}