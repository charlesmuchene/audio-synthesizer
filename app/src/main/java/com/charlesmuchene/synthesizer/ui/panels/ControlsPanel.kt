package com.charlesmuchene.synthesizer.ui.panels

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.charlesmuchene.synthesizer.R
import com.charlesmuchene.synthesizer.ui.stateholder.WavetableStateHolder

@Composable
fun ControlsPanel(
    frequency: Float,
    volume: Float,
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    onTogglePlay: () -> Unit,
    onVolumeChange: (Float) -> Unit,
    onFrequencyChange: (Float) -> Unit,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val spacerWidth = 4.dp
        PlayControl(modifier = Modifier.weight(.2f), isPlaying = isPlaying, onToggle = onTogglePlay)
        Spacer(modifier = Modifier.width(spacerWidth))
        PitchControl(
            modifier = Modifier.weight(.6f),
            frequency = frequency,
            onFrequencyChange = onFrequencyChange
        )
        Spacer(modifier = Modifier.width(spacerWidth))
        VolumeControl(
            modifier = Modifier.weight(.2f),
            volume = volume,
            onVolumeChange = onVolumeChange
        )
    }
}

@Composable
private fun PitchControl(
    frequency: Float,
    onFrequencyChange: (Float) -> Unit, modifier: Modifier = Modifier
) {
    val frequencyInHz = WavetableStateHolder.linearToExponential(frequency)
    val text = stringResource(R.string.frequency, frequencyInHz)
    PitchControlContent(
        value = frequency,
        text = text,
        modifier = modifier,
        onValueChange = onFrequencyChange
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PitchControlContent(
    value: Float,
    text: String,
    modifier: Modifier = Modifier,
    onValueChange: (Float) -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = text)
        val thumbSize = 40.dp
        val interactionSource = remember { MutableInteractionSource() }
        Slider(
            value = value,
            onValueChange = onValueChange,
            thumb = {
                SliderDefaults.Thumb(
                    interactionSource = interactionSource,
                    thumbSize = DpSize(thumbSize, thumbSize)
                )
            }
        )
    }
}

@Composable
private fun PlayControl(
    isPlaying: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconToggleButton(
        modifier = modifier
            .size(72.dp)
            .clip(CircleShape),
        checked = isPlaying,
        onCheckedChange = { onToggle() }
    ) {
        AnimatedContent(
            targetState = isPlaying,
            label = "PlayPauseIcon",
            transitionSpec = {
                (fadeIn(animationSpec = tween(400)) + scaleIn(initialScale = .8f))
                    .togetherWith(fadeOut(animationSpec = tween(400)) + scaleOut(targetScale = .8f))
            }
        ) { targetState ->
            if (targetState) {
                Icon(
                    modifier = Modifier.size(48.dp),
                    imageVector = Icons.Default.Pause,
                    contentDescription = "Pause"
                )
            } else {
                Icon(
                    modifier = Modifier.size(48.dp),
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Play"
                )
            }
        }
    }
}

@Composable
private fun VolumeControl(
    volume: Float,
    modifier: Modifier = Modifier,
    onVolumeChange: (Float) -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val spacerHeight = 4.dp
        Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Max Volume")
        Spacer(modifier = Modifier.height(spacerHeight))
        BoxWithConstraints(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Slider(
                value = volume,
                onValueChange = onVolumeChange,
                modifier = Modifier
                    .width(this.maxHeight)
                    .rotate(-90f)
            )
        }
        Spacer(modifier = Modifier.height(spacerHeight))
        Icon(imageVector = Icons.AutoMirrored.Filled.VolumeOff, contentDescription = "Mute")
    }
}
