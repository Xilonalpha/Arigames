package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.model.StoryWorldId
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun WorldBackdrop(
    worldId: StoryWorldId,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val resId = worldId.backdropRes
    if (resId != null) {
        Image(
            painter = painterResource(id = resId),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
    } else {
        AnimatedWorldBackdropCanvas(
            worldId = worldId,
            modifier = modifier
        )
    }
}

@Composable
private fun AnimatedWorldBackdropCanvas(
    worldId: StoryWorldId,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "world_backdrop")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(7000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "bg_phase"
    )
    val sway by infinite.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bg_sway"
    )

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (worldId) {
                StoryWorldId.STAR_GALAXY -> drawStarGalaxyBackdrop(phase, sway)
                StoryWorldId.DINO_VALLEY -> drawDinoValleyBackdrop(phase, sway)
                StoryWorldId.MUSIC_TOWN -> drawMusicTownBackdrop(phase, sway)
                StoryWorldId.SWEET_BAKERY -> drawSweetBakeryBackdrop(phase, sway)
                StoryWorldId.SUNNY_FARM -> drawSunnyFarmBackdrop(phase, sway)
                StoryWorldId.ARCTIC_ICE -> drawArcticIceBackdrop(phase, sway)
                else -> Unit
            }
        }
    }
}

private fun DrawScope.drawStarGalaxyBackdrop(phase: Float, sway: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFF140D36), Color(0xFF2D1966), Color(0xFF562994))
        )
    )
    // Nebula glow
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(LearnPink.copy(alpha = 0.25f), Color.Transparent),
            center = Offset(w * 0.28f, h * 0.35f),
            radius = w * 0.45f
        ),
        radius = w * 0.45f,
        center = Offset(w * 0.28f, h * 0.35f)
    )
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(LearnTeal.copy(alpha = 0.22f), Color.Transparent),
            center = Offset(w * 0.78f, h * 0.65f),
            radius = w * 0.40f
        ),
        radius = w * 0.40f,
        center = Offset(w * 0.78f, h * 0.65f)
    )
    // Twinkling stars
    for (i in 0 until 24) {
        val sx = w * (((i * 0.173f + 0.05f) % 0.92f) + 0.04f)
        val sy = h * (((i * 0.237f + 0.06f) % 0.85f) + 0.05f)
        val twinkle = 0.5f + 0.5f * sin((phase * 2.0 * PI) + i).toFloat()
        drawStarShape(Offset(sx, sy), 5f + (i % 3) * 3.5f * twinkle, 2.5f + (i % 2) * 1.5f, LearnYellow.copy(alpha = 0.4f + 0.55f * twinkle))
    }
    // Giant ringed planet in corner
    val px = w * 0.78f
    val py = h * (0.28f + sway * 0.015f)
    val pr = minOf(w, h) * 0.14f
    drawCircle(
        brush = Brush.radialGradient(listOf(Color(0xFFFFB75E), Color(0xFFFF6E8B))),
        radius = pr,
        center = Offset(px, py)
    )
    drawOval(
        color = Color(0xFFFFEA9F).copy(alpha = 0.75f),
        topLeft = Offset(px - pr * 1.6f, py - pr * 0.28f),
        size = Size(pr * 3.2f, pr * 0.56f),
        style = Stroke(width = pr * 0.16f)
    )
    // Friendly glowing moon
    drawCircle(Color(0xFFFFF4C2), radius = minOf(w, h) * 0.08f, center = Offset(w * 0.20f, h * 0.24f))
}

private fun DrawScope.drawDinoValleyBackdrop(phase: Float, sway: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFFFFDF8E), Color(0xFFFFB37B), Color(0xFF91E5A9))
        )
    )
    // Warm prehistoric sun
    drawCircle(Color(0xFFFFE566).copy(alpha = 0.4f), radius = minOf(w, h) * 0.19f, center = Offset(w * 0.20f, h * 0.22f))
    drawCircle(Color(0xFFFFCC29), radius = minOf(w, h) * 0.12f, center = Offset(w * 0.20f, h * 0.22f))

    // Friendly Volcano in background
    val vx = w * 0.75f
    val volcanoPath = Path().apply {
        moveTo(vx - w * 0.24f, h * 0.76f)
        lineTo(vx - w * 0.06f, h * 0.36f)
        lineTo(vx + w * 0.06f, h * 0.36f)
        lineTo(vx + w * 0.24f, h * 0.76f)
        close()
    }
    drawPath(volcanoPath, Color(0xFF8C5343))
    // Lava crown & puffy hearts/smoke
    drawOval(LearnOrange, Offset(vx - w * 0.06f, h * 0.34f), Size(w * 0.12f, h * 0.04f))
    for (i in 0..2) {
        val puffY = h * (0.28f - i * 0.06f - (phase * 0.05f))
        drawCircle(Color.White.copy(alpha = 0.55f - i * 0.12f), radius = minOf(w, h) * (0.045f + i * 0.015f), center = Offset(vx + sway * 10f, puffY))
    }

    // Rolling lush emerald hills
    drawOval(Color(0xFF49C774), Offset(-w * 0.15f, h * 0.62f), Size(w * 0.75f, h * 0.55f))
    drawOval(Color(0xFF2FA85E), Offset(w * 0.35f, h * 0.66f), Size(w * 0.80f, h * 0.52f))

    // Fluffy clouds
    drawSimpleCloud(w * 0.45f + sway * 12f, h * 0.18f, minOf(w, h) * 0.14f)
}

