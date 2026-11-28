package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.model.CompanionMood
import com.example.model.StoryWorldId
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnBrown
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import com.example.ui.theme.TwilightInk
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun WorldCharacterCanvas(
    worldId: StoryWorldId,
    mood: CompanionMood = CompanionMood.IDLE,
    excitedTick: Int = 0,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "world_resident_${worldId.id}")
    val bob by infinite.animateFloat(
        initialValue = -0.025f,
        targetValue = 0.025f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "resident_bob"
    )
    val sway by infinite.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "resident_sway"
    )
    val orbit by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(5400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "resident_orbit"
    )

    var hopping by remember { mutableStateOf(false) }
    LaunchedEffect(excitedTick) {
        if (excitedTick > 0) {
            hopping = true
            delay(460)
            hopping = false
        }
    }
    val hopOffset by animateFloatAsState(
        targetValue = when {
            hopping || mood == CompanionMood.CELEBRATING -> -0.08f
            mood == CompanionMood.EXCITED -> -0.05f
            else -> 0f
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "resident_hop"
    )
    val scaleBoost by animateFloatAsState(
        targetValue = if (hopping || mood == CompanionMood.CELEBRATING) 1.07f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "resident_scale"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val u = minOf(w, h) * scaleBoost
        val cx = w * 0.5f
        val cy = h * (0.55f + bob + hopOffset)

        // Gentle backdrop halo
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(worldId.themeColor.copy(alpha = 0.25f), Color.Transparent),
                center = Offset(cx, cy),
                radius = u * 0.48f
            ),
            radius = u * 0.48f,
            center = Offset(cx, cy)
        )

        when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> drawFairyIris(cx, cy, u, sway, mood)
            StoryWorldId.CORAL_LAGOON -> drawCaptainOtto(cx, cy, u, sway, mood)
            StoryWorldId.ENCHANTED_FOREST -> drawBrambleHedgehog(cx, cy, u, sway, mood)
            StoryWorldId.CLOUD_KINGDOM -> drawWizardNimbus(cx, cy, u, sway, orbit, mood)
            StoryWorldId.STAR_GALAXY -> drawAstroCatNova(cx, cy, u, sway, orbit, mood)
            StoryWorldId.DINO_VALLEY -> drawRexyDino(cx, cy, u, sway, mood)
            StoryWorldId.MUSIC_TOWN -> drawMaestroPip(cx, cy, u, sway, mood)
            StoryWorldId.SWEET_BAKERY -> drawChefMimi(cx, cy, u, sway, mood)
            StoryWorldId.SUNNY_FARM -> drawBellaCow(cx, cy, u, sway, mood)
            StoryWorldId.ARCTIC_ICE -> drawPipPenguin(cx, cy, u, sway, mood)
        }

        if (mood == CompanionMood.CELEBRATING || hopping) {
            drawStarShape(Offset(cx - u * 0.36f, cy - u * 0.30f), u * 0.06f, u * 0.025f, LearnYellow)
            drawStarShape(Offset(cx + u * 0.36f, cy - u * 0.28f), u * 0.055f, u * 0.024f, LearnPink)
        }
    }
}

