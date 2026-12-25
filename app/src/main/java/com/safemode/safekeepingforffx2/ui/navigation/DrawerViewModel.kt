package com.safemode.safekeepingforffx2.ui.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.safemode.safekeepingforffx2.Ffx2Application
import com.safemode.safekeepingforffx2.data.reference.ChecklistCategory
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.data.repository.SettingsRepository
import com.safemode.safekeepingforffx2.domain.ProgressCount
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * The overall progress shown on each drawer group's header. Lives beside the drawer rather than in
 * any one screen's ViewModel, since the drawer outlives every screen it opens.
 *
 * Counted the same way Home counts: every character's copy of a per-character list, nothing for
 * reference lists that aren't tracked, and nothing the player's game doesn't have.
 */
class DrawerViewModel(
    checklistRepository: ChecklistRepository,
    settingsRepository: SettingsRepository
) : ViewModel() {

    /** Every counted list, with the drawer group it rolls up into. */
    private val sources: List<Pair<String, ChecklistCategory>> = drawerLayout
        .filterIsInstance<DrawerEntry.Group>()
        .filter { it.showProgress }
        .flatMap { group ->
            group.destinations.filterIsInstance<Ffx2Destination.Checklist>()
                .filter { it.category.trackProgress }
                .map { group.id to it.category }
        }

    /** Group id to its summed count. Empty until the first counts arrive, which hides the numbers. */
    @OptIn(ExperimentalCoroutinesApi::class)
    val groupProgress: StateFlow<Map<String, ProgressCount>> =
        settingsRepository.playthrough.flatMapLatest { playthrough ->
            val present = sources.filter { (_, category) -> category.isAvailableOn(playthrough.version) }
            combine(
                present.map { (groupId, category) ->
                    checklistRepository.observeProgress(category.forPlaythrough(playthrough))
                        .map { groupId to it }
                }
            ) { counts ->
                counts.groupBy({ it.first }, { it.second })
                    .mapValues { (_, group) -> group.reduce(ProgressCount::plus) }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap()
        )

    /**
     * Whether the top bar shows a screen's help button. Read here because this is the ViewModel the
     * app scaffold already owns, and the top bar lives in the scaffold rather than in any screen.
     */
    val showHelp: StateFlow<Boolean> = settingsRepository.showHelp.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = true
    )

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as Ffx2Application
                DrawerViewModel(
                    app.container.checklistRepository,
                    app.container.settingsRepository
                )
            }
        }
    }
}
