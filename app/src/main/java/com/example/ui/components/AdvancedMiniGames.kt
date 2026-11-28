package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.QuestionMark
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import kotlin.math.hypot
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.ActiveStoryState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun MemoryMatchStage(
    scene: StoryScene,
    mechanic: SceneMechanic.MemoryMatch,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapCard: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val deck = story.memoryDeck.ifEmpty { scene.props + scene.props }
    val cols = if (deck.size <= 4) 2 else 3
    val rows = deck.chunked(cols)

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
                text = Localization.memoryMatchProgress(
                    story.memoryMatchedPairIds.size,
                    mechanic.pairsCount,
                    lang
                ),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MagicPlum,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            rows.forEachIndexed { rowIdx, rowProps ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowProps.forEachIndexed { colIdx, prop ->
                        val flatIdx = rowIdx * cols + colIdx
                        val isMatched = prop.id in story.memoryMatchedPairIds
                        val isFlipped = isMatched || flatIdx in story.memoryFlippedIndices
                        val cardScale by animateFloatAsState(
                            targetValue = if (isFlipped) 1.02f else 0.97f,
                            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                            label = "mem_card_$flatIdx"
                        )
                        Card(
                            onClick = { onTapCard(flatIdx) },
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = when {
                                    isMatched -> Color(0xFFE9FFF3)
                                    isFlipped -> Color.White
                                    else -> prop.tintColor.copy(alpha = 0.22f).let {
                                        Color(0xFF4C3399)
                                    }
                                }
                            ),
                            border = BorderStroke(
                                width = 3.dp,
                                color = when {
                                    isMatched -> MeadowMint
                                    isFlipped -> prop.tintColor
                                    else -> Color.White.copy(alpha = 0.8f)
                                }
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(if (deck.size <= 4) 142.dp else 122.dp)
                                .scale(cardScale)
                                .testTag("memory_card_$flatIdx")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp)
                            ) {
                                if (isFlipped) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        StoryPropCanvas(
                                            prop = prop,
                                            modifier = Modifier.size(if (deck.size <= 4) 76.dp else 64.dp)
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = prop.label.get(lang),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = TwilightInk,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    if (isMatched) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = MeadowMint,
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .size(22.dp)
                                        )
                                    }
                                } else {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(CircleShape)
                                            .background(Color.White.copy(alpha = 0.20f))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.QuestionMark,
                                            contentDescription = null,
                                            tint = SunburstGold,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StackBuildStage(
    scene: StoryScene,
    mechanic: SceneMechanic.StackBuild,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapPiece: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    // Expect scene.props ordered: [0]=Base (bottom), [1]=Middle, [2]=Top
    val orderedPieces = scene.props
    val pickableChoices = orderedPieces.sortedBy { it.visualKind.name }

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
                text = "${mechanic.themeLabel.get(lang)} • ${Localization.stackBuildProgress(story.stackedLayerIds.size, orderedPieces.size, lang)}",
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        // Live Assembly Preview Tower (Top-down visual order = reversed so index 0 is bottom base)
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.90f)),
            border = BorderStroke(3.dp, SunburstGold),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp, horizontal = 16.dp)
            ) {
                orderedPieces.asReversed().forEachIndexed { revIdx, layerProp ->
                    val tierIdx = orderedPieces.lastIndex - revIdx
                    val isPlaced = layerProp.id in story.stackedLayerIds
                    val isNext = orderedPieces.getOrNull(story.stackedLayerIds.size)?.id == layerProp.id
                    val widthFrac = when (tierIdx) {
                        0 -> 0.94f
                        1 -> 0.74f
                        else -> 0.54f
                    }
                    val tierHint = when (tierIdx) {
                        0 -> Localization.stackTierBase(lang)
                        1 -> Localization.stackTierMiddle(lang)
                        else -> Localization.stackTierTop(lang)
                    }
                    Surface(
                        color = when {
                            isPlaced -> MeadowMint.copy(alpha = 0.20f)
                            isNext -> SunburstGold.copy(alpha = 0.22f)
                            else -> Color(0xFFF3EEF8)
                        },
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(
                            2.dp,
                            when {
                                isPlaced -> MeadowMint
                                isNext -> SunburstGold
                                else -> Color(0xFFDAD1E8)
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth(widthFrac)
                            .height(54.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp)
                        ) {
                            if (isPlaced) {
                                StoryPropCanvas(
                                    prop = layerProp,
                                    modifier = Modifier.size(42.dp)
                                )
                                Text(
                                    text = "  ${layerProp.label.get(lang)}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TwilightInk,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            } else {
                                Text(
                                    text = if (isNext) "⬇ $tierHint" else "○ $tierHint",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isNext) MagicPlum else Color(0xFF7B6F8E),
                                    fontWeight = if (isNext) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom pickable building blocks
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            pickableChoices.forEachIndexed { idx, piece ->
                val placed = piece.id in story.stackedLayerIds
                Card(
                    onClick = { onTapPiece(piece) },
                    enabled = !placed,
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (placed) Color(0xFFE9FFF3) else Color.White,
                        disabledContainerColor = Color(0xFFE9FFF3)
                    ),
                    border = BorderStroke(3.dp, if (placed) MeadowMint else piece.tintColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (placed) 2.dp else 7.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(114.dp)
                        .alpha(if (placed) 0.55f else 1f)
                        .testTag("stack_piece_$idx")
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        StoryPropCanvas(
                            prop = piece,
                            modifier = Modifier.size(62.dp)
                        )
                        Text(
                            text = piece.label.get(lang),
                            style = MaterialTheme.typography.labelLarge,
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
fun TracePathStage(
    scene: StoryScene,
    mechanic: SceneMechanic.TracePath,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapNode: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val nodeCount = maxOf(3, mechanic.stepLabels.size).coerceAtMost(4)
    val totalLinks = nodeCount
    val infinite = rememberInfiniteTransition(label = "trace_pulse")
    val pulse by infinite.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(tween(750, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "trace_pulse_scale"
    )

    val coords = if (nodeCount == 3) {
        listOf(0.18f to 0.72f, 0.50f to 0.28f, 0.82f to 0.70f)
    } else {
        listOf(0.16f to 0.72f, 0.39f to 0.28f, 0.63f to 0.72f, 0.84f to 0.28f)
    }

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
                text = Localization.tracePathProgress(story.tracedStepIndex, totalLinks, lang),
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
            )
        }

        Card(
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.90f)),
            border = BorderStroke(3.dp, mechanic.lineColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {
            val currentTracedStep by rememberUpdatedState(story.tracedStepIndex)
            val currentSolved by rememberUpdatedState(story.sceneSolved)
            val currentOnTapNode by rememberUpdatedState(onTapNode)

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(scene.sceneId, coords.size) {
                        detectDragGestures { change, _ ->
                            if (currentSolved) return@detectDragGestures
                            val nextIdx = currentTracedStep
                            val nextCoord = coords.getOrNull(nextIdx) ?: return@detectDragGestures
                            val targetX = size.width * nextCoord.first
                            val targetY = size.height * nextCoord.second
                            val hitRadius = 48.dp.toPx()
                            val dist = hypot(change.position.x - targetX, change.position.y - targetY)
                            if (dist <= hitRadius) {
                                currentOnTapNode(nextIdx)
                            }
                        }
                    }
            ) {
                val wPx = constraints.maxWidth.toFloat()
                val hPx = constraints.maxHeight.toFloat()
                val radiusPx = with(LocalDensity.current) { 36.dp.roundToPx() }
                val diameterPx = radiusPx * 2

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val points = coords.map { (xf, yf) -> Offset(size.width * xf, size.height * yf) }
                    for (i in 0 until points.lastIndex) {
                        drawLine(
                            color = Color(0xFFD6CBE6),
                            start = points[i],
                            end = points[i + 1],
                            strokeWidth = 14f,
                            cap = StrokeCap.Round,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(22f, 18f), 0f)
                        )
                        if (i < story.tracedStepIndex - 1) {
                            drawLine(
                                color = mechanic.lineColor,
                                start = points[i],
                                end = points[i + 1],
                                strokeWidth = 18f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }

                coords.forEachIndexed { idx, (xf, yf) ->
                    val reached = idx < story.tracedStepIndex
                    val isNext = idx == story.tracedStepIndex
                    val nodeProp = scene.props.getOrNull(idx % scene.props.size)
                    val xPx = ((wPx * xf).roundToInt() - radiusPx)
                        .coerceIn(4, (wPx.roundToInt() - diameterPx - 4).coerceAtLeast(4))
                    val yPx = ((hPx * yf).roundToInt() - radiusPx)
                        .coerceIn(4, (hPx.roundToInt() - diameterPx - 4).coerceAtLeast(4))

                    Surface(
                        onClick = { onTapNode(idx) },
                        shape = CircleShape,
                        color = when {
                            reached -> MeadowMint
                            isNext -> SunburstGold
                            else -> Color(0xFFEDE6F7)
                        },
                        border = BorderStroke(3.dp, if (reached || isNext) Color.White else mechanic.lineColor.copy(alpha = 0.5f)),
                        shadowElevation = if (isNext) 8.dp else 4.dp,
                        modifier = Modifier
                            .offset { IntOffset(xPx, yPx) }
                            .size(72.dp)
                            .scale(if (isNext) pulse else 1f)
                            .testTag("trace_node_$idx")
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            if (reached && nodeProp != null) {
                                StoryPropCanvas(prop = nodeProp, modifier = Modifier.size(44.dp))
                            } else {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = if (isNext) TwilightInk else MagicPlum,
                                    fontWeight = FontWeight.ExtraBold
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
fun SpotAndPopStage(
    scene: StoryScene,
    mechanic: SceneMechanic.SpotAndPop,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapToken: (Boolean, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val targetProp = scene.props.firstOrNull() ?: return
    val decoyCount = 3
    val infinite = rememberInfiniteTransition(label = "spot_drift")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "spot_phase"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp
            ) {
                Text(
                    text = Localization.spotAndPopProgress(story.spotPoppedIndices.size, mechanic.targetCount, lang),
                    style = MaterialTheme.typography.titleSmall,
                    color = MeadowMint,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
            Surface(
                color = Color(0xFFFFEDF0),
                shape = RoundedCornerShape(50),
                shadowElevation = 3.dp
            ) {
                Text(
                    text = Localization.spotAndPopAvoidLabel(mechanic.decoyProp.label.get(lang), lang),
                    style = MaterialTheme.typography.labelLarge,
                    color = BerryCoral,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }
        }

        Card(
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.88f)),
            border = BorderStroke(3.dp, targetProp.tintColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        ) {
            val anchors = remember(scene.sceneId) {
                listOf(
                    0.15f to 0.28f,
                    0.38f to 0.28f,
                    0.62f to 0.28f,
                    0.85f to 0.28f,
                    0.15f to 0.72f,
                    0.38f to 0.72f,
                    0.62f to 0.72f,
                    0.85f to 0.72f
                ).shuffled(kotlin.random.Random(scene.sceneId.hashCode()))
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val tokenPx = with(LocalDensity.current) { 74.dp.roundToPx() }
                val halfToken = tokenPx / 2
                val maxW = (constraints.maxWidth - tokenPx - 4).coerceAtLeast(8)
                val maxH = (constraints.maxHeight - tokenPx - 4).coerceAtLeast(8)
                val driftPx = with(LocalDensity.current) { 7.dp.toPx() }
                val totalTokens = (mechanic.targetCount + decoyCount).coerceAtMost(anchors.size)

                for (slot in 0 until totalTokens) {
                    val isTarget = slot < mechanic.targetCount
                    val popped = isTarget && (slot in story.spotPoppedIndices)
                    val angle = phase + slot * 1.15f
                    val (anchorX, anchorY) = anchors[slot]
                    val xOff = (constraints.maxWidth * anchorX - halfToken + cos(angle) * driftPx)
                        .roundToInt().coerceIn(4, maxW)
                    val yOff = (constraints.maxHeight * anchorY - halfToken + sin(angle * 1.2f) * driftPx)
                        .roundToInt().coerceIn(4, maxH)
                    val tokenProp = if (isTarget) targetProp else mechanic.decoyProp

                    Surface(
                        onClick = { onTapToken(isTarget, slot) },
                        enabled = !popped,
                        shape = CircleShape,
                        color = if (popped) Color(0xFFE9FFF3) else Color.White,
                        border = BorderStroke(
                            2.5.dp,
                            when {
                                popped -> MeadowMint
                                isTarget -> targetProp.tintColor
                                else -> BerryCoral.copy(alpha = 0.7f)
                            }
                        ),
                        shadowElevation = if (popped) 1.dp else 6.dp,
                        modifier = Modifier
                            .offset { IntOffset(xOff, yOff) }
                            .size(74.dp)
                            .alpha(if (popped) 0.42f else 1f)
                            .testTag("spot_token_${if (isTarget) "target" else "decoy"}_$slot")
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            StoryPropCanvas(
                                prop = tokenProp,
                                modifier = Modifier.size(54.dp)
                            )
                            if (popped) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = MeadowMint,
                                    modifier = Modifier.size(28.dp)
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
fun BrushRevealStage(
    scene: StoryScene,
    mechanic: SceneMechanic.BrushReveal,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapPatch: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val hiddenProp = scene.props.firstOrNull() ?: return
    val totalPatches = mechanic.patchCount.coerceIn(4, 6)
    val cols = if (totalPatches <= 4) 2 else 3
    val rows = totalPatches / cols
    val allCleared = story.brushedPatchIndices.size >= totalPatches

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
                text = Localization.brushRevealProgress(story.brushedPatchIndices.size, totalPatches, lang),
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
            )
        }

        Card(
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
            border = BorderStroke(3.dp, if (allCleared) MeadowMint else hiddenProp.tintColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(256.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                SunburstGold.copy(alpha = if (allCleared) 0.28f else 0.10f),
                                Color.White
                            )
                        )
                    )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    StoryPropCanvas(
                        prop = hiddenProp,
                        modifier = Modifier.size(144.dp)
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = hiddenProp.label.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = TwilightInk,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                // Cover patches grid sitting over the hidden surprise
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {
                    for (r in 0 until rows) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            for (c in 0 until cols) {
                                val patchIdx = r * cols + c
                                val isCleared = patchIdx in story.brushedPatchIndices
                                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                                    androidx.compose.animation.AnimatedVisibility(
                                        visible = !isCleared,
                                        enter = fadeIn() + scaleIn(),
                                        exit = fadeOut(tween(240)) + scaleOut(tween(240)),
                                        modifier = Modifier.fillMaxSize()
                                    ) {
                                        Surface(
                                            onClick = { onTapPatch(patchIdx) },
                                            shape = RoundedCornerShape(20.dp),
                                            color = mechanic.coverColor.copy(alpha = 0.94f),
                                            border = BorderStroke(2.dp, Color.White.copy(alpha = 0.85f)),
                                            shadowElevation = 4.dp,
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .testTag("brush_patch_$patchIdx")
                                        ) {
                                            Column(
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.Center,
                                                modifier = Modifier.fillMaxSize()
                                            ) {
                                                Icon(
                                                    imageVector = if (patchIdx % 2 == 0) Icons.Rounded.AutoAwesome else Icons.Rounded.CleaningServices,
                                                    contentDescription = mechanic.coverLabel.get(lang),
                                                    tint = Color.White,
                                                    modifier = Modifier.size(30.dp)
                                                )
                                                Text(
                                                    text = mechanic.coverLabel.get(lang),
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = Color.White,
                                                    fontWeight = FontWeight.Bold,
                                                    textAlign = TextAlign.Center,
                                                    maxLines = 1
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
