package com.safemode.safekeepingforffx2.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.safemode.safekeepingforffx2.Ffx2Application
import com.safemode.safekeepingforffx2.data.reference.ChecklistCategory
import com.safemode.safekeepingforffx2.data.reference.ReferenceItem
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.data.repository.SettingsRepository
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.asListedItem
import com.safemode.safekeepingforffx2.domain.formatTenths
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CategoryProgress(
    val route: String,
    val label: String,
    val foundCount: Int,
    val totalCount: Int,
    /** The Story Completion percentage in tenths. Null for a list that is only counted. */
    val tenths: Int? = null
) {
    val fraction: Float
        get() = when {
            tenths != null -> tenths / 1000f
            totalCount == 0 -> 0f
            else -> foundCount.toFloat() / totalCount
        }

    /** What the card reads out: the percentage where there is one, otherwise the count. */
    val summary: String get() = tenths?.let(::formatTenths) ?: "$foundCount / $totalCount"
    val isComplete: Boolean get() = totalCount > 0 && foundCount == totalCount
}

/**
 * [categories] is the full set of cards in the player's chosen order, hidden ones included, so the
 * edit screen can show and reorder everything at once. Normal display and the summary counts use
 * [visibleCategories]: a hidden list contributes nothing to "X of Y across N lists".
 *
 * [loaded] is false only for the seed value shown before the saved order and hidden set have been
 * read from disk. The list waits for it rather than drawing the default order first and then
 * animating into the saved one, which read as a flash of reordering on every cold start.
 */
data class HomeUiState(
    val categories: List<CategoryProgress> = emptyList(),
    val hidden: Set<String> = emptySet(),
    val loaded: Boolean = false
) {
    val visibleCategories: List<CategoryProgress> get() = categories.filterNot { it.route in hidden }
    val totalFound: Int get() = visibleCategories.sumOf { it.foundCount }
    val totalItems: Int get() = visibleCategories.sumOf { it.totalCount }
}

/**
 * One hit from the global search: the item with whether it has been found, plus which list it lives in
 * so we can navigate there.
 */
data class SearchResult(
    val categoryId: String,
    val categoryLabel: String,
    val item: ChecklistItem
)

