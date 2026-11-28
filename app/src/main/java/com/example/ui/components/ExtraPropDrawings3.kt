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

internal fun DrawScope.drawExtraPropVisual3(
    kind: PropVisualKind,
    cx: Float,
    cy: Float,
    u: Float,
    primary: Color,
    secondary: Color,
    flutter: Float
) {
    when (kind) {
        // --- SUNNY FARM (9) ---
        PropVisualKind.FARM_BARN -> {
            // Roof
            val roof = Path().apply {
                moveTo(cx, cy - u * 0.36f)
                lineTo(cx + u * 0.38f, cy - u * 0.06f)
                lineTo(cx - u * 0.38f, cy - u * 0.06f)
                close()
            }
            drawPath(roof, primary)
            drawPath(roof, Color.White, style = Stroke(u * 0.035f, join = StrokeJoin.Round))
            // Body
            drawRoundRect(primary, Offset(cx - u * 0.30f, cy - u * 0.08f), Size(u * 0.60f, u * 0.42f), CornerRadius(u * 0.05f))
            // Barn doors with white X
            drawRoundRect(secondary, Offset(cx - u * 0.14f, cy + u * 0.06f), Size(u * 0.28f, u * 0.28f), CornerRadius(u * 0.03f))
            drawLine(Color.White, Offset(cx - u * 0.13f, cy + u * 0.07f), Offset(cx + u * 0.13f, cy + u * 0.33f), strokeWidth = u * 0.035f)
            drawLine(Color.White, Offset(cx + u * 0.13f, cy + u * 0.07f), Offset(cx - u * 0.13f, cy + u * 0.33f), strokeWidth = u * 0.035f)
            // Loft window
            drawRect(Color.White, Offset(cx - u * 0.07f, cy - u * 0.22f), Size(u * 0.14f, u * 0.10f))
        }
        PropVisualKind.FARM_TRACTOR -> {
            // Exhaust pipe + puff
            drawRoundRect(TwilightInk, Offset(cx + u * 0.12f, cy - u * 0.30f), Size(u * 0.06f, u * 0.18f), CornerRadius(u * 0.02f))
            drawCircle(Color.White.copy(alpha = 0.85f), u * 0.06f, Offset(cx + u * 0.17f, cy - u * 0.37f))
            // Cab + Hood
            drawRoundRect(primary.copy(alpha = 0.85f), Offset(cx - u * 0.24f, cy - u * 0.28f), Size(u * 0.26f, u * 0.24f), CornerRadius(u * 0.05f))
            drawRect(Color(0xFFDFF6FF), Offset(cx - u * 0.19f, cy - u * 0.23f), Size(u * 0.16f, u * 0.13f))
            drawRoundRect(primary, Offset(cx - u * 0.28f, cy - u * 0.06f), Size(u * 0.56f, u * 0.22f), CornerRadius(u * 0.06f))
            // Big back wheel & small front wheel
            drawCircle(TwilightInk, u * 0.17f, Offset(cx - u * 0.16f, cy + u * 0.18f))
            drawCircle(secondary, u * 0.08f, Offset(cx - u * 0.16f, cy + u * 0.18f))
            drawCircle(TwilightInk, u * 0.11f, Offset(cx + u * 0.20f, cy + u * 0.24f))
            drawCircle(secondary, u * 0.05f, Offset(cx + u * 0.20f, cy + u * 0.24f))
        }
        PropVisualKind.FARM_ROOSTER -> {
            // Comb
            drawCircle(LearnRed, u * 0.07f, Offset(cx - u * 0.06f, cy - u * 0.30f))
            drawCircle(LearnRed, u * 0.08f, Offset(cx + u * 0.02f, cy - u * 0.33f))
            drawCircle(LearnRed, u * 0.06f, Offset(cx + u * 0.09f, cy - u * 0.28f))
            // Tail feathers
            rotate(-18f + flutter * 0.2f, pivot = Offset(cx - u * 0.16f, cy + u * 0.05f)) {
                drawOval(LearnTeal, Offset(cx - u * 0.38f, cy - u * 0.16f), Size(u * 0.24f, u * 0.12f))
                drawOval(secondary, Offset(cx - u * 0.36f, cy - u * 0.04f), Size(u * 0.22f, u * 0.11f))
            }
            // Body + Head
            drawOval(primary, Offset(cx - u * 0.24f, cy - u * 0.06f), Size(u * 0.44f, u * 0.32f))
            drawCircle(primary, u * 0.16f, Offset(cx + u * 0.02f, cy - u * 0.15f))
            // Beak & eye
            val beak = Path().apply {
                moveTo(cx + u * 0.16f, cy - u * 0.17f)
                lineTo(cx + u * 0.30f, cy - u * 0.13f)
                lineTo(cx + u * 0.16f, cy - u * 0.09f)
                close()
            }
            drawPath(beak, LearnYellow)
            drawCircle(TwilightInk, u * 0.035f, Offset(cx + u * 0.08f, cy - u * 0.17f))
            // Legs
            drawLine(LearnOrange, Offset(cx - u * 0.06f, cy + u * 0.24f), Offset(cx - u * 0.06f, cy + u * 0.38f), strokeWidth = u * 0.04f, cap = StrokeCap.Round)
            drawLine(LearnOrange, Offset(cx + u * 0.08f, cy + u * 0.24f), Offset(cx + u * 0.08f, cy + u * 0.38f), strokeWidth = u * 0.04f, cap = StrokeCap.Round)
        }
        PropVisualKind.FARM_PIG -> {
            // Ears
            drawOval(primary, Offset(cx - u * 0.30f, cy - u * 0.32f), Size(u * 0.16f, u * 0.22f))
            drawOval(primary, Offset(cx + u * 0.14f, cy - u * 0.32f), Size(u * 0.16f, u * 0.22f))
            // Head
            drawCircle(primary, u * 0.32f, Offset(cx, cy + u * 0.02f))
            // Snout
            drawOval(secondary, Offset(cx - u * 0.14f, cy + u * 0.02f), Size(u * 0.28f, u * 0.19f))
            drawCircle(TwilightInk, u * 0.03f, Offset(cx - u * 0.05f, cy + u * 0.11f))
            drawCircle(TwilightInk, u * 0.03f, Offset(cx + u * 0.05f, cy + u * 0.11f))
            // Eyes
            drawCircle(TwilightInk, u * 0.045f, Offset(cx - u * 0.13f, cy - u * 0.09f))
            drawCircle(TwilightInk, u * 0.045f, Offset(cx + u * 0.13f, cy - u * 0.09f))
        }
        PropVisualKind.FARM_CARROT -> {
            // Leafy top
            drawOval(secondary, Offset(cx - u * 0.14f, cy - u * 0.40f), Size(u * 0.12f, u * 0.22f))
            drawOval(secondary, Offset(cx + u * 0.02f, cy - u * 0.40f), Size(u * 0.12f, u * 0.22f))
            drawOval(secondary, Offset(cx - u * 0.05f, cy - u * 0.44f), Size(u * 0.10f, u * 0.24f))
            // Carrot cone
            val carrot = Path().apply {
                moveTo(cx - u * 0.20f, cy - u * 0.22f)
                lineTo(cx + u * 0.20f, cy - u * 0.22f)
                lineTo(cx, cy + u * 0.40f)
                close()
            }
            drawPath(carrot, primary)
            drawLine(Color.White.copy(alpha = 0.45f), Offset(cx - u * 0.11f, cy - u * 0.08f), Offset(cx + u * 0.02f, cy - u * 0.08f), strokeWidth = u * 0.03f, cap = StrokeCap.Round)
            drawLine(Color.White.copy(alpha = 0.45f), Offset(cx - u * 0.06f, cy + u * 0.08f), Offset(cx + u * 0.05f, cy + u * 0.08f), strokeWidth = u * 0.03f, cap = StrokeCap.Round)
        }
        PropVisualKind.FARM_CORN -> {
            // Golden cob
            drawOval(primary, Offset(cx - u * 0.14f, cy - u * 0.34f), Size(u * 0.28f, u * 0.60f))
            // Kernel grid dots
            for (r in -1..1) {
                drawCircle(LearnOrange.copy(alpha = 0.45f), u * 0.03f, Offset(cx - u * 0.05f, cy + r * u * 0.12f - u * 0.04f))
                drawCircle(LearnOrange.copy(alpha = 0.45f), u * 0.03f, Offset(cx + u * 0.05f, cy + r * u * 0.12f - u * 0.04f))
            }
            // Husks
            val leftLeaf = Path().apply {
                moveTo(cx, cy + u * 0.36f)
                quadraticTo(cx - u * 0.34f, cy + u * 0.14f, cx - u * 0.22f, cy - u * 0.14f)
                quadraticTo(cx - u * 0.08f, cy + u * 0.10f, cx, cy + u * 0.36f)
                close()
            }
            val rightLeaf = Path().apply {
                moveTo(cx, cy + u * 0.36f)
                quadraticTo(cx + u * 0.34f, cy + u * 0.14f, cx + u * 0.22f, cy - u * 0.14f)
                quadraticTo(cx + u * 0.08f, cy + u * 0.10f, cx, cy + u * 0.36f)
                close()
            }
            drawPath(leftLeaf, secondary)
            drawPath(rightLeaf, secondary)
        }
        PropVisualKind.FARM_MILK_JUG -> {
            // Handle
            drawArc(secondary, -70f, 160f, false, Offset(cx + u * 0.08f, cy - u * 0.12f), Size(u * 0.22f, u * 0.28f), style = Stroke(u * 0.06f, cap = StrokeCap.Round))
            // Bottle
            drawRoundRect(Color.White, Offset(cx - u * 0.20f, cy - u * 0.14f), Size(u * 0.40f, u * 0.48f), CornerRadius(u * 0.10f))
            drawRoundRect(Color.White, Offset(cx - u * 0.12f, cy - u * 0.32f), Size(u * 0.24f, u * 0.22f), CornerRadius(u * 0.05f))
            drawRoundRect(primary, Offset(cx - u * 0.14f, cy - u * 0.36f), Size(u * 0.28f, u * 0.08f), CornerRadius(u * 0.04f))
            drawRoundRect(primary.copy(alpha = 0.30f), Offset(cx - u * 0.20f, cy - u * 0.14f), Size(u * 0.40f, u * 0.48f), CornerRadius(u * 0.10f), style = Stroke(u * 0.03f))
            drawCircle(primary, u * 0.09f, Offset(cx, cy + u * 0.10f))
        }
        PropVisualKind.FARM_HAY -> {
            // Golden haystack bale
            drawRoundRect(primary, Offset(cx - u * 0.32f, cy - u * 0.18f), Size(u * 0.64f, u * 0.46f), CornerRadius(u * 0.12f))
            drawLine(secondary, Offset(cx - u * 0.14f, cy - u * 0.18f), Offset(cx - u * 0.14f, cy + u * 0.28f), strokeWidth = u * 0.05f)
            drawLine(secondary, Offset(cx + u * 0.14f, cy - u * 0.18f), Offset(cx + u * 0.14f, cy + u * 0.28f), strokeWidth = u * 0.05f)
            drawLine(Color.White.copy(alpha = 0.55f), Offset(cx - u * 0.24f, cy - u * 0.04f), Offset(cx + u * 0.24f, cy + u * 0.04f), strokeWidth = u * 0.03f, cap = StrokeCap.Round)
            drawLine(Color.White.copy(alpha = 0.55f), Offset(cx - u * 0.22f, cy + u * 0.14f), Offset(cx + u * 0.22f, cy + u * 0.10f), strokeWidth = u * 0.03f, cap = StrokeCap.Round)
        }
        PropVisualKind.FARM_CHICK -> {
            // Fluffy chick
            drawCircle(primary, u * 0.24f, Offset(cx, cy + u * 0.08f))
            drawCircle(primary, u * 0.18f, Offset(cx, cy - u * 0.14f))
            // Wings
            rotate(flutter * 0.4f, pivot = Offset(cx, cy + u * 0.06f)) {
                drawOval(secondary.copy(alpha = 0.65f), Offset(cx - u * 0.30f, cy - u * 0.02f), Size(u * 0.14f, u * 0.18f))
                drawOval(secondary.copy(alpha = 0.65f), Offset(cx + u * 0.16f, cy - u * 0.02f), Size(u * 0.14f, u * 0.18f))
            }
            // Eyes + orange beak
            drawCircle(TwilightInk, u * 0.035f, Offset(cx - u * 0.07f, cy - u * 0.17f))
            drawCircle(TwilightInk, u * 0.035f, Offset(cx + u * 0.07f, cy - u * 0.17f))
            val beak = Path().apply {
                moveTo(cx - u * 0.06f, cy - u * 0.11f)
                lineTo(cx + u * 0.06f, cy - u * 0.11f)
                lineTo(cx, cy - u * 0.03f)
                close()
            }
            drawPath(beak, secondary)
        }

        // --- ARCTIC ICE (9) ---
        PropVisualKind.ARCTIC_PENGUIN -> {
            drawOval(primary, Offset(cx - u * 0.26f, cy - u * 0.30f), Size(u * 0.52f, u * 0.64f))
            drawOval(Color.White, Offset(cx - u * 0.17f, cy - u * 0.12f), Size(u * 0.34f, u * 0.42f))
            drawCircle(Color.White, u * 0.065f, Offset(cx - u * 0.09f, cy - u * 0.15f))
            drawCircle(Color.White, u * 0.065f, Offset(cx + u * 0.09f, cy - u * 0.15f))
            drawCircle(TwilightInk, u * 0.032f, Offset(cx - u * 0.09f, cy - u * 0.15f))
            drawCircle(TwilightInk, u * 0.032f, Offset(cx + u * 0.09f, cy - u * 0.15f))
            val beak = Path().apply {
                moveTo(cx - u * 0.06f, cy - u * 0.08f)
                lineTo(cx + u * 0.06f, cy - u * 0.08f)
                lineTo(cx, cy + u * 0.01f)
                close()
            }
            drawPath(beak, secondary)
            drawOval(secondary, Offset(cx - u * 0.20f, cy + u * 0.28f), Size(u * 0.15f, u * 0.09f))
            drawOval(secondary, Offset(cx + u * 0.05f, cy + u * 0.28f), Size(u * 0.15f, u * 0.09f))
        }
        PropVisualKind.ARCTIC_POLAR_BEAR -> {
            drawCircle(Color.White, u * 0.13f, Offset(cx - u * 0.24f, cy - u * 0.22f))
            drawCircle(Color.White, u * 0.13f, Offset(cx + u * 0.24f, cy - u * 0.22f))
            drawCircle(primary.copy(alpha = 0.45f), u * 0.07f, Offset(cx - u * 0.24f, cy - u * 0.22f))
            drawCircle(primary.copy(alpha = 0.45f), u * 0.07f, Offset(cx + u * 0.24f, cy - u * 0.22f))
            drawCircle(Color.White, u * 0.31f, Offset(cx, cy + u * 0.04f))
            drawCircle(primary.copy(alpha = 0.35f), u * 0.31f, Offset(cx, cy + u * 0.04f), style = Stroke(u * 0.03f))
            drawCircle(TwilightInk, u * 0.045f, Offset(cx - u * 0.11f, cy - u * 0.03f))
            drawCircle(TwilightInk, u * 0.045f, Offset(cx + u * 0.11f, cy - u * 0.03f))
            drawOval(secondary.copy(alpha = 0.35f), Offset(cx - u * 0.12f, cy + u * 0.04f), Size(u * 0.24f, u * 0.17f))
            drawCircle(TwilightInk, u * 0.05f, Offset(cx, cy + u * 0.08f))
        }
        PropVisualKind.ARCTIC_IGLOO -> {
            // Snow dome
            drawArc(Color.White, 180f, 180f, true, Offset(cx - u * 0.36f, cy - u * 0.24f), Size(u * 0.72f, u * 0.68f))
            drawArc(primary.copy(alpha = 0.45f), 180f, 180f, false, Offset(cx - u * 0.36f, cy - u * 0.24f), Size(u * 0.72f, u * 0.68f), style = Stroke(u * 0.035f))
            // Brick lines
            drawLine(primary.copy(alpha = 0.40f), Offset(cx - u * 0.28f, cy - u * 0.06f), Offset(cx + u * 0.28f, cy - u * 0.06f), strokeWidth = u * 0.025f)
            drawLine(primary.copy(alpha = 0.40f), Offset(cx - u * 0.34f, cy + u * 0.08f), Offset(cx + u * 0.34f, cy + u * 0.08f), strokeWidth = u * 0.025f)
            // Entrance tunnel
            drawArc(secondary, 180f, 180f, true, Offset(cx - u * 0.14f, cy + u * 0.02f), Size(u * 0.28f, u * 0.30f))
        }
        PropVisualKind.ARCTIC_NARWHAL -> {
            // Spiral tusk
            val tusk = Path().apply {
                moveTo(cx + u * 0.16f, cy - u * 0.08f)
                lineTo(cx + u * 0.44f, cy - u * 0.30f)
                lineTo(cx + u * 0.12f, cy - u * 0.01f)
                close()
            }
            drawPath(tusk, secondary)
            // Body + tail
            drawOval(primary, Offset(cx - u * 0.26f, cy - u * 0.14f), Size(u * 0.50f, u * 0.34f))
            val tail = Path().apply {
                moveTo(cx - u * 0.22f, cy + u * 0.03f)
                lineTo(cx - u * 0.40f, cy - u * 0.12f)
                lineTo(cx - u * 0.40f, cy + u * 0.18f)
                close()
            }
            drawPath(tail, primary)
            drawCircle(Color.White, u * 0.045f, Offset(cx + u * 0.11f, cy - u * 0.02f))
            drawCircle(TwilightInk, u * 0.025f, Offset(cx + u * 0.11f, cy - u * 0.02f))
        }
        PropVisualKind.ARCTIC_SLED -> {
            // Wooden deck
            drawRoundRect(primary, Offset(cx - u * 0.34f, cy - u * 0.06f), Size(u * 0.68f, u * 0.14f), CornerRadius(u * 0.05f))
            // Struts
            drawLine(secondary, Offset(cx - u * 0.20f, cy + u * 0.08f), Offset(cx - u * 0.20f, cy + u * 0.24f), strokeWidth = u * 0.05f)
            drawLine(secondary, Offset(cx + u * 0.18f, cy + u * 0.08f), Offset(cx + u * 0.18f, cy + u * 0.24f), strokeWidth = u * 0.05f)
            // Runners
            drawLine(secondary, Offset(cx - u * 0.36f, cy + u * 0.24f), Offset(cx + u * 0.28f, cy + u * 0.24f), strokeWidth = u * 0.06f, cap = StrokeCap.Round)
            drawArc(secondary, -90f, 180f, false, Offset(cx + u * 0.16f, cy + u * 0.04f), Size(u * 0.22f, u * 0.20f), style = Stroke(u * 0.06f, cap = StrokeCap.Round))
        }
        PropVisualKind.ARCTIC_SEAL -> {
            // Cute seal pup
            drawOval(primary, Offset(cx - u * 0.30f, cy - u * 0.04f), Size(u * 0.56f, u * 0.30f))
            drawCircle(primary, u * 0.19f, Offset(cx + u * 0.12f, cy - u * 0.12f))
            // Flippers
            drawOval(secondary, Offset(cx - u * 0.10f, cy + u * 0.16f), Size(u * 0.20f, u * 0.12f))
            // Eyes + whiskers + nose
            drawCircle(TwilightInk, u * 0.035f, Offset(cx + u * 0.07f, cy - u * 0.16f))
            drawCircle(TwilightInk, u * 0.035f, Offset(cx + u * 0.20f, cy - u * 0.16f))
            drawCircle(TwilightInk, u * 0.04f, Offset(cx + u * 0.16f, cy - u * 0.07f))
        }
        PropVisualKind.ARCTIC_AURORA -> {
            // Shimmering aurora ribbons + stars
            val ribbon1 = Path().apply {
                moveTo(cx - u * 0.36f, cy + u * 0.06f)
                cubicTo(cx - u * 0.14f, cy - u * 0.36f, cx + u * 0.14f, cy + u * 0.24f, cx + u * 0.36f, cy - u * 0.14f)
            }
            val ribbon2 = Path().apply {
                moveTo(cx - u * 0.32f, cy + u * 0.22f)
                cubicTo(cx - u * 0.10f, cy - u * 0.16f, cx + u * 0.16f, cy + u * 0.34f, cx + u * 0.34f, cy + u * 0.04f)
            }
            drawPath(ribbon1, primary, style = Stroke(u * 0.13f, cap = StrokeCap.Round))
            drawPath(ribbon2, secondary.copy(alpha = 0.85f), style = Stroke(u * 0.11f, cap = StrokeCap.Round))
            drawStarShape(Offset(cx - u * 0.18f, cy - u * 0.26f), u * 0.08f, u * 0.035f, LearnYellow)
            drawStarShape(Offset(cx + u * 0.20f, cy - u * 0.28f), u * 0.07f, u * 0.03f, Color.White)
        }
        PropVisualKind.ARCTIC_PINE_SNOWY -> {
            // Trunk
            drawRoundRect(LearnBrown, Offset(cx - u * 0.07f, cy + u * 0.20f), Size(u * 0.14f, u * 0.18f), CornerRadius(u * 0.03f))
            // Bottom & top evergreen tiers
            val lower = Path().apply {
                moveTo(cx, cy - u * 0.14f)
                lineTo(cx + u * 0.32f, cy + u * 0.24f)
                lineTo(cx - u * 0.32f, cy + u * 0.24f)
                close()
            }
            val upper = Path().apply {
                moveTo(cx, cy - u * 0.38f)
                lineTo(cx + u * 0.24f, cy - u * 0.02f)
                lineTo(cx - u * 0.24f, cy - u * 0.02f)
                close()
            }
            drawPath(lower, primary)
            drawPath(upper, primary)
            // Snow caps
            val snowCap = Path().apply {
                moveTo(cx, cy - u * 0.38f)
                lineTo(cx + u * 0.13f, cy - u * 0.18f)
                lineTo(cx, cy - u * 0.23f)
                lineTo(cx - u * 0.13f, cy - u * 0.18f)
                close()
            }
            drawPath(snowCap, Color.White)
        }
        PropVisualKind.ARCTIC_ICICLE -> {
            val crystal = Path().apply {
                moveTo(cx - u * 0.26f, cy - u * 0.32f)
                lineTo(cx + u * 0.26f, cy - u * 0.32f)
                lineTo(cx + u * 0.12f, cy + u * 0.02f)
                lineTo(cx, cy + u * 0.38f)
                lineTo(cx - u * 0.12f, cy + u * 0.02f)
                close()
            }
            drawPath(crystal, primary)
            drawPath(crystal, Color.White, style = Stroke(u * 0.03f, join = StrokeJoin.Round))
            drawLine(Color.White.copy(alpha = 0.85f), Offset(cx - u * 0.08f, cy - u * 0.22f), Offset(cx - u * 0.02f, cy + u * 0.18f), strokeWidth = u * 0.04f, cap = StrokeCap.Round)
        }
        else -> Unit
    }
}
