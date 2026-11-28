package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LumiDao {
    @Query("SELECT * FROM child_profile WHERE id = 1")
    fun observeProfile(): Flow<ChildProfileEntity?>

    @Query("SELECT * FROM child_profile WHERE id = 1")
    suspend fun getProfileOnce(): ChildProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: ChildProfileEntity)

    @Query("SELECT * FROM story_progress")
    fun observeAllStoryProgress(): Flow<List<StoryProgressEntity>>

    @Query("SELECT * FROM story_progress WHERE progressKey = :key")
    suspend fun getStoryProgress(key: String): StoryProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStoryProgress(progress: StoryProgressEntity)

    @Query("SELECT * FROM learning_activities ORDER BY timestamp DESC LIMIT 50")
    fun observeRecentActivities(): Flow<List<LearningActivityEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(activity: LearningActivityEntity)

    @Query("SELECT * FROM unlocked_stickers ORDER BY unlockedAt ASC")
    fun observeUnlockedStickers(): Flow<List<UnlockedStickerEntity>>

    @Query("SELECT stickerId FROM unlocked_stickers")
    suspend fun getUnlockedStickerIdsOnce(): List<String>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUnlockedSticker(sticker: UnlockedStickerEntity)

    @Query("SELECT * FROM placed_stickers ORDER BY id ASC")
    fun observePlacedStickers(): Flow<List<PlacedStickerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlacedSticker(placed: PlacedStickerEntity): Long

    @Query("UPDATE placed_stickers SET xFrac = :xFrac, yFrac = :yFrac WHERE id = :id")
    suspend fun movePlacedSticker(id: Long, xFrac: Float, yFrac: Float)

    @Query("DELETE FROM placed_stickers WHERE id = :id")
    suspend fun removePlacedSticker(id: Long)

    @Query("DELETE FROM placed_stickers")
    suspend fun clearPlacedStickers()

    @Query("DELETE FROM story_progress")
    suspend fun clearStoryProgress()

    @Query("DELETE FROM learning_activities")
    suspend fun clearLearningActivities()

    @Query("DELETE FROM unlocked_stickers")
    suspend fun clearUnlockedStickers()
}
