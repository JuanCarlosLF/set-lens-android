package com.jclopez.setlens.presentation.screen.recording

sealed interface RecordingPhase {
    data object Idle : RecordingPhase
    data class Countdown(val secondsRemaining: Int) : RecordingPhase
    data class Recording(val elapsedSeconds: Long) : RecordingPhase
}

data class RecordingUiState(
    val phase: RecordingPhase = RecordingPhase.Idle,
    val countdownSeconds: Int? = 3,
)
