package com.example.ui.components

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
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import com.example.ui.theme.TwilightInk
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawExtraPropVisual(
    kind: PropVisualKind,
    cx: Float,
    cy: Float,
    u: Float,
    primary: Color,
    secondary: Color,
    flutter: Float
) {
    when (kind) {
        PropVisualKind.RAINBOW_ARC -> {
            val colors = listOf(LearnRed, LearnOrange, LearnYellow, LearnGreen, LearnBlue, LearnPurple)
            colors.forEachIndexed { idx, c ->
                val inset = idx * u * 0.055f
                drawArc(
                    color = c,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(cx - u * 0.42f + inset, cy - u * 0.25f + inset),
                    size = Size(u * 0.84f - inset * 2f, u * 0.84f - inset * 2f),
                    style = Stroke(width = u * 0.055f, cap = StrokeCap.Round)
                )
            }
        }
        PropVisualKind.RAINDROP -> {
            val path = Path().apply {
                moveTo(cx, cy - u * 0.38f)
                cubicTo(cx + u * 0.34f, cy, cx + u * 0.32f, cy + u * 0.36f, cx, cy + u * 0.36f)
                cubicTo(cx - u * 0.32f, cy + u * 0.36f, cx - u * 0.34f, cy, cx, cy - u * 0.38f)
                close()
            }
            drawPath(path, primary)
            drawCircle(Color.White.copy(alpha = 0.65f), u * 0.06f, Offset(cx - u * 0.08f, cy + u * 0.08f))
            drawMiniFace(cx, cy + u * 0.12f, u * 0.16f)
        }
        PropVisualKind.SNOWFLAKE -> {
            for (i in 0 until 6) {
                val rad = (i * 60.0) * PI / 180.0
                val ex = cx + (cos(rad) * u * 0.36f).toFloat()
                val ey = cy + (sin(rad) * u * 0.36f).toFloat()
                drawLine(primary, Offset(cx, cy), Offset(ex, ey), strokeWidth = u * 0.065f, cap = StrokeCap.Round)
                drawCircle(secondary, u * 0.05f, Offset(ex, ey))
            }
            drawCircle(primary, u * 0.12f, Offset(cx, cy))
        }
        PropVisualKind.UMBRELLA -> {
            drawArc(
                color = primary,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(cx - u * 0.38f, cy - u * 0.36f),
                size = Size(u * 0.76f, u * 0.64f)
            )
            drawLine(TwilightInk, Offset(cx, cy - u * 0.04f), Offset(cx, cy + u * 0.36f), strokeWidth = u * 0.05f, cap = StrokeCap.Round)
            drawArc(
                color = TwilightInk,
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(cx, cy + u * 0.28f),
                size = Size(u * 0.14f, u * 0.14f),
                style = Stroke(width = u * 0.05f, cap = StrokeCap.Round)
            )
        }
        PropVisualKind.SHAPE_HEXAGON -> {
            val path = Path()
            for (i in 0 until 6) {
                val rad = (i * 60.0 - 30.0) * PI / 180.0
                val px = cx + (cos(rad) * u * 0.36f).toFloat()
                val py = cy + (sin(rad) * u * 0.36f).toFloat()
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            path.close()
            drawPath(path, primary)
            drawMiniFace(cx, cy, u * 0.18f)
        }
        PropVisualKind.ANIMAL_COW -> {
            drawOval(Color.White, Offset(cx - u * 0.34f, cy - u * 0.22f), Size(u * 0.68f, u * 0.56f))
            drawCircle(TwilightInk, u * 0.11f, Offset(cx - u * 0.18f, cy - u * 0.12f))
            drawCircle(TwilightInk, u * 0.08f, Offset(cx + u * 0.20f, cy - u * 0.04f))
            drawOval(LearnPink, Offset(cx - u * 0.24f, cy + u * 0.08f), Size(u * 0.48f, u * 0.24f))
            drawOval(LearnYellow, Offset(cx - u * 0.28f, cy - u * 0.34f), Size(u * 0.10f, u * 0.16f))
            drawOval(LearnYellow, Offset(cx + u * 0.18f, cy - u * 0.34f), Size(u * 0.10f, u * 0.16f))
            drawMiniFace(cx, cy - u * 0.02f, u * 0.18f)
        }
        PropVisualKind.ANIMAL_SHEEP -> {
            for (i in 0 until 8) {
                val rad = (i * 45.0) * PI / 180.0
                drawCircle(Color.White, u * 0.14f, Offset(cx + (cos(rad) * u * 0.22f).toFloat(), cy + (sin(rad) * u * 0.20f).toFloat()))
            }
            drawCircle(Color(0xFFFFDFC4), u * 0.22f, Offset(cx, cy + u * 0.04f))
            drawOval(TwilightInk, Offset(cx - u * 0.32f, cy - u * 0.08f), Size(u * 0.14f, u * 0.10f))
            drawOval(TwilightInk, Offset(cx + u * 0.18f, cy - u * 0.08f), Size(u * 0.14f, u * 0.10f))
            drawMiniFace(cx, cy + u * 0.04f, u * 0.16f)
        }
        PropVisualKind.ANIMAL_LION -> {
            for (i in 0 until 10) {
                val rad = (i * 36.0) * PI / 180.0
                drawCircle(secondary, u * 0.13f, Offset(cx + (cos(rad) * u * 0.27f).toFloat(), cy + (sin(rad) * u * 0.27f).toFloat()))
            }
            drawCircle(primary, u * 0.25f, Offset(cx, cy))
            drawMiniFace(cx, cy, u * 0.18f)
        }
        PropVisualKind.ANIMAL_ELEPHANT -> {
            drawCircle(primary.copy(alpha = 0.85f), u * 0.22f, Offset(cx - u * 0.26f, cy - u * 0.02f))
            drawCircle(primary.copy(alpha = 0.85f), u * 0.22f, Offset(cx + u * 0.26f, cy - u * 0.02f))
            drawCircle(primary, u * 0.26f, Offset(cx, cy - u * 0.02f))
            drawRoundRect(primary, Offset(cx - u * 0.07f, cy + u * 0.08f), Size(u * 0.14f, u * 0.30f), CornerRadius(u * 0.07f))
            drawMiniFace(cx, cy - u * 0.04f, u * 0.17f)
        }
        PropVisualKind.ANIMAL_OCTOPUS -> {
            for (i in -2..2) {
                drawRoundRect(primary, Offset(cx + i * u * 0.12f - u * 0.04f, cy + u * 0.12f), Size(u * 0.09f, u * 0.28f), CornerRadius(u * 0.05f))
            }
            drawCircle(primary, u * 0.28f, Offset(cx, cy - u * 0.04f))
            drawMiniFace(cx, cy - u * 0.02f, u * 0.18f)
        }
        PropVisualKind.ANIMAL_WHALE -> {
            drawOval(primary, Offset(cx - u * 0.36f, cy - u * 0.20f), Size(u * 0.72f, u * 0.46f))
            drawOval(secondary, Offset(cx - u * 0.24f, cy + u * 0.08f), Size(u * 0.48f, u * 0.18f))
            drawLine(LearnBlue, Offset(cx, cy - u * 0.20f), Offset(cx - u * 0.08f, cy - u * 0.36f), strokeWidth = u * 0.045f, cap = StrokeCap.Round)
            drawLine(LearnBlue, Offset(cx, cy - u * 0.20f), Offset(cx + u * 0.08f, cy - u * 0.36f), strokeWidth = u * 0.045f, cap = StrokeCap.Round)
            drawMiniFace(cx - u * 0.08f, cy - u * 0.02f, u * 0.16f)
        }
        PropVisualKind.CUPCAKE -> {
            val base = Path().apply {
                moveTo(cx - u * 0.24f, cy + u * 0.04f)
                lineTo(cx + u * 0.24f, cy + u * 0.04f)
                lineTo(cx + u * 0.18f, cy + u * 0.36f)
                lineTo(cx - u * 0.18f, cy + u * 0.36f)
                close()
            }
            drawPath(base, secondary)
            drawCircle(primary, u * 0.18f, Offset(cx - u * 0.12f, cy - u * 0.04f))
            drawCircle(primary, u * 0.18f, Offset(cx + u * 0.12f, cy - u * 0.04f))
            drawCircle(primary, u * 0.20f, Offset(cx, cy - u * 0.16f))
            drawCircle(LearnRed, u * 0.08f, Offset(cx, cy - u * 0.34f))
            drawMiniFace(cx, cy + u * 0.18f, u * 0.12f)
        }
        PropVisualKind.ICE_CREAM -> {
            val cone = Path().apply {
                moveTo(cx - u * 0.20f, cy)
                lineTo(cx + u * 0.20f, cy)
                lineTo(cx, cy + u * 0.40f)
                close()
            }
            drawPath(cone, Color(0xFFF3B562))
            drawCircle(primary, u * 0.22f, Offset(cx, cy - u * 0.10f))
            drawCircle(secondary, u * 0.16f, Offset(cx, cy - u * 0.26f))
            drawMiniFace(cx, cy - u * 0.08f, u * 0.14f)
        }
        PropVisualKind.DONUT -> {
            drawCircle(Color(0xFFF0B26D), u * 0.34f, Offset(cx, cy))
            drawCircle(primary, u * 0.30f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.12f, Offset(cx, cy))
            drawCircle(LearnYellow, u * 0.04f, Offset(cx - u * 0.18f, cy - u * 0.12f))
            drawCircle(LearnBlue, u * 0.04f, Offset(cx + u * 0.18f, cy - u * 0.10f))
            drawCircle(LearnGreen, u * 0.04f, Offset(cx + u * 0.12f, cy + u * 0.18f))
        }
        PropVisualKind.COOKIE -> {
            drawCircle(primary, u * 0.34f, Offset(cx, cy))
            drawCircle(secondary, u * 0.055f, Offset(cx - u * 0.14f, cy - u * 0.14f))
            drawCircle(secondary, u * 0.055f, Offset(cx + u * 0.15f, cy - u * 0.08f))
            drawCircle(secondary, u * 0.055f, Offset(cx - u * 0.10f, cy + u * 0.15f))
            drawMiniFace(cx, cy + u * 0.02f, u * 0.16f)
        }
        PropVisualKind.PIZZA_SLICE -> {
            val slice = Path().apply {
                moveTo(cx, cy - u * 0.36f)
                lineTo(cx + u * 0.30f, cy + u * 0.30f)
                lineTo(cx - u * 0.30f, cy + u * 0.30f)
                close()
            }
            drawPath(slice, LearnYellow)
            drawRoundRect(LearnOrange, Offset(cx - u * 0.32f, cy + u * 0.24f), Size(u * 0.64f, u * 0.11f), CornerRadius(u * 0.06f))
            drawCircle(LearnRed, u * 0.065f, Offset(cx, cy - u * 0.06f))
            drawCircle(LearnRed, u * 0.065f, Offset(cx - u * 0.10f, cy + u * 0.12f))
            drawCircle(LearnRed, u * 0.065f, Offset(cx + u * 0.10f, cy + u * 0.12f))
        }
        PropVisualKind.BACKPACK -> {
            drawRoundRect(primary, Offset(cx - u * 0.28f, cy - u * 0.24f), Size(u * 0.56f, u * 0.60f), CornerRadius(u * 0.16f))
            drawRoundRect(secondary, Offset(cx - u * 0.20f, cy + u * 0.04f), Size(u * 0.40f, u * 0.22f), CornerRadius(u * 0.08f))
            drawArc(primary, 180f, 180f, false, Offset(cx - u * 0.12f, cy - u * 0.36f), Size(u * 0.24f, u * 0.20f), style = Stroke(u * 0.05f))
        }
        PropVisualKind.CRAYON -> {
            rotate(-25f, Offset(cx, cy)) {
                drawRoundRect(primary, Offset(cx - u * 0.12f, cy - u * 0.20f), Size(u * 0.24f, u * 0.54f), CornerRadius(u * 0.04f))
                val tip = Path().apply {
                    moveTo(cx - u * 0.10f, cy - u * 0.20f)
                    lineTo(cx, cy - u * 0.42f)
                    lineTo(cx + u * 0.10f, cy - u * 0.20f)
                    close()
                }
                drawPath(tip, primary)
                drawRect(TwilightInk.copy(alpha = 0.4f), Offset(cx - u * 0.12f, cy - u * 0.08f), Size(u * 0.24f, u * 0.06f))
            }
        }
        PropVisualKind.ROCKET -> {
            // Flame flickering
            val flameH = u * (0.20f + (flutter * 0.004f))
            val flame = Path().apply {
                moveTo(cx - u * 0.10f, cy + u * 0.22f)
                lineTo(cx, cy + u * 0.22f + flameH)
                lineTo(cx + u * 0.10f, cy + u * 0.22f)
                close()
            }
            drawPath(flame, LearnOrange)
            // Fins
            drawOval(secondary, Offset(cx - u * 0.28f, cy + u * 0.06f), Size(u * 0.20f, u * 0.22f))
            drawOval(secondary, Offset(cx + u * 0.08f, cy + u * 0.06f), Size(u * 0.20f, u * 0.22f))
            // Body
            drawOval(primary, Offset(cx - u * 0.18f, cy - u * 0.36f), Size(u * 0.36f, u * 0.62f))
            drawCircle(Color.White, u * 0.10f, Offset(cx, cy - u * 0.08f))
            drawCircle(LearnBlue, u * 0.065f, Offset(cx, cy - u * 0.08f))
        }
        PropVisualKind.PLANET_SATURN -> {
            drawCircle(primary, u * 0.26f, Offset(cx, cy))
            drawOval(
                color = secondary,
                topLeft = Offset(cx - u * 0.44f, cy - u * 0.09f),
                size = Size(u * 0.88f, u * 0.18f),
                style = Stroke(width = u * 0.065f)
            )
            drawMiniFace(cx, cy, u * 0.15f)
        }
        PropVisualKind.ALIEN_FRIEND -> {
            drawLine(primary, Offset(cx, cy - u * 0.20f), Offset(cx, cy - u * 0.38f), strokeWidth = u * 0.045f)
            drawCircle(LearnYellow, u * 0.07f, Offset(cx, cy - u * 0.38f))
            drawOval(primary, Offset(cx - u * 0.28f, cy - u * 0.22f), Size(u * 0.56f, u * 0.52f))
            // 3 cute eyes
            listOf(-u * 0.12f, 0f, u * 0.12f).forEach { dx ->
                drawCircle(Color.White, u * 0.065f, Offset(cx + dx, cy - u * 0.04f))
                drawCircle(TwilightInk, u * 0.032f, Offset(cx + dx, cy - u * 0.04f))
            }
            drawArc(TwilightInk, 20f, 140f, false, Offset(cx - u * 0.10f, cy + u * 0.04f), Size(u * 0.20f, u * 0.12f), style = Stroke(u * 0.035f, cap = StrokeCap.Round))
        }
        PropVisualKind.UFO_SAUCER -> {
            drawArc(LearnTeal.copy(alpha = 0.75f), 180f, 180f, true, Offset(cx - u * 0.22f, cy - u * 0.26f), Size(u * 0.44f, u * 0.34f))
            drawOval(primary, Offset(cx - u * 0.40f, cy - u * 0.08f), Size(u * 0.80f, u * 0.26f))
            listOf(-u * 0.22f, 0f, u * 0.22f).forEach { dx ->
                drawCircle(LearnYellow, u * 0.045f, Offset(cx + dx, cy + u * 0.05f))
            }
        }
        PropVisualKind.COMET -> {
            drawLine(secondary.copy(alpha = 0.65f), Offset(cx - u * 0.36f, cy + u * 0.24f), Offset(cx + u * 0.12f, cy - u * 0.12f), strokeWidth = u * 0.14f, cap = StrokeCap.Round)
            drawStarShape(Offset(cx + u * 0.14f, cy - u * 0.14f), u * 0.24f, u * 0.11f, primary)
        }
        PropVisualKind.DINO_TREX -> {
            drawOval(primary, Offset(cx - u * 0.26f, cy - u * 0.02f), Size(u * 0.46f, u * 0.36f))
            drawRoundRect(primary, Offset(cx - u * 0.04f, cy - u * 0.32f), Size(u * 0.34f, u * 0.26f), CornerRadius(u * 0.12f))
            drawCircle(Color.White, u * 0.055f, Offset(cx + u * 0.12f, cy - u * 0.22f))
            drawCircle(TwilightInk, u * 0.028f, Offset(cx + u * 0.13f, cy - u * 0.22f))
            drawCircle(secondary, u * 0.06f, Offset(cx - u * 0.16f, cy + u * 0.08f))
            drawRoundRect(primary, Offset(cx - u * 0.16f, cy + u * 0.28f), Size(u * 0.11f, u * 0.12f), CornerRadius(u * 0.04f))
            drawRoundRect(primary, Offset(cx + u * 0.04f, cy + u * 0.28f), Size(u * 0.11f, u * 0.12f), CornerRadius(u * 0.04f))
        }
        PropVisualKind.DINO_LONGNECK -> {
            drawOval(primary, Offset(cx - u * 0.26f, cy + u * 0.06f), Size(u * 0.48f, u * 0.28f))
            drawRoundRect(primary, Offset(cx + u * 0.08f, cy - u * 0.32f), Size(u * 0.14f, u * 0.46f), CornerRadius(u * 0.07f))
            drawOval(primary, Offset(cx + u * 0.06f, cy - u * 0.38f), Size(u * 0.26f, u * 0.16f))
            drawCircle(TwilightInk, u * 0.03f, Offset(cx + u * 0.22f, cy - u * 0.32f))
        }
        PropVisualKind.DINO_EGG -> {
            drawOval(primary, Offset(cx - u * 0.24f, cy - u * 0.34f), Size(u * 0.48f, u * 0.66f))
            drawCircle(secondary, u * 0.075f, Offset(cx - u * 0.08f, cy - u * 0.10f))
            drawCircle(secondary, u * 0.06f, Offset(cx + u * 0.10f, cy + u * 0.08f))
            drawCircle(secondary, u * 0.05f, Offset(cx - u * 0.06f, cy + u * 0.20f))
        }
        PropVisualKind.VOLCANO_HAPPY -> {
            val path = Path().apply {
                moveTo(cx - u * 0.38f, cy + u * 0.32f)
                lineTo(cx - u * 0.14f, cy - u * 0.18f)
                lineTo(cx + u * 0.14f, cy - u * 0.18f)
                lineTo(cx + u * 0.38f, cy + u * 0.32f)
                close()
            }
            drawPath(path, primary)
            drawOval(LearnOrange, Offset(cx - u * 0.14f, cy - u * 0.22f), Size(u * 0.28f, u * 0.09f))
            drawCircle(Color.White.copy(alpha = 0.85f), u * 0.08f, Offset(cx, cy - u * 0.32f))
            drawMiniFace(cx, cy + u * 0.10f, u * 0.16f)
        }
        PropVisualKind.PALM_TREE -> {
            drawRoundRect(secondary, Offset(cx - u * 0.06f, cy - u * 0.10f), Size(u * 0.12f, u * 0.48f), CornerRadius(u * 0.05f))
            drawOval(primary, Offset(cx - u * 0.36f, cy - u * 0.24f), Size(u * 0.36f, u * 0.18f))
            drawOval(primary, Offset(cx, cy - u * 0.24f), Size(u * 0.36f, u * 0.18f))
            drawOval(primary, Offset(cx - u * 0.18f, cy - u * 0.38f), Size(u * 0.36f, u * 0.18f))
        }
        PropVisualKind.TRAIN_CHOO -> {
            drawRoundRect(primary, Offset(cx - u * 0.36f, cy - u * 0.12f), Size(u * 0.66f, u * 0.34f), CornerRadius(u * 0.08f))
            drawRoundRect(secondary, Offset(cx - u * 0.32f, cy - u * 0.32f), Size(u * 0.28f, u * 0.26f), CornerRadius(u * 0.06f))
            drawRect(TwilightInk, Offset(cx + u * 0.14f, cy - u * 0.28f), Size(u * 0.10f, u * 0.18f))
            drawCircle(TwilightInk, u * 0.10f, Offset(cx - u * 0.20f, cy + u * 0.26f))
            drawCircle(TwilightInk, u * 0.10f, Offset(cx + u * 0.14f, cy + u * 0.26f))
        }
        PropVisualKind.BOAT_SAIL -> {
            val hull = Path().apply {
                moveTo(cx - u * 0.36f, cy + u * 0.10f)
                lineTo(cx + u * 0.36f, cy + u * 0.10f)
                lineTo(cx + u * 0.24f, cy + u * 0.34f)
                lineTo(cx - u * 0.24f, cy + u * 0.34f)
                close()
            }
            drawPath(hull, primary)
            val sail = Path().apply {
                moveTo(cx, cy - u * 0.36f)
                lineTo(cx + u * 0.26f, cy + u * 0.06f)
                lineTo(cx, cy + u * 0.06f)
                close()
            }
            drawPath(sail, secondary)
        }
        PropVisualKind.CAR_BEEP -> {
            drawRoundRect(primary, Offset(cx - u * 0.38f, cy - u * 0.02f), Size(u * 0.76f, u * 0.26f), CornerRadius(u * 0.10f))
            drawRoundRect(primary, Offset(cx - u * 0.22f, cy - u * 0.22f), Size(u * 0.44f, u * 0.24f), CornerRadius(u * 0.10f))
            drawRoundRect(Color.White.copy(alpha = 0.85f), Offset(cx - u * 0.16f, cy - u * 0.16f), Size(u * 0.32f, u * 0.12f), CornerRadius(u * 0.04f))
            drawCircle(TwilightInk, u * 0.10f, Offset(cx - u * 0.20f, cy + u * 0.24f))
            drawCircle(TwilightInk, u * 0.10f, Offset(cx + u * 0.20f, cy + u * 0.24f))
        }
        PropVisualKind.DRUM -> {
            drawRoundRect(primary, Offset(cx - u * 0.32f, cy - u * 0.16f), Size(u * 0.64f, u * 0.44f), CornerRadius(u * 0.08f))
            drawOval(Color.White, Offset(cx - u * 0.32f, cy - u * 0.24f), Size(u * 0.64f, u * 0.18f))
            drawLine(secondary, Offset(cx - u * 0.18f, cy - u * 0.08f), Offset(cx, cy + u * 0.22f), strokeWidth = u * 0.05f)
            drawLine(secondary, Offset(cx, cy + u * 0.22f), Offset(cx + u * 0.18f, cy - u * 0.08f), strokeWidth = u * 0.05f)
        }
        PropVisualKind.GUITAR -> {
            rotate(25f, Offset(cx, cy)) {
                drawLine(secondary, Offset(cx, cy - u * 0.42f), Offset(cx, cy), strokeWidth = u * 0.08f, cap = StrokeCap.Round)
                drawCircle(primary, u * 0.22f, Offset(cx, cy + u * 0.16f))
                drawCircle(primary, u * 0.16f, Offset(cx, cy - u * 0.02f))
                drawCircle(TwilightInk, u * 0.07f, Offset(cx, cy + u * 0.14f))
            }
        }
        PropVisualKind.XYLOPHONE -> {
            val barColors = listOf(LearnRed, LearnOrange, LearnYellow, LearnGreen, LearnBlue)
            barColors.forEachIndexed { idx, c ->
                val bx = cx - u * 0.32f + idx * u * 0.14f
                val bh = u * (0.56f - idx * 0.06f)
                drawRoundRect(c, Offset(bx, cy - bh / 2f), Size(u * 0.11f, bh), CornerRadius(u * 0.04f))
            }
        }
        PropVisualKind.TRUMPET -> {
            drawRoundRect(primary, Offset(cx - u * 0.36f, cy - u * 0.06f), Size(u * 0.56f, u * 0.12f), CornerRadius(u * 0.05f))
            val bell = Path().apply {
                moveTo(cx + u * 0.12f, cy - u * 0.06f)
                lineTo(cx + u * 0.38f, cy - u * 0.24f)
                lineTo(cx + u * 0.38f, cy + u * 0.24f)
                lineTo(cx + u * 0.12f, cy + u * 0.06f)
                close()
            }
            drawPath(bell, primary)
        }
        PropVisualKind.SEA_FISH -> {
            val tail = Path().apply {
                moveTo(cx + u * 0.22f, cy)
                lineTo(cx + u * 0.42f, cy - u * 0.18f)
                lineTo(cx + u * 0.42f, cy + u * 0.18f)
                close()
            }
            drawPath(tail, secondary)
            drawOval(primary, Offset(cx - u * 0.34f, cy - u * 0.22f), Size(u * 0.60f, u * 0.44f))
            drawRect(Color.White.copy(alpha = 0.85f), Offset(cx - u * 0.04f, cy - u * 0.18f), Size(u * 0.09f, u * 0.36f))
            drawMiniFace(cx - u * 0.15f, cy, u * 0.14f)
        }
        PropVisualKind.SEA_SHELL -> {
            val shell = Path().apply {
                moveTo(cx - u * 0.36f, cy + u * 0.20f)
                quadraticTo(cx - u * 0.40f, cy - u * 0.26f, cx, cy - u * 0.34f)
                quadraticTo(cx + u * 0.40f, cy - u * 0.26f, cx + u * 0.36f, cy + u * 0.20f)
                close()
            }
            drawPath(shell, primary)
            drawCircle(Color.White, u * 0.10f, Offset(cx, cy + u * 0.12f))
            drawRoundRect(secondary, Offset(cx - u * 0.22f, cy + u * 0.18f), Size(u * 0.44f, u * 0.14f), CornerRadius(u * 0.06f))
        }
        PropVisualKind.FOREST_MUSHROOM -> {
            drawRoundRect(Color(0xFFFFF4DE), Offset(cx - u * 0.12f, cy + u * 0.04f), Size(u * 0.24f, u * 0.32f), CornerRadius(u * 0.08f))
            drawArc(primary, 180f, 180f, true, Offset(cx - u * 0.36f, cy - u * 0.28f), Size(u * 0.72f, u * 0.68f))
            drawCircle(Color.White, u * 0.07f, Offset(cx - u * 0.16f, cy - u * 0.10f))
            drawCircle(Color.White, u * 0.06f, Offset(cx + u * 0.14f, cy - u * 0.14f))
            drawCircle(Color.White, u * 0.05f, Offset(cx, cy - u * 0.22f))
        }
        PropVisualKind.FOREST_ACORN -> {
            drawOval(primary, Offset(cx - u * 0.22f, cy - u * 0.06f), Size(u * 0.44f, u * 0.42f))
            drawArc(secondary, 180f, 180f, true, Offset(cx - u * 0.28f, cy - u * 0.26f), Size(u * 0.56f, u * 0.36f))
            drawLine(secondary, Offset(cx, cy - u * 0.24f), Offset(cx + u * 0.04f, cy - u * 0.36f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
        }
        PropVisualKind.ASTRONAUT_HELMET -> {
            drawCircle(Color.White, u * 0.36f, Offset(cx, cy))
            drawCircle(primary.copy(alpha = 0.25f), u * 0.36f, Offset(cx, cy), style = Stroke(u * 0.05f))
            drawOval(secondary, Offset(cx - u * 0.24f, cy - u * 0.16f), Size(u * 0.48f, u * 0.30f))
            drawOval(Color.White.copy(alpha = 0.55f), Offset(cx - u * 0.18f, cy - u * 0.12f), Size(u * 0.16f, u * 0.09f))
        }
        PropVisualKind.DINO_FOOTPRINT -> {
            drawCircle(primary, u * 0.22f, Offset(cx, cy + u * 0.12f))
            drawOval(primary, Offset(cx - u * 0.26f, cy - u * 0.26f), Size(u * 0.14f, u * 0.24f))
            drawOval(primary, Offset(cx - u * 0.07f, cy - u * 0.34f), Size(u * 0.14f, u * 0.26f))
            drawOval(primary, Offset(cx + u * 0.12f, cy - u * 0.26f), Size(u * 0.14f, u * 0.24f))
        }
        PropVisualKind.DINO_AMBER -> {
            val gem = Path().apply {
                moveTo(cx, cy - u * 0.38f)
                lineTo(cx + u * 0.30f, cy - u * 0.08f)
                lineTo(cx + u * 0.22f, cy + u * 0.34f)
                lineTo(cx - u * 0.22f, cy + u * 0.34f)
                lineTo(cx - u * 0.30f, cy - u * 0.08f)
                close()
            }
            drawPath(gem, primary)
            drawCircle(secondary.copy(alpha = 0.85f), u * 0.10f, Offset(cx, cy + u * 0.04f))
        }
        PropVisualKind.MUSIC_NOTE -> {
            drawCircle(primary, u * 0.14f, Offset(cx - u * 0.18f, cy + u * 0.20f))
            drawCircle(secondary, u * 0.14f, Offset(cx + u * 0.16f, cy + u * 0.14f))
            drawLine(primary, Offset(cx - u * 0.06f, cy + u * 0.18f), Offset(cx - u * 0.06f, cy - u * 0.28f), strokeWidth = u * 0.065f)
            drawLine(secondary, Offset(cx + u * 0.28f, cy + u * 0.12f), Offset(cx + u * 0.28f, cy - u * 0.32f), strokeWidth = u * 0.065f)
            drawLine(primary, Offset(cx - u * 0.08f, cy - u * 0.28f), Offset(cx + u * 0.30f, cy - u * 0.32f), strokeWidth = u * 0.09f, cap = StrokeCap.Round)
        }
        PropVisualKind.BIRTHDAY_CAKE -> {
            drawRoundRect(primary, Offset(cx - u * 0.34f, cy + u * 0.06f), Size(u * 0.68f, u * 0.30f), CornerRadius(u * 0.08f))
            drawRoundRect(secondary, Offset(cx - u * 0.24f, cy - u * 0.14f), Size(u * 0.48f, u * 0.24f), CornerRadius(u * 0.08f))
            drawRect(LearnYellow, Offset(cx - u * 0.03f, cy - u * 0.30f), Size(u * 0.06f, u * 0.16f))
            drawCircle(LearnOrange, u * 0.055f, Offset(cx, cy - u * 0.34f))
        }
        PropVisualKind.LOLLIPOP -> {
            drawLine(Color.White, Offset(cx, cy + u * 0.10f), Offset(cx, cy + u * 0.42f), strokeWidth = u * 0.065f, cap = StrokeCap.Round)
            drawCircle(primary, u * 0.28f, Offset(cx, cy - u * 0.08f))
            drawCircle(secondary, u * 0.20f, Offset(cx, cy - u * 0.08f), style = Stroke(u * 0.055f))
            drawCircle(LearnYellow, u * 0.10f, Offset(cx, cy - u * 0.08f), style = Stroke(u * 0.045f))
        }
        else -> drawExtraPropVisual2(kind, cx, cy, u, primary, secondary, flutter)
    }
}

private fun DrawScope.drawMiniFace(cx: Float, cy: Float, scale: Float) {
    drawCircle(TwilightInk, radius = scale * 0.18f, center = Offset(cx - scale * 0.42f, cy - scale * 0.14f))
    drawCircle(TwilightInk, radius = scale * 0.18f, center = Offset(cx + scale * 0.42f, cy - scale * 0.14f))
    val smile = Path().apply {
        moveTo(cx - scale * 0.34f, cy + scale * 0.18f)
        quadraticTo(cx, cy + scale * 0.52f, cx + scale * 0.34f, cy + scale * 0.18f)
    }
    drawPath(smile, TwilightInk, style = Stroke(width = scale * 0.14f, cap = StrokeCap.Round))
}
