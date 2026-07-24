package com.battlebucks.battlebucks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.battlebucks.battlebucks.di.AppModule
import com.battlebucks.battlebucks.ui.leaderboard.LeaderboardScreen
import com.battlebucks.battlebucks.ui.theme.BattleBucksTheme
import com.battlebucks.battlebucks.viewmodel.LeaderboardViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val vm = LeaderboardViewModel(
            AppModule.repository
        )
        enableEdgeToEdge()
        setContent {
            BattleBucksTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(Modifier.fillMaxSize().padding(innerPadding)) {
                        LeaderboardScreen(vm)
                    }
                }
            }
        }
    }
}
