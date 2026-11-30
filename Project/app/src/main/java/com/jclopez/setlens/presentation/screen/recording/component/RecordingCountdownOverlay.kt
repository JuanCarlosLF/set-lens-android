package com.jclopez.setlens.presentation.screen.recording.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jclopez.setlens.presentation.theme.SetLensTheme

@Composable
fun RecordingCountdownOverlay(
    secondsRemaining: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = secondsRemaining.toString(),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.displayLarge,
        )
    }
}

@Preview(name = "Recording countdown overlay", widthDp = 360, heightDp = 220)
@Composable
private fun RecordingCountdownOverlayPreview() {
    SetLensTheme {
        RecordingCountdownOverlay(secondsRemaining = 3)
    }
}
