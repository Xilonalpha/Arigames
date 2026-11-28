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
import com.example.model.CompanionAccessory
import com.example.model.CompanionAura
import com.example.model.CompanionColor
import com.example.model.CompanionMood
import com.example.model.CompanionSpecies
import com.example.model.EvolutionStage
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnYellow
import com.example.ui.theme.TwilightInk
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CompanionCanvas(
    species: CompanionSpecies,
    color: CompanionColor,
    accessory: CompanionAccessory,
    aura: CompanionAura,
    evolutionStage: EvolutionStage,
    excitedTick: Int = 0,
    mood: CompanionMood = CompanionMood.IDLE,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "companion_idle")
    val bob by infinite.animateFloat(
        initialValue = -0.025f,
        targetValue = 0.025f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bob"
    )
    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(6500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbit"
    )
    val wingFlap by infinite.animateFloat(
        initialValue = -10f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wing"
    )

    var isHopping by remember { mutableStateOf(false) }
    LaunchedEffect(excitedTick) {
        if (excitedTick > 0) {
            isHopping = true
            delay(460)
            isHopping = false
        }
    }
    val hopOffset by animateFloatAsState(
        targetValue = when {
            isHopping || mood == CompanionMood.CELEBRATING -> -0.10f
            mood == CompanionMood.EXCITED -> -0.06f
            else -> 0f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "hop"
    )
    val scaleBoost by animateFloatAsState(
        targetValue = if (isHopping || mood == CompanionMood.CELEBRATING) 1.07f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val unit = minOf(w, h) * scaleBoost
        val cx = w * 0.5f
        val cy = h * (0.56f + bob + hopOffset)

        // 1. Background magic aura (grows richer with evolution!)
        drawCompanionAura(cx, cy, unit, aura, evolutionStage, orbitAngle)

        // 2. Evolution Stage 3 & 4 Fairy/Guardian Wings behind body
        if (evolutionStage.stageIndex >= EvolutionStage.COLOR_MAGE.stageIndex) {
            drawEvolutionWings(cx, cy, unit, color, evolutionStage, wingFlap)
        }

        // 3. Soft shadow underneath
        drawOval(
            color = TwilightInk.copy(alpha = 0.14f),
            topLeft = Offset(cx - unit * 0.24f, h * 0.85f),
            size = Size(unit * 0.48f, unit * 0.08f)
        )

        // 4. Tail for Fox & Dragon
        if (species == CompanionSpecies.STAR_FOX || species == CompanionSpecies.RAINBOW_DRAGON) {
            drawTail(cx, cy, unit, species, color, wingFlap)
        }

        // 5. Plump body & belly
        val bodyW = unit * 0.46f
        val bodyH = unit * 0.36f
        drawOval(
            color = color.primary,
            topLeft = Offset(cx - bodyW / 2f, cy + unit * 0.04f),
            size = Size(bodyW, bodyH)
        )
        drawOval(
            color = color.belly,
            topLeft = Offset(cx - bodyW * 0.32f, cy + unit * 0.11f),
            size = Size(bodyW * 0.64f, bodyH * 0.68f)
        )

        // Evolution Stage 2+ Explorer Bow / Magic Medallion on chest
        if (evolutionStage.stageIndex >= EvolutionStage.EXPLORER.stageIndex) {
            drawStarShape(
                center = Offset(cx, cy + unit * 0.16f),
                outerRadius = unit * 0.055f,
                innerRadius = unit * 0.026f,
                color = LearnYellow
            )
        }

        // Little cute paws
        drawCircle(color = color.primary, radius = unit * 0.068f, center = Offset(cx - unit * 0.14f, cy + unit * 0.34f))
        drawCircle(color = color.primary, radius = unit * 0.068f, center = Offset(cx + unit * 0.14f, cy + unit * 0.34f))
        drawCircle(color = color.belly, radius = unit * 0.036f, center = Offset(cx - unit * 0.14f, cy + unit * 0.35f))
        drawCircle(color = color.belly, radius = unit * 0.036f, center = Offset(cx + unit * 0.14f, cy + unit * 0.35f))

        // 6. Species-specific ears/horns
        val headY = cy - unit * 0.08f
        val headR = unit * 0.25f
        drawSpeciesEars(cx, headY, headR, species, color)

        // 7. Big expressive head
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(color.primary.copy(alpha = 0.92f), color.primary),
                center = Offset(cx - headR * 0.25f, headY - headR * 0.25f),
                radius = headR * 1.4f
            ),
            radius = headR,
            center = Offset(cx, headY)
        )

        // Cheek fluff / Owl face disc
        if (species == CompanionSpecies.MAGIC_OWL) {
            drawCircle(color = color.belly, radius = headR * 0.44f, center = Offset(cx - headR * 0.34f, headY + headR * 0.02f))
            drawCircle(color = color.belly, radius = headR * 0.44f, center = Offset(cx + headR * 0.34f, headY + headR * 0.02f))
        } else {
            drawOval(
                color = color.belly,
                topLeft = Offset(cx - headR * 0.62f, headY + headR * 0.10f),
                size = Size(headR * 1.24f, headR * 0.68f)
            )
        }

        // 8. Sparkling joyful eyes
        val eyeY = headY - headR * 0.04f
        val eyeOffset = headR * 0.36f
        val eyeR = headR * 0.19f
        listOf(cx - eyeOffset, cx + eyeOffset).forEach { ex ->
            drawCircle(color = TwilightInk, radius = eyeR, center = Offset(ex, eyeY))
            drawCircle(color = Color.White, radius = eyeR * 0.40f, center = Offset(ex - eyeR * 0.28f, eyeY - eyeR * 0.28f))
            drawCircle(color = Color.White.copy(alpha = 0.7f), radius = eyeR * 0.18f, center = Offset(ex + eyeR * 0.24f, eyeY + eyeR * 0.24f))
        }

        // Rosy blush cheeks
        drawOval(
            color = BerryCoral.copy(alpha = 0.36f),
            topLeft = Offset(cx - headR * 0.78f, headY + headR * 0.14f),
            size = Size(headR * 0.30f, headR * 0.18f)
        )
        drawOval(
            color = BerryCoral.copy(alpha = 0.36f),
            topLeft = Offset(cx + headR * 0.48f, headY + headR * 0.14f),
            size = Size(headR * 0.30f, headR * 0.18f)
        )

        // Nose / Beak & happy smile
        if (species == CompanionSpecies.MAGIC_OWL) {
            val beak = Path().apply {
                moveTo(cx - headR * 0.14f, headY + headR * 0.10f)
                lineTo(cx + headR * 0.14f, headY + headR * 0.10f)
                lineTo(cx, headY + headR * 0.30f)
                close()
            }
            drawPath(beak, color = LearnOrange)
        } else {
            drawOval(
                color = TwilightInk,
                topLeft = Offset(cx - headR * 0.11f, headY + headR * 0.12f),
                size = Size(headR * 0.22f, headR * 0.14f)
            )
            val smileCurve = when {
                isHopping || mood == CompanionMood.CELEBRATING || mood == CompanionMood.EXCITED -> 0.58f
                mood == CompanionMood.GENTLE_RETRY -> 0.40f
                else -> 0.48f
            }
            val smile = Path().apply {
                moveTo(cx - headR * 0.20f, headY + headR * 0.32f)
                quadraticTo(cx, headY + headR * smileCurve, cx + headR * 0.20f, headY + headR * 0.32f)
            }
            drawPath(
                path = smile,
                color = TwilightInk,
                style = Stroke(width = unit * 0.018f, cap = StrokeCap.Round)
            )
            if (mood == CompanionMood.GENTLE_RETRY) {
                // Encouraging raised brow sparkles
                drawLine(
                    color = TwilightInk,
                    start = Offset(cx - eyeOffset - eyeR, eyeY - eyeR * 1.45f),
                    end = Offset(cx - eyeOffset + eyeR * 0.7f, eyeY - eyeR * 1.65f),
                    strokeWidth = unit * 0.014f,
                    cap = StrokeCap.Round
                )
            }
        }

        if (mood == CompanionMood.CELEBRATING || isHopping) {
            drawStarShape(Offset(cx - headR * 1.15f, headY - headR * 0.45f), unit * 0.048f, unit * 0.022f, LearnYellow)
            drawStarShape(Offset(cx + headR * 1.15f, headY - headR * 0.45f), unit * 0.048f, unit * 0.022f, LearnPink)
        }

        // 9. Hat / Accessory on top of head
        drawAccessory(cx, headY - headR * 0.88f, headR, accessory, orbitAngle)

        // 10. Evolution Stage 4 floating guardian crown halo
        if (evolutionStage == EvolutionStage.STORY_GUARDIAN) {
            drawOval(
                color = LearnYellow.copy(alpha = 0.85f),
                topLeft = Offset(cx - headR * 0.65f, headY - headR * 1.48f),
                size = Size(headR * 1.30f, headR * 0.28f),
                style = Stroke(width = unit * 0.022f)
            )
        }
    }
}

