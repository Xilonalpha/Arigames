package com.example.data

import com.example.content.StickerCatalog
import com.example.model.AppLanguage
import com.example.model.CompanionAccessory
import com.example.model.CompanionAura
import com.example.model.CompanionColor
import com.example.model.CompanionSpecies
import com.example.model.DifficultyLevel
import com.example.model.StoryWorldId
import androidx.room.withTransaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class CompletionResult(
    val oldXp: Int,
    val newXp: Int,
    val unlockedStickerId: String?
)

class LumiRepository(private val database: LumiDatabase) {
    private val dao = database.lumiDao()

    val profileFlow: Flow<ChildProfileEntity> = dao.observeProfile().map {
        it ?: ChildProfileEntity()
    }

    val storyProgressFlow: Flow<List<StoryProgressEntity>> = dao.observeAllStoryProgress()

    val recentActivitiesFlow: Flow<List<LearningActivityEntity>> = dao.observeRecentActivities()

    val unlockedStickerIdsFlow: Flow<Set<String>> = dao.observeUnlockedStickers().map { list ->
        list.map { it.stickerId }.toSet()
    }

    val placedStickersFlow: Flow<List<PlacedStickerEntity>> = dao.observePlacedStickers()

    suspend fun ensureDefaultProfile() = database.withTransaction {
        if (dao.getProfileOnce() == null) {
            dao.upsertProfile(ChildProfileEntity())
        }
        if (dao.getUnlockedStickerIdsOnce().isEmpty()) {
            StickerCatalog.starterStickerIds.forEach { id ->
                dao.insertUnlockedSticker(UnlockedStickerEntity(id))
            }
        }
    }

