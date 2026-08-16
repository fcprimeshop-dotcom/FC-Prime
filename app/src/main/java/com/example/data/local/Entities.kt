package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val verseKey: String, // e.g. "Joao_3_16"
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verseNumber: Int,
    val text: String,
    val highlightColorName: String = "NONE",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookName: String,
    val chapter: Int,
    val verseNumber: Int,
    val verseText: String,
    val noteText: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "plan_progress")
data class PlanProgressEntity(
    @PrimaryKey val planId: String,
    val currentDay: Int,
    val completedDaysCsv: String = "", // e.g. "1,2,3"
    val isCompleted: Boolean = false
)

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val name: String,
    val passwordHash: String,
    val provider: String,
    val profilePicUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_settings")
data class UserSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val themeMode: String = "DARK_NOCTURNAL",
    val fontSizeSp: Int = 18,
    val lastBookId: Int = 43, // Santo Evangélio segundo São João
    val lastChapter: Int = 3,
    val dailyGoalMinutes: Int = 15,
    val audioSpeed: Float = 1.0f,
    val loggedInUserEmail: String? = null
)

@Entity(tableName = "daily_liturgies")
data class DailyLiturgyEntity(
    @PrimaryKey val dateKey: String, // e.g. "2026-08-14"
    val dateString: String,
    val liturgicalTitle: String,
    val liturgicalColor: String,
    val firstReadingRef: String,
    val firstReadingText: String,
    val psalmRef: String,
    val psalmText: String,
    val psalmResponse: String,
    val secondReadingRef: String? = null,
    val secondReadingText: String? = null,
    val gospelRef: String,
    val gospelText: String,
    val reflectionTitle: String,
    val reflectionText: String,
    val saintName: String,
    val saintBio: String,
    val saintPatronage: String,
    val cachedAt: Long = System.currentTimeMillis()
)
