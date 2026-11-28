package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.content.StickerCatalog
import com.example.content.StickerSpec
import com.example.data.PlacedStickerEntity
import com.example.model.StoryProp
import com.example.model.StoryWorldId
import com.example.ui.components.AmbientWorldParticles
import com.example.ui.components.StoryPropCanvas
import com.example.ui.components.TapSparkleOverlay
import com.example.ui.components.WorldBackdrop
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.StorybookCream
import com.example.ui.theme.StorybookWarmSurface
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.LumiUiState
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun StickerAlbumScreen(
    uiState: LumiUiState,
    onSelectWorld: (StoryWorldId) -> Unit,
    onPlaceSticker: (StickerSpec) -> Unit,
    onTapPlacedSticker: (StickerSpec) -> Unit,
    onMovePlacedSticker: (Long, Float, Float) -> Unit,
    onRemovePlacedSticker: (Long) -> Unit,
    onClearDiorama: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val unlockedCount = uiState.unlockedStickerIds.size
    val totalCount = StickerCatalog.all.size

    TapSparkleOverlay(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(StorybookWarmSurface, StorybookCream)))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 720.dp)
                .align(Alignment.TopCenter)
        ) {
            // Header row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = Localization.stickerAlbumTitle(lang),
                        style = MaterialTheme.typography.headlineSmall,
                        color = TwilightInk,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = Localization.stickersCollectedLabel(unlockedCount, totalCount, lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = MagicPlum,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                if (uiState.placedStickers.isNotEmpty()) {
                    Surface(
                        color = BerryCoral.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("clear_diorama_button")
                            .clickable { onClearDiorama() }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteSweep,
                                contentDescription = Localization.clearSceneLabel(lang),
                                tint = BerryCoral,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = Localization.clearSceneLabel(lang),
                                style = MaterialTheme.typography.labelLarge,
                                color = BerryCoral
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // World Backdrop Switcher Pills
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(StoryWorldId.entries) { world ->
                    val selected = world == uiState.dioramaWorld
                    Surface(
                        color = if (selected) world.themeColor else Color.White,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, if (selected) world.themeColor else Color(0xFFE6DACE)),
                        shadowElevation = if (selected) 4.dp else 1.dp,
                        modifier = Modifier
                            .height(40.dp)
                            .testTag("diorama_world_${world.id}")
                            .clickable { onSelectWorld(world) }
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 14.dp)
                        ) {
                            Text(
                                text = Localization.worldName(world, lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) Color.White else TwilightInk,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // Interactive Diorama Stage
            Card(
                shape = RoundedCornerShape(28.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                border = BorderStroke(3.dp, Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val stageW = constraints.maxWidth.toFloat().coerceAtLeast(1f)
                    val stageH = constraints.maxHeight.toFloat().coerceAtLeast(1f)
                    val stickerPx = with(LocalDensity.current) { 78.dp.toPx() }

                    WorldBackdrop(
                        worldId = uiState.dioramaWorld,
                        contentDescription = Localization.worldName(uiState.dioramaWorld, lang),
                        modifier = Modifier.fillMaxSize()
                    )
                    AmbientWorldParticles(
                        worldId = uiState.dioramaWorld,
                        celebrating = false,
                        modifier = Modifier.fillMaxSize()
                    )

                    if (uiState.placedStickers.isEmpty()) {
                        Surface(
                            color = Color.White.copy(alpha = 0.88f),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(horizontal = 24.dp)
                        ) {
                            Text(
                                text = Localization.stickerDioramaHint(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TwilightInk,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                            )
                        }
                    }

                    uiState.placedStickers.forEach { placed ->
                        val spec = StickerCatalog.findById(placed.stickerId) ?: return@forEach
                        DraggableDioramaSticker(
                            placed = placed,
                            spec = spec,
                            stageWidthPx = stageW,
                            stageHeightPx = stageH,
                            stickerSizePx = stickerPx,
                            onTap = { onTapPlacedSticker(spec) },
                            onMoveFinished = { newX, newY ->
                                onMovePlacedSticker(placed.id, newX, newY)
                            },
                            onRemove = { onRemovePlacedSticker(placed.id) }
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Collectible Sticker Grid
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 88.dp),
                contentPadding = PaddingValues(bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(StickerCatalog.all, key = { it.id }) { spec ->
                    val unlocked = spec.id in uiState.unlockedStickerIds
                    StickerTrayCard(
                        spec = spec,
                        title = spec.title.get(lang),
                        unlocked = unlocked,
                        onClick = { onPlaceSticker(spec) }
                    )
                }
            }
        }
    }
}

@Composable
private fun DraggableDioramaSticker(
    placed: PlacedStickerEntity,
    spec: StickerSpec,
    stageWidthPx: Float,
    stageHeightPx: Float,
    stickerSizePx: Float,
    onTap: () -> Unit,
    onMoveFinished: (Float, Float) -> Unit,
    onRemove: () -> Unit
) {
    var xFrac by remember(placed.id, placed.xFrac) { mutableFloatStateOf(placed.xFrac) }
    var yFrac by remember(placed.id, placed.yFrac) { mutableFloatStateOf(placed.yFrac) }
    var popped by remember { mutableStateOf(false) }

    LaunchedEffect(popped) {
        if (popped) {
            delay(280)
            popped = false
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (popped) 1.24f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "placed_pop_${placed.id}"
    )

    val offsetX = (xFrac * stageWidthPx - stickerSizePx / 2f).roundToInt()
    val offsetY = (yFrac * stageHeightPx - stickerSizePx / 2f).roundToInt()

    val prop = remember(spec) {
        StoryProp(
            id = spec.id,
            visualKind = spec.kind,
            tintColor = spec.primaryColor,
            secondaryColor = spec.secondaryColor,
            label = spec.title,
            spokenPhrase = spec.title,
            soundCue = spec.soundCue
        )
    }

    Box(
        modifier = Modifier
            .offset { IntOffset(offsetX, offsetY) }
            .size(78.dp)
            .scale(scale)
            .pointerInput(placed.id, stageWidthPx, stageHeightPx) {
                detectDragGestures(
                    onDragEnd = { onMoveFinished(xFrac, yFrac) },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        xFrac = (xFrac + dragAmount.x / stageWidthPx).coerceIn(0.08f, 0.92f)
                        yFrac = (yFrac + dragAmount.y / stageHeightPx).coerceIn(0.10f, 0.90f)
                    }
                )
            }
            .clickable {
                popped = true
                onTap()
            }
            .testTag("diorama_sticker_${placed.id}")
    ) {
        StoryPropCanvas(
            prop = prop,
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp)
        )
        Surface(
            color = Color.White.copy(alpha = 0.88f),
            shape = CircleShape,
            shadowElevation = 2.dp,
            modifier = Modifier
                .size(22.dp)
                .align(Alignment.TopEnd)
                .clickable { onRemove() }
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = null,
                    tint = BerryCoral,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
private fun StickerTrayCard(
    spec: StickerSpec,
    title: String,
    unlocked: Boolean,
    onClick: () -> Unit
) {
    val prop = remember(spec) {
        StoryProp(
            id = spec.id,
            visualKind = spec.kind,
            tintColor = spec.primaryColor,
            secondaryColor = spec.secondaryColor,
            label = spec.title,
            spokenPhrase = spec.title,
            soundCue = spec.soundCue
        )
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) Color.White else Color(0xFFF0E8F8)
        ),
        border = BorderStroke(
            width = 2.dp,
            color = if (unlocked) SunburstGold.copy(alpha = 0.7f) else Color(0xFFD8CCE6)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (unlocked) 4.dp else 1.dp),
        modifier = Modifier
            .height(106.dp)
            .testTag("sticker_tray_${spec.id}")
            .clickable { onClick() }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                StoryPropCanvas(
                    prop = prop,
                    modifier = Modifier
                        .size(56.dp)
                        .alpha(if (unlocked) 1f else 0.28f)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (unlocked) TwilightInk else Color(0xFF8A7FA3),
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (!unlocked) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(MagicPlum.copy(alpha = 0.85f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(13.dp)
                    )
                }
            }
        }
    }
}
