package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.model.PropVisualKind
import com.example.model.StoryProp
import com.example.model.StoryWorldId
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnYellow
import com.example.ui.theme.TwilightInk
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun StoryPropCanvas(
    prop: StoryProp,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "prop_anim")
    val pulse by infinite.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val flutter by infinite.animateFloat(
        initialValue = -12f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flutter"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val u = minOf(w, h) * pulse
        val cx = w / 2f
        val cy = h / 2f
        val primary = prop.tintColor
        val secondary = prop.secondaryColor

        when (prop.visualKind) {
            PropVisualKind.FLOWER -> {
                // Stem & leaves
                drawLine(LearnGreen, Offset(cx, cy + u * 0.14f), Offset(cx, cy + u * 0.44f), strokeWidth = u * 0.08f, cap = StrokeCap.Round)
                drawOval(LearnGreen, Offset(cx - u * 0.20f, cy + u * 0.26f), Size(u * 0.20f, u * 0.11f))
                // 6 vivid petals
                for (i in 0 until 6) {
                    val rad = (i * 60.0) * PI / 180.0
                    val px = cx + (cos(rad) * u * 0.21f).toFloat()
                    val py = (cy - u * 0.06f) + (sin(rad) * u * 0.21f).toFloat()
                    drawCircle(primary, radius = u * 0.15f, center = Offset(px, py))
                }
                drawCircle(secondary, radius = u * 0.15f, center = Offset(cx, cy - u * 0.06f))
                drawCuteFace(cx, cy - u * 0.06f, u * 0.13f)
            }
            PropVisualKind.BUTTERFLY -> {
                rotate(flutter * 0.6f, pivot = Offset(cx, cy)) {
                    drawOval(primary, Offset(cx - u * 0.42f, cy - u * 0.30f), Size(u * 0.38f, u * 0.34f))
                    drawOval(primary, Offset(cx + u * 0.04f, cy - u * 0.30f), Size(u * 0.38f, u * 0.34f))
                    drawOval(primary.copy(alpha = 0.85f), Offset(cx - u * 0.34f, cy + u * 0.02f), Size(u * 0.28f, u * 0.24f))
                    drawOval(primary.copy(alpha = 0.85f), Offset(cx + u * 0.06f, cy + u * 0.02f), Size(u * 0.28f, u * 0.24f))
                    drawCircle(secondary, radius = u * 0.07f, center = Offset(cx - u * 0.24f, cy - u * 0.13f))
                    drawCircle(secondary, radius = u * 0.07f, center = Offset(cx + u * 0.24f, cy - u * 0.13f))
                }
                drawRoundRect(TwilightInk, Offset(cx - u * 0.06f, cy - u * 0.22f), Size(u * 0.12f, u * 0.48f), CornerRadius(u * 0.06f))
            }
            PropVisualKind.BALLOON -> {
                drawLine(TwilightInk.copy(alpha = 0.45f), Offset(cx, cy + u * 0.24f), Offset(cx, cy + u * 0.46f), strokeWidth = u * 0.04f)
                drawOval(primary, Offset(cx - u * 0.29f, cy - u * 0.42f), Size(u * 0.58f, u * 0.66f))
                drawOval(Color.White.copy(alpha = 0.38f), Offset(cx - u * 0.18f, cy - u * 0.30f), Size(u * 0.14f, u * 0.22f))
                drawCuteFace(cx, cy - u * 0.08f, u * 0.18f)
            }
            PropVisualKind.PAINT_SPLASH -> {
                drawCircle(primary, radius = u * 0.32f, center = Offset(cx, cy))
                for (i in 0 until 7) {
                    val rad = (i * 51.0) * PI / 180.0
                    val dist = u * (0.28f + (i % 2) * 0.08f)
                    drawCircle(primary, radius = u * (0.09f + (i % 3) * 0.02f), center = Offset(cx + (cos(rad) * dist).toFloat(), cy + (sin(rad) * dist).toFloat()))
                }
                drawCircle(Color.White.copy(alpha = 0.45f), radius = u * 0.07f, center = Offset(cx - u * 0.11f, cy - u * 0.11f))
            }
            PropVisualKind.BUBBLE_GROUP -> {
                val count = (prop.countBadge ?: 3).coerceIn(1, 10)
                val positions = bubblePositions(count, cx, cy, u)
                val bRadius = when {
                    count <= 3 -> u * 0.16f
                    count <= 6 -> u * 0.115f
                    else -> u * 0.088f
                }
                positions.forEach { pt ->
                    drawCircle(primary.copy(alpha = 0.28f), radius = bRadius, center = pt)
                    drawCircle(primary, radius = bRadius, center = pt, style = Stroke(width = u * 0.032f))
                    drawCircle(Color.White.copy(alpha = 0.85f), radius = bRadius * 0.30f, center = Offset(pt.x - bRadius * 0.32f, pt.y - bRadius * 0.32f))
                }
            }
            PropVisualKind.SHAPE_CIRCLE -> {
                drawCircle(primary, radius = u * 0.36f, center = Offset(cx, cy))
                drawCuteFace(cx, cy, u * 0.22f)
            }
            PropVisualKind.SHAPE_SQUARE -> {
                drawRoundRect(primary, Offset(cx - u * 0.33f, cy - u * 0.33f), Size(u * 0.66f, u * 0.66f), CornerRadius(u * 0.09f))
                drawCuteFace(cx, cy, u * 0.22f)
            }
            PropVisualKind.SHAPE_TRIANGLE -> {
                val path = Path().apply {
                    moveTo(cx, cy - u * 0.38f)
                    lineTo(cx + u * 0.38f, cy + u * 0.32f)
                    lineTo(cx - u * 0.38f, cy + u * 0.32f)
                    close()
                }
                drawPath(path, primary)
                drawCuteFace(cx, cy + u * 0.08f, u * 0.17f)
            }
            PropVisualKind.SHAPE_STAR -> {
                drawStarShape(Offset(cx, cy), u * 0.41f, u * 0.20f, primary)
                drawCuteFace(cx, cy + u * 0.02f, u * 0.15f)
            }
            PropVisualKind.SHAPE_HEART -> {
                val heart = Path().apply {
                    moveTo(cx, cy + u * 0.34f)
                    cubicTo(cx - u * 0.48f, cy + u * 0.04f, cx - u * 0.44f, cy - u * 0.40f, cx, cy - u * 0.14f)
                    cubicTo(cx + u * 0.44f, cy - u * 0.40f, cx + u * 0.48f, cy + u * 0.04f, cx, cy + u * 0.34f)
                    close()
                }
                drawPath(heart, primary)
                drawCuteFace(cx, cy - u * 0.02f, u * 0.15f)
            }
            PropVisualKind.SHAPE_DIAMOND -> {
                val path = Path().apply {
                    moveTo(cx, cy - u * 0.40f)
                    lineTo(cx + u * 0.32f, cy)
                    lineTo(cx, cy + u * 0.40f)
                    lineTo(cx - u * 0.32f, cy)
                    close()
                }
                drawPath(path, primary)
                drawCuteFace(cx, cy, u * 0.16f)
            }
            PropVisualKind.ANIMAL_CAT -> {
                drawTriangleEar(cx - u * 0.24f, cy - u * 0.22f, u * 0.20f, primary)
                drawTriangleEar(cx + u * 0.24f, cy - u * 0.22f, u * 0.20f, primary)
                drawCircle(primary, radius = u * 0.30f, center = Offset(cx, cy + u * 0.04f))
                drawCuteFace(cx, cy + u * 0.06f, u * 0.20f)
                // Whiskers
                drawLine(TwilightInk, Offset(cx - u * 0.34f, cy + u * 0.06f), Offset(cx - u * 0.18f, cy + u * 0.08f), strokeWidth = u * 0.025f)
                drawLine(TwilightInk, Offset(cx + u * 0.18f, cy + u * 0.08f), Offset(cx + u * 0.34f, cy + u * 0.06f), strokeWidth = u * 0.025f)
            }
            PropVisualKind.ANIMAL_DOG -> {
                drawOval(primary.copy(alpha = 0.85f), Offset(cx - u * 0.42f, cy - u * 0.14f), Size(u * 0.18f, u * 0.38f))
                drawOval(primary.copy(alpha = 0.85f), Offset(cx + u * 0.24f, cy - u * 0.14f), Size(u * 0.18f, u * 0.38f))
                drawCircle(primary, radius = u * 0.30f, center = Offset(cx, cy + u * 0.02f))
                drawCircle(secondary, radius = u * 0.15f, center = Offset(cx, cy + u * 0.12f))
                drawCuteFace(cx, cy + u * 0.03f, u * 0.20f)
            }
            PropVisualKind.ANIMAL_FROG -> {
                drawCircle(primary, radius = u * 0.13f, center = Offset(cx - u * 0.18f, cy - u * 0.20f))
                drawCircle(primary, radius = u * 0.13f, center = Offset(cx + u * 0.18f, cy - u * 0.20f))
                drawCircle(Color.White, radius = u * 0.08f, center = Offset(cx - u * 0.18f, cy - u * 0.20f))
                drawCircle(Color.White, radius = u * 0.08f, center = Offset(cx + u * 0.18f, cy - u * 0.20f))
                drawCircle(TwilightInk, radius = u * 0.045f, center = Offset(cx - u * 0.18f, cy - u * 0.20f))
                drawCircle(TwilightInk, radius = u * 0.045f, center = Offset(cx + u * 0.18f, cy - u * 0.20f))
                drawOval(primary, Offset(cx - u * 0.34f, cy - u * 0.16f), Size(u * 0.68f, u * 0.46f))
                val smile = Path().apply {
                    moveTo(cx - u * 0.16f, cy + u * 0.10f)
                    quadraticTo(cx, cy + u * 0.24f, cx + u * 0.16f, cy + u * 0.10f)
                }
                drawPath(smile, TwilightInk, style = Stroke(u * 0.035f, cap = StrokeCap.Round))
            }
            PropVisualKind.ANIMAL_DUCK -> {
                drawCircle(primary, radius = u * 0.29f, center = Offset(cx, cy + u * 0.02f))
                drawOval(secondary, Offset(cx - u * 0.15f, cy + u * 0.06f), Size(u * 0.30f, u * 0.16f))
                drawCircle(TwilightInk, radius = u * 0.045f, center = Offset(cx - u * 0.11f, cy - u * 0.06f))
                drawCircle(TwilightInk, radius = u * 0.045f, center = Offset(cx + u * 0.11f, cy - u * 0.06f))
            }
            PropVisualKind.ANIMAL_OWL -> {
                drawCircle(primary, radius = u * 0.32f, center = Offset(cx, cy + u * 0.04f))
                drawCircle(Color.White, radius = u * 0.13f, center = Offset(cx - u * 0.12f, cy - u * 0.02f))
                drawCircle(Color.White, radius = u * 0.13f, center = Offset(cx + u * 0.12f, cy - u * 0.02f))
                drawCircle(TwilightInk, radius = u * 0.065f, center = Offset(cx - u * 0.12f, cy - u * 0.02f))
                drawCircle(TwilightInk, radius = u * 0.065f, center = Offset(cx + u * 0.12f, cy - u * 0.02f))
                val beak = Path().apply {
                    moveTo(cx - u * 0.07f, cy + u * 0.06f)
                    lineTo(cx + u * 0.07f, cy + u * 0.06f)
                    lineTo(cx, cy + u * 0.18f)
                    close()
                }
                drawPath(beak, secondary)
            }
            PropVisualKind.ANIMAL_BEE -> {
                drawOval(Color.White.copy(alpha = 0.85f), Offset(cx - u * 0.24f, cy - u * 0.34f), Size(u * 0.22f, u * 0.24f))
                drawOval(Color.White.copy(alpha = 0.85f), Offset(cx + u * 0.02f, cy - u * 0.34f), Size(u * 0.22f, u * 0.24f))
                drawOval(primary, Offset(cx - u * 0.32f, cy - u * 0.18f), Size(u * 0.64f, u * 0.44f))
                drawLine(TwilightInk, Offset(cx - u * 0.06f, cy - u * 0.16f), Offset(cx - u * 0.06f, cy + u * 0.24f), strokeWidth = u * 0.07f)
                drawLine(TwilightInk, Offset(cx + u * 0.12f, cy - u * 0.14f), Offset(cx + u * 0.12f, cy + u * 0.22f), strokeWidth = u * 0.07f)
                drawCircle(TwilightInk, radius = u * 0.04f, center = Offset(cx - u * 0.20f, cy - u * 0.02f))
            }
            PropVisualKind.ANIMAL_BEAR -> {
                drawCircle(primary, radius = u * 0.14f, center = Offset(cx - u * 0.24f, cy - u * 0.22f))
                drawCircle(primary, radius = u * 0.14f, center = Offset(cx + u * 0.24f, cy - u * 0.22f))
                drawCircle(primary, radius = u * 0.31f, center = Offset(cx, cy + u * 0.04f))
                drawCircle(secondary.copy(alpha = 0.65f), radius = u * 0.15f, center = Offset(cx, cy + u * 0.12f))
                drawCuteFace(cx, cy + u * 0.04f, u * 0.20f)
            }
            PropVisualKind.FRUIT_APPLE -> {
                drawCircle(primary, radius = u * 0.30f, center = Offset(cx, cy + u * 0.06f))
                drawLine(TwilightInk, Offset(cx, cy - u * 0.22f), Offset(cx + u * 0.04f, cy - u * 0.36f), strokeWidth = u * 0.05f, cap = StrokeCap.Round)
                drawOval(secondary, Offset(cx + u * 0.02f, cy - u * 0.34f), Size(u * 0.20f, u * 0.11f))
                drawCuteFace(cx, cy + u * 0.08f, u * 0.18f)
            }
            PropVisualKind.FRUIT_BANANA -> {
                val path = Path().apply {
                    moveTo(cx - u * 0.28f, cy + u * 0.14f)
                    quadraticTo(cx, cy + u * 0.42f, cx + u * 0.30f, cy - u * 0.24f)
                    quadraticTo(cx + u * 0.04f, cy + u * 0.10f, cx - u * 0.28f, cy + u * 0.14f)
                    close()
                }
                drawPath(path, primary)
                drawPath(path, secondary, style = Stroke(width = u * 0.03f))
            }
            PropVisualKind.FRUIT_BERRY -> {
                drawCircle(primary, radius = u * 0.18f, center = Offset(cx - u * 0.14f, cy + u * 0.08f))
                drawCircle(secondary, radius = u * 0.18f, center = Offset(cx + u * 0.14f, cy + u * 0.08f))
                drawCircle(primary, radius = u * 0.18f, center = Offset(cx, cy - u * 0.10f))
                drawOval(LearnGreen, Offset(cx - u * 0.10f, cy - u * 0.34f), Size(u * 0.22f, u * 0.10f))
            }
            PropVisualKind.CLOUD_BIG -> {
                drawCloudShape(cx, cy, u * 0.96f, Color.White, primary)
                drawCuteFace(cx, cy + u * 0.04f, u * 0.22f)
            }
            PropVisualKind.CLOUD_SMALL -> {
                drawCloudShape(cx, cy, u * 0.52f, Color.White, primary)
                drawCuteFace(cx, cy + u * 0.02f, u * 0.12f)
            }
            PropVisualKind.SUN_DAY -> {
                for (i in 0 until 8) {
                    val rad = (i * 45.0) * PI / 180.0
                    drawLine(
                        secondary,
                        Offset(cx + (cos(rad) * u * 0.26f).toFloat(), cy + (sin(rad) * u * 0.26f).toFloat()),
                        Offset(cx + (cos(rad) * u * 0.42f).toFloat(), cy + (sin(rad) * u * 0.42f).toFloat()),
                        strokeWidth = u * 0.06f,
                        cap = StrokeCap.Round
                    )
                }
                drawCircle(primary, radius = u * 0.25f, center = Offset(cx, cy))
                drawCuteFace(cx, cy, u * 0.16f)
            }
            PropVisualKind.MOON_NIGHT -> {
                drawCircle(primary, radius = u * 0.34f, center = Offset(cx, cy))
                drawCircle(secondary, radius = u * 0.28f, center = Offset(cx - u * 0.04f, cy))
                drawCircle(primary, radius = u * 0.22f, center = Offset(cx + u * 0.10f, cy - u * 0.05f))
                drawStarShape(Offset(cx + u * 0.18f, cy - u * 0.18f), u * 0.09f, u * 0.04f, LearnYellow)
            }
            PropVisualKind.MOOD_HAPPY -> {
                drawCircle(primary, radius = u * 0.35f, center = Offset(cx, cy))
                drawCircle(TwilightInk, radius = u * 0.05f, center = Offset(cx - u * 0.13f, cy - u * 0.08f))
                drawCircle(TwilightInk, radius = u * 0.05f, center = Offset(cx + u * 0.13f, cy - u * 0.08f))
                val smile = Path().apply {
                    moveTo(cx - u * 0.18f, cy + u * 0.06f)
                    quadraticTo(cx, cy + u * 0.26f, cx + u * 0.18f, cy + u * 0.06f)
                }
                drawPath(smile, TwilightInk, style = Stroke(u * 0.045f, cap = StrokeCap.Round))
            }
            PropVisualKind.MOOD_SLEEPY -> {
                drawCircle(primary, radius = u * 0.35f, center = Offset(cx, cy))
                // Closed sleepy eyes
                drawLine(TwilightInk, Offset(cx - u * 0.19f, cy - u * 0.04f), Offset(cx - u * 0.07f, cy - u * 0.04f), strokeWidth = u * 0.04f, cap = StrokeCap.Round)
                drawLine(TwilightInk, Offset(cx + u * 0.07f, cy - u * 0.04f), Offset(cx + u * 0.19f, cy - u * 0.04f), strokeWidth = u * 0.04f, cap = StrokeCap.Round)
                drawCircle(TwilightInk, radius = u * 0.055f, center = Offset(cx, cy + u * 0.13f))
            }
            PropVisualKind.ROUTINE_TOOTHBRUSH -> {
                rotate(-30f, pivot = Offset(cx, cy)) {
                    drawRoundRect(primary, Offset(cx - u * 0.36f, cy - u * 0.06f), Size(u * 0.72f, u * 0.13f), CornerRadius(u * 0.07f))
                    drawRoundRect(Color.White, Offset(cx + u * 0.12f, cy - u * 0.20f), Size(u * 0.22f, u * 0.15f), CornerRadius(u * 0.04f))
                    drawCircle(secondary, radius = u * 0.06f, center = Offset(cx + u * 0.22f, cy - u * 0.22f))
                }
            }
            PropVisualKind.ROUTINE_SOAP -> {
                drawRoundRect(primary, Offset(cx - u * 0.30f, cy - u * 0.18f), Size(u * 0.60f, u * 0.38f), CornerRadius(u * 0.18f))
                drawCircle(Color.White.copy(alpha = 0.8f), radius = u * 0.09f, center = Offset(cx - u * 0.22f, cy - u * 0.24f))
                drawCircle(Color.White.copy(alpha = 0.8f), radius = u * 0.06f, center = Offset(cx + u * 0.20f, cy - u * 0.28f))
                drawCuteFace(cx, cy + u * 0.02f, u * 0.16f)
            }
            PropVisualKind.ROUTINE_BOOK -> {
                drawRoundRect(primary, Offset(cx - u * 0.34f, cy - u * 0.24f), Size(u * 0.33f, u * 0.50f), CornerRadius(u * 0.06f))
                drawRoundRect(secondary, Offset(cx + u * 0.01f, cy - u * 0.24f), Size(u * 0.33f, u * 0.50f), CornerRadius(u * 0.06f))
                drawLine(Color.White, Offset(cx, cy - u * 0.22f), Offset(cx, cy + u * 0.24f), strokeWidth = u * 0.04f)
                drawStarShape(Offset(cx + u * 0.18f, cy), u * 0.11f, u * 0.05f, Color.White)
            }
            else -> {
                drawExtraPropVisual(prop.visualKind, cx, cy, u, primary, secondary, flutter)
            }
        }

        // Visual Math / Counting fix: render crisp countable pips for any prop carrying countBadge
        val badgeCount = prop.countBadge
        if (badgeCount != null && badgeCount > 0 && prop.visualKind != PropVisualKind.BUBBLE_GROUP) {
            val capped = badgeCount.coerceAtMost(10)
            val cols = if (capped <= 5) capped else (capped + 1) / 2
            val rows = if (capped <= 5) 1 else 2
            val dotR = if (rows == 1) u * 0.052f else u * 0.042f
            val spacingX = dotR * 2.5f
            val spacingY = dotR * 2.4f
            val startY = h - dotR * (rows * 2.1f) - u * 0.03f
            var idx = 0
            for (r in 0 until rows) {
                val itemsInRow = if (r == rows - 1) capped - idx else cols
                val rowStartX = cx - ((itemsInRow - 1) * spacingX) / 2f
                val py = startY + r * spacingY
                for (c in 0 until itemsInRow) {
                    val px = rowStartX + c * spacingX
                    drawCircle(Color.White, radius = dotR * 1.35f, center = Offset(px, py))
                    drawCircle(primary, radius = dotR, center = Offset(px, py))
                    idx++
                }
            }
        }
    }
}

