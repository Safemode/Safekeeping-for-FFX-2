package com.safemode.safekeepingforffx2.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * What the player has done: ticks and stars. Everything about the game itself ships in the app and is
 * joined on in Kotlin.
 *
 * When the schema changes, add a migration rather than a destructive fallback: a failed migration
 * should be loud, not wipe someone's progress.
 */
@Database(
    entities = [ChecklistProgressEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = true
)
abstract class Ffx2Database : RoomDatabase() {

    abstract fun checklistProgressDao(): ChecklistProgressDao

    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var instance: Ffx2Database? = null

        fun getInstance(context: Context): Ffx2Database =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    Ffx2Database::class.java,
                    "ffx2_tracker.db"
                ).build().also { instance = it }
            }
    }
}
