package com.charlesmuchene.audio.ui.panels

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.charlesmuchene.audio.R
import com.charlesmuchene.audio.models.AllWavetables
import com.charlesmuchene.audio.models.Wavetable

@Composable
fun WavetablePanel(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        WavetableSelectionButtons()
    }
}

@Composable
fun WavetableSelectionButtons(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = stringResource(R.string.wavetable))
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            for (wavetable in AllWavetables) {
                WavetableButton(wavetable = wavetable)
            }
        }
    }
}

@Composable
fun WavetableButton(modifier: Modifier = Modifier, wavetable: Wavetable) {
    Button(modifier = modifier, onClick = {}) {
        Text(text = wavetable.name)
    }
}