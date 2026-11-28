package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.content.Localization
import com.example.content.StickerCatalog
import com.example.model.AppLanguage
import com.example.model.DifficultyLevel
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryWorldId
import com.example.model.VisualClue
import com.example.model.WorldResidents
import com.example.ui.components.AmbientWorldParticles
import com.example.ui.components.BalanceScaleStage
import com.example.ui.components.BrushRevealStage
import com.example.ui.components.ColorPaintFillStage
import com.example.ui.components.CompanionCanvas
import com.example.ui.components.FeedBuddyStage
import com.example.ui.components.FloatingCatchStage
import com.example.ui.components.HoldToGrowStage
import com.example.ui.components.MagicPotionMixStage
import com.example.ui.components.MazeStepStage
import com.example.ui.components.MelodyEchoStage
import com.example.ui.components.MemoryMatchStage
import com.example.ui.components.MusicalJamStage
import com.example.ui.components.PairConnectStage
import com.example.ui.components.PatternCompleteStage
import com.example.ui.components.PeekABooStage
import com.example.ui.components.RainbowXylophoneBar
import com.example.ui.components.SequenceOrderStage
import com.example.ui.components.ShadowMatchStage
import com.example.ui.components.SortBasketsStage
import com.example.ui.components.SpotAndPopStage
import com.example.ui.components.StackBuildStage
import com.example.ui.components.StoryPropCanvas
import com.example.ui.components.TapRevealStage
import com.example.ui.components.TapSparkleOverlay
import com.example.ui.components.TracePathStage
import com.example.ui.components.WorldBackdrop
import com.example.ui.components.WorldCharacterCanvas
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.ActiveStoryState
import com.example.viewmodel.LumiUiState