private fun DrawScope.drawCompanionAura(
    cx: Float,
    cy: Float,
    unit: Float,
    aura: CompanionAura,
    stage: EvolutionStage,
    orbitAngle: Float
) {
    val glowRadius = unit * (0.44f + stage.stageIndex * 0.03f)
    val glowColor = when (aura) {
        CompanionAura.GOLDEN_SPARKLES -> LearnYellow
        CompanionAura.RAINBOW_BUBBLES -> LearnBlue
        CompanionAura.FOREST_FIREFLIES -> LearnGreen
        CompanionAura.HEART_PETALS -> LearnPink
        CompanionAura.STARLIGHT_RINGS -> LearnPurple
    }
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(glowColor.copy(alpha = 0.30f), Color.Transparent),
            center = Offset(cx, cy),
            radius = glowRadius
        ),
        radius = glowRadius,
        center = Offset(cx, cy)
    )

    val count = 3 + stage.stageIndex
    val orbitR = unit * 0.40f
    val rainbow = listOf(LearnRed, LearnOrange, LearnYellow, LearnGreen, LearnBlue, LearnPurple, LearnPink)
    for (i in 0 until count) {
        val deg = orbitAngle + (360f / count) * i
        val rad = deg * PI / 180.0
        val px = cx + (cos(rad) * orbitR).toFloat()
        val py = cy + (sin(rad) * orbitR * 0.82).toFloat()
        val pColor = when (aura) {
            CompanionAura.GOLDEN_SPARKLES -> LearnYellow
            CompanionAura.RAINBOW_BUBBLES -> rainbow[i % rainbow.size]
            CompanionAura.FOREST_FIREFLIES -> if (i % 2 == 0) LearnYellow else LearnGreen
            CompanionAura.HEART_PETALS -> if (i % 2 == 0) LearnPink else BerryCoral
            CompanionAura.STARLIGHT_RINGS -> rainbow[(i * 2) % rainbow.size]
        }
        when (aura) {
            CompanionAura.RAINBOW_BUBBLES -> {
                drawCircle(color = pColor.copy(alpha = 0.45f), radius = unit * 0.042f, center = Offset(px, py))
                drawCircle(color = Color.White.copy(alpha = 0.8f), radius = unit * 0.015f, center = Offset(px - unit * 0.012f, py - unit * 0.012f))
            }
            CompanionAura.GOLDEN_SPARKLES, CompanionAura.STARLIGHT_RINGS -> {
                drawStarShape(Offset(px, py), unit * 0.045f, unit * 0.02f, pColor)
            }
            else -> {
                drawCircle(color = pColor.copy(alpha = 0.82f), radius = unit * 0.032f, center = Offset(px, py))
            }
        }
    }
}

