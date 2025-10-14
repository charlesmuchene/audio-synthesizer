package com.charlesmuchene.synthesizer.ui.panels

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
        for (table in AllWavetables) {
            WavetableButton(
                onClick = onSelect,
                wavetable = table,
                isSelected = wavetable == table,
            )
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
