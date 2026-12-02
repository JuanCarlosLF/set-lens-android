package com.jclopez.setlens.presentation.screen.recording

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jclopez.setlens.presentation.screen.recording.component.RecordingBottomControls
import com.jclopez.setlens.presentation.screen.recording.component.RecordingCountdownOverlay
import com.jclopez.setlens.presentation.screen.recording.component.RecordingHeader
import com.jclopez.setlens.presentation.screen.recording.component.RecordingPreviewPlaceholder
import com.jclopez.setlens.presentation.theme.SetLensTheme

@Composable
fun RecordingScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    uiState: RecordingUiState = RecordingUiState(),
    onStartRecording: () -> Unit = {},
    onCancelCountdown: () -> Unit = {},
    onRecordNow: () -> Unit = {},
    onStopRecording: () -> Unit = {},
    onCameraClick: () -> Unit = {},
    onZoomClick: () -> Unit = {},
    onGeneralSettingsClick: () -> Unit = {},
    onCountdownSecondsSelected: (Int?) -> Unit = {},
    onCountdownSettingsClick: () -> Unit = {},
) {
    RecordingScreenContent(
        modifier = modifier,
        uiState = uiState,
        onBack = onBack,
        onStartRecording = onStartRecording,
        onCancelCountdown = onCancelCountdown,
        onRecordNow = onRecordNow,
        onStopRecording = onStopRecording,
        onCameraClick = onCameraClick,
        onZoomClick = onZoomClick,
        onGeneralSettingsClick = onGeneralSettingsClick,
        onCountdownSecondsSelected = onCountdownSecondsSelected,
        onCountdownSettingsClick = onCountdownSettingsClick,
    )
}

@Composable
fun RecordingScreenContent(
    modifier: Modifier = Modifier,
    uiState: RecordingUiState = RecordingUiState(),
    onBack: () -> Unit,
    onStartRecording: () -> Unit = {},
    onCancelCountdown: () -> Unit = {},
    onRecordNow: () -> Unit = {},
    onStopRecording: () -> Unit = {},
    onCameraClick: () -> Unit = {},
    onZoomClick: () -> Unit = {},
    onGeneralSettingsClick: () -> Unit = {},
    preview: @Composable (Modifier) -> Unit = { RecordingPreviewPlaceholder(it) },
    onCountdownSecondsSelected: (Int?) -> Unit = {},
    onCountdownSettingsClick: () -> Unit = {},
) {
    Box(modifier = modifier.fillMaxSize()) {
        preview(Modifier.fillMaxSize())
        RecordingHeader(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding(),
            onBack = onBack,
        )
        when (val phase = uiState.phase) {
            RecordingPhase.Idle -> Unit
            is RecordingPhase.Countdown -> RecordingCountdownOverlay(
                modifier = Modifier.align(Alignment.Center),
                secondsRemaining = phase.secondsRemaining,
            )
            is RecordingPhase.Recording -> Unit
        }
        RecordingBottomControls(
            modifier = Modifier.align(Alignment.BottomCenter),
            phase = uiState.phase,
            onStartRecording = onStartRecording,
            onCancelCountdown = onCancelCountdown,
            onRecordNow = onRecordNow,
            onStopRecording = onStopRecording,
            onCameraClick = onCameraClick,
            onZoomClick = onZoomClick,
            onGeneralSettingsClick = onGeneralSettingsClick,
            countdownSeconds = uiState.countdownSeconds,
            onCountdownSecondsSelected = onCountdownSecondsSelected,
            onCountdownSettingsClick = onCountdownSettingsClick,
        )
    }
}

@Preview(name = "Recording initial surface", widthDp = 360, heightDp = 720)
@Composable
private fun RecordingScreenPreview() {
    SetLensTheme {
        RecordingScreenContent(onBack = {})
    }
}

@Preview(name = "Recording countdown", widthDp = 360, heightDp = 720)
@Composable
private fun RecordingScreenCountdownPreview() {
    SetLensTheme {
        RecordingScreenContent(
            uiState = RecordingUiState(RecordingPhase.Countdown(3)),
            onBack = {},
        )
    }
}

@Preview(name = "Recording active", widthDp = 360, heightDp = 720)
@Composable
private fun RecordingScreenActivePreview() {
    SetLensTheme {
        RecordingScreenContent(
            uiState = RecordingUiState(RecordingPhase.Recording(12)),
            onBack = {},
        )
    }
}