private fun DrawScope.drawEvolutionWings(
    cx: Float,
    cy: Float,
    unit: Float,
    color: CompanionColor,
    stage: EvolutionStage,
    flap: Float
) {
    val wingW = unit * (if (stage == EvolutionStage.STORY_GUARDIAN) 0.30f else 0.22f)
    val wingH = unit * (if (stage == EvolutionStage.STORY_GUARDIAN) 0.19f else 0.14f)
    val wingColor = if (stage == EvolutionStage.STORY_GUARDIAN) LearnYellow.copy(alpha = 0.85f) else color.belly.copy(alpha = 0.92f)
    rotate(degrees = -18f + flap, pivot = Offset(cx - unit * 0.16f, cy + unit * 0.08f)) {
        drawOval(
            color = wingColor,
            topLeft = Offset(cx - unit * 0.16f - wingW, cy + unit * 0.02f),
            size = Size(wingW, wingH)
        )
    }
    rotate(degrees = 18f - flap, pivot = Offset(cx + unit * 0.16f, cy + unit * 0.08f)) {
        drawOval(
            color = wingColor,
            topLeft = Offset(cx + unit * 0.16f, cy + unit * 0.02f),
            size = Size(wingW, wingH)
        )
    }
}

private fun DrawScope.drawTail(
    cx: Float,
    cy: Float,
    unit: Float,
    species: CompanionSpecies,
    color: CompanionColor,
    wag: Float
) {
    rotate(degrees = wag * 0.8f, pivot = Offset(cx + unit * 0.18f, cy + unit * 0.25f)) {
        drawOval(
            color = color.primary,
            topLeft = Offset(cx + unit * 0.16f, cy + unit * 0.10f),
            size = Size(unit * 0.22f, unit * 0.16f)
        )
        if (species == CompanionSpecies.STAR_FOX) {
            drawCircle(
                color = color.belly,
                radius = unit * 0.06f,
                center = Offset(cx + unit * 0.34f, cy + unit * 0.16f)
            )
        } else {
            drawStarShape(Offset(cx + unit * 0.36f, cy + unit * 0.15f), unit * 0.055f, unit * 0.025f, LearnYellow)
        }
    }
}

