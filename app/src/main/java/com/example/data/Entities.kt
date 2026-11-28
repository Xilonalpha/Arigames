package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "child_profile")
data class ChildProfileEntity(
    @PrimaryKey val id: Int = 1,
    val childName: String = "Micuțul Explorator",
    val companionName: String = "Ari",
    val speciesId: String = "star_fox",
    val colorId: String = "solar_gold",
    val accessoryId: String = "leaf_crown",
    val auraId: String = "golden_sparkles",
    val totalXp: Int = 0,
    val totalStars: Int = 0,
    val difficultyLevel: Int = 1,
    val languageCode: String = "ro",
    val bilingualEchoEnabled: Boolean = false,
    val soundEffectsEnabled: Boolean = true,
    val voiceNarrationEnabled: Boolean = true,
    val musicEnabled: Boolean = true,
    val completedSessions: Int = 0,
    val infiniteStreak: Int = 0,
    val giftsOpened: Int = 0,
    val dioramaWorldId: String = "rainbow_meadow"
)

@Entity(tableName = "story_progress")
data class StoryProgressEntity(
    @PrimaryKey val progressKey: String,
    val worldId: String,
    val difficultyLevel: Int,
    val starsEarned: Int,
    val timesCompleted: Int,
    val highestChapterCompleted: Int = 0,
    val lastPlayedAt: Long
)

@Entity(tableName = "learning_activities")
data class LearningActivityEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val worldId: String,
    val chapterNumber: Int = 1,
    val skillDomainId: String,
    val difficultyLevel: Int,
    val languageCode: String,
    val correctCount: Int,
    val totalAttempts: Int,
    val starsEarned: Int,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "unlocked_stickers")
data class UnlockedStickerEntity(
    @PrimaryKey val stickerId: String,
    val unlockedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "placed_stickers")
data class PlacedStickerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val stickerId: String,
    val xFrac: Float,
    val yFrac: Float,
    val backdropWorldId: String
)
