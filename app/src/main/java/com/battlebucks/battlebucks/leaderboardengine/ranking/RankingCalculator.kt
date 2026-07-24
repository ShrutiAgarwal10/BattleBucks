package com.battlebucks.battlebucks.leaderboardengine.ranking

import com.battlebucks.battlebucks.gameengine.model.Player
import com.battlebucks.battlebucks.leaderboardengine.model.LeaderboardPlayer


class RankingCalculator {

    fun calculate(
        players: Collection<Player>
    ): List<LeaderboardPlayer> {

        val sorted =
            players.sortedByDescending { it.score }

        val result = mutableListOf<LeaderboardPlayer>()

        var currentRank = 1

        sorted.forEachIndexed { index, player ->

            if (index > 0) {

                val previous = sorted[index - 1]

                if (player.score != previous.score) {

                    currentRank = index + 1
                }
            }

            result += LeaderboardPlayer(
                id = player.id,
                username = player.username,
                score = player.score,
                rank = currentRank
            )
        }

        return result
    }
}