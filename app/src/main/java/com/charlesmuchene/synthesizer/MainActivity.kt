package com.charlesmuchene.synthesizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.charlesmuchene.synthesizer.domain.NativeWavetableSynthesizer
import com.charlesmuchene.synthesizer.domain.SynthesizerLifecycleObserver
import com.charlesmuchene.synthesizer.ui.panels.ControlsPanel
import com.charlesmuchene.synthesizer.ui.panels.VisualizerPanel
import com.charlesmuchene.synthesizer.ui.panels.WavetablePanel
import com.charlesmuchene.synthesizer.ui.stateholder.WavetableStateHolder
import com.charlesmuchene.synthesizer.ui.stateholder.WavetableStateHolderFactory
import com.charlesmuchene.synthesizer.ui.theme.SynthesizerTheme

class MainActivity : ComponentActivity() {

    private val synthesizer = NativeWavetableSynthesizer()
    private val synthesizerObserver = SynthesizerLifecycleObserver(synthesizer)

    private val wavetableStateHolder by viewModels<WavetableStateHolder>(factoryProducer = {
        WavetableStateHolderFactory(synthesizer = synthesizer)
    })

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(synthesizerObserver)
        enableEdgeToEdge()
        setContent {
            SynthesizerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        stateHolder = wavetableStateHolder
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier, stateHolder: WavetableStateHolder) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        VisualizerPanel(
            modifier = Modifier.weight(.3f),
            wavetable = stateHolder.selectedWavetable
        )
        Spacer(modifier = Modifier.height(8.dp))
        ControlsPanel(
            modifier = Modifier.weight(.4f),
            volume = stateHolder.volume,
            isPlaying = stateHolder.isPlaying,
            frequency = stateHolder.frequency,
            onTogglePlay = stateHolder::togglePlay,
            onVolumeChange = stateHolder::onVolumeChange,
            onFrequencyChange = stateHolder::onFrequencyChange,
        )
        Spacer(modifier = Modifier.height(4.dp))
        WavetablePanel(
            modifier = Modifier.weight(.3f),
            wavetable = stateHolder.selectedWavetable,
            onSelect = stateHolder::onWavetableChange
        )
    }
}
