package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnYellow
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class SparkleParticle(
    val id: Long,
    val origin: Offset,
    val angleRad: Float,
    val speedPx: Float,
    val color: Color,
    val radius: Float,
    val createdAtMs: Long,
    val isStar: Boolean
)

@Composable
fun TapSparkleOverlay(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val particles = remember { mutableStateListOf<SparkleParticle>() }
    var frameTick by remember { mutableIntStateOf(0) }
    val palette = remember {
        listOf(LearnYellow, LearnPink, LearnBlue, LearnGreen, LearnOrange, LearnPurple, LearnRed)
    }

    LaunchedEffect(particles.isNotEmpty()) {
        while (particles.isNotEmpty()) {
            withFrameNanos {
                val now = System.currentTimeMillis()
                particles.removeAll { now - it.createdAtMs > 650L }
                frameTick++
            }
        }
    }

    Box(
        modifier = modifier.pointerInput(Unit) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                val now = System.currentTimeMillis()
                val baseId = now * 100L + Random.nextInt(100)
                repeat(9) { i ->
                    val angle = ((i * 40f) + Random.nextFloat() * 24f) * (PI / 180.0).toFloat()
                    particles.add(
                        SparkleParticle(
                            id = baseId + i,
                            origin = down.position,
                            angleRad = angle,
                            speedPx = 95f + Random.nextFloat() * 140f,
                            color = palette[(i + Random.nextInt(palette.size)) % palette.size],
                            radius = 7f + Random.nextFloat() * 9f,
                            createdAtMs = now,
                            isStar = i % 2 == 0
                        )
                    )
                }
            }
        }
    ) {
        content()

        if (particles.isNotEmpty()) {
            val trigger = frameTick
            Canvas(modifier = Modifier.fillMaxSize()) {
                @Suppress("UNUSED_EXPRESSION")
                trigger
                val now = System.currentTimeMillis()
                particles.forEach { p ->
                    val progress = ((now - p.createdAtMs) / 650f).coerceIn(0f, 1f)
                    val dist = p.speedPx * progress
                    val px = p.origin.x + cos(p.angleRad) * dist
                    val py = p.origin.y + sin(p.angleRad) * dist - 22f * progress
                    val alpha = (1f - progress).coerceIn(0f, 1f)
                    val r = p.radius * (1f - progress * 0.45f)
                    if (p.isStar) {
                        drawStarShape(
                            center = Offset(px, py),
                            outerRadius = r * 1.45f,
                            innerRadius = r * 0.65f,
                            color = p.color.copy(alpha = alpha)
                        )
                    } else {
                        drawCircle(
                            color = p.color.copy(alpha = alpha),
                            radius = r,
                            center = Offset(px, py)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RainbowXylophoneBar(
    onNotePressed: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val notes = remember {
        listOf(
            "DO" to LearnRed,
            "RE" to LearnOrange,
            "MI" to LearnYellow,
            "FA" to LearnGreen,
            "SOL" to LearnBlue,
            "LA" to LearnPurple,
            "SI" to LearnPink
        )
    }
    var activeNote by remember { mutableIntStateOf(-1) }
    LaunchedEffect(activeNote) {
        if (activeNote >= 0) {
            delay(220)
            activeNote = -1
        }
    }

    Surface(
        color = Color.White.copy(alpha = 0.90f),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 5.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp)
        ) {
            notes.forEachIndexed { idx, (label, color) ->
                val isPressed = activeNote == idx
                val scale by animateFloatAsState(
                    targetValue = if (isPressed) 1.12f else 1f,
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    label = "xylo_key_$idx"
                )
                val barHeight = (54 - idx * 2).dp
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .weight(1f)
                        .height(barHeight)
                        .scale(scale)
                        .background(color, RoundedCornerShape(14.dp))
                        .testTag("xylophone_key_$idx")
                        .clickable {
                            activeNote = idx
                            onNotePressed(idx)
                        }
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (color == LearnYellow) Color(0xFF33225E) else Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