private fun DrawScope.drawMusicTownBackdrop(phase: Float, sway: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFF77C9FF), Color(0xFFB799FF), Color(0xFFFFD3E6))
        )
    )
    // Giant rainbow arc across town
    val rainbow = listOf(LearnRed, LearnOrange, LearnYellow, LearnGreen, LearnBlue, LearnPurple)
    val arcSize = minOf(w, h) * 0.95f
    rainbow.forEachIndexed { idx, c ->
        val inset = idx * (arcSize * 0.032f)
        drawArc(
            color = c.copy(alpha = 0.45f),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.5f - arcSize / 2f + inset, h * 0.15f + inset),
            size = Size(arcSize - inset * 2f, arcSize - inset * 2f),
            style = Stroke(width = arcSize * 0.034f)
        )
    }
    // Cute colorful musical cottages at bottom
    val houseColors = listOf(LearnPink, LearnYellow, LearnTeal, LearnOrange)
    houseColors.forEachIndexed { idx, c ->
        val hx = w * (0.12f + idx * 0.25f)
        val hw = w * 0.16f
        val hh = h * 0.22f
        val hy = h * 0.72f
        drawRoundRect(c, Offset(hx - hw / 2f, hy), Size(hw, hh), CornerRadius(14f, 14f))
        val roof = Path().apply {
            moveTo(hx - hw * 0.62f, hy)
            lineTo(hx, hy - hh * 0.48f)
            lineTo(hx + hw * 0.62f, hy)
            close()
        }
        drawPath(roof, LearnPurple)
        drawCircle(Color.White, radius = hw * 0.16f, center = Offset(hx, hy + hh * 0.36f))
    }
    // Floating musical dots
    for (i in 0 until 8) {
        val nx = w * (0.1f + i * 0.11f)
        val ny = h * (0.25f + 0.12f * sin(phase * 2.0 * PI + i).toFloat() + sway * 0.02f)
        drawCircle(houseColors[i % houseColors.size].copy(alpha = 0.75f), radius = 10f, center = Offset(nx, ny))
    }
}

private fun DrawScope.drawSweetBakeryBackdrop(phase: Float, sway: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFFFFE5F0), Color(0xFFFFC1D9), Color(0xFFFFD8A8))
        )
    )
    // Candy stripes awning at top
    val stripeCount = 10
    val sw = w / stripeCount
    for (i in 0 until stripeCount) {
        drawRoundRect(
            color = if (i % 2 == 0) Color(0xFFFF6B9D) else Color.White.copy(alpha = 0.9f),
            topLeft = Offset(i * sw, -12f),
            size = Size(sw + 2f, h * 0.14f),
            cornerRadius = CornerRadius(sw * 0.4f, sw * 0.4f)
        )
    }
    // Frosted hills & giant lollipop trees
    drawOval(Color(0xFFFFF2F7), Offset(-w * 0.10f, h * 0.68f), Size(w * 0.70f, h * 0.45f))
    drawOval(Color(0xFFFFE0EC), Offset(w * 0.38f, h * 0.66f), Size(w * 0.75f, h * 0.48f))

    val lolliColors = listOf(LearnPink, LearnTeal, LearnYellow)
    lolliColors.forEachIndexed { idx, c ->
        val lx = w * (0.16f + idx * 0.34f) + sway * 6f
        val ly = h * 0.56f
        drawLine(Color.White, Offset(lx, ly), Offset(lx, h * 0.78f), strokeWidth = 10f, cap = StrokeCap.Round)
        drawCircle(c, radius = minOf(w, h) * 0.075f, center = Offset(lx, ly))
        drawCircle(Color.White.copy(alpha = 0.6f), radius = minOf(w, h) * 0.03f, center = Offset(lx - 6f, ly - 6f))
    }
    // Sprinkles floating
    val sprinkles = listOf(LearnRed, LearnBlue, LearnGreen, LearnOrange, LearnPurple)
    for (i in 0 until 12) {
        val sx = w * ((i * 0.19f + 0.08f) % 0.9f)
        val sy = h * (((i * 0.27f + phase * 0.35f) % 0.75f) + 0.15f)
        drawRoundRect(sprinkles[i % sprinkles.size].copy(alpha = 0.65f), Offset(sx, sy), Size(14f, 7f), CornerRadius(4f, 4f))
    }
}

