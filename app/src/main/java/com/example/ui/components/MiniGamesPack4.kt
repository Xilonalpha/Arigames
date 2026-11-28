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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.rounded.QuestionMark
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SkyLagoon
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.ActiveStoryState
import kotlin.math.abs

@Composable
fun PatternCompleteStage(
    scene: StoryScene,
    mechanic: SceneMechanic.PatternComplete,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapChoice: (StoryProp) -> Unit,
    modifier: Modifier = Modifier
) {
    val answerProp = scene.props.firstOrNull { it.isTarget }
    val pulseTransition = rememberInfiniteTransition(label = "pattern_q_pulse")
    val qPulse by pulseTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(750, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "q_scale"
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
                text = Localization.patternPromptHint(lang),
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 7.dp)
            )
        }

        // Pattern garland strip
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.96f)),
            border = BorderStroke(3.dp, if (story.sceneSolved) MeadowMint else SunburstGold),
            elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 14.dp)
            ) {
                mechanic.sequenceProps.forEach { seqProp ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(seqProp.tintColor.copy(alpha = 0.14f))
                    ) {
                        StoryPropCanvas(
                            prop = seqProp,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }

                // Missing mystery slot
                Surface(
                    shape = CircleShape,
                    color = if (story.sceneSolved) Color(0xFFE9FFF3) else SunburstGold.copy(alpha = 0.25f),
                    border = BorderStroke(
                        width = 3.dp,
                        color = if (story.sceneSolved) MeadowMint else MagicPlum
                    ),
                    modifier = Modifier
                        .size(56.dp)
                        .scale(if (story.sceneSolved) 1.05f else qPulse)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        if (story.sceneSolved && answerProp != null) {
                            StoryPropCanvas(prop = answerProp, modifier = Modifier.size(44.dp))
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.QuestionMark,
                                contentDescription = Localization.patternPromptHint(lang),
                                tint = MagicPlum,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                }
            }
        }

        // Choice options
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            scene.props.forEach { choice ->
                val isSolvedCorrect = story.sceneSolved && choice.isTarget
                val isWrongTap = story.lastTappedPropId == choice.id && story.lastTapWasGentleRetry
                Card(
                    onClick = { onTapChoice(choice) },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when {
                            isSolvedCorrect -> Color(0xFFE8FFF3)
                            isWrongTap -> Color(0xFFFFF0EE)
                            else -> Color.White.copy(alpha = 0.96f)
                        }
                    ),
                    border = BorderStroke(
                        width = if (isSolvedCorrect) 3.dp else 2.5.dp,
                        color = when {
                            isSolvedCorrect -> MeadowMint
                            isWrongTap -> BerryCoral
                            else -> choice.tintColor.copy(alpha = 0.55f)
                        }
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(124.dp)
                        .testTag("pattern_choice_${choice.id}")
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        StoryPropCanvas(
                            prop = choice,
                            modifier = Modifier.size(68.dp)
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = choice.label.get(lang),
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
fun PairConnectStage(
    mechanic: SceneMechanic.PairConnect,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapLeft: (String) -> Unit,
    onTapRight: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val pairColors = listOf(MagicPlum, SkyLagoon, BerryCoral)
    val rowHeightDp = 88.dp
    val rowSpacingDp = 10.dp
    val matchedRightIds = mechanic.expectedRightIdByLeftId
        .filter { (leftId, _) -> leftId in story.pairMatchedLeftIds }
        .values
        .toSet()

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
                    text = Localization.pairConnectProgress(
                        story.pairMatchedLeftIds.size,
                        mechanic.leftProps.size,
                        lang
                    ),
                    style = MaterialTheme.typography.titleSmall,
                    color = MagicPlum,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
                )
            }
        }

        Surface(
            color = Color.White.copy(alpha = 0.86f),
            shape = RoundedCornerShape(50)
        ) {
            Text(
                text = Localization.pairSelectLeftHint(lang),
                style = MaterialTheme.typography.labelMedium,
                color = TwilightInk,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
            )
        }

        val boardHeight = (rowHeightDp * mechanic.leftProps.size) +
            (rowSpacingDp * (mechanic.leftProps.size - 1).coerceAtLeast(0))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(boardHeight)
        ) {
            // Left Column
            Column(
                verticalArrangement = Arrangement.spacedBy(rowSpacingDp),
                modifier = Modifier.weight(1f)
            ) {
                mechanic.leftProps.forEach { leftProp ->
                    val isMatched = leftProp.id in story.pairMatchedLeftIds
                    val isSelected = story.pairSelectedLeftId == leftProp.id
                    PairCard(
                        prop = leftProp,
                        label = leftProp.label.get(lang),
                        isMatched = isMatched,
                        isSelected = isSelected,
                        isWrongFlash = false,
                        enabled = !isMatched && !story.sceneSolved,
                        onClick = { onTapLeft(leftProp.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(rowHeightDp)
                            .testTag("pair_left_${leftProp.id}")
                    )
                }
            }

            // Connection Lines Canvas
            Canvas(
                modifier = Modifier
                    .width(42.dp)
                    .fillMaxHeight()
            ) {
                val count = mechanic.leftProps.size.coerceAtLeast(1)
                val rowH = rowHeightDp.toPx()
                val gapH = rowSpacingDp.toPx()

                for (lIdx in 0 until count) {
                    val leftProp = mechanic.leftProps[lIdx]
                    if (leftProp.id in story.pairMatchedLeftIds) {
                        val rightId = mechanic.expectedRightIdByLeftId[leftProp.id]
                        val rIdx = mechanic.rightProps.indexOfFirst { it.id == rightId }
                        if (rIdx >= 0) {
                            val startY = lIdx * (rowH + gapH) + rowH / 2f
                            val endY = rIdx * (rowH + gapH) + rowH / 2f
                            val lineColor = pairColors[lIdx % pairColors.size]
                            val path = Path().apply {
                                moveTo(0f, startY)
                                cubicTo(
                                    size.width * 0.5f, startY,
                                    size.width * 0.5f, endY,
                                    size.width, endY
                                )
                            }
                            drawPath(
                                path = path,
                                color = lineColor,
                                style = androidx.compose.ui.graphics.drawscope.Stroke(
                                    width = 6.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                            )
                            drawCircle(color = lineColor, radius = 5.dp.toPx(), center = Offset(4.dp.toPx(), startY))
                            drawCircle(color = lineColor, radius = 5.dp.toPx(), center = Offset(size.width - 4.dp.toPx(), endY))
                        }
                    }
                }
            }

            // Right Column
            Column(
                verticalArrangement = Arrangement.spacedBy(rowSpacingDp),
                modifier = Modifier.weight(1f)
            ) {
                mechanic.rightProps.forEach { rightProp ->
                    val isMatched = rightProp.id in matchedRightIds
                    val isWrongFlash = story.lastTappedPropId == rightProp.id && story.lastTapWasGentleRetry
                    PairCard(
                        prop = rightProp,
                        label = rightProp.label.get(lang),
                        isMatched = isMatched,
                        isSelected = false,
                        isWrongFlash = isWrongFlash,
                        enabled = !isMatched && !story.sceneSolved,
                        onClick = { onTapRight(rightProp.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(rowHeightDp)
                            .testTag("pair_right_${rightProp.id}")
                    )
                }
            }
        }
    }
}

@Composable
private fun PairCard(
    prop: StoryProp,
    label: String,
    isMatched: Boolean,
    isSelected: Boolean,
    isWrongFlash: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.05f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "pair_card_scale"
    )
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                isMatched -> Color(0xFFE8FFF3)
                isSelected -> Color(0xFFFFF8DC)
                isWrongFlash -> Color(0xFFFFF0EE)
                else -> Color.White.copy(alpha = 0.96f)
            }
        ),
        border = BorderStroke(
            width = if (isSelected || isMatched) 3.dp else 2.dp,
            color = when {
                isMatched -> MeadowMint
                isSelected -> SunburstGold
                isWrongFlash -> BerryCoral
                else -> prop.tintColor.copy(alpha = 0.55f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 8.dp else 4.dp),
        modifier = modifier
            .scale(scale)
            .clickable(enabled = enabled) { onClick() }
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp, vertical = 6.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                StoryPropCanvas(
                    prop = prop,
                    modifier = Modifier.size(52.dp)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            }
            if (isMatched) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = label,
                    tint = MeadowMint,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(20.dp)
                )
            }
        }
    }
}

