package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import com.example.content.Localization
import com.example.model.AppLanguage
import com.example.model.SkillDomain
import com.example.model.StoryWorldId
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.StorybookCream
import com.example.ui.theme.StorybookWarmSurface
import com.example.ui.theme.SunburstGold
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.LumiUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ParentDashboardScreen(
    uiState: LumiUiState,
    onUpdateChildName: (String) -> Unit,
    onToggleBilingualEcho: (Boolean) -> Unit,
    onToggleSoundEffects: (Boolean) -> Unit,
    onToggleVoiceNarration: (Boolean) -> Unit,
    onToggleMusic: (Boolean) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val copy = Localization.copy(lang)
    var unlocked by remember { mutableStateOf(false) }

    if (!unlocked) {
        ParentMathGate(
            language = lang,
            onUnlocked = { unlocked = true },
            modifier = modifier
        )
        return
    }

    var childNameDraft by remember(uiState.profile.childName) {
        mutableStateOf(uiState.profile.childName)
    }
    var showResetConfirm by remember { mutableStateOf(false) }
    val dateFormatter = remember { SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()) }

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
            // 1. Header & KPI Summary
            item {
                Column {
                    Text(
                        text = copy.parentTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = TwilightInk
                    )
                    Text(
                        text = String.format(copy.parentSubtitle, uiState.profile.childName),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF6B6085)
                    )
                }
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    KpiStatCard(
                        icon = Icons.Rounded.MenuBook,
                        tint = MagicPlum,
                        value = "${uiState.profile.completedSessions}",
                        label = copy.statSessions,
                        modifier = Modifier.weight(1f)
                    )
                    KpiStatCard(
                        icon = Icons.Rounded.Star,
                        tint = SunburstGold,
                        value = "${uiState.profile.totalStars}",
                        label = copy.statStars,
                        modifier = Modifier.weight(1f)
                    )
                    KpiStatCard(
                        icon = Icons.Rounded.AutoAwesome,
                        tint = MeadowMint,
                        value = "${uiState.evolutionStage.stageIndex}/4",
                        label = copy.statStage,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // 2. Kindergarten Readiness Skill Mastery Bars
            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            text = copy.masterySectionTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = TwilightInk
                        )
                        SkillDomain.entries.forEach { domain ->
                            val mastery = uiState.domainMastery(domain)
                            val pct = (mastery * 100).toInt()
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = Localization.skillDomainName(domain, lang),
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = TwilightInk
                                    )
                                    Text(
                                        text = "$pct%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = domain.accentColor,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { mastery },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(10.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = domain.accentColor,
                                    trackColor = domain.accentColor.copy(alpha = 0.16f)
                                )
                            }
                        }
                    }
                }
            }

            // 3. Language Exposure Breakdown
            item {
                val langCounts = uiState.languageSessionCounts()
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Translate, contentDescription = null, tint = MagicPlum)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = copy.languageExposureTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = TwilightInk
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            AppLanguage.entries.forEach { language ->
                                val count = langCounts[language] ?: 0
                                Surface(
                                    color = if (count > 0) MagicPlum.copy(alpha = 0.12f) else StorybookWarmSurface,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(vertical = 10.dp)
                                    ) {
                                        Text(
                                            text = language.badge,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MagicPlum,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "$count",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = TwilightInk,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Learning Preferences & Child Profile Settings
            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            text = copy.settingsSectionTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = TwilightInk
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = childNameDraft,
                                onValueChange = { if (it.length <= 24) childNameDraft = it },
                                label = { Text(copy.childNameLabel) },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("parent_child_name_input")
                            )
                            Button(
                                onClick = { onUpdateChildName(childNameDraft) },
                                colors = ButtonDefaults.buttonColors(containerColor = MagicPlum),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .height(54.dp)
                                    .testTag("parent_save_child_name")
                            ) {
                                Text(copy.saveName, color = Color.White)
                            }
                        }

                        SettingSwitchRow(
                            title = copy.bilingualEchoLabel,
                            subtitle = copy.bilingualEchoDesc,
                            checked = uiState.profile.bilingualEchoEnabled,
                            testTag = "switch_bilingual_echo",
                            onCheckedChange = onToggleBilingualEcho
                        )
                        SettingSwitchRow(
                            title = copy.soundEffectsLabel,
                            subtitle = null,
                            checked = uiState.profile.soundEffectsEnabled,
                            testTag = "switch_sound_effects",
                            onCheckedChange = onToggleSoundEffects
                        )
                        SettingSwitchRow(
                            title = copy.voiceNarrationLabel,
                            subtitle = null,
                            checked = uiState.profile.voiceNarrationEnabled,
                            testTag = "switch_voice_narration",
                            onCheckedChange = onToggleVoiceNarration
                        )
                        SettingSwitchRow(
                            title = Localization.musicLabel(lang),
                            subtitle = null,
                            checked = uiState.profile.musicEnabled,
                            testTag = "switch_music_enabled",
                            onCheckedChange = onToggleMusic
                        )
                    }
                }
            }

            // 5. Recent Learning Activity Journal
            item {
                Text(
                    text = copy.recentJournalTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = TwilightInk
                )
            }

            if (uiState.recentActivities.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = SunburstGold,
                                modifier = Modifier.size(36.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = copy.emptyJournalTip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF6B6085),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(uiState.recentActivities.take(10), key = { it.id }) { act ->
                    val world = StoryWorldId.fromId(act.worldId)
                    val accuracy = if (act.totalAttempts > 0) {
                        ((act.correctCount * 100) / act.totalAttempts).coerceIn(0, 100)
                    } else 100
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${Localization.worldName(world, lang)} • ${Localization.chapterLabel(act.chapterNumber, lang)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TwilightInk,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${act.languageCode.uppercase()} • ${copy.accuracyLabel}: $accuracy% • ${dateFormatter.format(Date(act.timestamp))}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF6B6085)
                                )
                            }
                            Surface(
                                color = SunburstGold.copy(alpha = 0.22f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "+${act.starsEarned} ★",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TwilightInk,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            // 6. Reset Progress Action
            item {
                OutlinedButton(
                    onClick = { showResetConfirm = true },
                    border = BorderStroke(1.5.dp, BerryCoral),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("parent_reset_progress_button")
                ) {
                    Icon(Icons.Rounded.DeleteOutline, contentDescription = null, tint = BerryCoral)
                    Spacer(Modifier.width(8.dp))
                    Text(copy.resetProgressCta, color = BerryCoral, style = MaterialTheme.typography.labelLarge)
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text(copy.resetConfirmTitle) },
            text = { Text(copy.resetConfirmBody) },
            confirmButton = {
                Button(
                    onClick = {
                        showResetConfirm = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BerryCoral)
                ) {
                    Text(copy.confirmYes, color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text(copy.cancel)
                }
            }
        )
    }
}

@Composable
private fun ParentMathGate(
    language: AppLanguage,
    onUnlocked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val copy = Localization.copy(language)
    val challenge = remember {
        val a = (3..6).random()
        val b = (2..5).random()
        val ans = a + b
        val choices = (setOf(ans, ans + 1, ans - 1, ans + 2)).toList().shuffled()
        Triple(a, b, choices)
    }
    var wrongAttempt by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(StorybookWarmSurface, StorybookCream)))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(MagicPlum.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = copy.parentGateTitle,
                        tint = MagicPlum,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    text = copy.parentGateTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = TwilightInk
                )
                Text(
                    text = copy.parentGatePrompt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF6B6085),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(18.dp))
                Text(
                    text = String.format(copy.parentGateSolve, challenge.first, challenge.second),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MagicPlum,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(18.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    challenge.third.forEach { option ->
                        Button(
                            onClick = {
                                if (option == challenge.first + challenge.second) {
                                    onUnlocked()
                                } else {
                                    wrongAttempt = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MagicPlum),
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("parent_gate_option_$option")
                        ) {
                            Text("$option", style = MaterialTheme.typography.titleLarge, color = Color.White)
                        }
                    }
                }
                if (wrongAttempt) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = copy.parentGateWrong,
                        style = MaterialTheme.typography.bodySmall,
                        color = BerryCoral
                    )
                }
            }
        }
    }
}

@Composable
private fun KpiStatCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp)
        ) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(26.dp))
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.headlineSmall, color = TwilightInk, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color(0xFF6B6085))
        }
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String?,
    checked: Boolean,
    testTag: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, color = TwilightInk)
            if (!subtitle.isNullOrBlank()) {
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color(0xFF6B6085))
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = MeadowMint),
            modifier = Modifier.testTag(testTag)
        )
    }
}
