package com.jclopez.setlens.presentation.screen.recording.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import com.jclopez.setlens.R
import com.jclopez.setlens.presentation.theme.SetLensTheme
import kotlin.math.roundToInt

/** Presentation-only selection; the caller owns the selected value and session behavior. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecordingTimerSelector(
    selectedSeconds: Int?,
    onSecondsSelected: (Int?) -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    var lastEnabledSeconds by rememberSaveable { mutableStateOf(selectedSeconds ?: 3) }
    SideEffect { selectedSeconds?.let { lastEnabledSeconds = it } }
    val displayedSeconds = selectedSeconds ?: lastEnabledSeconds
    val sliderInteractionSource = remember { MutableInteractionSource() }
    val sliderColors = SliderDefaults.colors(
        activeTickColor = Color.Transparent,
        inactiveTickColor = Color.Transparent,
        disabledActiveTickColor = Color.Transparent,
        disabledInactiveTickColor = Color.Transparent,
    )
    val selectedLabel = countdownLabel(selectedSeconds)
    val selectorDescription = stringResource(R.string.recording_countdown_selector_description)
    val expansionDescription = stringResource(
        if (expanded) R.string.recording_countdown_expanded else R.string.recording_countdown_collapsed,
    )

    Column(
        modifier = modifier
            .widthIn(max = dimensionResource(R.dimen.recording_countdown_panel_max_width))
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(
                    onClick = { expanded = !expanded },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurface,
                    ),
                    modifier = Modifier.semantics {
                        contentDescription = "$selectorDescription $selectedLabel"
                        stateDescription = expansionDescription
                    },
                ) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize),
                    )
                    Text(
                        text = selectedLabel,
                        modifier = Modifier.padding(start = dimensionResource(R.dimen.gap_s)),
                    )
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = dimensionResource(R.dimen.gap_xs))
                            .size(ButtonDefaults.IconSize),
                    )
                }
                IconButton(onClick = onSettingsClick) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = stringResource(R.string.recording_countdown_settings_description),
                    )
                }
            }
        }
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(expandFrom = Alignment.Top) + fadeIn(),
            exit = shrinkVertically(shrinkTowards = Alignment.Top) + fadeOut(),
        ) {
            Surface(
                modifier = Modifier
                    .padding(top = dimensionResource(R.dimen.gap_s))
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ) {
                val toggleDescription = stringResource(R.string.recording_countdown_enabled_description)
                Column(
                    modifier = Modifier.padding(
                        horizontal = dimensionResource(R.dimen.recording_countdown_slider_padding),
                        vertical = dimensionResource(R.dimen.padding_xs),
                    ),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            stringResource(R.string.recording_countdown_title),
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.titleSmall,
                        )
                        Switch(
                            checked = selectedSeconds != null,
                            onCheckedChange = { enabled ->
                                onSecondsSelected(if (enabled) lastEnabledSeconds else null)
                            },
                            modifier = Modifier.semantics { contentDescription = toggleDescription },
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(
                            onClick = { onSecondsSelected(displayedSeconds - 1) },
                            enabled = selectedSeconds != null && displayedSeconds > 1,
                        ) {
                            Icon(
                                Icons.Default.Remove,
                                contentDescription = stringResource(R.string.recording_countdown_decrease),
                            )
                        }
                        Text(
                            countdownLabel(displayedSeconds),
                            style = MaterialTheme.typography.titleMedium,
                            color = if (selectedSeconds == null) {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            },
                        )
                        IconButton(
                            onClick = { onSecondsSelected(displayedSeconds + 1) },
                            enabled = selectedSeconds != null && displayedSeconds < 60,
                        ) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = stringResource(R.string.recording_countdown_increase),
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.gap_s)),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            stringResource(R.string.recording_countdown_endpoint, 1),
                            style = MaterialTheme.typography.labelSmall,
                        )
                        Slider(
                            value = displayedSeconds.toFloat(),
                            onValueChange = { onSecondsSelected(it.roundToInt()) },
                            valueRange = 1f..60f,
                            steps = 58,
                            enabled = selectedSeconds != null,
                            colors = sliderColors,
                            interactionSource = sliderInteractionSource,
                            thumb = {
                                SliderDefaults.Thumb(
                                    interactionSource = sliderInteractionSource,
                                    colors = sliderColors,
                                    enabled = selectedSeconds != null,
                                    thumbSize = DpSize(
                                        dimensionResource(R.dimen.recording_countdown_thumb_width),
                                        dimensionResource(R.dimen.recording_countdown_thumb_height),
                                    ),
                                )
                            },
                            track = { state ->
                                SliderDefaults.Track(
                                    sliderState = state,
                                    enabled = selectedSeconds != null,
                                    colors = sliderColors,
                                    modifier = Modifier.height(
                                        dimensionResource(R.dimen.recording_countdown_track_height),
                                    ),
                                    drawStopIndicator = null,
                                    thumbTrackGapSize = dimensionResource(R.dimen.gap_xxs),
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .semantics { contentDescription = selectorDescription },
                        )
                        Text(
                            stringResource(R.string.recording_countdown_endpoint, 60),
                            style = MaterialTheme.typography.labelSmall,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun countdownLabel(seconds: Int?): String =
    if (seconds == null) {
        stringResource(R.string.recording_countdown_disabled)
    } else {
        pluralStringResource(R.plurals.recording_countdown_seconds, seconds, seconds)
    }

@Preview(name = "Recording timer selector")
@Composable
private fun RecordingTimerSelectorPreview() {
    SetLensTheme {
        RecordingTimerSelector(selectedSeconds = 5, onSecondsSelected = {}, onSettingsClick = {})
    }
}
