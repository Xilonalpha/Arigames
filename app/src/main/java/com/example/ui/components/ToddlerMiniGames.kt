package com.example.ui.components

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.CoverStyle
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.ActiveStoryState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun PeekABooStage(
    scene: StoryScene,
    mechanic: SceneMechanic.PeekABoo,
    story: ActiveStoryState,
    lang: AppLanguage,
    onPeekSpot: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "peek_wiggle")
    val wigglePhase by infinite.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "peek_phase"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Surface(
            color = Color.White.copy(alpha = 0.94f),
            shape = RoundedCornerShape(50),
            shadowElevation = 4.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
            ) {
                Icon(Icons.Rounded.Visibility, contentDescription = null, tint = MagicPlum)
                Text(
                    text = Localization.peekABooProgress(
                        story.peekRevealedIds.size,
                        scene.props.size,
                        lang
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        val rows = if (scene.props.size <= 3) listOf(scene.props) else scene.props.chunked(2)
        rows.forEachIndexed { rowIndex, rowProps ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                rowProps.forEachIndexed { colIndex, prop ->
                    val idx = rowIndex * 2 + colIndex
                    val isRevealed = prop.id in story.peekRevealedIds
                    val scale by animateFloatAsState(
                        targetValue = if (isRevealed) 1.05f else 1f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "peek_scale_${prop.id}"
                    )
                    val tilt = if (isRevealed) 0f else wigglePhase * (if (idx % 2 == 0) 4.5f else -4.5f)

                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isRevealed) Color(0xFFFFFBE8) else Color.White.copy(alpha = 0.94f)
                        ),
                        border = BorderStroke(
                            width = if (isRevealed) 3.dp else 2.5.dp,
                            color = if (isRevealed) MeadowMint else prop.tintColor.copy(alpha = 0.65f)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isRevealed) 10.dp else 5.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(162.dp)
                            .scale(scale)
                            .rotate(tilt)
                            .testTag("peek_spot_${prop.id}")
                            .clickable(enabled = !isRevealed) { onPeekSpot(prop) }
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxSize().padding(10.dp)
                            ) {
                                if (isRevealed) {
                                    StoryPropCanvas(prop = prop, modifier = Modifier.size(92.dp))
                                    Spacer(Modifier.height(6.dp))
                                    Surface(
                                        color = prop.tintColor.copy(alpha = 0.16f),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = prop.label.get(lang),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = TwilightInk,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 3.dp)
                                        )
                                    }
                                } else {
                                    PeekCoverCanvas(
                                        coverStyle = mechanic.coverStyle,
                                        accentColor = prop.tintColor,
                                        modifier = Modifier.size(98.dp)
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Surface(
                                        color = SunburstGold.copy(alpha = 0.25f),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = Localization.peekTapToOpen(lang),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = TwilightInk,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                            if (isRevealed) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = MeadowMint,
                                    modifier = Modifier.align(Alignment.TopEnd).padding(10.dp).size(26.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PeekCoverCanvas(
    coverStyle: CoverStyle,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        when (coverStyle) {
            CoverStyle.BUSH -> {
                drawCircle(LearnGreen.copy(alpha = 0.85f), radius = w * 0.28f, center = Offset(cx - w * 0.18f, cy + h * 0.10f))
                drawCircle(LearnGreen.copy(alpha = 0.90f), radius = w * 0.28f, center = Offset(cx + w * 0.18f, cy + h * 0.10f))
                drawCircle(MeadowMint, radius = w * 0.34f, center = Offset(cx, cy - h * 0.02f))
                // Little blossoms
                drawCircle(accentColor, radius = w * 0.06f, center = Offset(cx - w * 0.16f, cy - h * 0.06f))
                drawCircle(LearnYellow, radius = w * 0.06f, center = Offset(cx + w * 0.15f, cy - h * 0.04f))
                // Peeking eyes
                drawCircle(Color.White, radius = w * 0.065f, center = Offset(cx - w * 0.08f, cy + h * 0.08f))
                drawCircle(Color.White, radius = w * 0.065f, center = Offset(cx + w * 0.08f, cy + h * 0.08f))
                drawCircle(TwilightInk, radius = w * 0.032f, center = Offset(cx - w * 0.08f, cy + h * 0.08f))
                drawCircle(TwilightInk, radius = w * 0.032f, center = Offset(cx + w * 0.08f, cy + h * 0.08f))
            }
            CoverStyle.SHELL -> {
                val path = Path().apply {
                    moveTo(cx - w * 0.36f, cy + h * 0.18f)
                    quadraticTo(cx - w * 0.42f, cy - h * 0.26f, cx, cy - h * 0.34f)
                    quadraticTo(cx + w * 0.42f, cy - h * 0.26f, cx + w * 0.36f, cy + h * 0.18f)
                    close()
                }
                drawPath(path, brush = Brush.verticalGradient(listOf(LearnPink, accentColor)))
                for (i in -2..2) {
                    drawLine(
                        color = Color.White.copy(alpha = 0.65f),
                        start = Offset(cx, cy + h * 0.22f),
                        end = Offset(cx + i * w * 0.12f, cy - h * 0.24f),
                        strokeWidth = 4f,
                        cap = StrokeCap.Round
                    )
                }
                drawRoundRect(
                    color = SunburstGold,
                    topLeft = Offset(cx - w * 0.26f, cy + h * 0.14f),
                    size = Size(w * 0.52f, h * 0.14f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
            }
            CoverStyle.CLOUD -> {
                drawCircle(Color(0xFFEAF6FF), radius = w * 0.24f, center = Offset(cx - w * 0.20f, cy + h * 0.06f))
                drawCircle(Color.White, radius = w * 0.30f, center = Offset(cx, cy - h * 0.04f))
                drawCircle(Color(0xFFEAF6FF), radius = w * 0.23f, center = Offset(cx + w * 0.20f, cy + h * 0.06f))
                drawCircle(SunburstGold, radius = w * 0.065f, center = Offset(cx - w * 0.15f, cy - h * 0.20f))
                drawCircle(accentColor, radius = w * 0.055f, center = Offset(cx + w * 0.18f, cy - h * 0.18f))
            }
            CoverStyle.GIFT_BOX -> {
                drawRoundRect(
                    color = accentColor,
                    topLeft = Offset(cx - w * 0.32f, cy - h * 0.16f),
                    size = Size(w * 0.64f, h * 0.52f),
                    cornerRadius = CornerRadius(16f, 16f)
                )
                drawRoundRect(
                    color = accentColor.copy(alpha = 0.85f),
                    topLeft = Offset(cx - w * 0.36f, cy - h * 0.24f),
                    size = Size(w * 0.72f, h * 0.16f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                drawRect(
                    color = SunburstGold,
                    topLeft = Offset(cx - w * 0.06f, cy - h * 0.24f),
                    size = Size(w * 0.12f, h * 0.60f)
                )
                drawCircle(SunburstGold, radius = w * 0.09f, center = Offset(cx - w * 0.10f, cy - h * 0.28f))
                drawCircle(SunburstGold, radius = w * 0.09f, center = Offset(cx + w * 0.10f, cy - h * 0.28f))
            }
        }
    }
}

@Composable
fun MagicPotionMixStage(
    scene: StoryScene,
    mechanic: SceneMechanic.MagicPotionMix,
    story: ActiveStoryState,
    lang: AppLanguage,
    onMixIngredient: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "potion_bubbles")
    val bubbleT by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "potion_bubble_t"
    )

    val addedProps = scene.props.filter { it.id in story.mixedIngredientIds }
    val allMixed = addedProps.size >= scene.props.size && scene.props.isNotEmpty()

    val targetLiquidColor = when {
        allMixed -> mechanic.resultProp.tintColor
        addedProps.isEmpty() -> Color(0xFFDDE8FF)
        addedProps.size == 1 -> addedProps.first().tintColor
        else -> lerp(addedProps[0].tintColor, addedProps[1].tintColor, 0.5f)
    }
    val liquidColor by animateColorAsState(
        targetValue = targetLiquidColor,
        animationSpec = tween(450),
        label = "cauldron_liquid_color"
    )
    val cauldronScale by animateFloatAsState(
        targetValue = if (allMixed) 1.09f else 1f + addedProps.size * 0.04f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "cauldron_scale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Surface(
            color = Color.White.copy(alpha = 0.94f),
            shape = RoundedCornerShape(50),
            shadowElevation = 4.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
            ) {
                Icon(Icons.Rounded.Science, contentDescription = null, tint = BerryCoral)
                Text(
                    text = Localization.potionMixCounter(addedProps.size, scene.props.size, lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Bubbling Magic Cauldron (transforms into the combined Result Prop when done!)
        Card(
            shape = CircleShape,
            colors = CardDefaults.cardColors(
                containerColor = if (allMixed) Color(0xFFFFF8DC) else Color.White.copy(alpha = 0.96f)
            ),
            border = BorderStroke(4.dp, if (allMixed) SunburstGold else liquidColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            modifier = Modifier
                .size(182.dp)
                .scale(cauldronScale)
                .testTag("magic_cauldron")
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                if (allMixed) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        StoryPropCanvas(prop = mechanic.resultProp, modifier = Modifier.size(106.dp))
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = mechanic.resultProp.label.get(lang),
                            style = MaterialTheme.typography.titleSmall,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Canvas(modifier = Modifier.fillMaxSize().padding(18.dp)) {
                        val w = size.width
                        val h = size.height
                        val cx = w / 2f
                        val cy = h / 2f
                        // Pot body
                        drawOval(
                            color = mechanic.cauldronColor,
                            topLeft = Offset(w * 0.14f, h * 0.30f),
                            size = Size(w * 0.72f, h * 0.56f)
                        )
                        // Rim
                        drawRoundRect(
                            color = mechanic.cauldronColor.copy(alpha = 0.9f),
                            topLeft = Offset(w * 0.18f, h * 0.24f),
                            size = Size(w * 0.64f, h * 0.12f),
                            cornerRadius = CornerRadius(14f, 14f)
                        )
                        // Glowing liquid pool
                        drawOval(
                            color = liquidColor,
                            topLeft = Offset(w * 0.22f, h * 0.25f),
                            size = Size(w * 0.56f, h * 0.11f)
                        )
                        // Rising animated bubbles
                        repeat(4) { i ->
                            val progress = (bubbleT + i * 0.25f) % 1f
                            val bx = cx + sin(progress * 2 * PI + i).toFloat() * w * 0.18f
                            val by = h * 0.28f - progress * h * 0.24f
                            drawCircle(
                                color = liquidColor.copy(alpha = (1f - progress) * 0.9f),
                                radius = w * (0.04f + (i % 2) * 0.025f),
                                center = Offset(bx, by)
                            )
                        }
                    }
                    Text(
                        text = Localization.potionReadyLabel(lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp)
                    )
                }
            }
        }

        // Ingredient cards to pour into the cauldron
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            scene.props.forEach { prop ->
                val isMixed = prop.id in story.mixedIngredientIds
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isMixed) Color(0xFFE7FAF2) else Color.White.copy(alpha = 0.95f)
                    ),
                    border = BorderStroke(
                        2.5.dp,
                        if (isMixed) MeadowMint else prop.tintColor.copy(alpha = 0.65f)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(132.dp)
                        .alpha(if (isMixed) 0.52f else 1f)
                        .testTag("mix_prop_${prop.id}")
                        .clickable(enabled = !isMixed && !allMixed) { onMixIngredient(prop) }
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize().padding(8.dp)
                        ) {
                            StoryPropCanvas(prop = prop, modifier = Modifier.size(72.dp))
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = prop.label.get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                color = TwilightInk,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                        if (isMixed) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = MeadowMint,
                                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).size(22.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MusicalJamStage(
    scene: StoryScene,
    mechanic: SceneMechanic.MusicalJam,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapJamProp: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = (story.musicalJamCount.toFloat() / mechanic.requiredNotes.coerceAtLeast(1)).coerceIn(0f, 1f)
    val infinite = rememberInfiniteTransition(label = "jam_dance")
    val sway by infinite.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "jam_sway"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Surface(
            color = Color.White.copy(alpha = 0.94f),
            shape = RoundedCornerShape(24.dp),
            shadowElevation = 5.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = BerryCoral)
                    Text(
                        text = Localization.musicalJamCounter(
                            story.musicalJamCount.coerceAtMost(mechanic.requiredNotes),
                            mechanic.requiredNotes,
                            lang
                        ),
                        style = MaterialTheme.typography.titleMedium,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold
                    )
                    if (story.sceneSolved) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = SunburstGold)
                    }
                }
                Spacer(Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    color = BerryCoral,
                    trackColor = Color(0xFFEBE2F6),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(50))
                )
            }
        }

        val rows = if (scene.props.size <= 3) listOf(scene.props) else scene.props.chunked(2)
        rows.forEachIndexed { rIdx, rowProps ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                rowProps.forEachIndexed { cIdx, prop ->
                    val isLastJammed = story.lastJamPropId == prop.id
                    val cardScale by animateFloatAsState(
                        targetValue = if (story.sceneSolved || isLastJammed) 1.08f else 1f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioHighBouncy),
                        label = "jam_scale_${prop.id}"
                    )
                    val angle = if (story.sceneSolved || isLastJammed) {
                        if ((rIdx + cIdx) % 2 == 0) sway * 2f else -sway * 2f
                    } else 0f

                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isLastJammed) Color(0xFFFFF7D9) else Color.White.copy(alpha = 0.95f)
                        ),
                        border = BorderStroke(
                            width = if (isLastJammed) 3.5.dp else 2.5.dp,
                            color = if (isLastJammed) SunburstGold else prop.tintColor
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isLastJammed) 10.dp else 5.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(152.dp)
                            .scale(cardScale)
                            .rotate(angle)
                            .testTag("jam_prop_${prop.id}")
                            .clickable(enabled = !story.sceneSolved) { onTapJamProp(prop) }
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxSize().padding(8.dp)
                            ) {
                                StoryPropCanvas(prop = prop, modifier = Modifier.size(88.dp))
                                Spacer(Modifier.height(4.dp))
                                Surface(
                                    color = prop.tintColor.copy(alpha = 0.16f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = prop.label.get(lang),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = TwilightInk,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Rounded.MusicNote,
                                contentDescription = null,
                                tint = prop.tintColor,
                                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).size(22.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