@Composable
fun StoryPlayScreen(
    uiState: LumiUiState,
    onTapProp: (StoryProp) -> Unit,
    onTapRevealStage: () -> Unit,
    onCatchFloatingTarget: (Int) -> Unit,
    onTapMelodyPad: (Int) -> Unit,
    onReplayMelody: () -> Unit,
    onTapMemoryCard: (Int) -> Unit,
    onTapStackPiece: (StoryProp) -> Unit,
    onTapTraceNode: (Int) -> Unit,
    onTapSpotToken: (Boolean, Int) -> Unit,
    onTapBrushPatch: (Int) -> Unit,
    onShadowChoice: (StoryProp) -> Unit,
    onPaintColor: (Int) -> Unit,
    onSortBasket: (Boolean) -> Unit,
    onHoldChargeStep: () -> Unit,
    onPairLeftTapped: (String) -> Unit,
    onPairRightTapped: (String) -> Unit,
    onBalanceItemTapped: (StoryProp) -> Unit,
    onBalanceResetTapped: () -> Unit,
    onMazeCellTapped: (Int) -> Unit,
    onGreetResident: (StoryWorldId) -> Unit,
    onPlayXylophoneNote: (Int) -> Unit,
    onReplayNarration: () -> Unit,
    onPlayClueSound: () -> Unit,
    onNextChapter: () -> Unit,
    onPlayAgain: () -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    val story = uiState.activeStory ?: return
    val lang = uiState.language
    val copy = Localization.copy(lang)
    val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
    val resident = WorldResidents.forWorld(story.book.worldId)

    TapSparkleOverlay(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxSize()) {
        // 1. Full-bleed painterly or animated Canvas world backdrop
        WorldBackdrop(
            worldId = story.book.worldId,
            contentDescription = Localization.worldName(story.book.worldId, lang),
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1F1238).copy(alpha = 0.40f),
                            Color.Transparent,
                            Color(0xFF1F1238).copy(alpha = 0.50f)
                        )
                    )
                )
        )

        // 2. Animated ambient particles
        AmbientWorldParticles(
            worldId = story.book.worldId,
            celebrating = story.sceneSolved || story.storyFinished,
            modifier = Modifier.fillMaxSize()
        )

        // 3. Main Interactive Story Stage
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .widthIn(max = 720.dp)
                .align(Alignment.TopCenter)
        ) {
            // Top bar: Back, Chapter + Scene progress dots, Replay Voice
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.92f),
                    shape = CircleShape,
                    shadowElevation = 4.dp
                ) {
                    IconButton(
                        onClick = onExit,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("story_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = copy.backToMap,
                            tint = TwilightInk
                        )
                    }
                }

                // Chapter + Scene step dots
                Surface(
                    color = Color.White.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50),
                    shadowElevation = 3.dp
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = Localization.chapterLabel(story.book.chapterNumber, lang),
                            style = MaterialTheme.typography.labelMedium,
                            color = MagicPlum,
                            fontWeight = FontWeight.Bold
                        )
                        story.book.scenes.forEachIndexed { idx, _ ->
                            val isCurrent = idx == story.sceneIndex
                            val isPast = idx < story.sceneIndex || story.storyFinished
                            Box(
                                modifier = Modifier
                                    .size(if (isCurrent) 14.dp else 10.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isPast -> MeadowMint
                                            isCurrent -> SunburstGold
                                            else -> Color(0xFFD9CEE8)
                                        }
                                    )
                            )
                        }
                        Text(
                            text = lang.badge,
                            style = MaterialTheme.typography.labelMedium,
                            color = BerryCoral,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Surface(
                    color = SunburstGold,
                    shape = CircleShape,
                    shadowElevation = 4.dp
                ) {
                    IconButton(
                        onClick = onReplayNarration,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("story_replay_audio_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = copy.listenAgain,
                            tint = TwilightInk
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // World Resident Narrator + Customizable Companion Badge & Speech Bubble
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .testTag("world_resident_stage_avatar"),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.90f))
                            .clickable { onGreetResident(story.book.worldId) },
                        contentAlignment = Alignment.Center
                    ) {
                        WorldCharacterCanvas(
                            worldId = story.book.worldId,
                            mood = story.companionMood,
                            excitedTick = story.companionExcitedTick,
                            modifier = Modifier.size(82.dp)
                        )
                    }
                    // Player's evolving companion cheering beside the world host
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .align(Alignment.BottomEnd)
                            .clip(CircleShape)
                            .background(Color.White)
                            .clickable { onReplayNarration() },
                        contentAlignment = Alignment.Center
                    ) {
                        CompanionCanvas(
                            species = uiState.species,
                            color = uiState.color,
                            accessory = uiState.accessory,
                            aura = uiState.aura,
                            evolutionStage = uiState.evolutionStage,
                            excitedTick = story.companionExcitedTick,
                            mood = story.companionMood,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                Spacer(Modifier.width(10.dp))

                Surface(
                    color = Color.White.copy(alpha = 0.95f),
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 6.dp,
                    border = BorderStroke(
                        2.dp,
                        if (story.sceneSolved) MeadowMint else resident.accentColor
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                color = resident.accentColor.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = resident.name.get(lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = resident.accentColor,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = scene.chapterTitle.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = MagicPlum,
                                maxLines = 1
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = when {
                                story.sceneSolved -> scene.celebrationText.get(lang)
                                story.lastTapWasGentleRetry -> copy.tryAnotherGentle
                                else -> scene.narration.get(lang)
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Kid-friendly Storybook Context Description
            val descriptionText = scene.storyDescription?.get(lang).orEmpty()
                .ifBlank { if (story.sceneIndex == 0) story.book.storyIntro.get(lang) else "" }
            if (descriptionText.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = Color.White.copy(alpha = 0.88f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, resident.accentColor.copy(alpha = 0.32f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("story_scene_description")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = MagicPlum,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = descriptionText,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = Color(0xFF473B66)
                        )
                    }
                }
            }

            // Dynamic Visual Clue Pill (Color Mixing / Visual Math / Sound Mystery / Target Swatch!)
            scene.visualClue?.let { clue ->
                Spacer(Modifier.height(8.dp))
                VisualClueBanner(
                    clue = clue,
                    lang = lang,
                    onPlaySound = onPlayClueSound
                )
            }

            Spacer(Modifier.height(8.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
            // Interactive Scene Mechanic Stage
            when (val mechanic = scene.mechanic) {
                is SceneMechanic.TapReveal -> {
                    TapRevealStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapStage = onTapRevealStage
                    )
                }
                is SceneMechanic.FeedBuddy -> {
                    FeedBuddyStage(
                        worldId = story.book.worldId,
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onFeedProp = onTapProp
                    )
                }
                is SceneMechanic.FloatingCatch -> {
                    FloatingCatchStage(
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onCatchTarget = onCatchFloatingTarget
                    )
                }
                is SceneMechanic.MelodyEcho -> {
                    MelodyEchoStage(
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapPad = onTapMelodyPad,
                        onReplayMelody = onReplayMelody
                    )
                }
                is SceneMechanic.SequenceOrder -> {
                    SequenceOrderStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapSequenceProp = onTapProp
                    )
                }
                is SceneMechanic.PeekABoo -> {
                    PeekABooStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onPeekSpot = onTapProp
                    )
                }
                is SceneMechanic.MagicPotionMix -> {
                    MagicPotionMixStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onMixIngredient = onTapProp
                    )
                }
                is SceneMechanic.MusicalJam -> {
                    MusicalJamStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapJamProp = onTapProp
                    )
                }
                is SceneMechanic.MemoryMatch -> {
                    MemoryMatchStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapCard = onTapMemoryCard
                    )
                }
                is SceneMechanic.StackBuild -> {
                    StackBuildStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapPiece = onTapStackPiece
                    )
                }
                is SceneMechanic.TracePath -> {
                    TracePathStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapNode = onTapTraceNode
                    )
                }
                is SceneMechanic.SpotAndPop -> {
                    SpotAndPopStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapToken = onTapSpotToken
                    )
                }
                is SceneMechanic.BrushReveal -> {
                    BrushRevealStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapPatch = onTapBrushPatch
                    )
                }
                is SceneMechanic.ShadowMatch -> {
                    ShadowMatchStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapChoice = onShadowChoice
                    )
                }
                is SceneMechanic.ColorPaintFill -> {
                    ColorPaintFillStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapColorBucket = onPaintColor
                    )
                }
                is SceneMechanic.SortBaskets -> {
                    SortBasketsStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onChooseBasket = onSortBasket
                    )
                }
                is SceneMechanic.HoldToGrow -> {
                    HoldToGrowStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onChargeStep = onHoldChargeStep
                    )
                }
                is SceneMechanic.PatternComplete -> {
                    PatternCompleteStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapChoice = onTapProp
                    )
                }
                is SceneMechanic.PairConnect -> {
                    PairConnectStage(
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapLeft = onPairLeftTapped,
                        onTapRight = onPairRightTapped
                    )
                }
                is SceneMechanic.BalanceScale -> {
                    BalanceScaleStage(
                        scene = scene,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapItem = onBalanceItemTapped,
                        onResetScale = onBalanceResetTapped
                    )
                }
                is SceneMechanic.MazeStep -> {
                    MazeStepStage(
                        worldId = story.book.worldId,
                        mechanic = mechanic,
                        story = story,
                        lang = lang,
                        onTapCell = onMazeCellTapped
                    )
                }
                SceneMechanic.ClassicChoice -> {
                    val rows = if (scene.props.size <= 3) listOf(scene.props) else scene.props.chunked(2)
                    var propIndex = 0
                    Column(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        rows.forEach { rowProps ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                rowProps.forEach { prop ->
                                    val currentIdx = propIndex++
                                    InteractivePropCard(
                                        prop = prop,
                                        cardIndex = currentIdx,
                                        label = prop.label.get(lang),
                                        isDiscovered = prop.id in story.discoveredPropIds,
                                        isLastTapped = prop.id == story.lastTappedPropId,
                                        isDiscoveryMode = story.book.difficulty == DifficultyLevel.DISCOVERY,
                                        onClick = { onTapProp(prop) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            }

            if (scene.mechanic !is SceneMechanic.MelodyEcho &&
                (story.book.worldId == StoryWorldId.MUSIC_TOWN || story.book.difficulty == DifficultyLevel.DISCOVERY)
            ) {
                Spacer(Modifier.height(10.dp))
                RainbowXylophoneBar(onNotePressed = onPlayXylophoneNote)
            }

            Spacer(Modifier.height(14.dp))
        }

        // 4. Story Complete & Next Chapter Infinite Overlay
        AnimatedVisibility(
            visible = story.storyFinished,
            enter = fadeIn() + scaleIn(initialScale = 0.85f),
            modifier = Modifier.fillMaxSize()
        ) {
            StoryCelebrationOverlay(
                uiState = uiState,
                story = story,
                onNextChapter = onNextChapter,
                onPlayAgain = onPlayAgain,
                onBackToMap = onExit
            )
        }
        }
    }
}

@Composable
private fun VisualClueBanner(
    clue: VisualClue,
    lang: AppLanguage,
    onPlaySound: () -> Unit
) {
    when (clue) {
        is VisualClue.ColorMix -> {
            Surface(
                color = Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(50),
                shadowElevation = 5.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Box(Modifier.size(30.dp).clip(CircleShape).background(clue.first))
                    Text("+", style = MaterialTheme.typography.headlineSmall, color = TwilightInk)
                    Box(Modifier.size(30.dp).clip(CircleShape).background(clue.second))
                    Text("= ?", style = MaterialTheme.typography.headlineSmall, color = MagicPlum)
                }
            }
        }
        is VisualClue.VisualMath -> {
            Surface(
                color = Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(24.dp),
                shadowElevation = 5.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    if (clue.rightCount == 0) {
                        Text(
                            text = clue.emoji.repeat(clue.leftCount),
                            fontSize = 22.sp
                        )
                    } else if (clue.isAddition) {
                        Text(
                            text = clue.emoji.repeat(clue.leftCount),
                            fontSize = 20.sp
                        )
                        Text(
                            text = "+",
                            style = MaterialTheme.typography.headlineSmall,
                            color = BerryCoral,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = clue.emoji.repeat(clue.rightCount),
                            fontSize = 20.sp
                        )
                    } else {
                        val remaining = (clue.leftCount - clue.rightCount).coerceAtLeast(0)
                        if (remaining > 0) {
                            Text(
                                text = clue.emoji.repeat(remaining),
                                fontSize = 20.sp
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = clue.emoji.repeat(clue.rightCount),
                                fontSize = 20.sp,
                                color = TwilightInk.copy(alpha = 0.35f)
                            )
                            Text(
                                text = "✕",
                                style = MaterialTheme.typography.titleMedium,
                                color = BerryCoral,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                    Text(
                        text = "= ?",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MagicPlum,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        is VisualClue.SoundMystery -> {
            Surface(
                color = SunburstGold,
                shape = RoundedCornerShape(50),
                shadowElevation = 6.dp,
                border = BorderStroke(2.dp, Color.White),
                modifier = Modifier
                    .height(52.dp)
                    .testTag("mystery_sound_button")
                    .clickable { onPlaySound() }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.GraphicEq,
                        contentDescription = null,
                        tint = TwilightInk,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = Localization.listenSecretSound(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        is VisualClue.TargetSwatch -> {
            Surface(
                color = Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Box(
                        Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(clue.color)
                    )
                    Text(
                        text = "?",
                        style = MaterialTheme.typography.titleLarge,
                        color = MagicPlum,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun InteractivePropCard(
    prop: StoryProp,
    cardIndex: Int,
    label: String,
    isDiscovered: Boolean,
    isLastTapped: Boolean,
    isDiscoveryMode: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isDiscovered || isLastTapped) 1.04f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "prop_scale"
    )
    val floatTransition = rememberInfiniteTransition(label = "prop_float_$cardIndex")
    val floatY by floatTransition.animateFloat(
        initialValue = if (cardIndex % 2 == 0) -4f else 4f,
        targetValue = if (cardIndex % 2 == 0) 4f else -4f,
        animationSpec = infiniteRepeatable(
            animation = tween(1700 + cardIndex * 180, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float_y_$cardIndex"
    )

    Card(
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDiscovered) 10.dp else 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDiscovered) Color(0xFFFFFBE8) else Color.White.copy(alpha = 0.94f)
        ),
        border = BorderStroke(
            width = if (isDiscovered) 3.dp else 2.dp,
            color = if (isDiscovered) MeadowMint else prop.tintColor.copy(alpha = 0.45f)
        ),
        modifier = modifier
            .height(156.dp)
            .graphicsLayer { translationY = floatY }
            .scale(scale)
            .testTag("story_prop_${prop.id}")
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                StoryPropCanvas(
                    prop = prop,
                    modifier = Modifier.size(96.dp)
                )
                Spacer(Modifier.height(6.dp))
                Surface(
                    color = prop.tintColor.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleMedium,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 3.dp)
                    )
                }
            }

            if (isDiscovered) {
                Icon(
                    imageVector = if (isDiscoveryMode) Icons.Rounded.Star else Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = if (isDiscoveryMode) SunburstGold else MeadowMint,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .size(28.dp)
                )
            }
        }
    }
}

@Composable
private fun StoryCelebrationOverlay(
    uiState: LumiUiState,
    story: ActiveStoryState,
    onNextChapter: () -> Unit,
    onPlayAgain: () -> Unit,
    onBackToMap: () -> Unit
) {
    val lang = uiState.language
    val copy = Localization.copy(lang)
    val nextChap = story.book.chapterNumber + 1

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1D1138).copy(alpha = 0.78f))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(34.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 440.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {
                CompanionCanvas(
                    species = uiState.species,
                    color = uiState.color,
                    accessory = uiState.accessory,
                    aura = uiState.aura,
                    evolutionStage = uiState.evolutionStage,
                    excitedTick = story.companionExcitedTick + 1,
                    modifier = Modifier.size(140.dp)
                )

                story.evolvedToStage?.let { evolvedStage ->
                    Surface(
                        color = MagicPlum,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = SunburstGold)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = copy.evolutionBannerTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SunburstGold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = String.format(
                                    copy.evolutionBannerSubtitle,
                                    uiState.profile.companionName,
                                    Localization.evolutionStageName(evolvedStage, lang)
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                }

                Text(
                    text = copy.storyCompleteTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = TwilightInk,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = String.format(copy.storyCompleteBody, story.earnedStars),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF5D5278),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(3) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = SunburstGold,
                            modifier = Modifier.size(38.dp)
                        )
                    }
                }

                story.unlockedStickerId?.let { stkId ->
                    StickerCatalog.findById(stkId)?.let { spec ->
                        Spacer(Modifier.height(10.dp))
                        Surface(
                            color = Color(0xFFFFF6DC),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.5.dp, SunburstGold)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                StoryPropCanvas(
                                    prop = StoryProp(
                                        id = spec.id,
                                        visualKind = spec.kind,
                                        tintColor = spec.primaryColor,
                                        secondaryColor = spec.secondaryColor,
                                        label = spec.title,
                                        spokenPhrase = spec.title
                                    ),
                                    modifier = Modifier.size(44.dp)
                                )
                                Column {
                                    Text(
                                        text = Localization.newStickerUnlocked(lang),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MagicPlum
                                    )
                                    Text(
                                        text = spec.title.get(lang),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = TwilightInk,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(18.dp))

                // Primary Infinite Next Chapter CTA!
                Button(
                    onClick = onNextChapter,
                    colors = ButtonDefaults.buttonColors(containerColor = MagicPlum),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("celebration_next_chapter")
                ) {
                    Text(
                        text = Localization.nextChapterCta(nextChap, lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(10.dp))

                Button(
                    onClick = onBackToMap,
                    colors = ButtonDefaults.buttonColors(containerColor = MeadowMint),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("celebration_back_to_map")
                ) {
                    Text(copy.backToMap, style = MaterialTheme.typography.titleMedium, color = Color.White)
                }

                Spacer(Modifier.height(8.dp))

                OutlinedButton(
                    onClick = onPlayAgain,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(2.dp, BerryCoral),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("celebration_play_again")
                ) {
                    Icon(Icons.Rounded.Replay, contentDescription = null, tint = BerryCoral)
                    Spacer(Modifier.width(8.dp))
                    Text(copy.continuePlaying, style = MaterialTheme.typography.titleMedium, color = BerryCoral)
                }
            }
        }
    }
}
