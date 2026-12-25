package com.safemode.safekeepingforffx2.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.safemode.safekeepingforffx2.Ffx2Application
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.data.repository.FavoritesRepository
import com.safemode.safekeepingforffx2.data.repository.SettingsRepository
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.asListedItem
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** One starred item, resolved: what to draw, and which list it belongs to. */
data class FavoriteEntry(
    val categoryId: String,
    val categoryLabel: String,
    val item: ChecklistItem,
    /** When it was starred. The whole basis of [FavoritesSort.RECENT]. */
    val addedAt: Long,
    /**
     * Whether Favorites offers a checkbox for it: only for a list that is ticked, not per character.
     * A reference list has nothing to tick, and on a per-character list a tick belongs to one
     * character that Favorites doesn't name.
     */
    val canTick: Boolean = false
)

data class FavoritesUiState(
    /**
     * Already in the order [sort] asks for, so the screen only has to decide where headers go. One
     * list rather than one shape per order: the rows are the same either way, and holding both would
     * mean keeping them in step.
     */
    val entries: List<FavoriteEntry> = emptyList(),
    val sort: FavoritesSort = FavoritesSort.DEFAULT,
    val isLoading: Boolean = true
) {
    val totalCount: Int get() = entries.size
    val isEmpty: Boolean get() = !isLoading && entries.isEmpty()
}

/**
 * Collects the starred items from every list that offers stars.
 *
 * The favorites table stores keys and nothing else, so this is where they are turned back into
 * something displayable. No other screen needs to know about more than its own list.
 *
 * A key that no longer resolves is dropped rather than shown as a blank row. That is the normal way
 * an item leaves a list between releases, and a favorite pointing at something the app no longer has
 * is not an error worth reporting to the player.
 */
class FavoritesViewModel(
    private val favoritesRepository: FavoritesRepository,
    private val checklistRepository: ChecklistRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    /**
     * Remembered the same way a checklist's order is, and through the same store: this is one more
     * list with more than one sensible order, so it would be strange for it to be the one that
     * forgets. See [FAVORITES_SORT_KEY].
     */
    private val sort: Flow<FavoritesSort> = settingsRepository.checklistSort(FAVORITES_SORT_KEY)
        .map { FavoritesSort.fromStored(it) }
        .distinctUntilChanged()

    val uiState = combine(
        favoritesRepository.observeAll(),
        checklistRepository.observeCheckedByCategory(),
        settingsRepository.playthrough,
        sort
    ) { favorites, checkedByKey, playthrough, sort ->
        val byCategory = favorites.groupBy { it.categoryId }

        // Built in drawer order rather than in the favorites' own order, so the groups always read
        // down the screen in the same order the lists do in the menu.
        val entries = AllLists.categories.flatMap { full ->
            val starred = byCategory[full.id] ?: return@flatMap emptyList()
            val category = full.forPlaythrough(playthrough)
            // A per-character list only strikes a favorite through once everyone who can has it.
            // For any other list this is just the list's own ticks.
            val checked = category.checkedEverywhere(checkedByKey)
            val items = category.items.associateBy { it.id }
            starred.mapNotNull { favorite ->
                val item = items[favorite.itemId] ?: return@mapNotNull null
                FavoriteEntry(
                    categoryId = category.id,
                    categoryLabel = category.label,
                    item = item.asListedItem(isChecked = item.id in checked).copy(isFavorite = true),
                    addedAt = favorite.createdAt,
                    canTick = category.trackProgress && !category.perCharacter
                )
            }
        }

        FavoritesUiState(
            entries = entries.inOrder(sort),
            sort = sort,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FavoritesUiState()
    )

    /**
     * Only ever un-stars, since every row here is starred by definition. Removing the last favorite
     * in a group takes the group's header with it, because the group is derived, not stored.
     */
    fun setFavorite(categoryId: String, itemId: String, favorite: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setFavorite(categoryId, itemId, favorite)
        }
    }

    /**
     * Ticks a favorite in the list it belongs to, through the same path a tick made in that list
     * takes, so any completion item stays in step. Ignored for an entry with no checkbox.
     */
    fun setChecked(entry: FavoriteEntry, checked: Boolean) {
        if (!entry.canTick) return
        val category = AllLists.categories.firstOrNull { it.id == entry.categoryId } ?: return
        viewModelScope.launch {
            checklistRepository.setChecked(category, category.id, entry.item.id, checked)
        }
    }

    fun setSort(sort: FavoritesSort) {
        viewModelScope.launch {
            settingsRepository.setChecklistSort(FAVORITES_SORT_KEY, sort.name)
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as Ffx2Application
                FavoritesViewModel(
                    app.container.favoritesRepository,
                    app.container.checklistRepository,
                    app.container.settingsRepository
                )
            }
        }
    }
}