@Composable
fun AmbientWorldParticles(
    worldId: StoryWorldId,
    celebrating: Boolean,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "ambient_particles")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(5500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Canvas(modifier = modifier) {
        val count = if (celebrating) 22 else 10
        val palette = listOf(LearnRed, LearnYellow, LearnGreen, LearnBlue, LearnPink, LearnPurple, LearnOrange)
        for (i in 0 until count) {
            val seed = (i * 0.137f) % 1f
            val xFrac = ((seed * 1.7f + sin((phase + seed) * 2.0 * PI).toFloat() * 0.05f) % 1f + 1f) % 1f
            val yFrac = if (worldId == StoryWorldId.CORAL_LAGOON || celebrating) {
                (1f - ((phase + seed) % 1f))
            } else {
                ((phase * 0.6f + seed) % 1f)
            }
            val pos = Offset(size.width * xFrac, size.height * yFrac)
            val color = if (celebrating) {
                palette[i % palette.size]
            } else {
                when (worldId) {
                    StoryWorldId.RAINBOW_MEADOW -> palette[i % palette.size].copy(alpha = 0.55f)
                    StoryWorldId.CORAL_LAGOON -> Color.White.copy(alpha = 0.55f)
                    StoryWorldId.ENCHANTED_FOREST -> LearnYellow.copy(alpha = 0.72f)
                    StoryWorldId.CLOUD_KINGDOM -> Color(0xFFFFF0A8).copy(alpha = 0.75f)
                    StoryWorldId.STAR_GALAXY -> Color(0xFFFFEC8B).copy(alpha = 0.85f)
                    StoryWorldId.DINO_VALLEY -> LearnOrange.copy(alpha = 0.60f)
                    StoryWorldId.MUSIC_TOWN -> palette[(i * 2) % palette.size].copy(alpha = 0.70f)
                    StoryWorldId.SWEET_BAKERY -> LearnPink.copy(alpha = 0.65f)
                    StoryWorldId.SUNNY_FARM -> LearnYellow.copy(alpha = 0.72f)
                    StoryWorldId.ARCTIC_ICE -> Color(0xFFE0F7FA).copy(alpha = 0.85f)
                }
            }
            if (celebrating || worldId == StoryWorldId.CLOUD_KINGDOM || worldId == StoryWorldId.STAR_GALAXY || worldId == StoryWorldId.ARCTIC_ICE) {
                drawStarShape(pos, if (celebrating) 16f else 11f, if (celebrating) 7f else 5f, color)
            } else if (worldId == StoryWorldId.CORAL_LAGOON) {
                drawCircle(color, radius = 9f + (i % 3) * 4f, center = pos, style = Stroke(width = 3f))
            } else {
                drawCircle(color, radius = 7f + (i % 3) * 3f, center = pos)
            }
        }
    }
}

