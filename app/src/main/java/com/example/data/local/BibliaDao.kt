package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BibliaDao {

    // Favorites
    @Query("SELECT * FROM favorites ORDER BY timestamp DESC")
    fun getAllFavorites(): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE verseKey = :verseKey")
    suspend fun deleteFavorite(verseKey: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE verseKey = :verseKey)")
    suspend fun isFavorite(verseKey: String): Boolean

    // Notes
    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote(id: Long)

    // Plan Progress
    @Query("SELECT * FROM plan_progress WHERE planId = :planId")
    suspend fun getPlanProgress(planId: String): PlanProgressEntity?

    @Query("SELECT * FROM plan_progress")
    fun getAllPlanProgress(): Flow<List<PlanProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanProgress(progress: PlanProgressEntity)

    // Users & Authentication
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    // Settings
    @Query("SELECT * FROM user_settings WHERE id = 1")
    fun getUserSettings(): Flow<UserSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateUserSettings(settings: UserSettingsEntity)

    // Daily Liturgy Cache
    @Query("SELECT * FROM daily_liturgies WHERE dateKey = :dateKey LIMIT 1")
    suspend fun getDailyLiturgy(dateKey: String): DailyLiturgyEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyLiturgy(liturgy: DailyLiturgyEntity)
}
