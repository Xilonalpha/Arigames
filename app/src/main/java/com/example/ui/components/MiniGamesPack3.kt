package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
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
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SkyLagoon
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.ActiveStoryState
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ShadowMatchStage(
    scene: StoryScene,
    mechanic: SceneMechanic.ShadowMatch,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapChoice: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    val revealed = story.shadowRevealed || story.sceneSolved
    val mysteryScale by animateFloatAsState(
        targetValue = if (revealed) 1.08f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "shadow_scale"
    )
    val rows = if (scene.props.size <= 3) listOf(scene.props) else scene.props.chunked(2)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (revealed) Color(0xFFFFFBE6) else Color(0xFFF6F1FF)
            ),
            border = BorderStroke(3.dp, if (revealed) MeadowMint else MagicPlum.copy(alpha = 0.45f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(146.dp)
                .scale(mysteryScale)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = if (revealed) {
                                listOf(SunburstGold.copy(alpha = 0.25f), Color.White)
                            } else {
                                listOf(MagicPlum.copy(alpha = 0.14f), Color(0xFFEEE6FA))
                            }
                        )
                    )
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.72f)),
                        contentAlignment = Alignment.Center
                    ) {
                        val silhouetteModifier = if (revealed) {
                            Modifier.size(92.dp)
                        } else {
                            Modifier
                                .size(92.dp)
                                .graphicsLayer {
                                    compositingStrategy = CompositingStrategy.Offscreen
                                }
                                .drawWithContent {
                                    drawContent()
                                    drawRect(
                                        color = Color(0xFF231742),
                                        blendMode = BlendMode.SrcIn
                                    )
                                }
                        }
                        StoryPropCanvas(
                            prop = mechanic.mysteryProp,
                            modifier = silhouetteModifier
                        )
                    }
                    Column(horizontalAlignment = Alignment.Start) {
                        Surface(
                            color = if (revealed) MeadowMint else MagicPlum,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (revealed) {
                                    Localization.shadowRevealedLabel(lang)
                                } else {
                                    Localization.shadowMatchTitle(lang)
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (revealed) mechanic.mysteryProp.label.get(lang) else "? ? ?",
                            style = MaterialTheme.typography.headlineSmall,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        rows.forEach { rowProps ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                rowProps.forEach { prop ->
                    val isMatched = revealed && prop.isTarget
                    val isLastWrong = story.lastTappedPropId == prop.id && story.lastTapWasGentleRetry
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                isMatched -> Color(0xFFE7FFF3)
                                isLastWrong -> Color(0xFFFFF0EE)
                                else -> Color.White.copy(alpha = 0.96f)
                            }
                        ),
                        border = BorderStroke(
                            width = if (isMatched) 3.dp else 2.dp,
                            color = if (isMatched) MeadowMint else prop.tintColor.copy(alpha = 0.45f)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(124.dp)
                            .testTag("shadow_choice_${prop.id}")
                            .clickable { onTapChoice(prop) }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp)
                        ) {
                            StoryPropCanvas(
                                prop = prop,
                                modifier = Modifier.size(72.dp)
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = prop.label.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = TwilightInk,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ColorPaintFillStage(
    scene: StoryScene,
    mechanic: SceneMechanic.ColorPaintFill,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapColorBucket: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val targetProp = scene.props.firstOrNull() ?: return
    val total = mechanic.requiredStrokes.coerceAtLeast(1)
    val painted = story.paintStrokesDone.coerceIn(0, total)
    val fillFraction by animateFloatAsState(
        targetValue = (painted.toFloat() / total).coerceIn(0f, 1f),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "paint_fill"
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
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Brush,
                    contentDescription = null,
                    tint = BerryCoral,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = Localization.colorPaintProgress(painted, total, lang),
                    style = MaterialTheme.typography.titleSmall,
                    color = MagicPlum,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Card(
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.97f)),
            border = BorderStroke(
                width = 3.dp,
                color = if (painted >= total) MeadowMint else targetProp.tintColor.copy(alpha = 0.55f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(178.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp)
            ) {
                Box(
                    modifier = Modifier.size(126.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (story.paintAppliedColors.isNotEmpty()) {
                        Row(
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                        ) {
                            story.paintAppliedColors.forEach { splashColor ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxSize()
                                        .background(splashColor.copy(alpha = 0.28f))
                                )
                            }
                        }
                    }
                    // Unpainted outline base
                    StoryPropCanvas(
                        prop = targetProp,
                        modifier = Modifier
                            .size(112.dp)
                            .graphicsLayer {
                                compositingStrategy = CompositingStrategy.Offscreen
                            }
                            .drawWithContent {
                                drawContent()
                                drawRect(
                                    color = Color(0xFFDDD5EA),
                                    blendMode = BlendMode.SrcIn
                                )
                            }
                    )
                    // Progressively vivid painted overlay tinted by latest brushed color
                    if (painted > 0) {
                        val lastSplash = story.paintAppliedColors.lastOrNull()
                        val blendedProp = if (lastSplash != null) {
                            targetProp.copy(
                                tintColor = lastSplash,
                                secondaryColor = story.paintAppliedColors.firstOrNull() ?: targetProp.secondaryColor
                            )
                        } else {
                            targetProp
                        }
                        StoryPropCanvas(
                            prop = blendedProp,
                            modifier = Modifier
                                .size(112.dp)
                                .alpha(0.32f + 0.68f * fillFraction)
                                .scale(0.90f + 0.14f * fillFraction)
                        )
                    }
                    if (painted >= total) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MeadowMint,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .size(28.dp)
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { fillFraction },
                    modifier = Modifier
                        .fillMaxWidth(0.75f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(50)),
                    color = story.paintAppliedColors.lastOrNull() ?: if (painted >= total) MeadowMint else BerryCoral,
                    trackColor = Color(0xFFEDE6F7)
                )
            }
        }

        Text(
            text = Localization.tapPaintBucketHint(lang),
            style = MaterialTheme.typography.labelLarge,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            mechanic.colorSteps.forEachIndexed { idx, bucket ->
                val isUsed = idx in story.paintedBucketIndices
                val scale by animateFloatAsState(
                    targetValue = if (isUsed) 0.94f else 1.04f,
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    label = "bucket_$idx"
                )
                Surface(
                    color = if (isUsed) Color(0xFFF3EFFA) else Color.White,
                    shape = RoundedCornerShape(22.dp),
                    shadowElevation = if (isUsed) 1.dp else 5.dp,
                    border = BorderStroke(
                        width = if (isUsed) 2.dp else 3.dp,
                        color = if (isUsed) MeadowMint else bucket.tintColor
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(74.dp)
                        .scale(scale)
                        .testTag("paint_bucket_$idx")
                        .clickable(enabled = !isUsed && !story.sceneSolved) {
                            onTapColorBucket(idx)
                        }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(bucket.tintColor),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isUsed) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = bucket.label.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SortBasketsStage(
    scene: StoryScene,
    mechanic: SceneMechanic.SortBaskets,
    story: ActiveStoryState,
    lang: AppLanguage,
    onChooseBasket: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val total = scene.props.size.coerceAtLeast(1)
    val sorted = story.sortCompletedCount.coerceIn(0, total)
    val currentProp = scene.props.getOrNull(sorted)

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
            Text(
                text = Localization.sortBasketsProgress(sorted, total, lang),
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 7.dp)
            )
        }

        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.96f)),
            border = BorderStroke(3.dp, if (currentProp == null) MeadowMint else SunburstGold),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(152.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                if (currentProp != null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        StoryPropCanvas(
                            prop = currentProp,
                            modifier = Modifier.size(96.dp)
                        )
                        Spacer(Modifier.height(4.dp))
                        Surface(
                            color = currentProp.tintColor.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = currentProp.label.get(lang),
                                style = MaterialTheme.typography.titleMedium,
                                color = TwilightInk,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 3.dp)
                            )
                        }
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = MeadowMint,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = scene.celebrationText.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = MeadowMint,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            BasketCard(
                label = mechanic.leftLabel.get(lang),
                accent = mechanic.leftColor,
                onClick = { onChooseBasket(true) },
                enabled = currentProp != null && !story.sceneSolved,
                modifier = Modifier
                    .weight(1f)
                    .testTag("sort_basket_left")
            )
            BasketCard(
                label = mechanic.rightLabel.get(lang),
                accent = mechanic.rightColor,
                onClick = { onChooseBasket(false) },
                enabled = currentProp != null && !story.sceneSolved,
                modifier = Modifier
                    .weight(1f)
                    .testTag("sort_basket_right")
            )
        }
    }
}

@Composable
private fun BasketCard(
    label: String,
    accent: Color,
    onClick: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = accent),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        border = BorderStroke(2.5.dp, Color.White),
        modifier = modifier
            .height(92.dp)
            .clickable(enabled = enabled) { onClick() }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Inventory2,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun HoldToGrowStage(
    scene: StoryScene,
    mechanic: SceneMechanic.HoldToGrow,
    story: ActiveStoryState,
    lang: AppLanguage,
    onChargeStep: () -> Unit,
    modifier: Modifier = Modifier
) {
    val heroProp = scene.props.firstOrNull() ?: return
    val required = mechanic.requiredChargeSteps.coerceAtLeast(1)
    val steps = story.holdChargeSteps.coerceIn(0, required)
    val progress = (steps.toFloat() / required).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "grow_progress"
    )
    var isHolding by remember { mutableStateOf(false) }
    val currentChargeStep by rememberUpdatedState(onChargeStep)
    val currentSolved by rememberUpdatedState(story.sceneSolved)

    val pulse = rememberInfiniteTransition(label = "hold_pulse")
    val haloScale by pulse.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "halo_scale"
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
            Text(
                text = Localization.holdToGrowProgress(steps, required, lang),
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 7.dp)
            )
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(214.dp)
                .scale(if (isHolding) 1.05f else haloScale)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color.White,
                            heroProp.tintColor.copy(alpha = 0.20f)
                        )
                    )
                )
                .testTag("hold_to_grow_button")
                .pointerInput(scene.sceneId, story.sceneSolved) {
                    if (story.sceneSolved) return@pointerInput
                    coroutineScope {
                        awaitEachGesture {
                            awaitFirstDown(requireUnconsumed = false)
                            if (currentSolved) return@awaitEachGesture
                            isHolding = true
                            currentChargeStep()
                            val holdJob = launch {
                                while (true) {
                                    delay(330L)
                                    if (currentSolved) break
                                    currentChargeStep()
                                }
                            }
                            waitForUpOrCancellation()
                            holdJob.cancel()
                            isHolding = false
                        }
                    }
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                val strokeWidth = 14.dp.toPx()
                drawArc(
                    color = Color(0xFFEAE2F7),
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                    topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f),
                    size = Size(size.width - strokeWidth, size.height - strokeWidth)
                )
                drawArc(
                    color = if (steps >= required) MeadowMint else heroProp.tintColor,
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                    topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f),
                    size = Size(size.width - strokeWidth, size.height - strokeWidth)
                )
            }

            StoryPropCanvas(
                prop = heroProp,
                modifier = Modifier
                    .size(134.dp)
                    .scale(0.56f + 0.52f * animatedProgress)
            )
        }

        AnimatedVisibility(
            visible = !story.sceneSolved,
            enter = fadeIn() + scaleIn()
        ) {
            Surface(
                color = SunburstGold,
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.TouchApp,
                        contentDescription = null,
                        tint = TwilightInk,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "${mechanic.growthPrompt.get(lang)} (${Localization.holdOrTapButton(lang)})",
                        style = MaterialTheme.typography.titleSmall,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
