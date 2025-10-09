package com.charlesmuchene.synthesizer.ui.panels

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.charlesmuchene.synthesizer.R
import com.charlesmuchene.synthesizer.models.AllWavetables
import com.charlesmuchene.synthesizer.models.Wavetable

@Composable
fun WavetablePanel(
    wavetable: Wavetable,
    modifier: Modifier = Modifier,
    onSelect: (Wavetable) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        WavetableSelectionButtons(wavetable = wavetable, onSelect = onSelect)
    }
}

@Composable
fun WavetableSelectionButtons(
    wavetable: Wavetable,
    modifier: Modifier = Modifier,
    onSelect: (Wavetable) -> Unit
) {
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = stringResource(R.string.wavetable))
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            for (table in AllWavetables) {
                WavetableButton(
                    onClick = onSelect,
                    wavetable = wavetable,
                    isSelected = wavetable == table,
                )
            }
        }
    }
}

@Composable
fun WavetableButton(
    wavetable: Wavetable,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: (Wavetable) -> Unit
) {
    if (isSelected) {
        Button(modifier = modifier, onClick = { onClick(wavetable) }) {
            Text(text = wavetable.name)
        }
    } else {
        OutlinedButton(modifier = modifier, onClick = { onClick(wavetable) }) {
            Text(text = wavetable.name)
        }
    }
}
