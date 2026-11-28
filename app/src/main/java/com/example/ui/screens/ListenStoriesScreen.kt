package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.content.AudioStoryCatalog
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.AudioStorySpec
import com.example.model.WorldResidents
import com.example.ui.components.StoryPropCanvas
import com.example.ui.components.WorldBackdrop
import com.example.ui.components.WorldCharacterCanvas
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.StorybookCream
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.AudioStoryPlayerState
import com.example.viewmodel.LumiUiState

@Composable
fun ListenStoriesScreen(
    uiState: LumiUiState,
    onOpenStory: (String) -> Unit,
    onCloseStory: () -> Unit,
    onTogglePlay: () -> Unit,
    onNextPage: () -> Unit,
    onPreviousPage: () -> Unit,
    onSelectPage: (Int) -> Unit,
    onToggleAutoAdvance: (Boolean) -> Unit
) {
    val lang = uiState.language
    val player = uiState.audioStoryPlayer
    val activeStory = player.selectedStoryId?.let { AudioStoryCatalog.findById(it) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StorybookCream),
        contentAlignment = Alignment.TopCenter
    ) {
        if (activeStory != null) {
            AudioStoryReader(
                story = activeStory,
                player = player,
                lang = lang,
                onClose = onCloseStory,
                onTogglePlay = onTogglePlay,
                onNextPage = onNextPage,
                onPreviousPage = onPreviousPage,
                onSelectPage = onSelectPage,
                onToggleAutoAdvance = onToggleAutoAdvance
            )
        } else {
            AudioStoriesLibrary(
                lang = lang,
                onOpenStory = onOpenStory
            )
        }
    }
}

@Composable
private fun AudioStoriesLibrary(
    lang: AppLanguage,
    onOpenStory: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(28.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xFF4B2E83), Color(0xFF7A4EC7))
                            )
                        )
                        .padding(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            color = SunburstGold,
                            shape = CircleShape,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Headphones,
                                    contentDescription = null,
                                    tint = TwilightInk,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = Localization.listenStoriesTitle(lang),
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = Localization.listenStoriesSubtitle(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.90f)
                            )
                        }
                    }
                }
            }
        }

        items(AudioStoryCatalog.stories, key = { it.id }) { story ->
            AudioStoryListCard(
                story = story,
                lang = lang,
                onClick = { onOpenStory(story.id) }
            )
        }
    }
}

