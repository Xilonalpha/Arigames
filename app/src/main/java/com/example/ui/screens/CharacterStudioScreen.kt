package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.model.CompanionAccessory
import com.example.model.CompanionAura
import com.example.model.CompanionColor
import com.example.model.CompanionSpecies
import com.example.model.EvolutionStage
import com.example.ui.components.CompanionCanvas
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.StorybookCream
import com.example.ui.theme.StorybookWarmSurface
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.LumiUiState

@Composable
fun CharacterStudioScreen(
    uiState: LumiUiState,
    onTickle: () -> Unit,
    onSelectSpecies: (CompanionSpecies) -> Unit,
    onSelectColor: (CompanionColor) -> Unit,
    onSelectAccessory: (CompanionAccessory) -> Unit,
    onSelectAura: (CompanionAura) -> Unit,
    onUpdateCompanionName: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val copy = Localization.copy(lang)
    var selectedTab by remember { mutableIntStateOf(0) }
    var nameDraft by remember(uiState.profile.companionName) {
        mutableStateOf(uiState.profile.companionName)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(StorybookWarmSurface, StorybookCream))),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Live Interactive Companion Stage
            item {
                Card(
                    shape = RoundedCornerShape(30.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0xFF2B1B54), Color(0xFF4F3494))
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Text(
                            text = String.format(copy.studioTitle, uiState.profile.companionName),
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text(
                            text = copy.studioSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f),
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(10.dp))

                        Box(
                            modifier = Modifier
                                .size(200.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.12f))
                                .testTag("studio_companion_stage")
                                .clickable { onTickle() },
                            contentAlignment = Alignment.Center
                        ) {
                            CompanionCanvas(
                                species = uiState.species,
                                color = uiState.color,
                                accessory = uiState.accessory,
                                aura = uiState.aura,
                                evolutionStage = uiState.evolutionStage,
                                excitedTick = uiState.companionTickleTick,
                                modifier = Modifier.size(190.dp)
                            )
                        }

                        Spacer(Modifier.height(6.dp))
                        Surface(
                            color = Color.White.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = copy.tapToTickle,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFFFE7A0),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // 2. Evolution Stage Roadmap (4 stages!)
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    EvolutionStage.entries.forEach { st ->
                        val reached = uiState.profile.totalXp >= st.requiredXp
                        val isCurrent = uiState.evolutionStage == st
                        Surface(
                            color = if (isCurrent) MagicPlum else if (reached) Color(0xFFEDE4FF) else Color.White,
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(
                                1.5.dp,
                                if (isCurrent) SunburstGold else if (reached) MagicPlum.copy(alpha = 0.4f) else Color(0xFFE4D9CD)
                            ),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp)
                            ) {
                                Icon(
                                    imageVector = if (reached) Icons.Rounded.AutoAwesome else Icons.Rounded.Lock,
                                    contentDescription = null,
                                    tint = if (isCurrent) SunburstGold else if (reached) MagicPlum else Color(0xFFA095B5),
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = Localization.evolutionStageName(st, lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isCurrent) Color.White else TwilightInk,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "${st.requiredXp} XP",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isCurrent) Color(0xFFFFE599) else Color(0xFF7B7096)
                                )
                            }
                        }
                    }
                }
            }

            // 3. Customization Category Tabs
            item {
                val tabs = listOf(copy.tabSpecies, copy.tabColors, copy.tabHats, copy.tabMagic)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    tabs.forEachIndexed { idx, label ->
                        val active = idx == selectedTab
                        Surface(
                            color = if (active) MagicPlum else Color.White,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, if (active) MagicPlum else Color(0xFFE4D9CD)),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("studio_tab_$idx")
                                .clickable { selectedTab = idx }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (active) Color.White else TwilightInk,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // 4. Active Customization Picker Grid
            item {
                when (selectedTab) {
                    0 -> {
                        OptionGrid(
                            items = CompanionSpecies.entries,
                            isSelected = { it == uiState.species },
                            unlockXp = { 0 },
                            currentXp = uiState.profile.totalXp,
                            labelFor = { Localization.speciesName(it, lang) },
                            swatchColor = { uiState.color.primary },
                            lockedText = copy.lockedAtXp,
                            tagPrefix = "species",
                            onSelect = onSelectSpecies
                        )
                    }
                    1 -> {
                        OptionGrid(
                            items = CompanionColor.entries,
                            isSelected = { it == uiState.color },
                            unlockXp = { it.unlockXp },
                            currentXp = uiState.profile.totalXp,
                            labelFor = { Localization.colorName(it, lang) },
                            swatchColor = { it.primary },
                            lockedText = copy.lockedAtXp,
                            tagPrefix = "color",
                            onSelect = onSelectColor
                        )
                    }
                    2 -> {
                        OptionGrid(
                            items = CompanionAccessory.entries,
                            isSelected = { it == uiState.accessory },
                            unlockXp = { it.unlockXp },
                            currentXp = uiState.profile.totalXp,
                            labelFor = { Localization.accessoryName(it, lang) },
                            swatchColor = { SunburstGold },
                            lockedText = copy.lockedAtXp,
                            tagPrefix = "acc",
                            onSelect = onSelectAccessory
                        )
                    }
                    else -> {
                        OptionGrid(
                            items = CompanionAura.entries,
                            isSelected = { it == uiState.aura },
                            unlockXp = { it.unlockXp },
                            currentXp = uiState.profile.totalXp,
                            labelFor = { Localization.auraName(it, lang) },
                            swatchColor = { MeadowMint },
                            lockedText = copy.lockedAtXp,
                            tagPrefix = "aura",
                            onSelect = onSelectAura
                        )
                    }
                }
            }

            // 5. Companion Name Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(14.dp)
                    ) {
                        OutlinedTextField(
                            value = nameDraft,
                            onValueChange = { if (it.length <= 16) nameDraft = it },
                            label = { Text(copy.companionNameLabel) },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("companion_name_input")
                        )
                        Button(
                            onClick = { onUpdateCompanionName(nameDraft) },
                            colors = ButtonDefaults.buttonColors(containerColor = MeadowMint),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("companion_name_save_button")
                        ) {
                            Text(copy.saveName, color = Color.White)
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun <T> OptionGrid(
    items: List<T>,
    isSelected: (T) -> Boolean,
    unlockXp: (T) -> Int,
    currentXp: Int,
    labelFor: (T) -> String,
    swatchColor: (T) -> Color,
    lockedText: String,
    tagPrefix: String,
    onSelect: (T) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.chunked(2).forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                row.forEach { item ->
                    val required = unlockXp(item)
                    val unlocked = currentXp >= required
                    val selected = isSelected(item)
                    Surface(
                        color = if (selected) Color(0xFFF3ECFF) else Color.White,
                        shape = RoundedCornerShape(22.dp),
                        border = BorderStroke(
                            width = if (selected) 2.5.dp else 1.dp,
                            color = if (selected) MagicPlum else Color(0xFFE6DACE)
                        ),
                        shadowElevation = if (selected) 4.dp else 1.dp,
                        modifier = Modifier
                            .weight(1f)
                            .height(74.dp)
                            .testTag("${tagPrefix}_${labelFor(item).lowercase().replace(" ", "_")}")
                            .clickable { onSelect(item) }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(if (unlocked) swatchColor(item) else Color(0xFFE2DAE8)),
                                contentAlignment = Alignment.Center
                            ) {
                                if (!unlocked) {
                                    Icon(Icons.Rounded.Lock, contentDescription = null, tint = Color(0xFF6B6085), modifier = Modifier.size(18.dp))
                                } else if (selected) {
                                    Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                }
                            }
                            Spacer(Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = labelFor(item),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (unlocked) TwilightInk else Color(0xFF8A80A3),
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (!unlocked) {
                                    Text(
                                        text = String.format(lockedText, required),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MagicPlum
                                    )
                                }
                            }
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}
