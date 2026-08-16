package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        FavoriteEntity::class,
        NoteEntity::class,
        PlanProgressEntity::class,
        UserSettingsEntity::class,
        UserEntity::class,
        DailyLiturgyEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class BibliaDatabase : RoomDatabase() {
    abstract fun bibliaDao(): BibliaDao

    companion object {
        @Volatile
        private var INSTANCE: BibliaDatabase? = null

        fun getDatabase(context: Context): BibliaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BibliaDatabase::class.java,
                    "biblia_catolica_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
