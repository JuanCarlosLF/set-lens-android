package com.jclopez.setlens.presentation.screen.recording.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cached
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.jclopez.setlens.R
import com.jclopez.setlens.presentation.screen.recording.RecordingPhase
import com.jclopez.setlens.presentation.theme.SetLensTheme

@Composable
fun RecordingBottomControls(
    phase: RecordingPhase,
    onStartRecording: () -> Unit,
    onCancelCountdown: () -> Unit,
    onRecordNow: () -> Unit,
    onStopRecording: () -> Unit,
    onCameraClick: () -> Unit,
    onZoomClick: () -> Unit,
    onGeneralSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
    countdownSeconds: Int? = 3,
    onCountdownSecondsSelected: (Int?) -> Unit = {},
    onCountdownSettingsClick: () -> Unit = {},
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.gap_xxs)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = dimensionResource(R.dimen.padding_l),
                    vertical = dimensionResource(R.dimen.padding_xs),
                )
                .heightIn(min = dimensionResource(R.dimen.recording_accessory_slot_min_height)),
            contentAlignment = Alignment.Center,
        ) {
            when (phase) {
                RecordingPhase.Idle -> RecordingTimerSelector(
                    selectedSeconds = countdownSeconds,
                    onSecondsSelected = onCountdownSecondsSelected,
                    onSettingsClick = onCountdownSettingsClick,
                )
                is RecordingPhase.Countdown -> Row(
                    horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.gap_s)),
                ) {
                    Button(
                        onClick = onCancelCountdown,
                        shape = MaterialTheme.shapes.small,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                        ),
                        border = BorderStroke(
                            dimensionResource(R.dimen.border_width_thin),
                            MaterialTheme.colorScheme.primary,
                        ),
                    ) {
                        Text(stringResource(R.string.recording_cancel))
                    }
                    Button(onClick = onRecordNow, shape = MaterialTheme.shapes.small) {
                        Text(stringResource(R.string.recording_now))
                    }
                }
                is RecordingPhase.Recording -> RecordingElapsedTime(phase.elapsedSeconds)
            }
        }
        RecordingControlArea(
            phase = phase,
            onStartRecording = onStartRecording,
            onStopRecording = onStopRecording,
            onCameraClick = onCameraClick,
            onZoomClick = onZoomClick,
            onGeneralSettingsClick = onGeneralSettingsClick,
        )
    }
}

@Composable
private fun RecordingElapsedTime(
    elapsedSeconds: Long,
    modifier: Modifier = Modifier,
) {
    val minutes = elapsedSeconds / 60
    val seconds = elapsedSeconds % 60
    val description = stringResource(R.string.recording_active_time, minutes, seconds)
    Surface(
        modifier = modifier.clearAndSetSemantics { contentDescription = description },
        shape = MaterialTheme.shapes.extraLarge,
        color = Color.Black.copy(alpha = 0.65f),
        contentColor = MaterialTheme.colorScheme.error,
        border = BorderStroke(
            dimensionResource(R.dimen.border_width_thin),
            MaterialTheme.colorScheme.error,
        ),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = dimensionResource(R.dimen.padding_s),
                vertical = dimensionResource(R.dimen.gap_xs),
            ),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.gap_s)),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                Icons.Default.FiberManualRecord,
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize),
            )
            Text(
                text = stringResource(R.string.recording_elapsed_time, minutes, seconds),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
            )
        }
    }
}

@Composable
private fun RecordingControlArea(
    phase: RecordingPhase,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onCameraClick: () -> Unit,
    onZoomClick: () -> Unit,
    onGeneralSettingsClick: () -> Unit,
) {
    val isIdle = phase is RecordingPhase.Idle
    val isRecording = phase is RecordingPhase.Recording
    val isStopLike = phase !is RecordingPhase.Idle
    val sideAlpha by animateFloatAsState(
        targetValue = if (isIdle) 1f else 0f,
        label = "recording side controls alpha",
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.75f))
            .padding(
                horizontal = dimensionResource(R.dimen.padding_l),
                vertical = dimensionResource(R.dimen.padding_xs),
            ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .alpha(sideAlpha)
                    .semantics { if (!isIdle) hideFromAccessibility() },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                RecordingAuxButton(
                    icon = Icons.Default.ZoomIn,
                    description = stringResource(R.string.recording_zoom_description),
                    onClick = onZoomClick,
                    enabled = isIdle,
                )
                RecordingAuxButton(
                    icon = Icons.Default.Settings,
                    description = stringResource(R.string.recording_settings_description),
                    onClick = onGeneralSettingsClick,
                    enabled = isIdle,
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                FilledIconButton(
                    onClick = if (isStopLike) onStopRecording else onStartRecording,
                    enabled = isIdle || isRecording,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (isStopLike) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        contentColor = if (isStopLike) {
                            MaterialTheme.colorScheme.onError
                        } else {
                            MaterialTheme.colorScheme.onPrimary
                        },
                        disabledContainerColor = MaterialTheme.colorScheme.error.copy(alpha = 0.38f),
                        disabledContentColor = MaterialTheme.colorScheme.onError.copy(alpha = 0.5f),
                    ),
                    modifier = Modifier.size(dimensionResource(R.dimen.recording_primary_button_size)),
                ) {
                    Icon(
                        imageVector = if (isStopLike) Icons.Default.Stop else Icons.Default.FiberManualRecord,
                        contentDescription = stringResource(
                            if (isStopLike) R.string.recording_stop else R.string.recording_start_description,
                        ),
                    )
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .alpha(sideAlpha)
                    .semantics { if (!isIdle) hideFromAccessibility() },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                RecordingAuxButton(
                    icon = Icons.Default.Cached,
                    description = stringResource(R.string.recording_camera_description),
                    onClick = onCameraClick,
                    enabled = isIdle,
                )
            }
        }
    }
}

@Composable
private fun RecordingAuxButton(
    icon: ImageVector,
    description: String,
    onClick: () -> Unit,
    enabled: Boolean,
) {
    IconButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.semantics {
            contentDescription = description
            if (!enabled) hideFromAccessibility()
        },
    ) {
        Icon(icon, contentDescription = null)
    }
}

@Preview(name = "Recording controls", widthDp = 360, heightDp = 220)
@Composable
private fun RecordingBottomControlsPreview() {
    SetLensTheme {
        RecordingBottomControls(
            phase = RecordingPhase.Idle,
            onStartRecording = {},
            onCancelCountdown = {},
            onRecordNow = {},
            onStopRecording = {},
            onCameraClick = {},
            onZoomClick = {},
            onGeneralSettingsClick = {},
        )
    }
}