private fun DrawScope.drawCuteFace(cx: Float, cy: Float, scale: Float) {
    drawCircle(TwilightInk, radius = scale * 0.18f, center = Offset(cx - scale * 0.42f, cy - scale * 0.14f))
    drawCircle(TwilightInk, radius = scale * 0.18f, center = Offset(cx + scale * 0.42f, cy - scale * 0.14f))
    val smile = Path().apply {
        moveTo(cx - scale * 0.34f, cy + scale * 0.18f)
        quadraticTo(cx, cy + scale * 0.52f, cx + scale * 0.34f, cy + scale * 0.18f)
    }
    drawPath(smile, TwilightInk, style = Stroke(width = scale * 0.14f, cap = StrokeCap.Round))
}

private fun DrawScope.drawTriangleEar(cx: Float, cy: Float, s: Float, color: Color) {
    val path = Path().apply {
        moveTo(cx - s * 0.5f, cy + s * 0.5f)
        lineTo(cx, cy - s * 0.65f)
        lineTo(cx + s * 0.5f, cy + s * 0.5f)
        close()
    }
    drawPath(path, color)
}

private fun DrawScope.drawCloudShape(cx: Float, cy: Float, scale: Float, fill: Color, border: Color) {
    drawCircle(border.copy(alpha = 0.25f), radius = scale * 0.24f, center = Offset(cx - scale * 0.20f, cy + scale * 0.05f))
    drawCircle(fill, radius = scale * 0.21f, center = Offset(cx - scale * 0.20f, cy + scale * 0.04f))
    drawCircle(fill, radius = scale * 0.25f, center = Offset(cx, cy - scale * 0.04f))
    drawCircle(fill, radius = scale * 0.20f, center = Offset(cx + scale * 0.22f, cy + scale * 0.05f))
    drawRoundRect(fill, Offset(cx - scale * 0.34f, cy + scale * 0.02f), Size(scale * 0.68f, scale * 0.23f), CornerRadius(scale * 0.12f))
}

