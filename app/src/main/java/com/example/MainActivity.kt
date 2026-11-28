package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CollectionsBookmark
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material.icons.outlined.Headphones
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CollectionsBookmark
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.audio.SoundEffectsEngine
import com.example.audio.VoiceNarrator
import com.example.content.Localization
import com.example.data.LumiDatabase
import com.example.data.LumiRepository
import com.example.ui.screens.CharacterStudioScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ListenStoriesScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.StickerAlbumScreen
import com.example.ui.screens.StoryPlayScreen
import com.example.ui.theme.LumiPovestiTheme
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MagicPlumContainer
import com.example.ui.theme.TwilightInk
import com.example.viewmodel.LumiViewModel

private const val ROUTE_HOME = "home"
private const val ROUTE_LISTEN_STORIES = "listen_stories"
private const val ROUTE_ALBUM = "album"
private const val ROUTE_COMPANION = "companion"
private const val ROUTE_PARENTS = "parents"
private const val ROUTE_STORY = "story"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = LumiDatabase.getInstance(applicationContext)
        val repository = LumiRepository(db.lumiDao())
        val soundEngine = SoundEffectsEngine()
        val narrator = VoiceNarrator(applicationContext)

        setContent {
            LumiPovestiTheme {
                val lumiViewModel: LumiViewModel = viewModel(
                    factory = LumiViewModel.Factory(repository, soundEngine, narrator)
                )
                LumiPovestiApp(viewModel = lumiViewModel)
            }
        }
    }
}