@Composable
private fun AudioStoryListCard(
    story: AudioStorySpec,
    lang: AppLanguage,
    onClick: () -> Unit
) {
    val resident = WorldResidents.forWorld(story.worldId)
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, story.worldId.themeColor.copy(alpha = 0.35f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("audio_story_card_${story.id}")
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(story.worldId.gradientStart, story.worldId.gradientEnd)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                StoryPropCanvas(
                    prop = story.coverProp,
                    modifier = Modifier.size(58.dp)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = story.worldId.themeColor.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = resident.name.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = story.worldId.themeColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Surface(
                        color = Color(0xFFF3ECFF),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = story.moralTag.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = MagicPlum,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = Color(0xFF7B7096),
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(Modifier.width(2.dp))
                        Text(
                            text = Localization.storyDurationBadge(story.durationMinutes, lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF7B7096)
                        )
                    }
                }

                Spacer(Modifier.height(5.dp))

                Text(
                    text = story.title.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(3.dp))

                Text(
                    text = story.synopsis.get(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF5D5278),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(10.dp))

            Surface(
                color = SunburstGold,
                shape = CircleShape,
                shadowElevation = 3.dp,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = Localization.playStoryButton(lang),
                        tint = TwilightInk,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun AudioStoryReader(
    story: AudioStorySpec,
    player: AudioStoryPlayerState,
    lang: AppLanguage,
    onClose: () -> Unit,
    onTogglePlay: () -> Unit,
    onNextPage: () -> Unit,
    onPreviousPage: () -> Unit,
    onSelectPage: (Int) -> Unit,
    onToggleAutoAdvance: (Boolean) -> Unit
) {
    BackHandler { onClose() }

    val pageIdx = player.currentPageIndex.coerceIn(0, story.pages.lastIndex)
    val page = story.pages[pageIdx]
    val displayProp = page.prop ?: story.coverProp
    val resident = WorldResidents.forWorld(story.worldId)
    val pulseTransition = rememberInfiniteTransition(label = "audio_reader_float")
    val floatY by pulseTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "prop_float"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Header row: Back button + Title + Auto-read chip
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Surface(
                color = Color.White,
                shape = CircleShape,
                shadowElevation = 3.dp
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("audio_reader_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = Localization.previousPageLabel(lang),
                        tint = TwilightInk
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = Localization.worldName(story.worldId, lang),
                    style = MaterialTheme.typography.labelMedium,
                    color = story.worldId.themeColor,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = story.title.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            FilterChip(
                selected = player.autoAdvance,
                onClick = { onToggleAutoAdvance(!player.autoAdvance) },
                label = {
                    Text(
                        text = Localization.autoReadLabel(lang),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MagicPlum,
                    selectedLabelColor = Color.White
                ),
                modifier = Modifier.testTag("audio_autoread_chip")
            )
        }

        Spacer(Modifier.height(14.dp))

        // Illustrated storybook scene card
        Card(
            shape = RoundedCornerShape(30.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(216.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                WorldBackdrop(
                    worldId = story.worldId,
                    contentDescription = story.title.get(lang),
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1F1238).copy(alpha = 0.28f))
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(92.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.90f)),
                        contentAlignment = Alignment.Center
                    ) {
                        WorldCharacterCanvas(
                            worldId = story.worldId,
                            excitedTick = pageIdx,
                            modifier = Modifier.size(82.dp)
                        )
                    }
                    Spacer(Modifier.width(20.dp))
                    Box(
                        modifier = Modifier
                            .size(138.dp)
                            .graphicsLayer { translationY = floatY }
                            .clip(RoundedCornerShape(28.dp))
                            .background(Color.White.copy(alpha = 0.94f)),
                        contentAlignment = Alignment.Center
                    ) {
                        StoryPropCanvas(
                            prop = displayProp,
                            modifier = Modifier.size(110.dp)
                        )
                    }
                }

                Surface(
                    color = Color.White.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = if (player.isPlaying) Icons.Rounded.GraphicEq else Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = if (player.isPlaying) BerryCoral else MagicPlum,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = Localization.pageProgressLabel(pageIdx + 1, story.pages.size, lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = TwilightInk,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Interactive page dots
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            story.pages.forEachIndexed { idx, _ ->
                val isCurrent = idx == pageIdx
                Box(
                    modifier = Modifier
                        .size(if (isCurrent) 16.dp else 11.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                isCurrent -> MagicPlum
                                idx < pageIdx -> MeadowMint
                                else -> Color(0xFFD8CCE9)
                            }
                        )
                        .testTag("audio_page_dot_$idx")
                        .clickable { onSelectPage(idx) }
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Cozy Storybook Paragraph Text Card
        Card(
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, if (player.isPlaying) SunburstGold else Color(0xFFE7DCF5)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = resident.name.get(lang),
                    style = MaterialTheme.typography.labelLarge,
                    color = story.worldId.themeColor,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = page.text.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = TwilightInk,
                    textAlign = TextAlign.Center
                )
            }
        }

        AnimatedVisibility(visible = player.finishedBannerVisible) {
            Surface(
                color = Color(0xFFE8FFF4),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.5.dp, MeadowMint),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = MeadowMint
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = Localization.storyFinishedAudioBanner(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        // Audio playback controls row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(
                onClick = onPreviousPage,
                enabled = pageIdx > 0,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("audio_prev_button")
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                Spacer(Modifier.width(4.dp))
                Text(
                    text = Localization.previousPageLabel(lang),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Surface(
                color = if (player.isPlaying) BerryCoral else MagicPlum,
                shape = CircleShape,
                shadowElevation = 6.dp,
                modifier = Modifier
                    .size(68.dp)
                    .testTag("audio_play_pause_button")
                    .clickable { onTogglePlay() }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (player.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = if (player.isPlaying) {
                            Localization.pauseStoryButton(lang)
                        } else {
                            Localization.playStoryButton(lang)
                        },
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            OutlinedButton(
                onClick = onNextPage,
                enabled = pageIdx < story.pages.lastIndex,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("audio_next_button")
            ) {
                Text(
                    text = Localization.nextPageLabel(lang),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.width(4.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}
