package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.model.PropVisualKind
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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.drawExtraPropVisual2(
    kind: PropVisualKind,
    cx: Float,
    cy: Float,
    u: Float,
    primary: Color,
    secondary: Color,
    flutter: Float
) {
    when (kind) {
        // --- RAINBOW MEADOW (+3) ---
        PropVisualKind.MEADOW_LADYBUG -> {
            // Antennae
            drawLine(TwilightInk, Offset(cx - u * 0.08f, cy - u * 0.24f), Offset(cx - u * 0.18f, cy - u * 0.40f), strokeWidth = u * 0.045f, cap = StrokeCap.Round)
            drawLine(TwilightInk, Offset(cx + u * 0.08f, cy - u * 0.24f), Offset(cx + u * 0.18f, cy - u * 0.40f), strokeWidth = u * 0.045f, cap = StrokeCap.Round)
            drawCircle(TwilightInk, u * 0.04f, Offset(cx - u * 0.18f, cy - u * 0.40f))
            drawCircle(TwilightInk, u * 0.04f, Offset(cx + u * 0.18f, cy - u * 0.40f))
            // Shell
            drawCircle(primary, u * 0.30f, Offset(cx, cy + u * 0.04f))
            // Head
            drawArc(TwilightInk, 180f, 180f, true, Offset(cx - u * 0.18f, cy - u * 0.30f), Size(u * 0.36f, u * 0.26f))
            // Center wing split & spots
            drawLine(TwilightInk, Offset(cx, cy - u * 0.16f), Offset(cx, cy + u * 0.34f), strokeWidth = u * 0.04f)
            drawCircle(TwilightInk, u * 0.055f, Offset(cx - u * 0.14f, cy - u * 0.02f))
            drawCircle(TwilightInk, u * 0.055f, Offset(cx + u * 0.14f, cy - u * 0.02f))
            drawCircle(TwilightInk, u * 0.05f, Offset(cx - u * 0.12f, cy + u * 0.16f))
            drawCircle(TwilightInk, u * 0.05f, Offset(cx + u * 0.12f, cy + u * 0.16f))
        }
        PropVisualKind.MEADOW_SUNFLOWER -> {
            drawLine(LearnGreen, Offset(cx, cy + u * 0.16f), Offset(cx, cy + u * 0.44f), strokeWidth = u * 0.07f, cap = StrokeCap.Round)
            drawOval(LearnGreen, Offset(cx + u * 0.02f, cy + u * 0.24f), Size(u * 0.20f, u * 0.11f))
            for (i in 0 until 10) {
                val rad = (i * 36.0) * PI / 180.0
                val px = cx + (cos(rad) * u * 0.24f).toFloat()
                val py = cy - u * 0.06f + (sin(rad) * u * 0.24f).toFloat()
                drawCircle(primary, u * 0.10f, Offset(px, py))
            }
            drawCircle(secondary, u * 0.16f, Offset(cx, cy - u * 0.06f))
            drawSmileDots(cx, cy - u * 0.06f, u * 0.12f)
        }
        PropVisualKind.MEADOW_WINDMILL -> {
            val tower = Path().apply {
                moveTo(cx - u * 0.18f, cy + u * 0.38f)
                lineTo(cx - u * 0.10f, cy - u * 0.10f)
                lineTo(cx + u * 0.10f, cy - u * 0.10f)
                lineTo(cx + u * 0.18f, cy + u * 0.38f)
                close()
            }
            drawPath(tower, Color(0xFFFFF5E1))
            drawPath(tower, primary.copy(alpha = 0.35f), style = Stroke(u * 0.04f))
            drawRoundRect(secondary, Offset(cx - u * 0.06f, cy + u * 0.16f), Size(u * 0.12f, u * 0.22f), CornerRadius(u * 0.05f))
            rotate(degrees = flutter * 22f, pivot = Offset(cx, cy - u * 0.12f)) {
                for (i in 0 until 4) {
                    rotate(degrees = i * 90f, pivot = Offset(cx, cy - u * 0.12f)) {
                        drawRoundRect(
                            color = if (i % 2 == 0) primary else secondary,
                            topLeft = Offset(cx - u * 0.05f, cy - u * 0.42f),
                            size = Size(u * 0.10f, u * 0.28f),
                            cornerRadius = CornerRadius(u * 0.04f)
                        )
                    }
                }
            }
            drawCircle(LearnYellow, u * 0.075f, Offset(cx, cy - u * 0.12f))
        }

        // --- CORAL LAGOON (+3) ---
        PropVisualKind.CORAL_BRANCH -> {
            drawLine(primary, Offset(cx, cy + u * 0.36f), Offset(cx, cy - u * 0.26f), strokeWidth = u * 0.11f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx, cy + u * 0.10f), Offset(cx - u * 0.24f, cy - u * 0.18f), strokeWidth = u * 0.085f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx, cy + u * 0.02f), Offset(cx + u * 0.24f, cy - u * 0.22f), strokeWidth = u * 0.085f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx - u * 0.15f, cy - u * 0.08f), Offset(cx - u * 0.18f, cy - u * 0.32f), strokeWidth = u * 0.07f, cap = StrokeCap.Round)
            drawCircle(secondary, u * 0.06f, Offset(cx, cy - u * 0.28f))
            drawCircle(secondary, u * 0.055f, Offset(cx - u * 0.24f, cy - u * 0.18f))
            drawCircle(secondary, u * 0.055f, Offset(cx + u * 0.24f, cy - u * 0.22f))
        }
        PropVisualKind.SEA_SEAHORSE -> {
            val body = Path().apply {
                moveTo(cx + u * 0.08f, cy - u * 0.34f)
                cubicTo(cx + u * 0.28f, cy - u * 0.24f, cx + u * 0.16f, cy + u * 0.04f, cx - u * 0.02f, cy + u * 0.16f)
                cubicTo(cx - u * 0.18f, cy + u * 0.28f, cx - u * 0.02f, cy + u * 0.40f, cx + u * 0.14f, cy + u * 0.32f)
                cubicTo(cx - u * 0.04f, cy + u * 0.30f, cx - u * 0.12f, cy + u * 0.12f, cx - u * 0.08f, cy - u * 0.12f)
                cubicTo(cx - u * 0.12f, cy - u * 0.28f, cx - u * 0.02f, cy - u * 0.36f, cx + u * 0.08f, cy - u * 0.34f)
                close()
            }
            drawPath(body, primary)
            // Snout + dorsal fin
            drawRoundRect(primary, Offset(cx - u * 0.24f, cy - u * 0.24f), Size(u * 0.18f, u * 0.08f), CornerRadius(u * 0.04f))
            drawOval(secondary, Offset(cx + u * 0.10f, cy - u * 0.10f), Size(u * 0.14f, u * 0.20f))
            drawCircle(TwilightInk, u * 0.04f, Offset(cx - u * 0.04f, cy - u * 0.24f))
        }
        PropVisualKind.SEA_STARFISH -> {
            val star = Path()
            for (i in 0 until 10) {
                val r = if (i % 2 == 0) u * 0.38f else u * 0.17f
                val angle = (-90.0 + i * 36.0) * PI / 180.0
                val x = cx + (cos(angle) * r).toFloat()
                val y = cy + (sin(angle) * r).toFloat()
                if (i == 0) star.moveTo(x, y) else star.lineTo(x, y)
            }
            star.close()
            drawPath(star, primary)
            drawPath(star, secondary.copy(alpha = 0.55f), style = Stroke(u * 0.04f, join = StrokeJoin.Round))
            drawSmileDots(cx, cy + u * 0.02f, u * 0.14f)
        }

        // --- ENCHANTED FOREST (+4) ---
        PropVisualKind.FOREST_FOX -> {
            val leftEar = Path().apply {
                moveTo(cx - u * 0.26f, cy - u * 0.08f)
                lineTo(cx - u * 0.30f, cy - u * 0.36f)
                lineTo(cx - u * 0.06f, cy - u * 0.20f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(cx + u * 0.26f, cy - u * 0.08f)
                lineTo(cx + u * 0.30f, cy - u * 0.36f)
                lineTo(cx + u * 0.06f, cy - u * 0.20f)
                close()
            }
            drawPath(leftEar, primary)
            drawPath(rightEar, primary)
            drawOval(primary, Offset(cx - u * 0.30f, cy - u * 0.22f), Size(u * 0.60f, u * 0.48f))
            // White cheeks
            drawOval(Color.White, Offset(cx - u * 0.26f, cy + u * 0.02f), Size(u * 0.24f, u * 0.20f))
            drawOval(Color.White, Offset(cx + u * 0.02f, cy + u * 0.02f), Size(u * 0.24f, u * 0.20f))
            drawCircle(TwilightInk, u * 0.045f, Offset(cx - u * 0.12f, cy - u * 0.04f))
            drawCircle(TwilightInk, u * 0.045f, Offset(cx + u * 0.12f, cy - u * 0.04f))
            drawCircle(TwilightInk, u * 0.055f, Offset(cx, cy + u * 0.12f))
        }
        PropVisualKind.FOREST_SQUIRREL -> {
            // Fluffy curled tail
            drawCircle(secondary, u * 0.24f, Offset(cx + u * 0.18f, cy - u * 0.02f))
            drawOval(primary, Offset(cx - u * 0.24f, cy - u * 0.04f), Size(u * 0.36f, u * 0.40f))
            drawCircle(primary, u * 0.18f, Offset(cx - u * 0.08f, cy - u * 0.18f))
            drawOval(primary, Offset(cx - u * 0.20f, cy - u * 0.38f), Size(u * 0.10f, u * 0.14f))
            drawOval(primary, Offset(cx - u * 0.04f, cy - u * 0.38f), Size(u * 0.10f, u * 0.14f))
            drawCircle(TwilightInk, u * 0.04f, Offset(cx - u * 0.12f, cy - u * 0.20f))
            drawCircle(LearnOrange, u * 0.09f, Offset(cx - u * 0.24f, cy + u * 0.04f))
        }
        PropVisualKind.FOREST_PINECONE -> {
            drawOval(primary, Offset(cx - u * 0.22f, cy - u * 0.30f), Size(u * 0.44f, u * 0.62f))
            for (row in -1..2) {
                val yOff = cy + row * u * 0.11f
                drawArc(secondary, 0f, 180f, false, Offset(cx - u * 0.16f, yOff - u * 0.05f), Size(u * 0.16f, u * 0.12f), style = Stroke(u * 0.04f))
                drawArc(secondary, 0f, 180f, false, Offset(cx, yOff - u * 0.05f), Size(u * 0.16f, u * 0.12f), style = Stroke(u * 0.04f))
            }
            drawLine(LearnGreen, Offset(cx, cy - u * 0.30f), Offset(cx + u * 0.05f, cy - u * 0.40f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
        }
        PropVisualKind.FOREST_HEDGEHOG -> {
            // Spikes semicircle
            for (i in 0..6) {
                val ang = (-165.0 + i * 25.0) * PI / 180.0
                val sx = cx + (cos(ang) * u * 0.36f).toFloat()
                val sy = cy + u * 0.08f + (sin(ang) * u * 0.32f).toFloat()
                drawLine(secondary, Offset(cx, cy + u * 0.08f), Offset(sx, sy), strokeWidth = u * 0.09f, cap = StrokeCap.Round)
            }
            drawOval(primary, Offset(cx - u * 0.28f, cy - u * 0.06f), Size(u * 0.56f, u * 0.36f))
            drawCircle(TwilightInk, u * 0.045f, Offset(cx - u * 0.14f, cy + u * 0.08f))
            drawCircle(TwilightInk, u * 0.055f, Offset(cx - u * 0.28f, cy + u * 0.12f))
        }

        // --- CLOUD KINGDOM (+3) ---
        PropVisualKind.SKY_HOT_AIR_BALLOON -> {
            drawLine(TwilightInk, Offset(cx - u * 0.10f, cy + u * 0.12f), Offset(cx - u * 0.08f, cy + u * 0.24f), strokeWidth = u * 0.035f)
            drawLine(TwilightInk, Offset(cx + u * 0.10f, cy + u * 0.12f), Offset(cx + u * 0.08f, cy + u * 0.24f), strokeWidth = u * 0.035f)
            drawRoundRect(LearnBrown, Offset(cx - u * 0.11f, cy + u * 0.24f), Size(u * 0.22f, u * 0.16f), CornerRadius(u * 0.04f))
            drawCircle(primary, u * 0.28f, Offset(cx, cy - u * 0.10f))
            drawOval(secondary, Offset(cx - u * 0.12f, cy - u * 0.38f), Size(u * 0.24f, u * 0.56f))
        }
        PropVisualKind.SKY_LIGHTNING_SMILE -> {
            val bolt = Path().apply {
                moveTo(cx + u * 0.06f, cy - u * 0.38f)
                lineTo(cx - u * 0.20f, cy + u * 0.02f)
                lineTo(cx + u * 0.02f, cy + u * 0.02f)
                lineTo(cx - u * 0.10f, cy + u * 0.38f)
                lineTo(cx + u * 0.22f, cy - u * 0.06f)
                lineTo(cx + u * 0.02f, cy - u * 0.06f)
                close()
            }
            drawPath(bolt, primary)
            drawPath(bolt, secondary, style = Stroke(u * 0.045f, join = StrokeJoin.Round))
            drawSmileDots(cx, cy - u * 0.04f, u * 0.11f)
        }
        PropVisualKind.SKY_KITE -> {
            val tail = Path().apply {
                moveTo(cx, cy + u * 0.24f)
                quadraticTo(cx - u * 0.16f, cy + u * 0.34f, cx + u * 0.08f + flutter * u * 0.08f, cy + u * 0.44f)
            }
            drawPath(tail, secondary, style = Stroke(u * 0.045f, cap = StrokeCap.Round))
            val kite = Path().apply {
                moveTo(cx, cy - u * 0.38f)
                lineTo(cx + u * 0.28f, cy - u * 0.06f)
                lineTo(cx, cy + u * 0.26f)
                lineTo(cx - u * 0.28f, cy - u * 0.06f)
                close()
            }
            drawPath(kite, primary)
            drawLine(Color.White, Offset(cx, cy - u * 0.36f), Offset(cx, cy + u * 0.24f), strokeWidth = u * 0.035f)
            drawLine(Color.White, Offset(cx - u * 0.26f, cy - u * 0.06f), Offset(cx + u * 0.26f, cy - u * 0.06f), strokeWidth = u * 0.035f)
        }

        // --- STAR GALAXY (+4) ---
        PropVisualKind.SPACE_TELESCOPE -> {
            drawLine(TwilightInk, Offset(cx, cy + u * 0.04f), Offset(cx - u * 0.18f, cy + u * 0.38f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
            drawLine(TwilightInk, Offset(cx, cy + u * 0.04f), Offset(cx + u * 0.18f, cy + u * 0.38f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
            rotate(-28f, Offset(cx, cy - u * 0.08f)) {
                drawRoundRect(primary, Offset(cx - u * 0.32f, cy - u * 0.18f), Size(u * 0.62f, u * 0.20f), CornerRadius(u * 0.07f))
                drawRoundRect(secondary, Offset(cx + u * 0.22f, cy - u * 0.22f), Size(u * 0.12f, u * 0.28f), CornerRadius(u * 0.05f))
            }
        }
        PropVisualKind.SPACE_MOON_ROVER -> {
            drawRoundRect(primary, Offset(cx - u * 0.30f, cy - u * 0.08f), Size(u * 0.60f, u * 0.26f), CornerRadius(u * 0.10f))
            drawLine(secondary, Offset(cx + u * 0.16f, cy - u * 0.08f), Offset(cx + u * 0.22f, cy - u * 0.32f), strokeWidth = u * 0.05f, cap = StrokeCap.Round)
            drawCircle(LearnYellow, u * 0.07f, Offset(cx + u * 0.22f, cy - u * 0.32f))
            drawCircle(TwilightInk, u * 0.11f, Offset(cx - u * 0.18f, cy + u * 0.24f))
            drawCircle(TwilightInk, u * 0.11f, Offset(cx + u * 0.18f, cy + u * 0.24f))
            drawCircle(Color.White, u * 0.045f, Offset(cx - u * 0.18f, cy + u * 0.24f))
            drawCircle(Color.White, u * 0.045f, Offset(cx + u * 0.18f, cy + u * 0.24f))
        }
        PropVisualKind.SPACE_SATELLITE -> {
            drawRoundRect(secondary, Offset(cx - u * 0.42f, cy - u * 0.14f), Size(u * 0.26f, u * 0.28f), CornerRadius(u * 0.05f))
            drawRoundRect(secondary, Offset(cx + u * 0.16f, cy - u * 0.14f), Size(u * 0.26f, u * 0.28f), CornerRadius(u * 0.05f))
            drawCircle(primary, u * 0.16f, Offset(cx, cy))
            drawLine(LearnYellow, Offset(cx, cy - u * 0.16f), Offset(cx, cy - u * 0.34f), strokeWidth = u * 0.05f)
            drawCircle(LearnYellow, u * 0.055f, Offset(cx, cy - u * 0.36f))
        }
        PropVisualKind.SPACE_CONSTELLATION -> {
            val pts = listOf(
                Offset(cx - u * 0.28f, cy + u * 0.14f),
                Offset(cx - u * 0.08f, cy - u * 0.18f),
                Offset(cx + u * 0.12f, cy - u * 0.04f),
                Offset(cx + u * 0.28f, cy - u * 0.28f)
            )
            for (i in 0 until pts.lastIndex) {
                drawLine(secondary, pts[i], pts[i + 1], strokeWidth = u * 0.045f, cap = StrokeCap.Round)
            }
            pts.forEach { pt ->
                drawCircle(primary, u * 0.085f, pt)
                drawCircle(Color.White, u * 0.04f, pt)
            }
        }

        // --- DINO VALLEY (+3) ---
        PropVisualKind.DINO_TRICERATOPS -> {
            // Frill & horns
            drawCircle(secondary, u * 0.22f, Offset(cx + u * 0.10f, cy - u * 0.08f))
            drawOval(primary, Offset(cx - u * 0.30f, cy - u * 0.06f), Size(u * 0.48f, u * 0.32f))
            drawCircle(primary, u * 0.20f, Offset(cx + u * 0.16f, cy + u * 0.02f))
            drawLine(Color.White, Offset(cx + u * 0.22f, cy - u * 0.12f), Offset(cx + u * 0.36f, cy - u * 0.28f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
            drawLine(Color.White, Offset(cx + u * 0.28f, cy + u * 0.02f), Offset(cx + u * 0.40f, cy - u * 0.06f), strokeWidth = u * 0.055f, cap = StrokeCap.Round)
            drawCircle(TwilightInk, u * 0.04f, Offset(cx + u * 0.18f, cy - u * 0.02f))
        }
        PropVisualKind.DINO_PTERODACTYL -> {
            val wings = Path().apply {
                moveTo(cx, cy + u * 0.04f)
                lineTo(cx - u * 0.42f, cy - u * 0.22f + flutter * u * 0.10f)
                lineTo(cx - u * 0.16f, cy + u * 0.12f)
                lineTo(cx, cy + u * 0.04f)
                lineTo(cx + u * 0.42f, cy - u * 0.22f + flutter * u * 0.10f)
                lineTo(cx + u * 0.16f, cy + u * 0.12f)
                close()
            }
            drawPath(wings, primary)
            drawOval(secondary, Offset(cx - u * 0.10f, cy - u * 0.10f), Size(u * 0.20f, u * 0.30f))
            val beak = Path().apply {
                moveTo(cx, cy - u * 0.10f)
                lineTo(cx - u * 0.12f, cy - u * 0.30f)
                lineTo(cx + u * 0.10f, cy - u * 0.16f)
                close()
            }
            drawPath(beak, LearnOrange)
        }
        PropVisualKind.DINO_FERN -> {
            drawLine(primary, Offset(cx, cy + u * 0.38f), Offset(cx, cy - u * 0.32f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
            for (i in 0..3) {
                val yOff = cy + u * 0.20f - i * u * 0.14f
                val span = u * (0.28f - i * 0.05f)
                drawOval(secondary, Offset(cx - span, yOff - u * 0.05f), Size(span, u * 0.10f))
                drawOval(primary, Offset(cx, yOff - u * 0.05f), Size(span, u * 0.10f))
            }
        }

        // --- MUSIC TOWN (+3) ---
        PropVisualKind.MUSIC_PIANO -> {
            drawRoundRect(primary, Offset(cx - u * 0.36f, cy - u * 0.22f), Size(u * 0.72f, u * 0.48f), CornerRadius(u * 0.10f))
            drawRoundRect(Color.White, Offset(cx - u * 0.30f, cy - u * 0.04f), Size(u * 0.60f, u * 0.24f), CornerRadius(u * 0.04f))
            for (i in 0..2) {
                drawRect(TwilightInk, Offset(cx - u * 0.20f + i * u * 0.16f, cy - u * 0.04f), Size(u * 0.08f, u * 0.14f))
            }
        }
        PropVisualKind.MUSIC_MARACAS -> {
            rotate(-24f, Offset(cx - u * 0.10f, cy + u * 0.08f)) {
                drawLine(LearnBrown, Offset(cx - u * 0.10f, cy + u * 0.04f), Offset(cx - u * 0.10f, cy + u * 0.36f), strokeWidth = u * 0.07f, cap = StrokeCap.Round)
                drawCircle(primary, u * 0.18f, Offset(cx - u * 0.10f, cy - u * 0.10f))
                drawLine(secondary, Offset(cx - u * 0.26f, cy - u * 0.10f), Offset(cx + u * 0.06f, cy - u * 0.10f), strokeWidth = u * 0.05f)
            }
            rotate(24f, Offset(cx + u * 0.14f, cy + u * 0.08f)) {
                drawLine(LearnBrown, Offset(cx + u * 0.14f, cy + u * 0.04f), Offset(cx + u * 0.14f, cy + u * 0.36f), strokeWidth = u * 0.07f, cap = StrokeCap.Round)
                drawCircle(secondary, u * 0.18f, Offset(cx + u * 0.14f, cy - u * 0.10f))
                drawLine(primary, Offset(cx - u * 0.02f, cy - u * 0.10f), Offset(cx + u * 0.30f, cy - u * 0.10f), strokeWidth = u * 0.05f)
            }
        }
        PropVisualKind.MUSIC_BELL -> {
            val bell = Path().apply {
                moveTo(cx, cy - u * 0.32f)
                cubicTo(cx - u * 0.26f, cy - u * 0.28f, cx - u * 0.24f, cy + u * 0.14f, cx - u * 0.34f, cy + u * 0.22f)
                lineTo(cx + u * 0.34f, cy + u * 0.22f)
                cubicTo(cx + u * 0.24f, cy + u * 0.14f, cx + u * 0.26f, cy - u * 0.28f, cx, cy - u * 0.32f)
                close()
            }
            drawPath(bell, primary)
            drawCircle(secondary, u * 0.08f, Offset(cx, cy + u * 0.26f))
            drawCircle(Color.White.copy(alpha = 0.65f), u * 0.05f, Offset(cx - u * 0.10f, cy - u * 0.12f))
        }

        // --- SWEET BAKERY (+3) ---
        PropVisualKind.BAKERY_PRETZEL -> {
            drawOval(primary, Offset(cx - u * 0.30f, cy - u * 0.24f), Size(u * 0.60f, u * 0.48f), style = Stroke(u * 0.11f))
            drawCircle(primary, u * 0.13f, Offset(cx - u * 0.14f, cy - u * 0.04f), style = Stroke(u * 0.09f))
            drawCircle(primary, u * 0.13f, Offset(cx + u * 0.14f, cy - u * 0.04f), style = Stroke(u * 0.09f))
            drawCircle(Color.White, u * 0.035f, Offset(cx - u * 0.16f, cy - u * 0.20f))
            drawCircle(Color.White, u * 0.035f, Offset(cx + u * 0.16f, cy - u * 0.20f))
            drawCircle(Color.White, u * 0.035f, Offset(cx, cy + u * 0.20f))
        }
        PropVisualKind.BAKERY_CROISSANT -> {
            drawArc(primary, 195f, 150f, false, Offset(cx - u * 0.34f, cy - u * 0.20f), Size(u * 0.68f, u * 0.46f), style = Stroke(u * 0.20f, cap = StrokeCap.Round))
            drawOval(secondary, Offset(cx - u * 0.14f, cy - u * 0.24f), Size(u * 0.28f, u * 0.24f))
        }
        PropVisualKind.BAKERY_WAFFLE -> {
            drawRoundRect(primary, Offset(cx - u * 0.30f, cy - u * 0.30f), Size(u * 0.60f, u * 0.60f), CornerRadius(u * 0.12f))
            for (r in 0..1) {
                for (c in 0..1) {
                    drawRoundRect(
                        color = secondary.copy(alpha = 0.7f),
                        topLeft = Offset(cx - u * 0.20f + c * u * 0.22f, cy - u * 0.20f + r * u * 0.22f),
                        size = Size(u * 0.18f, u * 0.18f),
                        cornerRadius = CornerRadius(u * 0.04f)
                    )
                }
            }
            drawCircle(LearnYellow, u * 0.10f, Offset(cx, cy))
        }
        else -> drawExtraPropVisual3(kind, cx, cy, u, primary, secondary, flutter)
    }
}

private fun DrawScope.drawSmileDots(cx: Float, cy: Float, scale: Float) {
    drawCircle(TwilightInk, scale * 0.24f, Offset(cx - scale * 0.45f, cy - scale * 0.16f))
    drawCircle(TwilightInk, scale * 0.24f, Offset(cx + scale * 0.45f, cy - scale * 0.16f))
    val smile = Path().apply {
        moveTo(cx - scale * 0.38f, cy + scale * 0.20f)
        quadraticTo(cx, cy + scale * 0.54f, cx + scale * 0.38f, cy + scale * 0.20f)
    }
    drawPath(smile, TwilightInk, style = Stroke(width = scale * 0.18f, cap = StrokeCap.Round))
}
