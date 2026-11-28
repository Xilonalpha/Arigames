package com.example.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffectsEngine
import com.example.audio.VoiceNarrator
import com.example.content.AudioStoryCatalog
import com.example.content.Localization
import com.example.content.StickerCatalog
import com.example.content.StickerSpec
import com.example.content.StoryCatalog
import com.example.data.ChildProfileEntity
import com.example.data.LearningActivityEntity
import com.example.data.LumiRepository
import com.example.data.PlacedStickerEntity
import com.example.data.StoryProgressEntity
import com.example.model.AppLanguage
import com.example.model.CompanionAccessory
import com.example.model.CompanionAura
import com.example.model.CompanionColor
import com.example.model.CompanionMood
import com.example.model.CompanionSpecies
import com.example.model.DifficultyLevel
import com.example.model.EvolutionStage
import com.example.model.SceneMechanic
import com.example.model.SkillDomain
import com.example.model.StoryBook
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.VisualClue
import com.example.model.WorldResidents
import kotlin.math.abs
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GiftReward(
    val stars: Int,
    val stickerId: String?
)

data class ActiveStoryState(
    val book: StoryBook,
    val sceneIndex: Int = 0,
    val discoveredPropIds: Set<String> = emptySet(),
    val lastTappedPropId: String? = null,
    val lastTapWasGentleRetry: Boolean = false,
    val tapRevealCount: Int = 0,
    val fedPropIds: Set<String> = emptySet(),
    val caughtTargetIds: Set<Int> = emptySet(),
    val melodyStepIndex: Int = 0,
    val melodyActiveHighlightPad: Int? = null,
    val melodyIsPlayingCue: Boolean = false,
    val sequenceCompletedIds: List<String> = emptyList(),
    val peekRevealedIds: Set<String> = emptySet(),
    val mixedIngredientIds: List<String> = emptyList(),
    val musicalJamCount: Int = 0,
    val lastJamPropId: String? = null,
    val memoryDeck: List<StoryProp> = emptyList(),
    val memoryFlippedIndices: List<Int> = emptyList(),
    val memoryMatchedPairIds: Set<String> = emptySet(),
    val stackedLayerIds: List<String> = emptyList(),
    val tracedStepIndex: Int = 0,
    val spotPoppedIndices: Set<Int> = emptySet(),
    val brushedPatchIndices: Set<Int> = emptySet(),
    val shadowRevealed: Boolean = false,
    val paintStrokesDone: Int = 0,
    val paintedBucketIndices: Set<Int> = emptySet(),
    val paintAppliedColors: List<Color> = emptyList(),
    val sortCompletedCount: Int = 0,
    val holdChargeSteps: Int = 0,
    val pairSelectedLeftId: String? = null,
    val pairMatchedLeftIds: Set<String> = emptySet(),
    val balanceRightWeight: Int = 0,
    val balanceAddedPropIds: List<String> = emptyList(),
    val balanceOverflowWarning: Boolean = false,
    val mazeCurrentCell: Int = 0,
    val mazeVisitedCells: Set<Int> = emptySet(),
    val sceneSolved: Boolean = false,
    val storyFinished: Boolean = false,
    val earnedStars: Int = 0,
    val unlockedStickerId: String? = null,
    val evolvedToStage: EvolutionStage? = null,
    val correctTaps: Int = 0,
    val totalTaps: Int = 0,
    val startedAtMillis: Long = System.currentTimeMillis(),
    val companionExcitedTick: Int = 0,
    val companionMood: CompanionMood = CompanionMood.IDLE
)

data class AudioStoryPlayerState(
    val selectedStoryId: String? = null,
    val currentPageIndex: Int = 0,
    val isPlaying: Boolean = false,
    val autoAdvance: Boolean = true,
    val finishedBannerVisible: Boolean = false
)

data class LumiUiState(
    val profile: ChildProfileEntity = ChildProfileEntity(),
    val storyProgressMap: Map<String, StoryProgressEntity> = emptyMap(),
    val recentActivities: List<LearningActivityEntity> = emptyList(),
    val unlockedStickerIds: Set<String> = emptySet(),
    val placedStickers: List<PlacedStickerEntity> = emptyList(),
    val activeStory: ActiveStoryState? = null,
    val audioStoryPlayer: AudioStoryPlayerState = AudioStoryPlayerState(),
    val companionTickleTick: Int = 0,
    val giftReward: GiftReward? = null
) {
    val language: AppLanguage get() = AppLanguage.fromCode(profile.languageCode)
    val difficulty: DifficultyLevel get() = DifficultyLevel.fromNumber(profile.difficultyLevel)
    val species: CompanionSpecies get() = CompanionSpecies.fromId(profile.speciesId)
    val color: CompanionColor get() = CompanionColor.fromId(profile.colorId)
    val accessory: CompanionAccessory get() = CompanionAccessory.fromId(profile.accessoryId)
    val aura: CompanionAura get() = CompanionAura.fromId(profile.auraId)
    val evolutionStage: EvolutionStage get() = EvolutionStage.forXp(profile.totalXp)
    val dioramaWorld: StoryWorldId get() = StoryWorldId.fromId(profile.dioramaWorldId)

    val isGiftBoxReady: Boolean
        get() = profile.giftsOpened == 0 || profile.completedSessions >= (profile.giftsOpened * 2)

    val storiesUntilNextGift: Int
        get() = if (isGiftBoxReady) 0 else ((profile.giftsOpened * 2) - profile.completedSessions).coerceAtLeast(1)

    fun domainMastery(domain: SkillDomain): Float {
        if (domain == SkillDomain.LANGUAGES) {
            val distinctLangs = recentActivities.map { it.languageCode }.toSet().size
            val totalLangSessions = recentActivities.size
            return ((distinctLangs * 0.22f) + (totalLangSessions * 0.06f)).coerceIn(0f, 1f)
        }
        val relevant = recentActivities.filter { it.skillDomainId == domain.id }
        if (relevant.isEmpty()) return 0f
        val avgAccuracy = relevant.map {
            if (it.totalAttempts > 0) it.correctCount.toFloat() / it.totalAttempts else 1f
        }.average().toFloat()
        val depthBoost = (relevant.size * 0.14f).coerceAtMost(0.55f)
        return (avgAccuracy * 0.45f + depthBoost).coerceIn(0f, 1f)
    }

    fun languageSessionCounts(): Map<AppLanguage, Int> {
        return AppLanguage.entries.associateWith { lang ->
            recentActivities.count { it.languageCode == lang.code }
        }
    }

    fun highestChapterCompleted(worldId: StoryWorldId, level: DifficultyLevel): Int {
        val key = "${worldId.id}_${level.levelNumber}"
        return storyProgressMap[key]?.highestChapterCompleted ?: 0
    }

    fun nextChapterFor(worldId: StoryWorldId, level: DifficultyLevel): Int {
        return highestChapterCompleted(worldId, level) + 1
    }
}