@Composable
fun BalanceScaleStage(
    scene: StoryScene,
    mechanic: SceneMechanic.BalanceScale,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapItem: (StoryProp) -> Unit,
    onResetScale: () -> Unit,
    modifier: Modifier = Modifier
) {
    val target = mechanic.targetWeight.coerceAtLeast(1)
    val current = story.balanceRightWeight
    val diffRatio = ((target - current).toFloat() / target).coerceIn(0f, 1f)
    val beamTilt by animateFloatAsState(
        targetValue = if (current >= target) 0f else -14f * diffRatio,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale_tilt"
    )
    val isBalanced = current == target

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
                    text = Localization.balanceScaleTarget(target, lang),
                    style = MaterialTheme.typography.titleSmall,
                    color = MagicPlum,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
            Surface(
                color = if (isBalanced) MeadowMint else Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp
            ) {
                Text(
                    text = Localization.balanceScaleCurrent(current, target, lang),
                    style = MaterialTheme.typography.titleSmall,
                    color = if (isBalanced) Color.White else BerryCoral,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
        }

        // Balance Scale Visual Card
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
            border = BorderStroke(
                width = 3.dp,
                color = when {
                    isBalanced -> MeadowMint
                    story.balanceOverflowWarning -> BerryCoral
                    else -> SunburstGold
                }
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(112.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val centerX = size.width / 2f
                        val pivotY = size.height * 0.54f
                        val beamHalf = size.width * 0.36f

                        // Base pedestal
                        val pedestalPath = Path().apply {
                            moveTo(centerX, pivotY)
                            lineTo(centerX - 24.dp.toPx(), size.height * 0.94f)
                            lineTo(centerX + 24.dp.toPx(), size.height * 0.94f)
                            close()
                        }
                        drawPath(pedestalPath, color = MagicPlum)

                        // Pivoting beam & trays
                        rotate(degrees = beamTilt, pivot = Offset(centerX, pivotY)) {
                            drawLine(
                                color = SunburstGold,
                                start = Offset(centerX - beamHalf, pivotY),
                                end = Offset(centerX + beamHalf, pivotY),
                                strokeWidth = 9.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                            // Left target pan
                            drawLine(
                                color = Color(0xFF7B6F8E),
                                start = Offset(centerX - beamHalf, pivotY),
                                end = Offset(centerX - beamHalf, pivotY + 26.dp.toPx()),
                                strokeWidth = 3.dp.toPx()
                            )
                            drawCircle(
                                color = MagicPlum.copy(alpha = 0.22f),
                                radius = 22.dp.toPx(),
                                center = Offset(centerX - beamHalf, pivotY + 28.dp.toPx())
                            )
                            // Right user tray pan
                            drawLine(
                                color = Color(0xFF7B6F8E),
                                start = Offset(centerX + beamHalf, pivotY),
                                end = Offset(centerX + beamHalf, pivotY + 26.dp.toPx()),
                                strokeWidth = 3.dp.toPx()
                            )
                            drawCircle(
                                color = if (isBalanced) MeadowMint.copy(alpha = 0.30f) else SkyLagoon.copy(alpha = 0.24f),
                                radius = 22.dp.toPx(),
                                center = Offset(centerX + beamHalf, pivotY + 28.dp.toPx())
                            )
                        }
                        // Pivot jewel
                        drawCircle(color = BerryCoral, radius = 8.dp.toPx(), center = Offset(centerX, pivotY))
                    }

                    // Left & Right numeric badges aligned inside the scale card
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .align(Alignment.TopCenter)
                    ) {
                        Surface(
                            color = MagicPlum,
                            shape = CircleShape
                        ) {
                            Text(
                                text = "$target",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            color = if (isBalanced) MeadowMint else SkyLagoon,
                            shape = CircleShape
                        ) {
                            Text(
                                text = "$current",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Placed items preview + Reset action
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        story.balanceAddedPropIds.takeLast(5).forEach { addedId ->
                            val prop = scene.props.firstOrNull { it.id == addedId }
                            if (prop != null) {
                                StoryPropCanvas(prop = prop, modifier = Modifier.size(30.dp))
                            }
                        }
                    }

                    if ((story.balanceAddedPropIds.isNotEmpty() || story.balanceOverflowWarning) && !story.sceneSolved) {
                        OutlinedButton(
                            onClick = onResetScale,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.5.dp, BerryCoral),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = BerryCoral),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("balance_reset_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = Localization.balanceScaleReset(lang),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = Localization.balanceScaleReset(lang),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = story.balanceOverflowWarning && !story.sceneSolved,
            enter = fadeIn() + scaleIn()
        ) {
            Surface(
                color = BerryCoral,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = Localization.balanceScaleTooHeavy(lang),
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }

        // Bottom weight items shelf
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            scene.props.forEachIndexed { idx, prop ->
                val weight = mechanic.itemWeights[prop.id] ?: 1
                Card(
                    onClick = { onTapItem(prop) },
                    enabled = !story.sceneSolved,
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.96f)),
                    border = BorderStroke(2.5.dp, prop.tintColor.copy(alpha = 0.65f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(114.dp)
                        .testTag("balance_item_$idx")
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp)
                    ) {
                        StoryPropCanvas(
                            prop = prop,
                            modifier = Modifier.size(58.dp)
                        )
                        Spacer(Modifier.height(4.dp))
                        Surface(
                            color = prop.tintColor.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "+$weight",
                                style = MaterialTheme.typography.titleSmall,
                                color = TwilightInk,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MazeStepStage(
    worldId: StoryWorldId,
    mechanic: SceneMechanic.MazeStep,
    story: ActiveStoryState,
    lang: AppLanguage,
    onTapCell: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val curR = story.mazeCurrentCell / mechanic.gridCols
    val curC = story.mazeCurrentCell % mechanic.gridCols

    val pulseTransition = rememberInfiniteTransition(label = "maze_goal_pulse")
    val goalScale by pulseTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(tween(800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "maze_goal_scale"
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
                text = Localization.mazeStepHint(lang),
                style = MaterialTheme.typography.titleSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
            )
        }

        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.94f)),
            border = BorderStroke(3.dp, if (story.sceneSolved) MeadowMint else SkyLagoon),
            elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                for (r in 0 until mechanic.gridRows) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        for (c in 0 until mechanic.gridCols) {
                            val cellIdx = r * mechanic.gridCols + c
                            val isCurrent = cellIdx == story.mazeCurrentCell
                            val isGoal = cellIdx == mechanic.goalCell
                            val isObstacle = cellIdx in mechanic.obstacleCells
                            val isVisited = cellIdx in story.mazeVisitedCells
                            val isAdjacentOpen = !story.sceneSolved &&
                                !isObstacle &&
                                !isCurrent &&
                                (abs(r - curR) + abs(c - curC) == 1)

                            Surface(
                                onClick = { onTapCell(cellIdx) },
                                enabled = !story.sceneSolved,
                                shape = RoundedCornerShape(18.dp),
                                color = when {
                                    isCurrent -> SunburstGold.copy(alpha = 0.34f)
                                    isGoal -> MeadowMint.copy(alpha = 0.24f)
                                    isObstacle -> Color(0xFFFFEDF0)
                                    isAdjacentOpen -> SkyLagoon.copy(alpha = 0.16f)
                                    isVisited -> MeadowMint.copy(alpha = 0.12f)
                                    else -> Color(0xFFF4EFFA)
                                },
                                border = BorderStroke(
                                    width = if (isCurrent || isGoal || isAdjacentOpen) 2.5.dp else 1.5.dp,
                                    color = when {
                                        isCurrent -> SunburstGold
                                        isGoal -> MeadowMint
                                        isObstacle -> BerryCoral.copy(alpha = 0.45f)
                                        isAdjacentOpen -> SkyLagoon
                                        else -> Color(0xFFDCD3EA)
                                    }
                                ),
                                shadowElevation = if (isAdjacentOpen || isCurrent || isGoal) 4.dp else 1.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(72.dp)
                                    .semantics {
                                        contentDescription = when {
                                            isCurrent -> Localization.worldName(worldId, lang)
                                            isGoal -> mechanic.goalProp.label.get(lang)
                                            isObstacle -> mechanic.obstacleProp.label.get(lang)
                                            else -> Localization.mazeStepHint(lang)
                                        }
                                    }
                                    .testTag("maze_cell_$cellIdx")
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.fillMaxSize().padding(4.dp)
                                ) {
                                    when {
                                        isCurrent -> {
                                            WorldCharacterCanvas(
                                                worldId = worldId,
                                                mood = story.companionMood,
                                                excitedTick = story.companionExcitedTick,
                                                modifier = Modifier.size(54.dp)
                                            )
                                        }
                                        isGoal -> {
                                            StoryPropCanvas(
                                                prop = mechanic.goalProp,
                                                modifier = Modifier
                                                    .size(52.dp)
                                                    .scale(goalScale)
                                            )
                                        }
                                        isObstacle -> {
                                            StoryPropCanvas(
                                                prop = mechanic.obstacleProp,
                                                modifier = Modifier
                                                    .size(44.dp)
                                                    .alpha(0.72f)
                                            )
                                        }
                                        isVisited -> {
                                            Icon(
                                                imageVector = Icons.Rounded.AutoAwesome,
                                                contentDescription = null,
                                                tint = MeadowMint,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                        isAdjacentOpen -> {
                                            Box(
                                                modifier = Modifier
                                                    .size(16.dp)
                                                    .clip(CircleShape)
                                                    .background(SkyLagoon.copy(alpha = 0.65f))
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