    suspend fun updateLanguage(language: AppLanguage) = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(languageCode = language.code))
    }

    suspend fun updateDifficulty(level: DifficultyLevel) = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(difficultyLevel = level.levelNumber))
    }

    suspend fun updateDioramaWorld(worldId: StoryWorldId) = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(dioramaWorldId = worldId.id))
    }

    suspend fun updateCustomization(
        species: CompanionSpecies? = null,
        color: CompanionColor? = null,
        accessory: CompanionAccessory? = null,
        aura: CompanionAura? = null,
        companionName: String? = null
    ) = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(
            current.copy(
                speciesId = species?.id ?: current.speciesId,
                colorId = color?.id ?: current.colorId,
                accessoryId = accessory?.id ?: current.accessoryId,
                auraId = aura?.id ?: current.auraId,
                companionName = companionName?.trim()?.takeIf { it.isNotEmpty() } ?: current.companionName
            )
        )
    }

    suspend fun updateParentSettings(
        childName: String? = null,
        bilingualEchoEnabled: Boolean? = null,
        soundEffectsEnabled: Boolean? = null,
        voiceNarrationEnabled: Boolean? = null,
        musicEnabled: Boolean? = null
    ) = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(
            current.copy(
                childName = childName?.trim()?.takeIf { it.isNotEmpty() } ?: current.childName,
                bilingualEchoEnabled = bilingualEchoEnabled ?: current.bilingualEchoEnabled,
                soundEffectsEnabled = soundEffectsEnabled ?: current.soundEffectsEnabled,
                voiceNarrationEnabled = voiceNarrationEnabled ?: current.voiceNarrationEnabled,
                musicEnabled = musicEnabled ?: current.musicEnabled
            )
        )
    }

    suspend fun recordStoryCompletion(
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        language: AppLanguage,
        correctCount: Int,
        totalAttempts: Int,
        durationSeconds: Int
    ): CompletionResult = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        val earnedStars = difficulty.starsReward + minOf(10, (chapterNumber - 1) * 2)
        val earnedXp = earnedStars + (correctCount * 4)
        val oldXp = current.totalXp
        val newXp = oldXp + earnedXp

        dao.upsertProfile(
            current.copy(
                totalXp = newXp,
                totalStars = current.totalStars + earnedStars,
                completedSessions = current.completedSessions + 1,
                infiniteStreak = current.infiniteStreak + 1
            )
        )

        val key = "${worldId.id}_${difficulty.levelNumber}"
        val existingProgress = dao.getStoryProgress(key)
        dao.upsertStoryProgress(
            StoryProgressEntity(
                progressKey = key,
                worldId = worldId.id,
                difficultyLevel = difficulty.levelNumber,
                starsEarned = maxOf(existingProgress?.starsEarned ?: 0, earnedStars),
                timesCompleted = (existingProgress?.timesCompleted ?: 0) + 1,
                highestChapterCompleted = maxOf(existingProgress?.highestChapterCompleted ?: 0, chapterNumber),
                lastPlayedAt = System.currentTimeMillis()
            )
        )

        dao.insertActivity(
            LearningActivityEntity(
                worldId = worldId.id,
                chapterNumber = chapterNumber,
                skillDomainId = worldId.primaryDomain.id,
                difficultyLevel = difficulty.levelNumber,
                languageCode = language.code,
                correctCount = correctCount,
                totalAttempts = maxOf(correctCount, totalAttempts),
                starsEarned = earnedStars,
                durationSeconds = maxOf(5, durationSeconds),
                timestamp = System.currentTimeMillis()
            )
        )

        // Unlock a new sticker from this world (or any remaining locked sticker)
        val alreadyUnlocked = dao.getUnlockedStickerIdsOnce().toSet()
        val worldCandidate = StickerCatalog.stickersForWorld(worldId)
            .firstOrNull { it.id !in alreadyUnlocked }
            ?: StickerCatalog.all.firstOrNull { it.id !in alreadyUnlocked }
        worldCandidate?.let {
            dao.insertUnlockedSticker(UnlockedStickerEntity(it.id))
        }

        CompletionResult(oldXp = oldXp, newXp = newXp, unlockedStickerId = worldCandidate?.id)
    }

    suspend fun openMagicGiftBox(): Pair<Int, String?>? = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        if (current.giftsOpened != 0 && current.completedSessions < current.giftsOpened.toLong() * 2) return@withTransaction null
        val bonusStars = 10
        val bonusXp = 15
        dao.upsertProfile(
            current.copy(
                totalStars = current.totalStars + bonusStars,
                totalXp = current.totalXp + bonusXp,
                giftsOpened = current.giftsOpened + 1
            )
        )
        val alreadyUnlocked = dao.getUnlockedStickerIdsOnce().toSet()
        val rewardSticker = StickerCatalog.all.firstOrNull { it.id !in alreadyUnlocked }
        rewardSticker?.let {
            dao.insertUnlockedSticker(UnlockedStickerEntity(it.id))
        }
        bonusStars to rewardSticker?.id
    }

    suspend fun placeSticker(stickerId: String, xFrac: Float, yFrac: Float, backdropWorldId: StoryWorldId) {
        dao.insertPlacedSticker(
            PlacedStickerEntity(
                stickerId = stickerId,
                xFrac = xFrac.coerceIn(0.10f, 0.90f),
                yFrac = yFrac.coerceIn(0.14f, 0.86f),
                backdropWorldId = backdropWorldId.id
            )
        )
    }

    suspend fun movePlacedSticker(id: Long, xFrac: Float, yFrac: Float) {
        dao.movePlacedSticker(id, xFrac.coerceIn(0.08f, 0.92f), yFrac.coerceIn(0.10f, 0.90f))
    }

    suspend fun removePlacedSticker(id: Long) {
        dao.removePlacedSticker(id)
    }

    suspend fun clearDiorama() {
        dao.clearPlacedStickers()
    }

    suspend fun resetAllProgress() = database.withTransaction {
        val current = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.clearStoryProgress()
        dao.clearLearningActivities()
        dao.clearUnlockedStickers()
        dao.clearPlacedStickers()
        StickerCatalog.starterStickerIds.forEach { id ->
            dao.insertUnlockedSticker(UnlockedStickerEntity(id))
        }
        dao.upsertProfile(
            ChildProfileEntity(
                childName = current.childName,
                languageCode = current.languageCode,
                soundEffectsEnabled = current.soundEffectsEnabled,
                voiceNarrationEnabled = current.voiceNarrationEnabled,
                musicEnabled = current.musicEnabled
            )
        )
    }
}
