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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.TouchApp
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.WorldResidents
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
fun TapRevealStage(
    scene: StoryScene,
    mechanic: SceneMechanic.TapReveal,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapStage: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isRevealed = story.tapRevealCount >= mechanic.requiredTaps
    val displayProp = if (isRevealed) scene.props.lastOrNull() else scene.props.firstOrNull()

    val bounceScale by animateFloatAsState(
        targetValue = if (isRevealed) 1.12f else 1f + (story.tapRevealCount * 0.05f),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "tap_reveal_scale"
    )
    val wobble by animateFloatAsState(
        targetValue = when {
            isRevealed -> 0f
            story.tapRevealCount % 2 == 1 -> -7f
            story.tapRevealCount > 0 -> 7f
            else -> 0f
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioHighBouncy),
        label = "tap_reveal_wobble"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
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
                Icon(Icons.Rounded.TouchApp, contentDescription = null, tint = BerryCoral)
                Text(
                    text = Localization.tapRevealProgress(
                        story.tapRevealCount.coerceAtMost(mechanic.requiredTaps),
                        mechanic.requiredTaps,
                        lang
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Card(
            shape = CircleShape,
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isRevealed) Color(0xFFFFF8DF) else Color.White.copy(alpha = 0.96f)
            ),
            border = BorderStroke(
                width = 4.dp,
                color = if (isRevealed) MeadowMint else SunburstGold
            ),
            modifier = Modifier
                .size(214.dp)
                .scale(bounceScale)
                .rotate(wobble)
                .testTag("tap_reveal_target")
                .clickable(enabled = !isRevealed) { onTapStage() }
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                val progressSweep = (story.tapRevealCount.toFloat() / mechanic.requiredTaps).coerceIn(0f, 1f) * 360f
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    drawArc(
                        color = if (isRevealed) MeadowMint else BerryCoral,
                        startAngle = -90f,
                        sweepAngle = progressSweep,
                        useCenter = false,
                        style = Stroke(width = 12f, cap = StrokeCap.Round)
                    )
                    // Crack / energy lines for intermediate taps
                    if (!isRevealed && story.tapRevealCount > 0) {
                        val center = Offset(size.width * 0.5f, size.height * 0.5f)
                        repeat(story.tapRevealCount) { i ->
                            val angle = (i * 55f - 45f) * PI / 180.0
                            drawLine(
                                color = SunburstGold,
                                start = center,
                                end = Offset(
                                    center.x + (cos(angle) * size.width * 0.34f).toFloat(),
                                    center.y + (sin(angle) * size.height * 0.34f).toFloat()
                                ),
                                strokeWidth = 6f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }

                if (displayProp != null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        StoryPropCanvas(prop = displayProp, modifier = Modifier.size(124.dp))
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = displayProp.label.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        val activePrompt = if (!isRevealed && story.tapRevealCount > 0 && mechanic.stagePrompts.isNotEmpty()) {
            mechanic.stagePrompts[(story.tapRevealCount - 1).coerceIn(0, mechanic.stagePrompts.lastIndex)]
        } else null

        if (activePrompt != null) {
            Surface(
                color = SunburstGold.copy(alpha = 0.92f),
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp
            ) {
                Text(
                    text = activePrompt.get(lang),
                    style = MaterialTheme.typography.titleSmall,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun FeedBuddyStage(
    worldId: StoryWorldId,
    scene: StoryScene,
    mechanic: SceneMechanic.FeedBuddy,
    story: ActiveStoryState,
    lang: AppLanguage,
    onFeedProp: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    val resident = WorldResidents.forWorld(worldId)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Surface(
            color = Color.White.copy(alpha = 0.94f),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(2.dp, resident.accentColor.copy(alpha = 0.55f)),
            shadowElevation = 5.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(mechanic.requiredFeeds) { idx ->
                        val filled = idx < story.fedPropIds.size
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = if (filled) BerryCoral else Color(0xFFDAD0E6),
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
                Text(
                    text = Localization.feedBuddyCounter(story.fedPropIds.size, mechanic.requiredFeeds, lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        val rows = if (scene.props.size <= 3) listOf(scene.props) else scene.props.chunked(2)
        rows.forEach { rowProps ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                rowProps.forEach { prop ->
                    val isFed = prop.id in story.fedPropIds
                    val isLastWrong = prop.id == story.lastTappedPropId && story.lastTapWasGentleRetry
                    val cardScale by animateFloatAsState(
                        targetValue = if (isFed) 0.92f else if (isLastWrong) 0.95f else 1f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "feed_scale_${prop.id}"
                    )
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isFed) Color(0xFFE7FAF2) else Color.White.copy(alpha = 0.95f)
                        ),
                        border = BorderStroke(
                            2.5.dp,
                            if (isFed) MeadowMint else prop.tintColor.copy(alpha = 0.5f)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(142.dp)
                            .scale(cardScale)
                            .alpha(if (isFed) 0.65f else 1f)
                            .testTag("feed_prop_${prop.id}")
                            .clickable(enabled = !isFed) { onFeedProp(prop) }
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxSize().padding(8.dp)
                            ) {
                                StoryPropCanvas(prop = prop, modifier = Modifier.size(84.dp))
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = prop.label.get(lang),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TwilightInk,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                            if (isFed) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = MeadowMint,
                                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).size(26.dp)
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
fun FloatingCatchStage(
    mechanic: SceneMechanic.FloatingCatch,
    story: ActiveStoryState,
    lang: AppLanguage,
    onCatchTarget: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "floating_catch")
    val orbitT by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "float_orbit"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Surface(
            color = Color.White.copy(alpha = 0.94f),
            shape = RoundedCornerShape(50),
            shadowElevation = 4.dp
        ) {
            Text(
                text = Localization.floatingCatchCounter(story.caughtTargetIds.size, mechanic.targetCount, lang),
                style = MaterialTheme.typography.titleMedium,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
            )
        }

        Surface(
            color = Color.White.copy(alpha = 0.22f),
            shape = RoundedCornerShape(30.dp),
            border = BorderStroke(2.dp, Color.White.copy(alpha = 0.45f)),
            modifier = Modifier
                .fillMaxWidth()
                .height(276.dp)
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize().padding(12.dp)) {
                val itemSize = 84.dp
                val maxXPx = (constraints.maxWidth - 220).coerceAtLeast(80)
                val maxYPx = (constraints.maxHeight - 220).coerceAtLeast(80)

                val total = mechanic.targetCount
                for (i in 0 until total) {
                    val isCaught = i in story.caughtTargetIds
                    if (!isCaught) {
                        val phaseOffset = i * (2.0 * PI / total)
                        val normX = (0.5 + 0.42 * cos(orbitT + phaseOffset)).toFloat()
                        val normY = (0.5 + 0.38 * sin(orbitT * 1.4f + phaseOffset * 1.7)).toFloat()
                        val xPx = (normX * maxXPx).roundToInt()
                        val yPx = (normY * maxYPx).roundToInt()
                        val prop = StoryProp(
                            id = "float_$i",
                            visualKind = mechanic.targetKind,
                            tintColor = mechanic.targetColor,
                            secondaryColor = mechanic.secondaryColor,
                            label = mechanic.targetLabel,
                            spokenPhrase = mechanic.targetLabel
                        )
                        Surface(
                            color = Color.White.copy(alpha = 0.90f),
                            shape = CircleShape,
                            shadowElevation = 6.dp,
                            border = BorderStroke(2.5.dp, mechanic.targetColor),
                            modifier = Modifier
                                .offset { IntOffset(xPx, yPx) }
                                .size(itemSize)
                                .testTag("floating_target_$i")
                                .clickable { onCatchTarget(i) }
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(10.dp)) {
                                StoryPropCanvas(prop = prop, modifier = Modifier.fillMaxSize())
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MelodyEchoStage(
    mechanic: SceneMechanic.MelodyEcho,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapPad: (Int) -> Unit,
    onReplayMelody: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = if (story.melodyIsPlayingCue) SunburstGold else Color.White.copy(alpha = 0.95f),
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = TwilightInk)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (story.melodyIsPlayingCue) {
                            Localization.melodyWatchListen(lang)
                        } else {
                            Localization.melodyYourTurn(
                                story.melodyStepIndex.coerceAtMost(mechanic.patternIndices.lastIndex.coerceAtLeast(0)),
                                mechanic.patternIndices.size,
                                lang
                            )
                        },
                        style = MaterialTheme.typography.titleSmall,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Surface(
                color = MagicPlum,
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("melody_replay_button")
                    .clickable(enabled = !story.melodyIsPlayingCue) { onReplayMelody() }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 14.dp)
                ) {
                    Icon(Icons.Rounded.Replay, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = Localization.melodyReplayLabel(lang),
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Pattern progress dots
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            mechanic.patternIndices.forEachIndexed { idx, padIdx ->
                val done = idx < story.melodyStepIndex || story.sceneSolved
                val padColor = mechanic.padColors.getOrElse(padIdx) { SunburstGold }
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(if (done) padColor else Color.White.copy(alpha = 0.45f))
                )
            }
        }

        // 2x2 Musical Pads
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            mechanic.padColors.indices.chunked(2).forEach { rowIndices ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowIndices.forEach { padIdx ->
                        val color = mechanic.padColors[padIdx]
                        val label = mechanic.padLabels.getOrElse(padIdx) { "" }
                        val highlighted = story.melodyActiveHighlightPad == padIdx
                        val padScale by animateFloatAsState(
                            targetValue = if (highlighted) 1.09f else 1f,
                            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                            label = "melody_pad_$padIdx"
                        )
                        Card(
                            shape = RoundedCornerShape(28.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (highlighted) color else color.copy(alpha = 0.86f)
                            ),
                            border = BorderStroke(
                                width = if (highlighted) 5.dp else 3.dp,
                                color = if (highlighted) SunburstGold else Color.White
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = if (highlighted) 12.dp else 5.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(114.dp)
                                .scale(padScale)
                                .testTag("melody_pad_$padIdx")
                                .clickable(enabled = !story.melodyIsPlayingCue && !story.sceneSolved) {
                                    onTapPad(padIdx)
                                }
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MusicNote,
                                    contentDescription = label,
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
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
fun SequenceOrderStage(
    scene: StoryScene,
    mechanic: SceneMechanic.SequenceOrder,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapSequenceProp: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        // Stepping stones 1 -> 2 -> 3
        Surface(
            color = Color.White.copy(alpha = 0.94f),
            shape = RoundedCornerShape(24.dp),
            shadowElevation = 5.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = Localization.sequenceStepCounter(story.sequenceCompletedIds.size, mechanic.expectedIds.size, lang),
                    style = MaterialTheme.typography.labelLarge,
                    color = MagicPlum,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    mechanic.expectedIds.forEachIndexed { idx, expectedId ->
                        val placed = idx < story.sequenceCompletedIds.size
                        val matchedProp = if (placed) scene.props.firstOrNull { it.id == expectedId } else null
                        Surface(
                            color = if (placed) Color(0xFFE7FAF2) else Color(0xFFF3EFFA),
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(2.dp, if (placed) MeadowMint else Color(0xFFD6CBE8)),
                            modifier = Modifier.weight(1f).height(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                if (matchedProp != null) {
                                    StoryPropCanvas(prop = matchedProp, modifier = Modifier.size(46.dp))
                                } else {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MagicPlum.copy(alpha = 0.55f),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Available choice cards
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            scene.props.forEach { prop ->
                val stepIndex = story.sequenceCompletedIds.indexOf(prop.id)
                val isPlaced = stepIndex >= 0
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isPlaced) Color(0xFFE7FAF2) else Color.White.copy(alpha = 0.95f)
                    ),
                    border = BorderStroke(
                        2.5.dp,
                        if (isPlaced) MeadowMint else prop.tintColor.copy(alpha = 0.55f)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(148.dp)
                        .alpha(if (isPlaced) 0.55f else 1f)
                        .testTag("seq_prop_${prop.id}")
                        .clickable(enabled = !isPlaced) { onTapSequenceProp(prop) }
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize().padding(8.dp)
                        ) {
                            StoryPropCanvas(prop = prop, modifier = Modifier.size(80.dp))
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = prop.label.get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                color = TwilightInk,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 2
                            )
                        }
                        if (isPlaced) {
                            Surface(
                                color = MeadowMint,
                                shape = CircleShape,
                                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).size(26.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${stepIndex + 1}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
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
