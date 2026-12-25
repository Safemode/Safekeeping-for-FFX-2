package com.safemode.safekeepingforffx2.data.repository

import androidx.room.withTransaction
import com.safemode.safekeepingforffx2.data.backup.BackupChecklistEntry
import com.safemode.safekeepingforffx2.data.backup.BackupCodec
import com.safemode.safekeepingforffx2.data.backup.BackupCounts
import com.safemode.safekeepingforffx2.data.backup.BackupFavorite
import com.safemode.safekeepingforffx2.data.backup.BackupFile
import com.safemode.safekeepingforffx2.data.backup.BackupSettings
import com.safemode.safekeepingforffx2.data.backup.backupTimestamp
import com.safemode.safekeepingforffx2.data.local.ChecklistProgressDao
import com.safemode.safekeepingforffx2.data.local.ChecklistProgressEntity
import com.safemode.safekeepingforffx2.data.local.FavoriteDao
import com.safemode.safekeepingforffx2.data.local.FavoriteEntity
import com.safemode.safekeepingforffx2.data.local.Ffx2Database
import kotlin.coroutines.cancellation.CancellationException

/**
 * Writes and reads the whole-app backup file, and wipes the player's progress for "Reset all
 * progress" - the other operation that has to touch every store at once.
 *
 * Everything the player produced lives in one of two places - the Room database (ticks and stars) and
 * the DataStore settings - so this is the one class that spans both. It reads the DAOs directly rather
 * than going through the feature repositories: a backup wants the stored rows verbatim, not the
 * joined-with-reference-data view those repositories expose.
 *
 * Nothing here touches files or content URIs. It speaks JSON strings in and out, which keeps it
 * testable and leaves the actual picking and writing to the UI layer.
 */
class BackupRepository(
    private val database: Ffx2Database,
    private val checklistDao: ChecklistProgressDao,
    private val favoriteDao: FavoriteDao,
    private val settingsRepository: SettingsRepository,
    private val appVersion: String,
    private val appVersionCode: Int
) {

    /**
     * "Reset all progress": every tick and star, cleared in one transaction so a failure partway can't
     * leave some lists reset and others not. Settings are kept, since they are preferences rather than
     * progress.
     */
    suspend fun clearAllProgress() {
        database.withTransaction {
            checklistDao.clearAll()
            favoriteDao.clearAll()
        }
    }

    /** The player's whole state as a JSON document, ready to write to a file. */
    suspend fun exportJson(): String = BackupCodec.encode(snapshot())

    /** The player's whole state as a [BackupFile]. Split out from [exportJson] so it can be tested. */
    suspend fun snapshot(): BackupFile {
        val settings = settingsRepository.snapshot()
        return BackupFile(
            appVersion = appVersion,
            appVersionCode = appVersionCode,
            createdAt = backupTimestamp(),
            settings = BackupSettings(
                gameVersion = settings.gameVersion,
                storyPath = settings.storyPath,
                theme = settings.theme,
                showHelp = settings.showHelp,
                checklistSorts = settings.checklistSorts,
                homeOrder = settings.homeOrder,
                homeHidden = settings.homeHidden,
                hideFound = settings.hideFound
            ),
            checklists = checklistDao.snapshot().map {
                BackupChecklistEntry(it.categoryId, it.itemId, it.isChecked, it.updatedAt)
            },
            favorites = favoriteDao.snapshot().map {
                BackupFavorite(it.categoryId, it.itemId, it.createdAt)
            }
        )
    }

    /**
     * Replaces everything with the contents of [json]. This is a restore, not a merge: every
     * tick and star currently in the app is dropped first, so what the player ends up with is exactly what the file holds.
     *
     * The database half runs in a single transaction, so a file that fails partway through leaves
     * the existing progress untouched rather than half-overwritten. Settings live in DataStore and
     * can't join that transaction, so they are applied only after the rows land - the ordering that
     * matters, since a failed restore should not have moved the player's game version either.
     *
     * Returns what was restored, for the confirmation message.
     */
    suspend fun restoreJson(json: String): Result<BackupCounts> {
        val backup = BackupCodec.decode(json).getOrElse { return Result.failure(it) }
        return restore(backup)
    }

    /** See [restoreJson]. Split out so a decoded backup can be applied (and tested) directly. */
    suspend fun restore(backup: BackupFile): Result<BackupCounts> {
        // Rows the app could never have written itself are dropped rather than stored.
        val checklists = backup.checklists
            .filter { it.categoryId.isNotBlank() && it.itemId.isNotBlank() }
            .map { ChecklistProgressEntity(it.categoryId, it.itemId, it.isChecked, it.updatedAt) }
        val favorites = backup.favorites
            .filter { it.categoryId.isNotBlank() && it.itemId.isNotBlank() }
            // Two stars on the same item would collide on the primary key and fail the whole
            // restore, so a file that somehow carries both keeps the first.
            .distinctBy { it.categoryId to it.itemId }
            .map { FavoriteEntity(it.categoryId, it.itemId, it.createdAt) }

        runCatching {
            database.withTransaction {
                checklistDao.clearAll()
                favoriteDao.clearAll()

                if (checklists.isNotEmpty()) checklistDao.upsertAll(checklists)
                if (favorites.isNotEmpty()) favoriteDao.upsertAll(favorites)
            }
        }.onFailure { return Result.failure(it) }

        // The settings are a separate DataStore write, which can't join the Room transaction above,
        // so the progress is already committed by now. If this write fails it's reported alongside
        // the restored progress rather than thrown: an exception escaping here would crash the app
        // and hide that the progress did go in. A failed DataStore edit writes nothing, so the
        // current settings stay as they were.
        val settingsRestored = backup.settings?.let { stored ->
            runCatching {
                settingsRepository.restore(
                    SettingsRepository.Snapshot(
                        gameVersion = stored.gameVersion,
                        storyPath = stored.storyPath,
                        theme = stored.theme,
                        showHelp = stored.showHelp,
                        checklistSorts = stored.checklistSorts,
                        homeOrder = stored.homeOrder,
                        homeHidden = stored.homeHidden,
                        hideFound = stored.hideFound
                    )
                )
            }.onFailure { if (it is CancellationException) throw it }.isSuccess
        } ?: true

        return Result.success(
            BackupCounts(
                checkedItems = checklists.count { it.isChecked },
                favorites = favorites.size,
                settingsRestored = settingsRestored
            )
        )
    }
}
