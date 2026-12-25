package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.local.ChecklistProgressDao
import com.safemode.safekeepingforffx2.data.local.ChecklistProgressEntity
import com.safemode.safekeepingforffx2.data.local.FavoriteDao
import com.safemode.safekeepingforffx2.data.local.FavoriteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

/** The progress table, in memory. */
class FakeChecklistDao(initial: List<ChecklistProgressEntity> = emptyList()) : ChecklistProgressDao {
    val rows = MutableStateFlow(initial)

    override fun observeCategory(categoryId: String): Flow<List<ChecklistProgressEntity>> =
        rows.map { list -> list.filter { it.categoryId == categoryId } }

    override fun observeChecked(): Flow<List<ChecklistProgressEntity>> =
        rows.map { list -> list.filter { it.isChecked } }

    override suspend fun snapshot(): List<ChecklistProgressEntity> = rows.value

    override suspend fun upsert(entity: ChecklistProgressEntity) {
        rows.update { list ->
            list.filterNot { it.categoryId == entity.categoryId && it.itemId == entity.itemId } + entity
        }
    }

    override suspend fun upsertAll(entities: List<ChecklistProgressEntity>) = entities.forEach { upsert(it) }

    override suspend fun clearCategory(categoryId: String) {
        rows.update { list -> list.filterNot { it.categoryId == categoryId } }
    }

    override suspend fun clearAll() {
        rows.value = emptyList()
    }
}

/** The favorites table, in memory. */
class FakeFavoriteDao(initial: List<FavoriteEntity> = emptyList()) : FavoriteDao {
    val rows = MutableStateFlow(initial)

    private fun sorted(list: List<FavoriteEntity>) =
        list.sortedWith(compareBy({ it.categoryId }, { it.createdAt }))

    override fun observeAll(): Flow<List<FavoriteEntity>> = rows.map { sorted(it) }

    override fun observeCategory(categoryId: String): Flow<List<String>> =
        rows.map { list -> sorted(list).filter { it.categoryId == categoryId }.map { it.itemId } }

    override suspend fun snapshot(): List<FavoriteEntity> = sorted(rows.value)

    override suspend fun upsert(entity: FavoriteEntity) {
        rows.update { list ->
            list.filterNot { it.categoryId == entity.categoryId && it.itemId == entity.itemId } + entity
        }
    }

    override suspend fun upsertAll(entities: List<FavoriteEntity>) = entities.forEach { upsert(it) }

    override suspend fun delete(categoryId: String, itemId: String) {
        rows.update { list -> list.filterNot { it.categoryId == categoryId && it.itemId == itemId } }
    }

    override suspend fun clearAll() {
        rows.value = emptyList()
    }
}