private fun DrawScope.drawSunnyFarmBackdrop(phase: Float, sway: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFF8BE0FF), Color(0xFFFFEFA8), Color(0xFF9BE68B))
        )
    )
    // Radiant morning sun
    drawCircle(Color(0xFFFFD54F).copy(alpha = 0.45f), radius = minOf(w, h) * 0.18f, center = Offset(w * 0.80f, h * 0.22f))
    drawCircle(LearnYellow, radius = minOf(w, h) * 0.11f, center = Offset(w * 0.80f, h * 0.22f))
    drawSimpleCloud(w * 0.28f + sway * 10f, h * 0.20f, minOf(w, h) * 0.13f)

    // Lush rolling meadow pastures
    drawOval(Color(0xFF6DD47E), Offset(-w * 0.10f, h * 0.62f), Size(w * 0.72f, h * 0.50f))
    drawOval(Color(0xFF47B866), Offset(w * 0.36f, h * 0.65f), Size(w * 0.78f, h * 0.48f))

    // Cute distant red barn on left hill
    val bx = w * 0.22f
    val by = h * 0.54f
    val bw = minOf(w, h) * 0.22f
    val bh = bw * 0.72f
    drawRoundRect(LearnRed, Offset(bx - bw / 2f, by), Size(bw, bh), CornerRadius(8f, 8f))
    val roof = Path().apply {
        moveTo(bx - bw * 0.60f, by)
        lineTo(bx, by - bh * 0.65f)
        lineTo(bx + bw * 0.60f, by)
        close()
    }
    drawPath(roof, Color(0xFF9E2B25))
    drawRect(Color.White, Offset(bx - bw * 0.18f, by + bh * 0.35f), Size(bw * 0.36f, bh * 0.65f))

    // Wooden fence rails
    val fy = h * 0.82f
    drawLine(Color(0xFFD69F5C), Offset(0f, fy), Offset(w, fy), strokeWidth = 8f)
    drawLine(Color(0xFFD69F5C), Offset(0f, fy + 16f), Offset(w, fy + 16f), strokeWidth = 6f)
}

private fun DrawScope.drawArcticIceBackdrop(phase: Float, sway: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFF1B3A70), Color(0xFF398CE0), Color(0xFFBDF2FF))
        )
    )
    // Shimmering Aurora Borealis ribbon
    val aurora = Path().apply {
        moveTo(0f, h * 0.26f)
        quadraticTo(w * 0.28f, h * (0.14f + sway * 0.03f), w * 0.54f, h * 0.25f)
        quadraticTo(w * 0.80f, h * (0.35f - sway * 0.03f), w, h * 0.18f)
    }
    drawPath(aurora, LearnTeal.copy(alpha = 0.42f), style = Stroke(width = minOf(w, h) * 0.11f, cap = StrokeCap.Round))
    drawPath(aurora, Color(0xFF98FFCB).copy(alpha = 0.28f), style = Stroke(width = minOf(w, h) * 0.05f, cap = StrokeCap.Round))

    // Snowy ice peaks
    val leftPeak = Path().apply {
        moveTo(-w * 0.05f, h * 0.74f)
        lineTo(w * 0.22f, h * 0.42f)
        lineTo(w * 0.50f, h * 0.74f)
        close()
    }
    val rightPeak = Path().apply {
        moveTo(w * 0.45f, h * 0.76f)
        lineTo(w * 0.76f, h * 0.38f)
        lineTo(w * 1.05f, h * 0.76f)
        close()
    }
    drawPath(leftPeak, Color(0xFFDDF7FF))
    drawPath(rightPeak, Color(0xFFC4EEFF))

    // Soft snow hills & drifting snowflakes
    drawOval(Color.White.copy(alpha = 0.94f), Offset(-w * 0.12f, h * 0.68f), Size(w * 0.76f, h * 0.46f))
    drawOval(Color(0xFFE6FAFF), Offset(w * 0.36f, h * 0.70f), Size(w * 0.76f, h * 0.45f))
    for (i in 0 until 14) {
        val sx = w * (((i * 0.17f + 0.05f) % 0.92f) + 0.04f)
        val sy = h * (((i * 0.23f + phase * 0.45f) % 0.80f) + 0.05f)
        drawCircle(Color.White.copy(alpha = 0.75f), radius = 4f + (i % 3) * 2.5f, center = Offset(sx, sy))
    }
}

private fun DrawScope.drawSimpleCloud(cx: Float, cy: Float, r: Float) {
    val c = Color.White.copy(alpha = 0.85f)
    drawCircle(c, r * 0.65f, Offset(cx - r * 0.5f, cy + r * 0.1f))
    drawCircle(c, r * 0.80f, Offset(cx, cy - r * 0.1f))
    drawCircle(c, r * 0.60f, Offset(cx + r * 0.55f, cy + r * 0.12f))
}