private fun DrawScope.drawSpeciesEars(
    cx: Float,
    headY: Float,
    headR: Float,
    species: CompanionSpecies,
    color: CompanionColor
) {
    when (species) {
        CompanionSpecies.STAR_FOX -> {
            // Pointy fox ears
            val leftEar = Path().apply {
                moveTo(cx - headR * 0.82f, headY - headR * 0.25f)
                lineTo(cx - headR * 0.62f, headY - headR * 1.22f)
                lineTo(cx - headR * 0.12f, headY - headR * 0.72f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(cx + headR * 0.82f, headY - headR * 0.25f)
                lineTo(cx + headR * 0.62f, headY - headR * 1.22f)
                lineTo(cx + headR * 0.12f, headY - headR * 0.72f)
                close()
            }
            drawPath(leftEar, color.primary)
            drawPath(rightEar, color.primary)
            drawCircle(color.belly, radius = headR * 0.17f, center = Offset(cx - headR * 0.54f, headY - headR * 0.78f))
            drawCircle(color.belly, radius = headR * 0.17f, center = Offset(cx + headR * 0.54f, headY - headR * 0.78f))
        }
        CompanionSpecies.RAINBOW_DRAGON -> {
            // Cute curved golden horns & little side frills
            drawOval(color = LearnYellow, topLeft = Offset(cx - headR * 0.62f, headY - headR * 1.18f), size = Size(headR * 0.26f, headR * 0.55f))
            drawOval(color = LearnYellow, topLeft = Offset(cx + headR * 0.36f, headY - headR * 1.18f), size = Size(headR * 0.26f, headR * 0.55f))
            drawCircle(color = LearnPink, radius = headR * 0.22f, center = Offset(cx - headR * 0.92f, headY - headR * 0.15f))
            drawCircle(color = LearnBlue, radius = headR * 0.22f, center = Offset(cx + headR * 0.92f, headY - headR * 0.15f))
        }
        CompanionSpecies.MAGIC_OWL -> {
            // Feather tufts
            val leftTuft = Path().apply {
                moveTo(cx - headR * 0.75f, headY - headR * 0.45f)
                lineTo(cx - headR * 0.88f, headY - headR * 1.10f)
                lineTo(cx - headR * 0.25f, headY - headR * 0.85f)
                close()
            }
            val rightTuft = Path().apply {
                moveTo(cx + headR * 0.75f, headY - headR * 0.45f)
                lineTo(cx + headR * 0.88f, headY - headR * 1.10f)
                lineTo(cx + headR * 0.25f, headY - headR * 0.85f)
                close()
            }
            drawPath(leftTuft, color.primary)
            drawPath(rightTuft, color.primary)
        }
        CompanionSpecies.CLOUD_BEAR -> {
            // Round fluffy bear ears
            drawCircle(color.primary, radius = headR * 0.38f, center = Offset(cx - headR * 0.66f, headY - headR * 0.72f))
            drawCircle(color.primary, radius = headR * 0.38f, center = Offset(cx + headR * 0.66f, headY - headR * 0.72f))
            drawCircle(color.belly, radius = headR * 0.22f, center = Offset(cx - headR * 0.66f, headY - headR * 0.72f))
            drawCircle(color.belly, radius = headR * 0.22f, center = Offset(cx + headR * 0.66f, headY - headR * 0.72f))
        }
    }
}

private fun DrawScope.drawAccessory(
    cx: Float,
    topY: Float,
    headR: Float,
    accessory: CompanionAccessory,
    orbitAngle: Float
) {
    when (accessory) {
        CompanionAccessory.NONE -> Unit
        CompanionAccessory.LEAF_CROWN -> {
            val colors = listOf(LearnRed, LearnOrange, LearnGreen, LearnBlue, LearnPurple)
            colors.forEachIndexed { idx, c ->
                val dx = (idx - 2) * headR * 0.22f
                val h = if (idx == 2) headR * 0.46f else headR * 0.34f
                drawOval(
                    color = c,
                    topLeft = Offset(cx + dx - headR * 0.12f, topY - h * 0.75f),
                    size = Size(headR * 0.24f, h)
                )
            }
        }
        CompanionAccessory.FLOWER_GARLAND -> {
            val colors = listOf(LearnPink, LearnYellow, LearnOrange, LearnPink)
            colors.forEachIndexed { idx, c ->
                val dx = (idx - 1.5f) * headR * 0.30f
                drawCircle(color = c, radius = headR * 0.17f, center = Offset(cx + dx, topY + headR * 0.04f))
                drawCircle(color = Color.White, radius = headR * 0.06f, center = Offset(cx + dx, topY + headR * 0.04f))
            }
        }
        CompanionAccessory.EXPLORER_CAP -> {
            drawRoundRect(
                color = LearnBlue,
                topLeft = Offset(cx - headR * 0.56f, topY - headR * 0.28f),
                size = Size(headR * 1.12f, headR * 0.40f),
                cornerRadius = CornerRadius(headR * 0.22f, headR * 0.22f)
            )
            drawRoundRect(
                color = LearnYellow,
                topLeft = Offset(cx - headR * 0.20f, topY - headR * 0.02f),
                size = Size(headR * 0.90f, headR * 0.16f),
                cornerRadius = CornerRadius(headR * 0.10f, headR * 0.10f)
            )
        }
        CompanionAccessory.WIZARD_HAT -> {
            val hat = Path().apply {
                moveTo(cx - headR * 0.60f, topY + headR * 0.06f)
                lineTo(cx, topY - headR * 0.92f)
                lineTo(cx + headR * 0.60f, topY + headR * 0.06f)
                close()
            }
            drawPath(hat, color = LearnPurple)
            drawOval(
                color = LearnPurple,
                topLeft = Offset(cx - headR * 0.75f, topY - headR * 0.02f),
                size = Size(headR * 1.50f, headR * 0.22f)
            )
            drawStarShape(Offset(cx, topY - headR * 0.36f), headR * 0.18f, headR * 0.08f, LearnYellow)
        }
        CompanionAccessory.STAR_HALO -> {
            val shimmer = 0.85f + 0.15f * sin(orbitAngle * PI / 180.0).toFloat()
            drawStarShape(Offset(cx, topY - headR * 0.32f), headR * 0.28f * shimmer, headR * 0.13f * shimmer, LearnYellow)
            drawStarShape(Offset(cx - headR * 0.42f, topY - headR * 0.10f), headR * 0.14f, headR * 0.06f, LearnPink)
            drawStarShape(Offset(cx + headR * 0.42f, topY - headR * 0.10f), headR * 0.14f, headR * 0.06f, LearnBlue)
        }
    }
}

fun DrawScope.drawStarShape(
    center: Offset,
    outerRadius: Float,
    innerRadius: Float,
    color: Color
) {
    val path = Path()
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) outerRadius else innerRadius
        val angle = (-90.0 + i * 36.0) * PI / 180.0
        val x = center.x + (cos(angle) * r).toFloat()
        val y = center.y + (sin(angle) * r).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color)
}
