package com.jclopez.setlens.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.jclopez.setlens.presentation.screen.home.HomeScreen
import com.jclopez.setlens.presentation.screen.recording.RecordingScreen
import com.jclopez.setlens.presentation.screen.recording.RecordingUiState
import kotlinx.serialization.Serializable

@Serializable
data object Home : NavKey

@Serializable
data object Recording : NavKey

@Composable
fun HomeNavigationHost(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Home)

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryProvider = entryProvider {
            entry<Home> {
                HomeScreen(
                    onCaptureClick = { backStack.add(Recording) },
                )
            }
            entry<Recording> {
                var countdownSeconds by rememberSaveable { mutableStateOf<Int?>(3) }
                RecordingScreen(
                    uiState = RecordingUiState(countdownSeconds = countdownSeconds),
                    onCountdownSecondsSelected = { countdownSeconds = it },
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeLast()
                        }
                    },
                )
            }
        },
    )
}
