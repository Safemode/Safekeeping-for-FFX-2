package com.safemode.safekeepingforffx2.di

import android.content.Context
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import com.safemode.safekeepingforffx2.BuildConfig
import com.safemode.safekeepingforffx2.data.backup.IncomingBackup
import com.safemode.safekeepingforffx2.data.local.Ffx2Database
import com.safemode.safekeepingforffx2.data.repository.BackupRepository
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.data.repository.FavoritesRepository
import com.safemode.safekeepingforffx2.data.repository.SettingsRepository
import com.safemode.safekeepingforffx2.ui.screens.checklist.ChecklistCharacterMemory
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * A settings file that can't be parsed is replaced with defaults rather than left to throw: every
 * screen reads settings, so an unreadable file would otherwise crash the app on each launch. Only
 * preferences live here - progress is in the database and is untouched.
 */
private val Context.settingsDataStore by preferencesDataStore(
    name = "settings",
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() }
)

/** Manual dependency container. The app is small enough that Hilt would be overhead. */
class AppContainer(context: Context) {

    private val appContext = context.applicationContext

    private val database by lazy { Ffx2Database.getInstance(appContext) }

    val checklistRepository by lazy { ChecklistRepository(database.checklistProgressDao()) }

    val favoritesRepository by lazy { FavoritesRepository(database.favoriteDao()) }

    val settingsRepository by lazy { SettingsRepository(appContext.settingsDataStore) }

    /** Which character each per-character list was showing, kept while the app runs. */
    val checklistCharacterMemory by lazy { ChecklistCharacterMemory() }

    /**
     * A backup file the app was just opened with, until Settings asks the player to restore it.
     */
    val incomingBackup = MutableStateFlow<IncomingBackup?>(null)

    /**
     * Spans every store the player writes to, so it is built here from the DAOs directly rather
     * than layered on the feature repositories - see [BackupRepository]. The app version is passed
     * in rather than read inside, keeping the data layer free of generated build classes.
     */
    val backupRepository by lazy {
        BackupRepository(
            database = database,
            checklistDao = database.checklistProgressDao(),
            favoriteDao = database.favoriteDao(),
            settingsRepository = settingsRepository,
            appVersion = BuildConfig.VERSION_NAME,
            appVersionCode = BuildConfig.VERSION_CODE
        )
    }
}