private fun bubblePositions(count: Int, cx: Float, cy: Float, u: Float): List<Offset> = when (count) {
    1 -> listOf(Offset(cx, cy))
    2 -> listOf(Offset(cx - u * 0.18f, cy), Offset(cx + u * 0.18f, cy))
    3 -> listOf(Offset(cx, cy - u * 0.16f), Offset(cx - u * 0.19f, cy + u * 0.14f), Offset(cx + u * 0.19f, cy + u * 0.14f))
    4 -> listOf(
        Offset(cx - u * 0.17f, cy - u * 0.15f), Offset(cx + u * 0.17f, cy - u * 0.15f),
        Offset(cx - u * 0.17f, cy + u * 0.15f), Offset(cx + u * 0.17f, cy + u * 0.15f)
    )
    5 -> listOf(
        Offset(cx - u * 0.22f, cy - u * 0.16f), Offset(cx + u * 0.22f, cy - u * 0.16f),
        Offset(cx, cy),
        Offset(cx - u * 0.22f, cy + u * 0.18f), Offset(cx + u * 0.22f, cy + u * 0.18f)
    )
    6 -> listOf(
        Offset(cx - u * 0.24f, cy - u * 0.14f), Offset(cx, cy - u * 0.14f), Offset(cx + u * 0.24f, cy - u * 0.14f),
        Offset(cx - u * 0.24f, cy + u * 0.14f), Offset(cx, cy + u * 0.14f), Offset(cx + u * 0.24f, cy + u * 0.14f)
    )
    7 -> listOf(
        Offset(cx - u * 0.24f, cy - u * 0.20f), Offset(cx, cy - u * 0.22f), Offset(cx + u * 0.24f, cy - u * 0.20f),
        Offset(cx - u * 0.26f, cy + u * 0.04f), Offset(cx, cy + u * 0.04f), Offset(cx + u * 0.26f, cy + u * 0.04f),
        Offset(cx, cy + u * 0.26f)
    )
    8 -> listOf(
        Offset(cx - u * 0.27f, cy - u * 0.16f), Offset(cx - u * 0.09f, cy - u * 0.16f), Offset(cx + u * 0.09f, cy - u * 0.16f), Offset(cx + u * 0.27f, cy - u * 0.16f),
        Offset(cx - u * 0.27f, cy + u * 0.16f), Offset(cx - u * 0.09f, cy + u * 0.16f), Offset(cx + u * 0.09f, cy + u * 0.16f), Offset(cx + u * 0.27f, cy + u * 0.16f)
    )
    9 -> List(9) { idx ->
        val row = idx / 3
        val col = idx % 3
        Offset(cx + (col - 1) * u * 0.23f, cy + (row - 1) * u * 0.23f)
    }
    else -> List(10) { idx ->
        val row = idx / 4
        val col = idx % 4
        val rowOffset = if (row == 2) u * 0.11f else 0f
        Offset(cx - u * 0.30f + col * u * 0.20f + rowOffset, cy - u * 0.22f + row * u * 0.22f)
    }
}
