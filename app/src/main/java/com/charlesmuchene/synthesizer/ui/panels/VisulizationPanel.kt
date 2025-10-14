package com.charlesmuchene.synthesizer.ui.panels

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.charlesmuchene.synthesizer.models.Noise
import com.charlesmuchene.synthesizer.models.Sawtooth
import com.charlesmuchene.synthesizer.models.Sine
import com.charlesmuchene.synthesizer.models.Square
import com.charlesmuchene.synthesizer.models.Triangle
import com.charlesmuchene.synthesizer.models.Wavetable
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun VisualizerPanel(modifier: Modifier = Modifier, wavetable: Wavetable) {
    Crossfade(
        targetState = wavetable,
        modifier = modifier.clip(RoundedCornerShape(16.dp)),
        animationSpec = tween(durationMillis = 500),
        label = "WavetableCrossfade"
    ) { targetWavetable ->
        val wavetableData = remember(targetWavetable) {
            generateWavetableData(targetWavetable, size = 512)
        }

        val animatable = remember { Animatable(0f) }

        LaunchedEffect(targetWavetable) {
            animatable.snapTo(0f)
            animatable.animateTo(
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 4000, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                )
            )
        }

        val colors = remember(targetWavetable) {
            when (targetWavetable) {
                Sine -> listOf(Color(0xFF_21_96_F3), Color(0xFF_4C_AF_50), Color(0xFF_00_96_88))
                Square -> listOf(Color(0xFF_F4_43_36), Color(0xFF_FF_EB_3B), Color(0xFF_F4_43_36))
                Sawtooth -> listOf(Color(0xFF_E9_1E_63), Color(0xFF_9C_27_B0), Color(0xFF_67_3A_B7))
                Triangle -> listOf(Color(0xFF_00_BC_D4), Color(0xFF_FF_98_00), Color(0xFF_00_BC_D4))
                Noise -> listOf(Color.DarkGray, Color.Gray, Color.LightGray)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.6f))
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val canvasWidth = size.width
                val canvasHeight = size.height
                val centerY = canvasHeight / 2f

                val path = Path()

                val waveLength = wavetableData.size
                val scrollOffset = (waveLength * animatable.value).toInt()

                path.moveTo(
                    x = 0f,
                    y = centerY - wavetableData[scrollOffset % waveLength] * centerY * 0.8f
                )

                for (i in 1 until canvasWidth.toInt()) {
                    val dataIndex = scrollOffset + i
                    path.lineTo(
                        x = i.toFloat(),
                        y = centerY - wavetableData[dataIndex % waveLength] * centerY * 0.8f
                    )
                }

                drawPath(
                    path = path,
                    brush = Brush.linearGradient(colors),
                    style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }
    }
}

private fun generateWavetableData(wavetable: Wavetable, size: Int): List<Float> {
    return when (wavetable) {
        Sine -> (0 until size).map { sin(2 * PI * it / size).toFloat() }
        Square -> {
            val halfSize = size / 2
            (0 until size).map { if (it % size < halfSize) 1f else -1f }
        }

        Sawtooth -> (0 until size).map { i -> 2 * (i.toFloat() / size) - 1f }
        Triangle -> (0 until size).map { i ->
            val p = i.toFloat() / size
            (if (p < 0.5f) 4 * p - 1 else -4 * p + 3).toFloat()
        }

        Noise -> List(size) { Random.nextFloat() * 2 - 1 }
    }
}