private fun DrawScope.drawResidentFace(
    cx: Float,
    ey: Float,
    eyeSpread: Float,
    eyeR: Float,
    mouthY: Float,
    mood: CompanionMood,
    blushColor: Color = BerryCoral
) {
    listOf(cx - eyeSpread, cx + eyeSpread).forEach { ex ->
        drawCircle(TwilightInk, eyeR, Offset(ex, ey))
        drawCircle(Color.White, eyeR * 0.38f, Offset(ex - eyeR * 0.28f, ey - eyeR * 0.28f))
    }
    drawOval(
        color = blushColor.copy(alpha = 0.35f),
        topLeft = Offset(cx - eyeSpread * 1.55f, ey + eyeR * 0.6f),
        size = Size(eyeR * 1.7f, eyeR * 1.0f)
    )
    drawOval(
        color = blushColor.copy(alpha = 0.35f),
        topLeft = Offset(cx + eyeSpread * 0.90f, ey + eyeR * 0.6f),
        size = Size(eyeR * 1.7f, eyeR * 1.0f)
    )

    val smileDip = when (mood) {
        CompanionMood.CELEBRATING, CompanionMood.EXCITED -> eyeR * 1.7f
        CompanionMood.GENTLE_RETRY -> eyeR * 0.6f
        CompanionMood.IDLE -> eyeR * 1.15f
    }
    if (mood == CompanionMood.EXCITED) {
        drawOval(
            color = BerryCoral,
            topLeft = Offset(cx - eyeR * 0.7f, mouthY - eyeR * 0.1f),
            size = Size(eyeR * 1.4f, eyeR * 1.1f)
        )
    } else {
        val path = Path().apply {
            moveTo(cx - eyeR * 1.1f, mouthY)
            quadraticTo(cx, mouthY + smileDip, cx + eyeR * 1.1f, mouthY)
        }
        drawPath(path, TwilightInk, style = Stroke(width = eyeR * 0.36f, cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawFairyIris(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Rainbow butterfly wings
    rotate(sway * 10f, Offset(cx - u * 0.12f, cy + u * 0.04f)) {
        drawOval(LearnPink.copy(alpha = 0.85f), Offset(cx - u * 0.42f, cy - u * 0.16f), Size(u * 0.30f, u * 0.22f))
        drawOval(LearnYellow.copy(alpha = 0.85f), Offset(cx - u * 0.36f, cy + u * 0.04f), Size(u * 0.24f, u * 0.16f))
    }
    rotate(-sway * 10f, Offset(cx + u * 0.12f, cy + u * 0.04f)) {
        drawOval(LearnTeal.copy(alpha = 0.85f), Offset(cx + u * 0.12f, cy - u * 0.16f), Size(u * 0.30f, u * 0.22f))
        drawOval(LearnPurple.copy(alpha = 0.85f), Offset(cx + u * 0.12f, cy + u * 0.04f), Size(u * 0.24f, u * 0.16f))
    }
    // Petal dress
    val dress = Path().apply {
        moveTo(cx - u * 0.10f, cy + u * 0.04f)
        lineTo(cx + u * 0.10f, cy + u * 0.04f)
        lineTo(cx + u * 0.24f, cy + u * 0.34f)
        lineTo(cx - u * 0.24f, cy + u * 0.34f)
        close()
    }
    drawPath(dress, LearnPurple)
    // Head + hair bun
    drawCircle(LearnOrange, u * 0.14f, Offset(cx, cy - u * 0.26f))
    drawCircle(Color(0xFFFFDFC4), u * 0.20f, Offset(cx, cy - u * 0.10f))
    // Flower crown
    drawCircle(LearnPink, u * 0.055f, Offset(cx - u * 0.12f, cy - u * 0.27f))
    drawCircle(LearnYellow, u * 0.055f, Offset(cx, cy - u * 0.29f))
    drawCircle(LearnTeal, u * 0.055f, Offset(cx + u * 0.12f, cy - u * 0.27f))
    drawResidentFace(cx, cy - u * 0.11f, u * 0.075f, u * 0.032f, cy - u * 0.02f, mood)
    // Magic paintbrush wand
    drawLine(LearnBrown, Offset(cx + u * 0.18f, cy + u * 0.20f), Offset(cx + u * 0.34f, cy - u * 0.08f), strokeWidth = u * 0.032f, cap = StrokeCap.Round)
    drawStarShape(Offset(cx + u * 0.35f, cy - u * 0.10f), u * 0.07f, u * 0.03f, LearnYellow)
}

private fun DrawScope.drawCaptainOtto(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Octopus tentacles
    val tentacleXs = listOf(-0.24f, -0.11f, 0.0f, 0.11f, 0.24f)
    tentacleXs.forEachIndexed { idx, dx ->
        val wave = sin((sway + idx * 0.6f) * PI).toFloat() * u * 0.025f
        drawRoundRect(
            color = LearnPurple,
            topLeft = Offset(cx + u * dx - u * 0.05f, cy + u * 0.12f + wave),
            size = Size(u * 0.10f, u * 0.22f),
            cornerRadius = CornerRadius(u * 0.05f, u * 0.05f)
        )
    }
    // Round Octopus Head
    drawCircle(Color(0xFF7B5CFF), u * 0.24f, Offset(cx, cy - u * 0.02f))
    // Sailor Captain Hat
    drawRoundRect(
        color = Color.White,
        topLeft = Offset(cx - u * 0.19f, cy - u * 0.36f),
        size = Size(u * 0.38f, u * 0.16f),
        cornerRadius = CornerRadius(u * 0.08f, u * 0.08f)
    )
    drawRoundRect(
        color = LearnBlue,
        topLeft = Offset(cx - u * 0.22f, cy - u * 0.23f),
        size = Size(u * 0.44f, u * 0.06f),
        cornerRadius = CornerRadius(u * 0.03f, u * 0.03f)
    )
    drawCircle(LearnYellow, u * 0.04f, Offset(cx, cy - u * 0.29f))
    drawResidentFace(cx, cy - u * 0.05f, u * 0.085f, u * 0.034f, cy + u * 0.06f, mood, LearnPink)
    // Golden Spyglass
    rotate(-20f + sway * 5f, Offset(cx + u * 0.22f, cy + u * 0.10f)) {
        drawRoundRect(LearnYellow, Offset(cx + u * 0.14f, cy + u * 0.05f), Size(u * 0.24f, u * 0.075f), CornerRadius(u * 0.03f, u * 0.03f))
        drawCircle(LearnTeal, u * 0.035f, Offset(cx + u * 0.37f, cy + u * 0.088f))
    }
}

private fun DrawScope.drawBrambleHedgehog(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Spiky cozy quill halo behind
    for (i in -3..3) {
        val deg = i * 24f + sway * 3f
        rotate(deg, Offset(cx, cy + u * 0.02f)) {
            drawOval(
                color = Color(0xFF7B4E2D),
                topLeft = Offset(cx - u * 0.07f, cy - u * 0.34f),
                size = Size(u * 0.14f, u * 0.30f)
            )
        }
    }
    // Plump tan body + face
    drawOval(Color(0xFFF3C68F), Offset(cx - u * 0.23f, cy - u * 0.14f), Size(u * 0.46f, u * 0.42f))
    // Forest Ranger green leaf scarf
    drawRoundRect(LearnGreen, Offset(cx - u * 0.18f, cy + u * 0.13f), Size(u * 0.36f, u * 0.08f), CornerRadius(u * 0.04f, u * 0.04f))
    // Ranger Beret
    drawOval(LearnGreen, Offset(cx - u * 0.18f, cy - u * 0.28f), Size(u * 0.34f, u * 0.14f))
    drawCircle(LearnYellow, u * 0.035f, Offset(cx + u * 0.08f, cy - u * 0.25f))
    // Cute nose & face
    drawResidentFace(cx, cy - u * 0.02f, u * 0.08f, u * 0.032f, cy + u * 0.08f, mood)
    drawCircle(TwilightInk, u * 0.032f, Offset(cx, cy + u * 0.03f))
    // Acorn in paw
    drawOval(Color(0xFFC68346), Offset(cx + u * 0.18f, cy + u * 0.14f), Size(u * 0.12f, u * 0.14f))
    drawOval(Color(0xFF6B3E1E), Offset(cx + u * 0.17f, cy + u * 0.12f), Size(u * 0.14f, u * 0.06f))
}

private fun DrawScope.drawWizardNimbus(cx: Float, cy: Float, u: Float, sway: Float, orbit: Float, mood: CompanionMood) {
    // Fluffy Cloud Body
    drawCircle(Color.White, u * 0.18f, Offset(cx - u * 0.14f, cy + u * 0.08f))
    drawCircle(Color.White, u * 0.18f, Offset(cx + u * 0.14f, cy + u * 0.08f))
    drawCircle(Color.White, u * 0.22f, Offset(cx, cy + u * 0.02f))
    drawCircle(Color(0xFFEDF6FF), u * 0.16f, Offset(cx, cy + u * 0.14f))
    // Wizard Starry Hat
    val hat = Path().apply {
        moveTo(cx - u * 0.20f, cy - u * 0.12f)
        lineTo(cx + sway * u * 0.03f, cy - u * 0.42f)
        lineTo(cx + u * 0.20f, cy - u * 0.12f)
        close()
    }
    drawPath(hat, LearnPurple)
    drawOval(LearnPurple, Offset(cx - u * 0.25f, cy - u * 0.15f), Size(u * 0.50f, u * 0.08f))
    drawStarShape(Offset(cx, cy - u * 0.24f), u * 0.055f, u * 0.025f, LearnYellow)
    drawResidentFace(cx, cy - u * 0.01f, u * 0.078f, u * 0.032f, cy + u * 0.08f, mood)
    // Orbiting moon/star
    val rad = orbit * PI / 180.0
    drawStarShape(
        Offset(cx + (cos(rad) * u * 0.34).toFloat(), cy - u * 0.14f + (sin(rad) * u * 0.08).toFloat()),
        u * 0.05f, u * 0.022f, LearnYellow
    )
}

private fun DrawScope.drawAstroCatNova(cx: Float, cy: Float, u: Float, sway: Float, orbit: Float, mood: CompanionMood) {
    // Space suit body
    drawRoundRect(Color.White, Offset(cx - u * 0.18f, cy + u * 0.06f), Size(u * 0.36f, u * 0.26f), CornerRadius(u * 0.12f, u * 0.12f))
    drawRoundRect(LearnTeal, Offset(cx - u * 0.10f, cy + u * 0.14f), Size(u * 0.20f, u * 0.08f), CornerRadius(u * 0.03f, u * 0.03f))
    // Cat ears
    val lEar = Path().apply {
        moveTo(cx - u * 0.18f, cy - u * 0.14f)
        lineTo(cx - u * 0.14f, cy - u * 0.33f)
        lineTo(cx - u * 0.03f, cy - u * 0.22f)
        close()
    }
    val rEar = Path().apply {
        moveTo(cx + u * 0.18f, cy - u * 0.14f)
        lineTo(cx + u * 0.14f, cy - u * 0.33f)
        lineTo(cx + u * 0.03f, cy - u * 0.22f)
        close()
    }
    drawPath(lEar, LearnOrange)
    drawPath(rEar, LearnOrange)
    // Cat head
    drawCircle(Color(0xFFFFB74D), u * 0.19f, Offset(cx, cy - u * 0.08f))
    // Glass space helmet bubble
    drawCircle(LearnBlue.copy(alpha = 0.22f), u * 0.26f, Offset(cx, cy - u * 0.08f))
    drawCircle(Color.White.copy(alpha = 0.85f), u * 0.26f, Offset(cx, cy - u * 0.08f), style = Stroke(width = u * 0.025f))
    drawResidentFace(cx, cy - u * 0.09f, u * 0.072f, u * 0.030f, cy - u * 0.01f, mood)
    // Orbiting mini planet
    val rad = orbit * PI / 180.0
    drawCircle(LearnYellow, u * 0.042f, Offset(cx + (cos(rad) * u * 0.34).toFloat(), cy + (sin(rad) * u * 0.16).toFloat()))
}

private fun DrawScope.drawRexyDino(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Dino tail
    rotate(sway * 8f, Offset(cx - u * 0.14f, cy + u * 0.18f)) {
        val tail = Path().apply {
            moveTo(cx - u * 0.12f, cy + u * 0.12f)
            lineTo(cx - u * 0.38f, cy + u * 0.20f)
            lineTo(cx - u * 0.10f, cy + u * 0.28f)
            close()
        }
        drawPath(tail, LearnGreen)
    }
    // Back spikes
    listOf(-0.25f, -0.15f, -0.05f).forEach { dy ->
        drawCircle(LearnOrange, u * 0.045f, Offset(cx - u * 0.18f, cy + u * dy))
    }
    // Chubby dino body + belly
    drawOval(LearnGreen, Offset(cx - u * 0.20f, cy + u * 0.02f), Size(u * 0.40f, u * 0.32f))
    drawOval(Color(0xFFFFE082), Offset(cx - u * 0.11f, cy + u * 0.08f), Size(u * 0.24f, u * 0.22f))
    // Big friendly dino head
    drawOval(LearnGreen, Offset(cx - u * 0.18f, cy - u * 0.30f), Size(u * 0.40f, u * 0.30f))
    // Explorer bandana
    drawRoundRect(BerryCoral, Offset(cx - u * 0.16f, cy - u * 0.02f), Size(u * 0.32f, u * 0.07f), CornerRadius(u * 0.03f, u * 0.03f))
    drawResidentFace(cx + u * 0.02f, cy - u * 0.17f, u * 0.078f, u * 0.032f, cy - u * 0.08f, mood)
}

private fun DrawScope.drawMaestroPip(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Musical bluebird body
    drawOval(LearnBlue, Offset(cx - u * 0.21f, cy - u * 0.18f), Size(u * 0.42f, u * 0.48f))
    drawOval(Color(0xFFD7F2FF), Offset(cx - u * 0.13f, cy + u * 0.02f), Size(u * 0.26f, u * 0.24f))
    // Conductor Top Hat
    drawRect(TwilightInk, Offset(cx - u * 0.13f, cy - u * 0.40f), Size(u * 0.26f, u * 0.20f))
    drawRoundRect(TwilightInk, Offset(cx - u * 0.20f, cy - u * 0.23f), Size(u * 0.40f, u * 0.055f), CornerRadius(u * 0.03f, u * 0.03f))
    drawRect(LearnRed, Offset(cx - u * 0.13f, cy - u * 0.26f), Size(u * 0.26f, u * 0.035f))
    // Bow tie
    drawCircle(LearnRed, u * 0.045f, Offset(cx - u * 0.05f, cy + u * 0.04f))
    drawCircle(LearnRed, u * 0.045f, Offset(cx + u * 0.05f, cy + u * 0.04f))
    drawCircle(LearnYellow, u * 0.024f, Offset(cx, cy + u * 0.04f))
    // Eyes & little golden beak
    drawResidentFace(cx, cy - u * 0.09f, u * 0.078f, u * 0.031f, cy - u * 0.01f, mood)
    val beak = Path().apply {
        moveTo(cx - u * 0.045f, cy - u * 0.05f)
        lineTo(cx + u * 0.045f, cy - u * 0.05f)
        lineTo(cx, cy + u * 0.015f)
        close()
    }
    drawPath(beak, LearnOrange)
    // Conducting baton
    rotate(sway * 18f, Offset(cx + u * 0.18f, cy + u * 0.12f)) {
        drawLine(Color.White, Offset(cx + u * 0.18f, cy + u * 0.12f), Offset(cx + u * 0.38f, cy - u * 0.12f), strokeWidth = u * 0.024f, cap = StrokeCap.Round)
        drawCircle(LearnYellow, u * 0.035f, Offset(cx + u * 0.38f, cy - u * 0.12f))
    }
}

private fun DrawScope.drawChefMimi(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Bunny ears poking out beside chef hat
    drawOval(Color(0xFFFFE5EE), Offset(cx - u * 0.20f, cy - u * 0.38f), Size(u * 0.11f, u * 0.24f))
    drawOval(Color(0xFFFFE5EE), Offset(cx + u * 0.09f, cy - u * 0.38f), Size(u * 0.11f, u * 0.24f))
    // Chef Toque Hat
    drawCircle(Color.White, u * 0.14f, Offset(cx - u * 0.07f, cy - u * 0.30f))
    drawCircle(Color.White, u * 0.14f, Offset(cx + u * 0.07f, cy - u * 0.30f))
    drawCircle(Color.White, u * 0.15f, Offset(cx, cy - u * 0.34f))
    drawRoundRect(LearnPink, Offset(cx - u * 0.15f, cy - u * 0.22f), Size(u * 0.30f, u * 0.07f), CornerRadius(u * 0.03f, u * 0.03f))
    // Bunny body & pink bakery apron
    drawOval(Color(0xFFFFF5F8), Offset(cx - u * 0.19f, cy + u * 0.02f), Size(u * 0.38f, u * 0.30f))
    drawRoundRect(LearnPink, Offset(cx - u * 0.13f, cy + u * 0.08f), Size(u * 0.26f, u * 0.22f), CornerRadius(u * 0.07f, u * 0.07f))
    // Bunny head
    drawCircle(Color(0xFFFFF5F8), u * 0.19f, Offset(cx, cy - u * 0.06f))
    drawResidentFace(cx, cy - u * 0.08f, u * 0.074f, u * 0.030f, cy + u * 0.01f, mood)
    drawCircle(BerryCoral, u * 0.028f, Offset(cx, cy - u * 0.03f))
    // Whisk / Cupcake
    rotate(sway * 10f, Offset(cx + u * 0.22f, cy + u * 0.14f)) {
        drawLine(LearnBrown, Offset(cx + u * 0.20f, cy + u * 0.22f), Offset(cx + u * 0.30f, cy + u * 0.02f), strokeWidth = u * 0.028f, cap = StrokeCap.Round)
        drawCircle(LearnYellow, u * 0.06f, Offset(cx + u * 0.31f, cy - u * 0.01f), style = Stroke(width = u * 0.02f))
    }
}

private fun DrawScope.drawBellaCow(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Ears
    drawOval(Color.White, Offset(cx - u * 0.30f, cy - u * 0.20f), Size(u * 0.14f, u * 0.09f))
    drawOval(Color.White, Offset(cx + u * 0.16f, cy - u * 0.20f), Size(u * 0.14f, u * 0.09f))
    // Golden straw farm hat
    drawOval(LearnYellow, Offset(cx - u * 0.25f, cy - u * 0.32f), Size(u * 0.50f, u * 0.11f))
    drawRoundRect(LearnOrange, Offset(cx - u * 0.14f, cy - u * 0.41f), Size(u * 0.28f, u * 0.13f), CornerRadius(u * 0.05f, u * 0.05f))
    // Chubby spotted body
    drawOval(Color.White, Offset(cx - u * 0.20f, cy + u * 0.02f), Size(u * 0.40f, u * 0.30f))
    drawCircle(TwilightInk, u * 0.075f, Offset(cx - u * 0.08f, cy + u * 0.14f))
    drawCircle(TwilightInk, u * 0.055f, Offset(cx + u * 0.10f, cy + u * 0.22f))
    // Golden cowbell on neck
    drawRoundRect(LearnRed, Offset(cx - u * 0.13f, cy + u * 0.05f), Size(u * 0.26f, u * 0.055f), CornerRadius(u * 0.03f, u * 0.03f))
    drawCircle(LearnYellow, u * 0.045f, Offset(cx, cy + u * 0.12f))
    // Head + pink snout
    drawCircle(Color.White, u * 0.20f, Offset(cx, cy - u * 0.09f))
    drawCircle(TwilightInk, u * 0.065f, Offset(cx - u * 0.11f, cy - u * 0.20f))
    drawOval(LearnPink.copy(alpha = 0.78f), Offset(cx - u * 0.13f, cy - u * 0.06f), Size(u * 0.26f, u * 0.14f))
    drawResidentFace(cx, cy - u * 0.12f, u * 0.075f, u * 0.030f, cy - u * 0.01f, mood)
}

private fun DrawScope.drawPipPenguin(cx: Float, cy: Float, u: Float, sway: Float, mood: CompanionMood) {
    // Flippers flapping cheerfully
    rotate(16f + sway * 12f, Offset(cx - u * 0.18f, cy + u * 0.04f)) {
        drawOval(Color(0xFF1F3B66), Offset(cx - u * 0.32f, cy - u * 0.02f), Size(u * 0.16f, u * 0.26f))
    }
    rotate(-16f - sway * 12f, Offset(cx + u * 0.18f, cy + u * 0.04f)) {
        drawOval(Color(0xFF1F3B66), Offset(cx + u * 0.16f, cy - u * 0.02f), Size(u * 0.16f, u * 0.26f))
    }
    // Orange feet
    drawOval(LearnOrange, Offset(cx - u * 0.16f, cy + u * 0.26f), Size(u * 0.13f, u * 0.08f))
    drawOval(LearnOrange, Offset(cx + u * 0.03f, cy + u * 0.26f), Size(u * 0.13f, u * 0.08f))
    // Round navy body & snowy white belly
    drawOval(Color(0xFF1F3B66), Offset(cx - u * 0.21f, cy - u * 0.26f), Size(u * 0.42f, u * 0.56f))
    drawOval(Color.White, Offset(cx - u * 0.15f, cy - u * 0.14f), Size(u * 0.30f, u * 0.40f))
    // Cozy winter beanie
    drawArc(LearnTeal, 180f, 180f, true, Offset(cx - u * 0.17f, cy - u * 0.38f), Size(u * 0.34f, u * 0.22f))
    drawCircle(Color.White, u * 0.055f, Offset(cx, cy - u * 0.39f))
    // Warm red scarf
    drawRoundRect(BerryCoral, Offset(cx - u * 0.16f, cy + u * 0.01f), Size(u * 0.32f, u * 0.07f), CornerRadius(u * 0.035f, u * 0.035f))
    // Face + golden beak
    drawResidentFace(cx, cy - u * 0.12f, u * 0.072f, u * 0.030f, cy - u * 0.04f, mood)
    val beak = Path().apply {
        moveTo(cx - u * 0.05f, cy - u * 0.09f)
        lineTo(cx + u * 0.05f, cy - u * 0.09f)
        lineTo(cx, cy - u * 0.02f)
        close()
    }
    drawPath(beak, LearnOrange)
}