@Composable
fun LumiPovestiApp(viewModel: LumiViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_HOME
    val copy = Localization.copy(uiState.language)
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.setAppForeground(true)
                Lifecycle.Event.ON_PAUSE -> viewModel.setAppForeground(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val showBottomBar = currentRoute != ROUTE_STORY

    Scaffold(
        contentWindowInsets = if (showBottomBar) WindowInsets.safeDrawing else WindowInsets(0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    contentColor = TwilightInk
                ) {
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_HOME,
                        onClick = {
                            navController.navigate(ROUTE_HOME) {
                                popUpTo(ROUTE_HOME) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == ROUTE_HOME) Icons.Rounded.AutoStories else Icons.Outlined.AutoStories,
                                contentDescription = copy.navWorlds
                            )
                        },
                        label = { Text(copy.navWorlds, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MagicPlum,
                            selectedTextColor = MagicPlum,
                            indicatorColor = MagicPlumContainer
                        ),
                        modifier = Modifier.testTag("nav_worlds")
                    )
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_LISTEN_STORIES,
                        onClick = {
                            navController.navigate(ROUTE_LISTEN_STORIES) {
                                popUpTo(ROUTE_HOME)
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == ROUTE_LISTEN_STORIES) Icons.Rounded.Headphones else Icons.Outlined.Headphones,
                                contentDescription = copy.navListenStories
                            )
                        },
                        label = { Text(copy.navListenStories, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MagicPlum,
                            selectedTextColor = MagicPlum,
                            indicatorColor = MagicPlumContainer
                        ),
                        modifier = Modifier.testTag("nav_listen_stories")
                    )
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_ALBUM,
                        onClick = {
                            navController.navigate(ROUTE_ALBUM) {
                                popUpTo(ROUTE_HOME)
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == ROUTE_ALBUM) Icons.Rounded.CollectionsBookmark else Icons.Outlined.CollectionsBookmark,
                                contentDescription = Localization.navAlbum(uiState.language)
                            )
                        },
                        label = { Text(Localization.navAlbum(uiState.language), maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MagicPlum,
                            selectedTextColor = MagicPlum,
                            indicatorColor = MagicPlumContainer
                        ),
                        modifier = Modifier.testTag("nav_album")
                    )
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_COMPANION,
                        onClick = {
                            navController.navigate(ROUTE_COMPANION) {
                                popUpTo(ROUTE_HOME)
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == ROUTE_COMPANION) Icons.Rounded.Face else Icons.Outlined.Face,
                                contentDescription = copy.navCompanion
                            )
                        },
                        label = { Text(copy.navCompanion, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MagicPlum,
                            selectedTextColor = MagicPlum,
                            indicatorColor = MagicPlumContainer
                        ),
                        modifier = Modifier.testTag("nav_companion")
                    )
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_PARENTS,
                        onClick = {
                            navController.navigate(ROUTE_PARENTS) {
                                popUpTo(ROUTE_HOME)
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == ROUTE_PARENTS) Icons.Rounded.Insights else Icons.Outlined.Insights,
                                contentDescription = copy.navParents
                            )
                        },
                        label = { Text(copy.navParents, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MagicPlum,
                            selectedTextColor = MagicPlum,
                            indicatorColor = MagicPlumContainer
                        ),
                        modifier = Modifier.testTag("nav_parents")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (showBottomBar) innerPadding else androidx.compose.foundation.layout.PaddingValues())
        ) {
            NavHost(
                navController = navController,
                startDestination = ROUTE_HOME
            ) {
                composable(ROUTE_HOME) {
                    HomeScreen(
                        uiState = uiState,
                        onSelectLanguage = viewModel::setLanguage,
                        onSelectDifficulty = viewModel::setDifficulty,
                        onTickleCompanion = viewModel::tickleCompanion,
                        onGreetResident = viewModel::greetWorldResident,
                        onToggleMusic = viewModel::toggleMusic,
                        onOpenGiftBox = viewModel::openMagicGiftBox,
                        onDismissGiftReward = viewModel::dismissGiftReward,
                        onOpenStudio = {
                            navController.navigate(ROUTE_COMPANION) {
                                popUpTo(ROUTE_HOME)
                                launchSingleTop = true
                            }
                        },
                        onStartStory = { worldId ->
                            viewModel.startStory(worldId)
                            navController.navigate(ROUTE_STORY)
                        },
                        onStartInfiniteSurprise = {
                            viewModel.startInfiniteSurprise()
                            navController.navigate(ROUTE_STORY)
                        }
                    )
                }

                composable(ROUTE_LISTEN_STORIES) {
                    ListenStoriesScreen(
                        uiState = uiState,
                        onOpenStory = viewModel::openAudioStory,
                        onCloseStory = viewModel::closeAudioStory,
                        onTogglePlay = viewModel::togglePlayAudioStory,
                        onNextPage = viewModel::nextAudioStoryPage,
                        onPreviousPage = viewModel::previousAudioStoryPage,
                        onSelectPage = viewModel::selectAudioStoryPage,
                        onToggleAutoAdvance = viewModel::toggleAudioStoryAutoAdvance
                    )
                }

                composable(ROUTE_ALBUM) {
                    StickerAlbumScreen(
                        uiState = uiState,
                        onSelectWorld = viewModel::selectDioramaWorld,
                        onPlaceSticker = viewModel::placeStickerInDiorama,
                        onTapPlacedSticker = viewModel::tapPlacedSticker,
                        onMovePlacedSticker = viewModel::movePlacedSticker,
                        onRemovePlacedSticker = viewModel::removePlacedSticker,
                        onClearDiorama = viewModel::clearDiorama
                    )
                }

                composable(ROUTE_COMPANION) {
                    CharacterStudioScreen(
                        uiState = uiState,
                        onTickle = viewModel::tickleCompanion,
                        onSelectSpecies = viewModel::selectSpecies,
                        onSelectColor = viewModel::selectColor,
                        onSelectAccessory = viewModel::selectAccessory,
                        onSelectAura = viewModel::selectAura,
                        onUpdateCompanionName = viewModel::updateCompanionName
                    )
                }

                composable(ROUTE_PARENTS) {
                    ParentDashboardScreen(
                        uiState = uiState,
                        onUpdateChildName = { viewModel.updateParentSettings(childName = it) },
                        onToggleBilingualEcho = { viewModel.updateParentSettings(bilingualEchoEnabled = it) },
                        onToggleSoundEffects = { viewModel.updateParentSettings(soundEffectsEnabled = it) },
                        onToggleVoiceNarration = { viewModel.updateParentSettings(voiceNarrationEnabled = it) },
                        onToggleMusic = viewModel::toggleMusic,
                        onResetProgress = viewModel::resetProgress
                    )
                }

                composable(ROUTE_STORY) {
                    StoryPlayScreen(
                        uiState = uiState,
                        onTapProp = viewModel::onPropTapped,
                        onTapRevealStage = viewModel::onTapRevealStage,
                        onCatchFloatingTarget = viewModel::onFloatingTargetCaught,
                        onTapMelodyPad = viewModel::onMelodyPadTapped,
                        onReplayMelody = viewModel::replayMelodySequence,
                        onTapMemoryCard = viewModel::onMemoryCardTapped,
                        onTapStackPiece = viewModel::onStackPieceTapped,
                        onTapTraceNode = viewModel::onTraceNodeTapped,
                        onTapSpotToken = viewModel::onSpotTokenTapped,
                        onTapBrushPatch = viewModel::onBrushPatchTapped,
                        onShadowChoice = viewModel::onShadowChoiceTapped,
                        onPaintColor = viewModel::onPaintColorTapped,
                        onSortBasket = viewModel::onSortBasketChosen,
                        onHoldChargeStep = viewModel::onHoldChargeStep,
                        onPairLeftTapped = viewModel::onPairLeftTapped,
                        onPairRightTapped = viewModel::onPairRightTapped,
                        onBalanceItemTapped = viewModel::onBalanceItemTapped,
                        onBalanceResetTapped = viewModel::onBalanceResetTapped,
                        onMazeCellTapped = viewModel::onMazeCellTapped,
                        onGreetResident = viewModel::greetWorldResident,
                        onPlayXylophoneNote = viewModel::playXylophoneNote,
                        onReplayNarration = viewModel::replayCurrentNarration,
                        onPlayClueSound = viewModel::playSceneClueSound,
                        onNextChapter = viewModel::playNextChapter,
                        onPlayAgain = {
                            val currentBook = uiState.activeStory?.book ?: return@StoryPlayScreen
                            viewModel.startStory(currentBook.worldId, currentBook.chapterNumber)
                        },
                        onExit = {
                            viewModel.exitStory()
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