private data class PersistedBundle(
    val profile: ChildProfileEntity,
    val storyProgressMap: Map<String, StoryProgressEntity>,
    val recentActivities: List<LearningActivityEntity>,
    val unlockedStickerIds: Set<String>,
    val placedStickers: List<PlacedStickerEntity>
)

class LumiViewModel(
    private val repository: LumiRepository,
    private val soundEngine: SoundEffectsEngine,
    private val narrator: VoiceNarrator
) : ViewModel() {

    private val activeStoryFlow = MutableStateFlow<ActiveStoryState?>(null)
    private val audioStoryFlow = MutableStateFlow(AudioStoryPlayerState())
    private val tickleFlow = MutableStateFlow(0)
    private val giftRewardFlow = MutableStateFlow<GiftReward?>(null)
    private var melodyPlaybackJob: Job? = null
    private var memoryMismatchJob: Job? = null

    private val persistedFlow = combine(
        repository.profileFlow,
        repository.storyProgressFlow,
        repository.recentActivitiesFlow,
        repository.unlockedStickerIdsFlow,
        repository.placedStickersFlow
    ) { profile, progressList, activities, unlockedIds, placedStickers ->
        soundEngine.enabled = profile.soundEffectsEnabled
        soundEngine.setMusicPreferences(profile.musicEnabled)
        narrator.enabled = profile.voiceNarrationEnabled
        PersistedBundle(
            profile = profile,
            storyProgressMap = progressList.associateBy { it.progressKey },
            recentActivities = activities,
            unlockedStickerIds = unlockedIds,
            placedStickers = placedStickers
        )
    }

    val uiState: StateFlow<LumiUiState> = combine(
        persistedFlow,
        activeStoryFlow,
        audioStoryFlow,
        tickleFlow,
        giftRewardFlow
    ) { persisted, activeStory, audioPlayer, tickle, giftReward ->
        LumiUiState(
            profile = persisted.profile,
            storyProgressMap = persisted.storyProgressMap,
            recentActivities = persisted.recentActivities,
            unlockedStickerIds = persisted.unlockedStickerIds,
            placedStickers = persisted.placedStickers,
            activeStory = activeStory,
            audioStoryPlayer = audioPlayer,
            companionTickleTick = tickle,
            giftReward = giftReward
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LumiUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureDefaultProfile()
        }
    }

    fun setAppForeground(inForeground: Boolean) {
        soundEngine.setForeground(inForeground)
    }

    fun toggleMusic(enabled: Boolean) {
        soundEngine.setMusicPreferences(enabled)
        viewModelScope.launch {
            repository.updateParentSettings(musicEnabled = enabled)
        }
    }

    fun playXylophoneNote(noteIndex: Int) {
        soundEngine.playMusicalNote(noteIndex)
    }

    fun setLanguage(language: AppLanguage) {
        soundEngine.playPop()
        viewModelScope.launch {
            repository.updateLanguage(language)
            narrator.speak(language.nativeName, language, flush = true)
        }
    }

    fun setDifficulty(level: DifficultyLevel) {
        soundEngine.playBoing()
        viewModelScope.launch {
            repository.updateDifficulty(level)
            val lang = uiState.value.language
            narrator.speak(Localization.difficultyName(level, lang), lang, flush = true)
        }
    }

    fun tickleCompanion() {
        soundEngine.playSparkleChime()
        tickleFlow.update { it + 1 }
        val state = uiState.value
        val copy = Localization.copy(state.language)
        narrator.speak("${copy.greetingPrefix}, ${state.profile.companionName}!", state.language, flush = true)
    }

    fun selectSpecies(species: CompanionSpecies) {
        soundEngine.playBoing()
        viewModelScope.launch {
            repository.updateCustomization(species = species)
            val lang = uiState.value.language
            narrator.speak(Localization.speciesName(species, lang), lang, flush = true)
        }
    }

    fun selectColor(color: CompanionColor) {
        if (uiState.value.profile.totalXp < color.unlockXp) {
            soundEngine.playGentleBoop()
            return
        }
        soundEngine.playPop()
        viewModelScope.launch {
            repository.updateCustomization(color = color)
            val lang = uiState.value.language
            narrator.speak(Localization.colorName(color, lang), lang, flush = true)
        }
    }

    fun selectAccessory(accessory: CompanionAccessory) {
        if (uiState.value.profile.totalXp < accessory.unlockXp) {
            soundEngine.playGentleBoop()
            return
        }
        soundEngine.playSparkleChime()
        viewModelScope.launch {
            repository.updateCustomization(accessory = accessory)
            val lang = uiState.value.language
            narrator.speak(Localization.accessoryName(accessory, lang), lang, flush = true)
        }
    }

    fun selectAura(aura: CompanionAura) {
        if (uiState.value.profile.totalXp < aura.unlockXp) {
            soundEngine.playGentleBoop()
            return
        }
        soundEngine.playSparkleChime()
        viewModelScope.launch {
            repository.updateCustomization(aura = aura)
            val lang = uiState.value.language
            narrator.speak(Localization.auraName(aura, lang), lang, flush = true)
        }
    }

    fun updateCompanionName(name: String) {
        soundEngine.playPop()
        viewModelScope.launch {
            repository.updateCustomization(companionName = name)
        }
    }

    fun updateParentSettings(
        childName: String? = null,
        bilingualEchoEnabled: Boolean? = null,
        soundEffectsEnabled: Boolean? = null,
        voiceNarrationEnabled: Boolean? = null,
        musicEnabled: Boolean? = null
    ) {
        viewModelScope.launch {
            repository.updateParentSettings(
                childName = childName,
                bilingualEchoEnabled = bilingualEchoEnabled,
                soundEffectsEnabled = soundEffectsEnabled,
                voiceNarrationEnabled = voiceNarrationEnabled,
                musicEnabled = musicEnabled
            )
        }
    }

    fun openMagicGiftBox() {
        if (!uiState.value.isGiftBoxReady) {
            soundEngine.playGentleBoop()
            return
        }
        soundEngine.playGiftOpen()
        viewModelScope.launch {
            val (stars, stickerId) = repository.openMagicGiftBox() ?: return@launch
            giftRewardFlow.value = GiftReward(stars = stars, stickerId = stickerId)
            val lang = uiState.value.language
            val speech = buildString {
                append(Localization.giftRewardTitle(lang))
                stickerId?.let { id ->
                    StickerCatalog.findById(id)?.let { spec ->
                        append(" ")
                        append(spec.title.get(lang))
                    }
                }
            }
            narrator.speak(speech, lang, flush = true)
        }
    }

    fun dismissGiftReward() {
        soundEngine.playPop()
        giftRewardFlow.value = null
    }

    fun selectDioramaWorld(worldId: StoryWorldId) {
        soundEngine.playPop()
        viewModelScope.launch {
            repository.updateDioramaWorld(worldId)
        }
    }

    fun placeStickerInDiorama(spec: StickerSpec) {
        val state = uiState.value
        if (spec.id !in state.unlockedStickerIds) {
            soundEngine.playGentleBoop()
            return
        }
        soundEngine.playCue(spec.soundCue)
        narrator.speakLocalized(spec.title, state.language, state.profile.bilingualEchoEnabled)
        val count = state.placedStickers.size
        val col = count % 4
        val row = (count / 4) % 3
        val xFrac = (0.20f + col * 0.20f).coerceIn(0.14f, 0.86f)
        val yFrac = (0.30f + row * 0.22f).coerceIn(0.20f, 0.82f)
        viewModelScope.launch {
            repository.placeSticker(spec.id, xFrac, yFrac, state.dioramaWorld)
        }
    }

    fun tapPlacedSticker(spec: StickerSpec) {
        val state = uiState.value
        soundEngine.playCue(spec.soundCue)
        narrator.speakLocalized(spec.title, state.language, state.profile.bilingualEchoEnabled)
    }

    fun movePlacedSticker(id: Long, xFrac: Float, yFrac: Float) {
        viewModelScope.launch {
            repository.movePlacedSticker(id, xFrac, yFrac)
        }
    }

    fun removePlacedSticker(id: Long) {
        soundEngine.playPop()
        viewModelScope.launch {
            repository.removePlacedSticker(id)
        }
    }

    fun clearDiorama() {
        soundEngine.playGentleBoop()
        viewModelScope.launch {
            repository.clearDiorama()
        }
    }

    fun resetProgress() {
        soundEngine.playGentleBoop()
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }

    fun greetWorldResident(worldId: StoryWorldId) {
        val resident = WorldResidents.forWorld(worldId)
        val lang = uiState.value.language
        soundEngine.playCue(resident.signatureCue)
        narrator.speak(resident.greeting.get(lang), lang, flush = true)
        activeStoryFlow.update { current ->
            current?.copy(
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = CompanionMood.EXCITED
            )
        }
    }

    private fun buildInitialMemoryDeck(scene: StoryScene?): List<StoryProp> {
        if (scene == null || scene.mechanic !is SceneMechanic.MemoryMatch) return emptyList()
        return (scene.props + scene.props).shuffled(kotlin.random.Random(scene.sceneId.hashCode()))
    }

    fun startStory(worldId: StoryWorldId, chapterNumber: Int? = null) {
        pauseAudioStoryPlayback()
        melodyPlaybackJob?.cancel()
        memoryMismatchJob?.cancel()
        val state = uiState.value
        val chapter = chapterNumber ?: state.nextChapterFor(worldId, state.difficulty)
        val book = StoryCatalog.getStoryBook(worldId, state.difficulty, chapter)
        val firstScene = book.scenes.firstOrNull()
        val firstMazeStart = (firstScene?.mechanic as? SceneMechanic.MazeStep)?.startCell ?: 0
        activeStoryFlow.value = ActiveStoryState(
            book = book,
            sceneIndex = 0,
            memoryDeck = buildInitialMemoryDeck(firstScene),
            mazeCurrentCell = firstMazeStart,
            mazeVisitedCells = setOf(firstMazeStart),
            startedAtMillis = System.currentTimeMillis()
        )
        soundEngine.playSparkleChime()
        firstScene?.let { announceScene(it, state.language) }
    }

    fun startInfiniteSurprise() {
        val state = uiState.value
        val worlds = StoryWorldId.entries
        val pickIndex = state.profile.infiniteStreak % worlds.size
        val chosenWorld = worlds[pickIndex]
        val nextChap = state.nextChapterFor(chosenWorld, state.difficulty)
        startStory(chosenWorld, nextChap)
    }

    fun playNextChapter() {
        val currentBook = activeStoryFlow.value?.book ?: return
        startStory(currentBook.worldId, currentBook.chapterNumber + 1)
    }

    fun playSceneClueSound() {
        val scene = activeStoryFlow.value?.let { it.book.scenes.getOrNull(it.sceneIndex) } ?: return
        val mystery = scene.visualClue as? VisualClue.SoundMystery ?: return
        soundEngine.playCue(mystery.cue)
    }

    fun replayCurrentNarration() {
        val state = uiState.value
        val story = state.activeStory ?: return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        soundEngine.playPop()
        announceScene(scene, state.language)
    }

    fun replayMelodySequence() {
        val scene = activeStoryFlow.value?.let { it.book.scenes.getOrNull(it.sceneIndex) } ?: return
        val melody = scene.mechanic as? SceneMechanic.MelodyEcho ?: return
        playMelodyDemo(melody.patternIndices, initialDelayMs = 150L)
    }

    private fun playMelodyDemo(pattern: List<Int>, initialDelayMs: Long) {
        melodyPlaybackJob?.cancel()
        melodyPlaybackJob = viewModelScope.launch {
            activeStoryFlow.update { it?.copy(melodyIsPlayingCue = true, melodyActiveHighlightPad = null) }
            delay(initialDelayMs)
            for (pad in pattern) {
                activeStoryFlow.update { it?.copy(melodyActiveHighlightPad = pad) }
                soundEngine.playMusicalNote(pad)
                delay(460L)
                activeStoryFlow.update { it?.copy(melodyActiveHighlightPad = null) }
                delay(180L)
            }
            activeStoryFlow.update { it?.copy(melodyIsPlayingCue = false, melodyActiveHighlightPad = null) }
        }
    }

    private fun announceScene(scene: StoryScene, lang: AppLanguage) {
        narrator.speak(scene.narration.get(lang), lang, flush = true)
        val mystery = scene.visualClue as? VisualClue.SoundMystery
        if (mystery != null) {
            viewModelScope.launch {
                delay(1200)
                soundEngine.playCue(mystery.cue)
            }
        }
        val melody = scene.mechanic as? SceneMechanic.MelodyEcho
        if (melody != null) {
            playMelodyDemo(melody.patternIndices, initialDelayMs = 1550L)
        }
    }

    fun onTapRevealStage() {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.TapReveal ?: return
        val lang = state.language

        val nextTaps = story.tapRevealCount + 1
        val isDone = nextTaps >= mechanic.requiredTaps

        if (isDone) {
            soundEngine.playCue(mechanic.revealCue)
            val revealedProp = scene.props.lastOrNull()
            if (revealedProp != null) {
                narrator.speakLocalized(revealedProp.spokenPhrase, lang, state.profile.bilingualEchoEnabled)
            }
        } else {
            soundEngine.playMusicalNote(nextTaps)
        }

        activeStoryFlow.update { current ->
            current?.copy(
                tapRevealCount = nextTaps,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onFeedProp(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (prop.id in story.fedPropIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.FeedBuddy ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        if (prop.isTarget) {
            soundEngine.playCue(prop.soundCue)
            narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
            val newFed = story.fedPropIds + prop.id
            val isDone = newFed.size >= mechanic.requiredFeeds
            activeStoryFlow.update { current ->
                current?.copy(
                    fedPropIds = newFed,
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            narrator.speakLocalized(prop.label, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onFloatingTargetCaught(targetId: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (targetId in story.caughtTargetIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.FloatingCatch ?: return
        val lang = state.language

        val updatedCaught = story.caughtTargetIds + targetId
        soundEngine.playMusicalNote(updatedCaught.size - 1)
        val isDone = updatedCaught.size >= mechanic.targetCount

        activeStoryFlow.update { current ->
            current?.copy(
                caughtTargetIds = updatedCaught,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            soundEngine.playSparkleChime()
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onMelodyPadTapped(padIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished || story.melodyIsPlayingCue) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.MelodyEcho ?: return
        val lang = state.language

        val expectedPad = mechanic.patternIndices.getOrNull(story.melodyStepIndex) ?: return
        if (padIndex == expectedPad) {
            soundEngine.playMusicalNote(padIndex)
            val nextStep = story.melodyStepIndex + 1
            val isDone = nextStep >= mechanic.patternIndices.size
            activeStoryFlow.update { current ->
                current?.copy(
                    melodyStepIndex = nextStep,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            val firstHintPad = mechanic.patternIndices.firstOrNull()
            activeStoryFlow.update { current ->
                current?.copy(
                    melodyStepIndex = 0,
                    melodyActiveHighlightPad = firstHintPad,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
            if (firstHintPad != null) {
                viewModelScope.launch {
                    delay(380L)
                    activeStoryFlow.update { current ->
                        if (current != null && !current.melodyIsPlayingCue) {
                            current.copy(melodyActiveHighlightPad = null)
                        } else {
                            current
                        }
                    }
                }
            }
        }
    }

    fun onSequencePropTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (prop.id in story.sequenceCompletedIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.SequenceOrder ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val expectedId = mechanic.expectedIds.getOrNull(story.sequenceCompletedIds.size) ?: return
        if (prop.id == expectedId) {
            soundEngine.playMusicalNote(story.sequenceCompletedIds.size)
            narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
            val nextCompleted = story.sequenceCompletedIds + prop.id
            val isDone = nextCompleted.size >= mechanic.expectedIds.size
            activeStoryFlow.update { current ->
                current?.copy(
                    sequenceCompletedIds = nextCompleted,
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            narrator.speakLocalized(prop.label, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onPeekSpotTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (prop.id in story.peekRevealedIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        if (scene.mechanic !is SceneMechanic.PeekABoo) return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val updated = story.peekRevealedIds + prop.id
        val isDone = updated.size >= scene.props.size
        soundEngine.playCue(prop.soundCue)
        if (isDone) soundEngine.playSparkleChime()
        narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)

        activeStoryFlow.update { current ->
            current?.copy(
                peekRevealedIds = updated,
                discoveredPropIds = updated,
                lastTappedPropId = prop.id,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onMixIngredientTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (prop.id in story.mixedIngredientIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.MagicPotionMix ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val updated = story.mixedIngredientIds + prop.id
        val isDone = updated.size >= scene.props.size
        if (isDone) {
            soundEngine.playCue(mechanic.resultProp.soundCue)
            soundEngine.playEvolutionMagic()
            narrator.speakLocalized(mechanic.resultProp.spokenPhrase, lang, bilingual)
        } else {
            soundEngine.playMusicalNote(updated.size - 1)
            narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
        }

        activeStoryFlow.update { current ->
            current?.copy(
                mixedIngredientIds = updated,
                lastTappedPropId = prop.id,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onMusicalJamPropTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.MusicalJam ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val nextCount = story.musicalJamCount + 1
        val isDone = nextCount >= mechanic.requiredNotes
        soundEngine.playCue(prop.soundCue)
        soundEngine.playMusicalNote(nextCount - 1)
        if (isDone) {
            soundEngine.playSparkleChime()
        }
        narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)

        activeStoryFlow.update { current ->
            current?.copy(
                musicalJamCount = nextCount,
                lastJamPropId = prop.id,
                discoveredPropIds = current.discoveredPropIds + prop.id,
                lastTappedPropId = prop.id,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onMemoryCardTapped(cardIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.MemoryMatch ?: return
        val deck = story.memoryDeck.ifEmpty { buildInitialMemoryDeck(scene) }
        val card = deck.getOrNull(cardIndex) ?: return
        if (card.id in story.memoryMatchedPairIds || cardIndex in story.memoryFlippedIndices) return
        if (story.memoryFlippedIndices.size >= 2) return

        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled
        val nextFlipped = story.memoryFlippedIndices + cardIndex
        soundEngine.playPop()
        narrator.speakLocalized(card.label, lang, bilingual)

        if (nextFlipped.size == 1) {
            activeStoryFlow.update { current ->
                current?.copy(
                    memoryDeck = deck,
                    memoryFlippedIndices = nextFlipped,
                    lastTapWasGentleRetry = false,
                    totalTaps = current.totalTaps + 1
                )
            }
            return
        }

        val firstCard = deck[nextFlipped[0]]
        val secondCard = deck[nextFlipped[1]]
        if (firstCard.id == secondCard.id) {
            val updatedMatches = story.memoryMatchedPairIds + firstCard.id
            val isDone = updatedMatches.size >= mechanic.pairsCount
            soundEngine.playMusicalNote(updatedMatches.size)
            if (isDone) {
                soundEngine.playSparkleChime()
            }
            activeStoryFlow.update { current ->
                current?.copy(
                    memoryDeck = deck,
                    memoryFlippedIndices = emptyList(),
                    memoryMatchedPairIds = updatedMatches,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            activeStoryFlow.update { current ->
                current?.copy(
                    memoryDeck = deck,
                    memoryFlippedIndices = nextFlipped,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
            memoryMismatchJob?.cancel()
            memoryMismatchJob = viewModelScope.launch {
                delay(650)
                activeStoryFlow.update { current ->
                    current?.copy(memoryFlippedIndices = emptyList())
                }
            }
        }
    }

    fun onStackPieceTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (prop.id in story.stackedLayerIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        if (scene.mechanic !is SceneMechanic.StackBuild) return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val expected = scene.props.getOrNull(story.stackedLayerIds.size) ?: return
        if (prop.id == expected.id) {
            val nextStacked = story.stackedLayerIds + prop.id
            val isDone = nextStacked.size >= scene.props.size
            soundEngine.playMusicalNote(nextStacked.size - 1)
            if (isDone) soundEngine.playEvolutionMagic()
            narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    stackedLayerIds = nextStacked,
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            narrator.speakLocalized(prop.label, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onTraceNodeTapped(nodeIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.TracePath ?: return
        val totalNodes = maxOf(3, mechanic.stepLabels.size).coerceAtMost(4)
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        if (nodeIndex == story.tracedStepIndex) {
            val nextStep = story.tracedStepIndex + 1
            val isDone = nextStep >= totalNodes
            soundEngine.playMusicalNote(story.tracedStepIndex)
            if (isDone) soundEngine.playSparkleChime()
            scene.props.getOrNull(nodeIndex)?.let { nodeProp ->
                narrator.speakLocalized(nodeProp.spokenPhrase, lang, bilingual)
            }
            activeStoryFlow.update { current ->
                current?.copy(
                    tracedStepIndex = nextStep,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else if (nodeIndex > story.tracedStepIndex) {
            soundEngine.playGentleBoop()
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onSpotTokenTapped(isTarget: Boolean, tokenIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.SpotAndPop ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        if (isTarget) {
            if (tokenIndex in story.spotPoppedIndices) return
            val updated = story.spotPoppedIndices + tokenIndex
            val isDone = updated.size >= mechanic.targetCount
            soundEngine.playMusicalNote(updated.size - 1)
            if (isDone) soundEngine.playSparkleChime()
            scene.props.firstOrNull()?.let { targetProp ->
                if (isDone) narrator.speakLocalized(targetProp.spokenPhrase, lang, bilingual)
            }
            activeStoryFlow.update { current ->
                current?.copy(
                    spotPoppedIndices = updated,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            narrator.speakLocalized(mechanic.decoyProp.label, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onBrushPatchTapped(patchIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (patchIndex in story.brushedPatchIndices) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.BrushReveal ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val updated = story.brushedPatchIndices + patchIndex
        val isDone = updated.size >= mechanic.patchCount.coerceIn(4, 6)
        soundEngine.playPop()
        if (isDone) {
            scene.props.firstOrNull()?.let { hidden ->
                soundEngine.playCue(hidden.soundCue)
                narrator.speakLocalized(hidden.spokenPhrase, lang, bilingual)
            }
            soundEngine.playSparkleChime()
        }
        activeStoryFlow.update { current ->
            current?.copy(
                brushedPatchIndices = updated,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onShadowChoiceTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        if (scene.mechanic !is SceneMechanic.ShadowMatch) return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        if (prop.isTarget) {
            soundEngine.playCue(prop.soundCue)
            soundEngine.playSparkleChime()
            narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    shadowRevealed = true,
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = false,
                    sceneSolved = true,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = CompanionMood.CELEBRATING
                )
            }
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        } else {
            soundEngine.playGentleBoop()
            narrator.speakLocalized(prop.label, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onPaintColorTapped(colorIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (colorIndex in story.paintedBucketIndices) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.ColorPaintFill ?: return
        val bucket = mechanic.colorSteps.getOrNull(colorIndex) ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val targetTotal = mechanic.requiredStrokes.coerceAtLeast(1)
        val updatedIndices = story.paintedBucketIndices + colorIndex
        val updatedColors = story.paintAppliedColors + bucket.tintColor
        val nextDone = updatedIndices.size
        val isDone = nextDone >= targetTotal
        narrator.speakLocalized(bucket.label, lang, bilingual)
        soundEngine.playMusicalNote(nextDone - 1)
        if (isDone) {
            soundEngine.playSparkleChime()
            scene.props.firstOrNull()?.let { target ->
                soundEngine.playCue(target.soundCue)
            }
        }

        activeStoryFlow.update { current ->
            current?.copy(
                paintStrokesDone = nextDone,
                paintedBucketIndices = updatedIndices,
                paintAppliedColors = updatedColors,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onSortBasketChosen(chooseLeftBasket: Boolean) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        if (scene.mechanic !is SceneMechanic.SortBaskets) return
        val currentProp = scene.props.getOrNull(story.sortCompletedCount) ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val isCorrect = (chooseLeftBasket && currentProp.isTarget) || (!chooseLeftBasket && !currentProp.isTarget)
        if (isCorrect) {
            val nextCount = story.sortCompletedCount + 1
            val isDone = nextCount >= scene.props.size
            soundEngine.playCue(currentProp.soundCue)
            soundEngine.playMusicalNote(nextCount - 1)
            if (isDone) soundEngine.playSparkleChime()
            narrator.speakLocalized(currentProp.spokenPhrase, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    sortCompletedCount = nextCount,
                    lastTappedPropId = currentProp.id,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            narrator.speakLocalized(currentProp.label, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTappedPropId = currentProp.id,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onHoldChargeStep() {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.HoldToGrow ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val required = mechanic.requiredChargeSteps.coerceAtLeast(1)
        val nextStep = story.holdChargeSteps + 1
        if (nextStep > required) return
        val isDone = nextStep >= required

        soundEngine.playMusicalNote(nextStep - 1)
        if (isDone) {
            soundEngine.playEvolutionMagic()
            scene.props.firstOrNull()?.let { hero ->
                soundEngine.playCue(hero.soundCue)
                narrator.speakLocalized(hero.spokenPhrase, lang, bilingual)
            }
        }

        activeStoryFlow.update { current ->
            current?.copy(
                holdChargeSteps = nextStep,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onPairLeftTapped(leftId: String) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        if (leftId in story.pairMatchedLeftIds) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.PairConnect ?: return
        val leftProp = mechanic.leftProps.firstOrNull { it.id == leftId } ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        soundEngine.playPop()
        narrator.speakLocalized(leftProp.label, lang, bilingual)
        activeStoryFlow.update { current ->
            current?.copy(
                pairSelectedLeftId = leftId,
                lastTapWasGentleRetry = false
            )
        }
    }

    fun onPairRightTapped(rightId: String) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.PairConnect ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled
        val selectedLeft = story.pairSelectedLeftId

        if (selectedLeft == null) {
            soundEngine.playGentleBoop()
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
            return
        }

        val expectedRight = mechanic.expectedRightIdByLeftId[selectedLeft]
        val rightProp = mechanic.rightProps.firstOrNull { it.id == rightId }
        if (expectedRight == rightId && rightProp != null) {
            val updatedMatched = story.pairMatchedLeftIds + selectedLeft
            val isDone = updatedMatched.size >= mechanic.leftProps.size
            soundEngine.playMusicalNote(updatedMatched.size - 1)
            if (isDone) soundEngine.playSparkleChime()
            narrator.speakLocalized(rightProp.spokenPhrase, lang, bilingual)
            activeStoryFlow.update { current ->
                current?.copy(
                    pairSelectedLeftId = null,
                    pairMatchedLeftIds = updatedMatched,
                    lastTappedPropId = rightId,
                    lastTapWasGentleRetry = false,
                    sceneSolved = isDone,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (isDone) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            soundEngine.playGentleBoop()
            rightProp?.let { narrator.speakLocalized(it.label, lang, bilingual) }
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTappedPropId = rightId,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
        }
    }

    fun onBalanceItemTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.BalanceScale ?: return
        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled

        val weight = mechanic.itemWeights[prop.id] ?: 1
        val nextWeight = story.balanceRightWeight + weight
        if (nextWeight > mechanic.targetWeight) {
            soundEngine.playGentleBoop()
            narrator.speak(Localization.balanceScaleTooHeavy(lang), lang, flush = true)
            activeStoryFlow.update { current ->
                current?.copy(
                    balanceOverflowWarning = true,
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
            return
        }

        val updatedProps = story.balanceAddedPropIds + prop.id
        val isDone = nextWeight == mechanic.targetWeight
        soundEngine.playMusicalNote(updatedProps.size - 1)
        if (isDone) soundEngine.playSparkleChime()
        narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)

        activeStoryFlow.update { current ->
            current?.copy(
                balanceRightWeight = nextWeight,
                balanceAddedPropIds = updatedProps,
                balanceOverflowWarning = false,
                lastTappedPropId = prop.id,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onBalanceResetTapped() {
        val story = uiState.value.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        soundEngine.playPop()
        activeStoryFlow.update { current ->
            current?.copy(
                balanceRightWeight = 0,
                balanceAddedPropIds = emptyList(),
                balanceOverflowWarning = false,
                lastTapWasGentleRetry = false,
                companionMood = CompanionMood.IDLE
            )
        }
    }

    fun onMazeCellTapped(cellIndex: Int) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        val mechanic = scene.mechanic as? SceneMechanic.MazeStep ?: return
        val totalCells = mechanic.gridCols * mechanic.gridRows
        if (cellIndex !in 0 until totalCells) return
        if (cellIndex == story.mazeCurrentCell) return

        val curR = story.mazeCurrentCell / mechanic.gridCols
        val curC = story.mazeCurrentCell % mechanic.gridCols
        val tapR = cellIndex / mechanic.gridCols
        val tapC = cellIndex % mechanic.gridCols
        val manhattan = abs(curR - tapR) + abs(curC - tapC)

        if (cellIndex in mechanic.obstacleCells || manhattan != 1) {
            soundEngine.playGentleBoop()
            activeStoryFlow.update { current ->
                current?.copy(
                    lastTapWasGentleRetry = true,
                    totalTaps = current.totalTaps + 1,
                    companionMood = CompanionMood.GENTLE_RETRY
                )
            }
            return
        }

        val lang = state.language
        val isDone = cellIndex == mechanic.goalCell
        val updatedVisited = story.mazeVisitedCells + cellIndex
        soundEngine.playMusicalNote(updatedVisited.size - 1)
        if (isDone) {
            soundEngine.playSparkleChime()
            soundEngine.playCue(mechanic.goalProp.soundCue)
            narrator.speakLocalized(mechanic.goalProp.spokenPhrase, lang, state.profile.bilingualEchoEnabled)
        }

        activeStoryFlow.update { current ->
            current?.copy(
                mazeCurrentCell = cellIndex,
                mazeVisitedCells = updatedVisited,
                lastTapWasGentleRetry = false,
                sceneSolved = isDone,
                correctTaps = current.correctTaps + 1,
                totalTaps = current.totalTaps + 1,
                companionExcitedTick = current.companionExcitedTick + 1,
                companionMood = if (isDone) CompanionMood.CELEBRATING else CompanionMood.EXCITED
            )
        }
        if (isDone) {
            advanceAfterCelebration(scene.celebrationText.get(lang), lang)
        }
    }

    fun onPropTapped(prop: StoryProp) {
        val state = uiState.value
        val story = state.activeStory ?: return
        if (story.sceneSolved || story.storyFinished) return
        val scene = story.book.scenes.getOrNull(story.sceneIndex) ?: return
        when (scene.mechanic) {
            is SceneMechanic.FeedBuddy -> {
                onFeedProp(prop)
                return
            }
            is SceneMechanic.SequenceOrder -> {
                onSequencePropTapped(prop)
                return
            }
            is SceneMechanic.PeekABoo -> {
                onPeekSpotTapped(prop)
                return
            }
            is SceneMechanic.MagicPotionMix -> {
                onMixIngredientTapped(prop)
                return
            }
            is SceneMechanic.MusicalJam -> {
                onMusicalJamPropTapped(prop)
                return
            }
            else -> Unit
        }

        val lang = state.language
        val bilingual = state.profile.bilingualEchoEnabled
        val isStrictQuiz = story.book.difficulty != DifficultyLevel.DISCOVERY ||
            scene.mechanic is SceneMechanic.PatternComplete

        if (!isStrictQuiz) {
            soundEngine.playCue(prop.soundCue)
            narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
            val updatedSet = story.discoveredPropIds + prop.id
            val allDiscovered = updatedSet.size >= scene.props.size
            activeStoryFlow.update { current ->
                current?.copy(
                    discoveredPropIds = updatedSet,
                    lastTappedPropId = prop.id,
                    lastTapWasGentleRetry = false,
                    sceneSolved = allDiscovered,
                    correctTaps = current.correctTaps + 1,
                    totalTaps = current.totalTaps + 1,
                    companionExcitedTick = current.companionExcitedTick + 1,
                    companionMood = if (allDiscovered) CompanionMood.CELEBRATING else CompanionMood.EXCITED
                )
            }
            if (allDiscovered) {
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            }
        } else {
            if (prop.isTarget) {
                soundEngine.playCue(prop.soundCue)
                narrator.speakLocalized(prop.spokenPhrase, lang, bilingual)
                activeStoryFlow.update { current ->
                    current?.copy(
                        discoveredPropIds = current.discoveredPropIds + prop.id,
                        lastTappedPropId = prop.id,
                        lastTapWasGentleRetry = false,
                        sceneSolved = true,
                        correctTaps = current.correctTaps + 1,
                        totalTaps = current.totalTaps + 1,
                        companionExcitedTick = current.companionExcitedTick + 1,
                        companionMood = CompanionMood.CELEBRATING
                    )
                }
                advanceAfterCelebration(scene.celebrationText.get(lang), lang)
            } else {
                soundEngine.playGentleBoop()
                narrator.speakLocalized(prop.label, lang, bilingual)
                activeStoryFlow.update { current ->
                    current?.copy(
                        lastTappedPropId = prop.id,
                        lastTapWasGentleRetry = true,
                        totalTaps = current.totalTaps + 1,
                        companionMood = CompanionMood.GENTLE_RETRY
                    )
                }
            }
        }
    }

    private fun advanceAfterCelebration(celebrationSpeech: String, lang: AppLanguage) {
        melodyPlaybackJob?.cancel()
        memoryMismatchJob?.cancel()
        viewModelScope.launch {
            delay(1000)
            narrator.speak(celebrationSpeech, lang, flush = false)
            delay(1400)
            val current = activeStoryFlow.value ?: return@launch
            val nextIdx = current.sceneIndex + 1
            if (nextIdx < current.book.scenes.size) {
                val nextScene = current.book.scenes[nextIdx]
                val nextMazeStart = (nextScene.mechanic as? SceneMechanic.MazeStep)?.startCell ?: 0
                activeStoryFlow.value = current.copy(
                    sceneIndex = nextIdx,
                    discoveredPropIds = emptySet(),
                    lastTappedPropId = null,
                    lastTapWasGentleRetry = false,
                    tapRevealCount = 0,
                    fedPropIds = emptySet(),
                    caughtTargetIds = emptySet(),
                    melodyStepIndex = 0,
                    melodyActiveHighlightPad = null,
                    melodyIsPlayingCue = false,
                    sequenceCompletedIds = emptyList(),
                    peekRevealedIds = emptySet(),
                    mixedIngredientIds = emptyList(),
                    musicalJamCount = 0,
                    lastJamPropId = null,
                    memoryDeck = buildInitialMemoryDeck(nextScene),
                    memoryFlippedIndices = emptyList(),
                    memoryMatchedPairIds = emptySet(),
                    stackedLayerIds = emptyList(),
                    tracedStepIndex = 0,
                    spotPoppedIndices = emptySet(),
                    brushedPatchIndices = emptySet(),
                    shadowRevealed = false,
                    paintStrokesDone = 0,
                    paintedBucketIndices = emptySet(),
                    paintAppliedColors = emptyList(),
                    sortCompletedCount = 0,
                    holdChargeSteps = 0,
                    pairSelectedLeftId = null,
                    pairMatchedLeftIds = emptySet(),
                    balanceRightWeight = 0,
                    balanceAddedPropIds = emptyList(),
                    balanceOverflowWarning = false,
                    mazeCurrentCell = nextMazeStart,
                    mazeVisitedCells = setOf(nextMazeStart),
                    sceneSolved = false,
                    companionMood = CompanionMood.IDLE
                )
                announceScene(nextScene, lang)
            } else {
                val durationSec = ((System.currentTimeMillis() - current.startedAtMillis) / 1000L).toInt()
                val result = repository.recordStoryCompletion(
                    worldId = current.book.worldId,
                    chapterNumber = current.book.chapterNumber,
                    difficulty = current.book.difficulty,
                    language = lang,
                    correctCount = current.correctTaps,
                    totalAttempts = current.totalTaps,
                    durationSeconds = durationSec
                )
                val oldStage = EvolutionStage.forXp(result.oldXp)
                val newStage = EvolutionStage.forXp(result.newXp)
                val didEvolve = newStage.stageIndex > oldStage.stageIndex
                if (didEvolve) {
                    soundEngine.playEvolutionMagic()
                } else {
                    soundEngine.playSuccessFanfare()
                }
                val bonus = minOf(10, (current.book.chapterNumber - 1) * 2)
                activeStoryFlow.value = current.copy(
                    storyFinished = true,
                    earnedStars = current.book.difficulty.starsReward + bonus,
                    unlockedStickerId = result.unlockedStickerId,
                    evolvedToStage = if (didEvolve) newStage else null,
                    companionMood = CompanionMood.CELEBRATING
                )
                val copy = Localization.copy(lang)
                narrator.speak(copy.storyCompleteTitle, lang, flush = true)
            }
        }
    }

    fun exitStory() {
        melodyPlaybackJob?.cancel()
        memoryMismatchJob?.cancel()
        narrator.stop()
        activeStoryFlow.value = null
    }

    fun openAudioStory(storyId: String) {
        val story = AudioStoryCatalog.findById(storyId) ?: return
        soundEngine.playSparkleChime()
        audioStoryFlow.value = AudioStoryPlayerState(
            selectedStoryId = story.id,
            currentPageIndex = 0,
            isPlaying = true,
            autoAdvance = audioStoryFlow.value.autoAdvance,
            finishedBannerVisible = false
        )
        speakCurrentAudioStoryPage(story.id, 0)
    }

    fun closeAudioStory() {
        pauseAudioStoryPlayback()
        audioStoryFlow.update {
            it.copy(
                selectedStoryId = null,
                currentPageIndex = 0,
                isPlaying = false,
                finishedBannerVisible = false
            )
        }
    }

    fun pauseAudioStoryPlayback() {
        narrator.stop()
        audioStoryFlow.update { it.copy(isPlaying = false) }
    }

    fun togglePlayAudioStory() {
        val current = audioStoryFlow.value
        val storyId = current.selectedStoryId ?: return
        val story = AudioStoryCatalog.findById(storyId) ?: return
        if (current.isPlaying) {
            pauseAudioStoryPlayback()
        } else {
            val restartIndex = if (current.finishedBannerVisible) 0 else current.currentPageIndex.coerceIn(0, story.pages.lastIndex)
            audioStoryFlow.update {
                it.copy(
                    currentPageIndex = restartIndex,
                    isPlaying = true,
                    finishedBannerVisible = false
                )
            }
            soundEngine.playPop()
            speakCurrentAudioStoryPage(story.id, restartIndex)
        }
    }

    fun nextAudioStoryPage() {
        val current = audioStoryFlow.value
        val storyId = current.selectedStoryId ?: return
        val story = AudioStoryCatalog.findById(storyId) ?: return
        val nextIndex = (current.currentPageIndex + 1).coerceAtMost(story.pages.lastIndex)
        selectAudioStoryPage(nextIndex)
    }

    fun previousAudioStoryPage() {
        val current = audioStoryFlow.value
        val prevIndex = (current.currentPageIndex - 1).coerceAtLeast(0)
        selectAudioStoryPage(prevIndex)
    }

    fun selectAudioStoryPage(pageIndex: Int) {
        val current = audioStoryFlow.value
        val storyId = current.selectedStoryId ?: return
        val story = AudioStoryCatalog.findById(storyId) ?: return
        val safeIdx = pageIndex.coerceIn(0, story.pages.lastIndex)
        soundEngine.playPop()
        audioStoryFlow.update {
            it.copy(
                currentPageIndex = safeIdx,
                isPlaying = true,
                finishedBannerVisible = false
            )
        }
        speakCurrentAudioStoryPage(story.id, safeIdx)
    }

    fun toggleAudioStoryAutoAdvance(enabled: Boolean) {
        soundEngine.playPop()
        audioStoryFlow.update { it.copy(autoAdvance = enabled) }
    }

    private fun speakCurrentAudioStoryPage(storyId: String, pageIndex: Int) {
        val story = AudioStoryCatalog.findById(storyId) ?: return
        val page = story.pages.getOrNull(pageIndex) ?: return
        val lang = uiState.value.language
        page.prop?.let { soundEngine.playCue(it.soundCue) }
        narrator.speakStoryPage(page.text.get(lang), lang) {
            viewModelScope.launch {
                val player = audioStoryFlow.value
                if (!player.isPlaying || player.selectedStoryId != storyId || player.currentPageIndex != pageIndex) {
                    return@launch
                }
                val nextIdx = pageIndex + 1
                if (player.autoAdvance && nextIdx < story.pages.size) {
                    delay(450L)
                    val stillActive = audioStoryFlow.value
                    if (stillActive.isPlaying && stillActive.selectedStoryId == storyId && stillActive.currentPageIndex == pageIndex) {
                        audioStoryFlow.update { it.copy(currentPageIndex = nextIdx) }
                        speakCurrentAudioStoryPage(storyId, nextIdx)
                    }
                } else {
                    soundEngine.playSparkleChime()
                    audioStoryFlow.update {
                        it.copy(
                            isPlaying = false,
                            finishedBannerVisible = nextIdx >= story.pages.size
                        )
                    }
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        soundEngine.stopMusicBox()
        narrator.shutdown()
    }

    class Factory(
        private val repository: LumiRepository,
        private val soundEngine: SoundEffectsEngine,
        private val narrator: VoiceNarrator
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LumiViewModel(repository, soundEngine, narrator) as T
        }
    }
}
