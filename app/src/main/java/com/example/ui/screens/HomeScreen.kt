package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.content.StickerCatalog
import com.example.model.AppLanguage
import com.example.model.DifficultyLevel
import com.example.model.StoryProp
import com.example.model.StoryWorldId
import com.example.model.WorldResidents
import com.example.ui.components.CompanionCanvas
import com.example.ui.components.StoryPropCanvas
import com.example.ui.components.TapSparkleOverlay
import com.example.ui.components.WorldBackdrop
import com.example.ui.components.WorldCharacterCanvas
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SkyLagoon
import com.example.ui.theme.StorybookCream
import com.example.ui.theme.StorybookWarmSurface
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.GiftReward
import com.example.viewmodel.LumiUiState

@Composable
fun HomeScreen(
    uiState: LumiUiState,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectDifficulty: (DifficultyLevel) -> Unit,
    onTickleCompanion: () -> Unit,
    onGreetResident: (StoryWorldId) -> Unit,
    onToggleMusic: (Boolean) -> Unit,
    onOpenGiftBox: () -> Unit,
    onDismissGiftReward: () -> Unit,
    onOpenStudio: () -> Unit,
    onStartStory: (StoryWorldId) -> Unit,
    onStartInfiniteSurprise: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val copy = Localization.copy(lang)
    val stage = uiState.evolutionStage

    TapSparkleOverlay(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(StorybookWarmSurface, StorybookCream)
                )
            )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Companion Welcome Hero Banner
                item {
                    CompanionHeroCard(
                        uiState = uiState,
                        onTickle = onTickleCompanion,
                        onToggleMusic = { onToggleMusic(!uiState.profile.musicEnabled) },
                        onOpenStudio = onOpenStudio
                    )
                }

            // 2. Quick Multilingual Pill Bar
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(AppLanguage.entries) { language ->
                        val selected = language == lang
                        val bg by animateColorAsState(
                            targetValue = if (selected) MagicPlum else Color.White,
                            label = "lang_bg"
                        )
                        val fg by animateColorAsState(
                            targetValue = if (selected) Color.White else TwilightInk,
                            label = "lang_fg"
                        )
                        Surface(
                            color = bg,
                            shape = RoundedCornerShape(50),
                            shadowElevation = if (selected) 4.dp else 1.dp,
                            border = BorderStroke(1.dp, if (selected) MagicPlum else Color(0xFFE6DACE)),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("lang_chip_${language.code}")
                                .clickable { onSelectLanguage(language) }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            ) {
                                Text(
                                    text = language.badge,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) SunburstGold else MagicPlum,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = language.nativeName,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = fg
                                )
                            }
                        }
                    }
                }
            }

            // 3. Progressive Difficulty Selector (Ages 1-2, 2-3, 4-5)
            item {
                DifficultySelectorRow(
                    selected = uiState.difficulty,
                    language = lang,
                    ageSuffix = copy.ageYearsSuffix,
                    onSelect = onSelectDifficulty
                )
            }

            // 4. Endless Saga Surprise Launcher Card + Magic Gift Chest
            item {
                InfiniteSagaBannerCard(
                    language = lang,
                    streak = uiState.profile.infiniteStreak,
                    onClick = onStartInfiniteSurprise
                )
            }

            item {
                MagicGiftChestCard(
                    language = lang,
                    isReady = uiState.isGiftBoxReady,
                    storiesLeft = uiState.storiesUntilNextGift,
                    onOpenGift = onOpenGiftBox
                )
            }

            // 4b. Meet the 8 World Buddies Strip
            item {
                WorldBuddiesRow(
                    language = lang,
                    onTapBuddy = { world ->
                        onGreetResident(world)
                    }
                )
            }

            // 5. Section Title
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = copy.pickAdventure,
                        style = MaterialTheme.typography.headlineSmall,
                        color = TwilightInk
                    )
                    Surface(
                        color = SunburstGold.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = copy.stageLabel,
                                tint = MagicPlum,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = Localization.evolutionStageName(stage, lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = TwilightInk
                            )
                        }
                    }
                }
            }

            // 6. 8 Responsive Storybook World Cards with Infinite Chapter Badges
            item {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val useTwoColumns = maxWidth >= 560.dp
                    val worlds = StoryWorldId.entries
                    if (useTwoColumns) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            worlds.chunked(2).forEach { pair ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    pair.forEach { world ->
                                        val nextChapter = uiState.nextChapterFor(world, uiState.difficulty)
                                        val completedCount = uiState.highestChapterCompleted(world, uiState.difficulty)
                                        StoryWorldCard(
                                            world = world,
                                            language = lang,
                                            nextChapter = nextChapter,
                                            completedChapters = completedCount,
                                            ctaText = copy.playStoryCta,
                                            onClick = { onStartStory(world) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            worlds.forEach { world ->
                                val nextChapter = uiState.nextChapterFor(world, uiState.difficulty)
                                val completedCount = uiState.highestChapterCompleted(world, uiState.difficulty)
                                StoryWorldCard(
                                    world = world,
                                    language = lang,
                                    nextChapter = nextChapter,
                                    completedChapters = completedCount,
                                    ctaText = copy.playStoryCta,
                                    onClick = { onStartStory(world) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
        }

        uiState.giftReward?.let { reward ->
            GiftRewardDialog(
                reward = reward,
                language = lang,
                onDismiss = onDismissGiftReward
            )
        }
    }
}

@Composable
private fun InfiniteSagaBannerCard(
    language: AppLanguage,
    streak: Int,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(26.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("infinite_saga_button")
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xFFFF5F87), Color(0xFFFF9838))
                    )
                )
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.25f),
                    shape = CircleShape,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.AllInclusive,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = Localization.infiniteSagaTitle(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = Localization.infiniteSagaSubtitle(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
            Spacer(Modifier.width(10.dp))
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(50)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "#${streak + 1}",
                        style = MaterialTheme.typography.labelLarge,
                        color = BerryCoral,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = BerryCoral,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MagicGiftChestCard(
    language: AppLanguage,
    isReady: Boolean,
    storiesLeft: Int,
    onOpenGift: () -> Unit
) {
    var tapProgress by remember(isReady) { mutableIntStateOf(0) }
    val tapsRemaining = (3 - tapProgress).coerceAtLeast(1)
    val wobble by animateFloatAsState(
        targetValue = if (tapProgress % 2 == 1) -6f else if (tapProgress == 2) 7f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioHighBouncy),
        label = "gift_wobble"
    )
    val scale by animateFloatAsState(
        targetValue = 1f + (tapProgress * 0.04f),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "gift_scale"
    )

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isReady) Color(0xFFFFF6DC) else Color.White
        ),
        border = BorderStroke(2.dp, if (isReady) SunburstGold else Color(0xFFE6DACE)),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isReady) 5.dp else 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .testTag("magic_gift_chest")
            .clickable(enabled = isReady) {
                if (tapProgress + 1 >= 3) {
                    tapProgress = 0
                    onOpenGift()
                } else {
                    tapProgress += 1
                }
            }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Surface(
                color = if (isReady) SunburstGold else Color(0xFFEEE6F7),
                shape = CircleShape,
                modifier = Modifier
                    .size(50.dp)
                    .rotate(wobble)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.CardGiftcard,
                        contentDescription = Localization.giftBoxTitle(language),
                        tint = if (isReady) TwilightInk else MagicPlum,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = Localization.giftBoxTitle(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isReady) {
                        Localization.giftBoxReadySub(tapsRemaining, language)
                    } else {
                        Localization.giftBoxLockedSub(storiesLeft, language)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isReady) MagicPlum else Color(0xFF6B6085)
                )
            }
            if (isReady) {
                Surface(
                    color = BerryCoral,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$tapProgress/3",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GiftRewardDialog(
    reward: GiftReward,
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    val stickerSpec = reward.stickerId?.let { StickerCatalog.findById(it) }
    val stickerProp = remember(stickerSpec) {
        stickerSpec?.let {
            StoryProp(
                id = it.id,
                visualKind = it.kind,
                tintColor = it.primaryColor,
                secondaryColor = it.secondaryColor,
                label = it.title,
                spokenPhrase = it.title,
                soundCue = it.soundCue
            )
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = MagicPlum),
                shape = RoundedCornerShape(50),
                modifier = Modifier.testTag("dismiss_gift_reward_button")
            ) {
                Text("OK!", color = Color.White, fontWeight = FontWeight.Bold)
            }
        },
        title = {
            Text(
                text = Localization.giftRewardTitle(language),
                style = MaterialTheme.typography.headlineSmall,
                color = MagicPlum,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = Localization.giftRewardBody(reward.stars, language),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                if (stickerSpec != null && stickerProp != null) {
                    Text(
                        text = Localization.newStickerUnlocked(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF6B6085)
                    )
                    StoryPropCanvas(
                        prop = stickerProp,
                        modifier = Modifier.size(92.dp)
                    )
                    Text(
                        text = stickerSpec.title.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = BerryCoral,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    )
}

@Composable
private fun CompanionHeroCard(
    uiState: LumiUiState,
    onTickle: () -> Unit,
    onToggleMusic: () -> Unit,
    onOpenStudio: () -> Unit
) {
    val lang = uiState.language
    val copy = Localization.copy(lang)
    val stage = uiState.evolutionStage
    val nextXp = stage.nextXp
    val progress = if (nextXp != null) {
        val span = (nextXp - stage.requiredXp).coerceAtLeast(1)
        ((uiState.profile.totalXp - stage.requiredXp).toFloat() / span).coerceIn(0f, 1f)
    } else 1f

    Card(
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xFF33225E), Color(0xFF56379C))
                    )
                )
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(104.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.14f))
                        .testTag("hero_companion_avatar")
                        .clickable { onTickle() },
                    contentAlignment = Alignment.Center
                ) {
                    CompanionCanvas(
                        species = uiState.species,
                        color = uiState.color,
                        accessory = uiState.accessory,
                        aura = uiState.aura,
                        evolutionStage = stage,
                        excitedTick = uiState.companionTickleTick,
                        modifier = Modifier.size(96.dp)
                    )
                }

                Spacer(Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${copy.greetingPrefix}, ${uiState.profile.companionName}!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            color = SunburstGold,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("total_stars_badge")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = copy.starsLabel,
                                    tint = TwilightInk,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(3.dp))
                                Text(
                                    text = "${uiState.profile.totalStars}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TwilightInk,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = Localization.evolutionStageName(stage, lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFFFE599)
                    )

                    Spacer(Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50)),
                        color = SunburstGold,
                        trackColor = Color.White.copy(alpha = 0.22f)
                    )

                    Spacer(Modifier.height(6.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val hintText = if (nextXp != null) {
                            String.format(copy.nextEvolutionHint, (nextXp - uiState.profile.totalXp).coerceAtLeast(1))
                        } else {
                            copy.maxEvolutionReached
                        }
                        Text(
                            text = hintText,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.88f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            color = if (uiState.profile.musicEnabled) SunburstGold else Color.White.copy(alpha = 0.2f),
                            shape = CircleShape,
                            modifier = Modifier
                                .size(34.dp)
                                .testTag("hero_music_toggle")
                                .clickable { onToggleMusic() }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (uiState.profile.musicEnabled) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                                    contentDescription = Localization.musicLabel(lang),
                                    tint = if (uiState.profile.musicEnabled) TwilightInk else Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(Modifier.width(6.dp))
                        Surface(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .testTag("open_studio_pill")
                                .clickable { onOpenStudio() }
                        ) {
                            Text(
                                text = copy.navCompanion,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DifficultySelectorRow(
    selected: DifficultyLevel,
    language: AppLanguage,
    ageSuffix: String,
    onSelect: (DifficultyLevel) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        DifficultyLevel.entries.forEach { level ->
            val isSelected = level == selected
            val accent = when (level) {
                DifficultyLevel.DISCOVERY -> MeadowMint
                DifficultyLevel.ADVENTURE -> SkyLagoon
                DifficultyLevel.KINDERGARTEN -> BerryCoral
            }
            Surface(
                color = if (isSelected) accent else Color.White,
                shape = RoundedCornerShape(20.dp),
                shadowElevation = if (isSelected) 5.dp else 1.dp,
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) accent else Color(0xFFE6DACE)
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(66.dp)
                    .testTag("difficulty_level_${level.levelNumber}")
                    .clickable { onSelect(level) }
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        repeat(level.levelNumber) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = if (isSelected) Color.White else SunburstGold,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                    Text(
                        text = Localization.difficultyName(level, language),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) Color.White else TwilightInk,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${level.ageRange} $ageSuffix",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSelected) Color.White.copy(alpha = 0.9f) else Color(0xFF6B6085)
                    )
                }
            }
        }
    }
}

@Composable
private fun WorldBuddiesRow(
    language: AppLanguage,
    onTapBuddy: (StoryWorldId) -> Unit
) {
    var tappedWorld by remember { mutableStateOf<StoryWorldId?>(null) }
    var tapCount by remember { mutableIntStateOf(0) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = Localization.worldBuddiesTitle(language),
            style = MaterialTheme.typography.titleMedium,
            color = TwilightInk,
            fontWeight = FontWeight.Bold
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(StoryWorldId.entries) { world ->
                val resident = WorldResidents.forWorld(world)
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 3.dp,
                    border = BorderStroke(1.5.dp, resident.accentColor.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .testTag("world_buddy_chip_${world.id}")
                        .clickable {
                            tappedWorld = world
                            tapCount += 1
                            onTapBuddy(world)
                        }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(resident.accentColor.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            WorldCharacterCanvas(
                                worldId = world,
                                excitedTick = if (tappedWorld == world) tapCount else 0,
                                modifier = Modifier.size(52.dp)
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = resident.name.get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = resident.role.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = resident.accentColor,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryWorldCard(
    world: StoryWorldId,
    language: AppLanguage,
    nextChapter: Int,
    completedChapters: Int,
    ctaText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val resident = WorldResidents.forWorld(world)
    Card(
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = modifier
            .height(216.dp)
            .testTag("story_world_card_${world.id}")
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            WorldBackdrop(
                worldId = world,
                contentDescription = Localization.worldName(world, language),
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.08f),
                                Color(0xFF1F143B).copy(alpha = 0.84f)
                            )
                        )
                    )
            )

            // Top-left resident character badge
            Surface(
                color = Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(50),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 4.dp, end = 10.dp, top = 3.dp, bottom = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(resident.accentColor.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        WorldCharacterCanvas(
                            worldId = world,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = resident.name.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }

            // Top badges: Infinite Next Chapter & Completed Count
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            ) {
                if (completedChapters > 0) {
                    Surface(
                        color = MeadowMint,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "$completedChapters",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }
                Surface(
                    color = Color.White.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = Localization.chapterLabel(nextChapter, language),
                        style = MaterialTheme.typography.labelSmall,
                        color = MagicPlum,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        color = world.themeColor,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = Localization.worldTagline(world, language),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = Localization.worldName(world, language),
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = Localization.worldStoryTeaser(world, language),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(Modifier.width(12.dp))

                Surface(
                    color = SunburstGold,
                    shape = CircleShape,
                    shadowElevation = 4.dp,
                    modifier = Modifier.size(54.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = ctaText,
                            tint = TwilightInk,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
            }
        }
    }
}