class HomeViewModel(
    private val repository: ChecklistRepository,
    categories: List<ChecklistCategory>,
    private val searchCategories: List<ChecklistCategory>,
    private val settingsRepository: SettingsRepository,
    /**
     * The order cards fall into when the player hasn't set one of their own: the drawer's own order,
     * so an untouched Home reads top to bottom like the sidebar. Reset returns to this too.
     */
    private val defaultOrder: List<String>
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    /**
     * Searches the static reference data across every category, then marks what has been found, so
     * "where is this thing" also answers "have I got it" without opening the list. Matching runs on
     * the reference data alone; the ticks only decide how a hit is drawn.
     */
    val results = combine(
        _query,
        repository.observeCheckedByCategory(),
        settingsRepository.playthrough
    ) { raw, checkedByKey, playthrough ->
        val needle = raw.trim()
        if (needle.isEmpty()) {
            emptyList()
        } else {
            searchCategories.flatMap { searched ->
                val category = searched.forPlaythrough(playthrough)
                val hits = category.items.filter { it.matches(needle) }
                if (hits.isEmpty()) return@flatMap emptyList()
                // Read once per list with hits. A per-character list counts an item as found only
                // once every character has it - the rule Favorites and the Missables Timeline use.
                val checked = if (category.trackProgress) {
                    category.checkedEverywhere(checkedByKey)
                } else {
                    emptySet()
                }
                hits.map { SearchResult(category.id, category.label, it.asListedItem(it.id in checked)) }
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    /** The same fields a list's own search covers, so a word finds an item from either place. */
    private fun ReferenceItem.matches(needle: String): Boolean =
        sequenceOf(title, location, detail, section, tag, caution?.label)
            .any { it?.contains(needle, ignoreCase = true) == true }

    fun setQuery(value: String) {
        _query.update { value }
    }

    /**
     * Every card's count, for the game the player is on. An entry that game doesn't have leaves the
     * total rather than sitting there forever, and a list it doesn't have at all drops off Home. Its
     * screen stays in the drawer regardless.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    private val progress: Flow<List<CategoryProgress>> =
        settingsRepository.playthrough.flatMapLatest { playthrough ->
            combine(
                categories
                    .filter { it.isAvailableOn(playthrough.version) }
                    .map { it.forPlaythrough(playthrough) }
                    .map { category ->
                        repository.observeProgress(category).map { count ->
                            CategoryProgress(
                                category.id, category.label, count.found, count.total, count.tenths
                            )
                        }
                    }
            ) { it.toList() }
        }

    val uiState = combine(
        progress,
        settingsRepository.homeOrder,
        settingsRepository.homeHidden
    ) { progress, order, hidden ->
        // No saved order means the player never reordered, so fall back to the drawer order rather
        // than the order the cards happen to arrive in.
        HomeUiState(
            categories = orderCards(progress, order.ifEmpty { defaultOrder }),
            hidden = hidden,
            loaded = true
        )
    }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState(
                // Seed with the real totals so the counts don't flash "0 / 0" on first frame.
                categories.map {
                    CategoryProgress(it.id, it.label, 0, it.totalCount)
                }
            )
        )

    /** [defaultOrder] without the screens that have no card. */
    private val defaultCardOrder: List<String> =
        categories.mapTo(HashSet()) { it.id }.let { cards -> defaultOrder.filter { it in cards } }

    /**
     * Persists a new card order. Called once, on leaving edit mode, not on every drag. [order] holds
     * only the cards that were on screen; see [fullOrder] for the rest.
     */
    fun setHomeOrder(order: List<String>) {
        viewModelScope.launch {
            val saved = settingsRepository.homeOrder.first()
            settingsRepository.setHomeOrder(fullOrder(order, saved, defaultCardOrder))
        }
    }

    /** Persists which cards are hidden. Called once, on leaving edit mode. */
    fun setHomeHidden(hidden: Set<String>) {
        viewModelScope.launch { settingsRepository.setHomeHidden(hidden) }
    }

    companion object {

        /**
         * Puts [cards] into the player's saved [order]. A card whose route the order doesn't mention -
         * a list added in an update, or one never seen when the order was saved - keeps its natural
         * position at the end, in the order [cards] already had. A route in [order] that no card
         * matches is simply skipped. The sort is stable, so those trailing cards don't shuffle among
         * themselves. An empty [order] means the player never reordered, so the natural order stands.
         */
        internal fun orderCards(
            cards: List<CategoryProgress>,
            order: List<String>
        ): List<CategoryProgress> {
            if (order.isEmpty()) return cards
            val position = order.withIndex().associate { (index, route) -> route to index }
            return cards.sortedBy { position[it.route] ?: Int.MAX_VALUE }
        }


        /**
         * [shown], the order the player just arranged, with the lists their game version leaves out
         * put back in the places they had. Without them, editing Home on the original release would
         * send the International lists to the end after switching back.
         *
         * Cards arranged in the [default] order put every list back in it, so Reset means the same
         * thing on either version.
         */
        internal fun fullOrder(
            shown: List<String>,
            saved: List<String>,
            default: List<String>
        ): List<String> {
            val present = shown.toSet()
            if (shown == default.filter { it in present }) return default
            val next = shown.iterator()
            val merged = (saved + default).distinct().map { if (it in present) next.next() else it }
            return merged + next.asSequence()
        }

        fun factory(
            categories: List<ChecklistCategory>,
            searchCategories: List<ChecklistCategory>,
            defaultOrder: List<String>
        ) = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as Ffx2Application
                HomeViewModel(
                    app.container.checklistRepository,
                    categories,
                    searchCategories,
                    app.container.settingsRepository,
                    defaultOrder
                )
            }
        }
    }
}
