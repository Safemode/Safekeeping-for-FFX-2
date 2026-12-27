package com.safemode.safekeepingforffx2.ui.screens.checklist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DoneAll
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.safemode.safekeepingforffx2.data.reference.ChecklistCategory
import com.safemode.safekeepingforffx2.data.reference.StoryPath
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.formatTenths
import com.safemode.safekeepingforffx2.ui.components.CharacterRow
import com.safemode.safekeepingforffx2.ui.components.ChecklistItemRow
import com.safemode.safekeepingforffx2.ui.components.ChecklistProgressHeader
import com.safemode.safekeepingforffx2.ui.components.CollapsibleSectionHeader
import com.safemode.safekeepingforffx2.ui.components.HelpTip
import com.safemode.safekeepingforffx2.ui.components.HiddenFoundNote
import com.safemode.safekeepingforffx2.ui.components.HideFoundToggle
import com.safemode.safekeepingforffx2.ui.components.ScreenHelpEffect
import com.safemode.safekeepingforffx2.ui.components.SearchField
import com.safemode.safekeepingforffx2.ui.components.SectionHeader
import com.safemode.safekeepingforffx2.ui.components.SortSelector
import com.safemode.safekeepingforffx2.ui.util.rememberLeadingItemsScrollRoom
import kotlinx.coroutines.delay

/** Long enough to catch the eye after the scroll settles, short enough not to look like state. */
private const val HIGHLIGHT_DURATION_MS = 2_500L

/** One rendered row: either a section header or an entry. */
private sealed interface ChecklistRow {
    val key: String

    data class Section(
        val title: String,
        /** Null on a list whose groups don't fold. */
        val expanded: Boolean? = null
    ) : ChecklistRow {
        override val key get() = "section_$title"
    }

    data class Entry(val item: ChecklistItem) : ChecklistRow {
        override val key get() = item.id
    }
}

/**
 * groupBy keeps insertion order, so sections appear in the order they are declared. [expanded] is the
 * set of open groups on a list whose groups fold, or null where every group is simply shown.
 */
private fun checklistRows(items: List<ChecklistItem>, expanded: Set<String>?): List<ChecklistRow> =
    items.groupBy { it.section }.flatMap { (section, entries) ->
        val open = section == null || expanded == null || section in expanded
        val header = section
            ?.let { listOf(ChecklistRow.Section(it, open.takeIf { expanded != null })) }
            ?: emptyList()
        if (open) header + entries.map { ChecklistRow.Entry(it) } else header
    }

@Composable
fun ChecklistScreen(
    category: ChecklistCategory,
    modifier: Modifier = Modifier,
    /** Item to scroll to and briefly highlight, set when arriving from a Home search result. */
    focusItemId: String? = null,
    /** Publishes a "dismiss the search" action while one is active, so back can clear it. */
    onSearchDismissChange: ((() -> Unit)?) -> Unit = {},
    /** Offers this list's tips to the top bar's help button. */
    onHelpChange: (List<HelpTip>?) -> Unit = {},
    viewModel: ChecklistViewModel = viewModel(
        // Keyed by category, otherwise navigating between two checklists would reuse the first
        // one's ViewModel and show the wrong list.
        key = category.id,
        factory = ChecklistViewModel.factory(category)
    )
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()

    var showResetDialog by rememberSaveable { mutableStateOf(false) }
    val listState = rememberLazyListState()

    // Which groups are open, on a list whose groups fold. They all start closed, except on Story
    // Completion and the walkthrough, where the first unfinished stop is the one the player came
    // for. Null until the list has loaded and that is known, and saved so a rotation keeps the
    // arrangement.
    var savedOpenSections by rememberSaveable { mutableStateOf<List<String>?>(null) }
    val openSections = savedOpenSections.orEmpty()
    // That stop, until the list has been scrolled to it.
    var stopToReach by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(state.isLoading) {
        if (state.isLoading || savedOpenSections != null) return@LaunchedEffect
        val firstUnfinished = state.sections.values.firstOrNull { !it.isComplete }?.title
            ?.takeIf { (state.tenths != null || category.isWalkthrough) && focusItemId == null }
        savedOpenSections = listOfNotNull(firstUnfinished)
        // With nothing above it, the list stays at the top, where the search field is.
        stopToReach = firstUnfinished?.takeIf { it != state.visibleItems.firstOrNull()?.section }
    }

    /** The group waiting for a yes before it is ticked or unticked as a whole. */
    var sectionToTick by rememberSaveable { mutableStateOf<String?>(null) }

    // Flattened once so section headers and rows share one index space - the only way to scroll to
    // a given item without guessing how many headers sit above it.
    //
    // On a list whose groups fold, a search opens all of them: hiding a match behind a closed header
    // would look like no match at all.
    val expandedNow = when {
        !category.collapsible -> null
        state.isSearching -> state.sections.keys
        else -> openSections.toSet()
    }
    val rows = remember(state.visibleItems, expandedNow) {
        checklistRows(state.visibleItems, expandedNow)
    }

    // The search field is the first item *inside* the list, so it scrolls
    // away with the content instead of being pinned chrome. That is deliberate: a pinned header sits
    // in its own box above the list, and collapsing it hands its height back to the list, which on a
    // short list is enough to refit the content and bounce it back to the top - a loop that could
    // leave a barely-overflowing list frozen, unable to scroll at all. As list items they just
    // scroll off. The trade is that scroll-to-item has to count them, hence [leadingItemCount].
    // The search field and the divider are always present; the path switch and the wrong-version note
    // only on the lists that need them.
    // The empty-list message is excluded on purpose: it only shows when there are no rows, so the
    // focus scroll that reads this has nothing to land on then.
    val leadingItemCount = 2 + (if (state.path != null) 1 else 0) + (if (state.isInThisVersion) 0 else 1)

    // The list's note lives behind the top bar's help button rather than at the head of the list, so
    // it takes no room from the entries.
    ScreenHelpEffect(
        tips = buildList {
            state.note?.let { add(HelpTip(Icons.Outlined.Info, it)) }
            if (category.collapsible) {
                add(
                    HelpTip(
                        Icons.Outlined.DoneAll,
                        "Tap a group to open it. The button on an open group ticks the whole group."
                    )
                )
            }
        },
        onHelpChange = onHelpChange
    )

    // The other trade: a list only a little taller than the screen, like Crimson Spheres, runs
    // out of scroll before its leading items have cleared, leaving the bottom of the note stuck
    // under the progress bar. A spacer after the last row makes up that shortfall, and is zero on
    // any list long enough or short enough not to need it.
    val scrollRoom = rememberLeadingItemsScrollRoom(listState, leadingItemCount)

    var highlightedId by remember { mutableStateOf<String?>(null) }

    val keyboard = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    // Back clears this list's search before it does anything else, matching Home. Released as soon
    // as the field is empty, so back goes back to leaving the category as usual.
    DisposableEffect(state.isSearching) {
        onSearchDismissChange(
            if (state.isSearching) {
                {
                    viewModel.setQuery("")
                    focusManager.clearFocus()
                    keyboard?.hide()
                }
            } else {
                null
            }
        )
        onDispose { onSearchDismissChange(null) }
    }

    // Re-ordering shuffles every row, so the old scroll offset means nothing afterwards. Tracked
    // against the last sort actually rendered rather than keyed on state.sort alone, so this can't
    // fire on arrival and fight the focus scroll below. The stored sort is read asynchronously and
    // lands after the screen is already composed, so the first loaded value is recorded as the
    // starting point rather than mistaken for the player changing the order.
    var lastSort by remember { mutableStateOf<ChecklistSort?>(null) }
    LaunchedEffect(state.sort, state.isLoading) {
        if (state.isLoading) return@LaunchedEffect
        val previous = lastSort
        lastSort = state.sort
        if (previous != null && previous != state.sort) {
            listState.scrollToItem(0)
        }
    }

    // Waits until the stop is open, or there might not be enough rows below it to scroll that far.
    // Only once, so finishing the stop or closing it doesn't move the list.
    val stopIndex = remember(rows, stopToReach) {
        rows.indexOfFirst {
            it is ChecklistRow.Section && it.title == stopToReach && it.expanded == true
        }
    }
    LaunchedEffect(stopIndex >= 0) {
        if (stopIndex < 0) return@LaunchedEffect
        listState.scrollToItem(leadingItemCount + stopIndex)
        stopToReach = null
    }

    // Whether the link this list was opened with has been followed. Saved, so that a rotation keeps the
    // player's place, open groups and character instead of following the same link again.
    var focusApplied by rememberSaveable(focusItemId) { mutableStateOf(false) }

    // The item a link opened the list on stays in view even when found items are hidden, or the
    // link would land on nothing. An ability only one character has needs that character on screen too.
    LaunchedEffect(focusItemId) {
        if (focusItemId == null || focusApplied) return@LaunchedEffect
        viewModel.reveal(focusItemId)
        category.items.firstOrNull { it.id == focusItemId }
            ?.characters?.firstOrNull()?.let(viewModel::setCharacter)
    }

    // The same goes for a link into a closed group. Not on every load after that, so the player can
    // close it again.
    val focusSection = state.items.firstOrNull { it.id == focusItemId }?.section
    LaunchedEffect(focusItemId, focusSection) {
        if (focusSection != null && !focusApplied) {
            savedOpenSections = (savedOpenSections.orEmpty() + focusSection).distinct()
        }
    }

    // Waits until the item is actually among the rows - the reveal above lands a moment after the
    // list loads - then scrolls once. Keyed on that rather than on `rows`, and applied only once, so
    // ticking a checkbox doesn't yank the list back to the focused item.
    val focusIndex = remember(rows, focusItemId) {
        rows.indexOfFirst { it is ChecklistRow.Entry && it.item.id == focusItemId }
    }
    val focusReady = !state.isLoading && focusIndex >= 0
    LaunchedEffect(focusItemId, focusReady) {
        if (!focusReady || focusApplied) return@LaunchedEffect
        val target = focusItemId ?: return@LaunchedEffect
        focusApplied = true

        // Offset past the search field and divider that lead the list.
        listState.scrollToItem(leadingItemCount + focusIndex)
        highlightedId = target
        try {
            delay(HIGHLIGHT_DURATION_MS)
        } finally {
            highlightedId = null
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Above the progress it drives, and pinned with it: the count below is only ever this
        // character's, so the switch belongs where you can see whose count you are reading.
        state.character?.let { selected ->
            CharacterRow(
                selected = selected,
                onSelect = viewModel::setCharacter,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Progress stays pinned - it's the reason to look at the top of the screen at all, and it
        // carries the reset and the sort control. Everything below it lives in the list and scrolls.
        if (category.trackProgress) {
            ChecklistProgressHeader(
                foundCount = state.foundCount,
                totalCount = state.totalCount,
                label = state.tenths?.let { "${formatTenths(it)} complete" }
                    ?: "${state.foundCount} / ${state.totalCount} done",
                fraction = state.tenths?.let { it / 1000f }
                    ?: if (state.totalCount == 0) 0f else state.foundCount.toFloat() / state.totalCount,
                onReset = { showResetDialog = true },
                // Ride in the progress row's spare width rather than claiming a row of their own.
                action = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (state.canSort) {
                            SortSelector(
                                selected = state.sort,
                                options = ChecklistSort.entries,
                                onSelect = viewModel::setSort
                            )
                        }
                        // Like the reset button, only once something is found: until then there
                        // is nothing for it to hide.
                        if (state.foundCount > 0) {
                            HideFoundToggle(
                                hiding = state.hideFound,
                                onHidingChange = viewModel::setHideFound
                            )
                        }
                    }
                }
            )
        } else if (state.canSort) {
            // Reference-only lists have no progress row to ride in. None carry story stages today,
            // but the control shouldn't quietly vanish if one ever does.
            SortSelector(
                selected = state.sort,
                options = ChecklistSort.entries,
                onSelect = viewModel::setSort,
                modifier = Modifier.padding(start = 12.dp, top = 4.dp, bottom = 8.dp)
            )
        }
        HorizontalDivider()

        LazyColumn(state = listState) {
            // Leading items - kept in sync with [leadingItemCount] above, which the focus scroll
            // relies on to land on the right row.
            item(key = "search") {
                SearchField(
                    query = query,
                    onQueryChange = viewModel::setQuery,
                    placeholder = "Search ${category.label}"
                )
            }
            state.path?.let { path ->
                item(key = "path") { PathSelector(selected = path, onSelect = viewModel::setPath) }
            }
            if (!state.isInThisVersion) {
                item(key = "wrong_version") {
                    Text(
                        text = "The original PS2 release doesn't have this, so it isn't counted on " +
                            "Home. You can change your game version in Settings.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
            item(key = "leading_divider") { HorizontalDivider() }

            // Why the list is empty. Hidden found items get their own wording, so an empty list
            // never reads as "nothing matches" when the matches are only out of view.
            val emptyMessage = when {
                state.isLoading || state.visibleItems.isNotEmpty() -> null
                state.hiddenCount > 0 && state.isSearching ->
                    "Everything matching \"${state.query.trim()}\" is already done."
                state.hiddenCount > 0 -> "Everything in ${category.label} is done."
                state.hasNoMatches ->
                    "No entries in ${category.label} match \"${state.query.trim()}\"."
                else -> null
            }
            emptyMessage?.let { message ->
                item(key = "no_matches") {
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(rows, key = { it.key }) { row ->
                when (row) {
                    is ChecklistRow.Section -> {
                        val summary = state.sections[row.title]
                        if (row.expanded == null || summary == null) {
                            SectionHeader(row.title)
                        } else {
                            CollapsibleSectionHeader(
                                title = row.title,
                                expanded = row.expanded,
                                onToggle = {
                                    if (!state.isSearching) {
                                        savedOpenSections = if (row.expanded) {
                                            openSections - row.title
                                        } else {
                                            openSections + row.title
                                        }
                                    }
                                },
                                note = summary.note,
                                count = "${summary.foundCount} / ${summary.totalCount}"
                                    .takeIf { category.trackProgress },
                                isComplete = category.trackProgress && summary.isComplete,
                                // Not mid-search: the group on screen isn't the whole group then.
                                onTickAll = { sectionToTick = row.title }
                                    .takeIf { category.trackProgress && !state.isSearching }
                            )
                        }
                        // Closed headers sit directly on each other, so each needs its own edge.
                        if (row.expanded == false) HorizontalDivider()
                    }
                    is ChecklistRow.Entry -> {
                        val entry = row.item
                        Box(
                            modifier = Modifier.background(
                                if (entry.id == highlightedId) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    Color.Transparent
                                }
                            )
                        ) {
                            ChecklistItemRow(
                                item = entry,
                                onCheckedChange = { checked ->
                                    viewModel.setChecked(entry.id, checked)
                                },
                                trackProgress = category.trackProgress,
                                onFavoriteChange = { favorite ->
                                    viewModel.setFavorite(entry.id, favorite)
                                }
                            )
                        }
                        HorizontalDivider()
                    }
                }
            }

            if (state.hiddenCount > 0) {
                item(key = "hidden_found") {
                    HiddenFoundNote(
                        count = state.hiddenCount,
                        onShow = { viewModel.setHideFound(false) }
                    )
                }
            }

            // Must stay the last item - the room is measured on the assumption that it is.
            item(key = "scroll_room") { Spacer(Modifier.height(scrollRoom)) }
        }
    }

    sectionToTick?.let(state.sections::get)?.let { section ->
        val tick = !section.isComplete
        AlertDialog(
            onDismissRequest = { sectionToTick = null },
            title = { Text(if (tick) "Tick all of ${section.title}?" else "Untick all of ${section.title}?") },
            text = {
                val count = if (tick) section.totalCount - section.foundCount else section.foundCount
                Text(
                    "${if (tick) "Ticks" else "Unticks"} $count ${if (count == 1) "entry" else "entries"}" +
                        "${state.character?.let { " for ${it.displayName}" }.orEmpty()}."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.setSectionChecked(section.title, tick)
                        sectionToTick = null
                    }
                ) { Text(if (tick) "Tick all" else "Untick all") }
            },
            dismissButton = {
                TextButton(onClick = { sectionToTick = null }) { Text("Cancel") }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            // On a per-character list only the selected character is cleared, so the dialog names
            // them rather than letting "this list" sound like everyone's progress.
            title = {
                Text(
                    state.character
                        ?.let { "Reset ${category.label} for ${it.displayName}?" }
                        ?: "Reset ${category.label}?"
                )
            },
            text = {
                Text(
                    "The ${state.foundCount} checked ${
                        if (state.foundCount == 1) "item" else "items"
                    } ${
                        state.character?.let { "for ${it.displayName} will be unchecked. Other " +
                            "characters and your other lists are untouched. " }
                            ?: "in this list will be unchecked. Your other lists are untouched. "
                    }This can't be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.resetCategory()
                        showResetDialog = false
                    }
                ) {
                    Text("Reset", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
            }
        )
    }
}

/** Which side got the Awesome Sphere. Sits with the list because it changes what the list holds. */
@Composable
private fun PathSelector(selected: StoryPath, onSelect: (StoryPath) -> Unit) {
    Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp)) {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            StoryPath.entries.forEachIndexed { index, path ->
                SegmentedButton(
                    selected = path == selected,
                    onClick = { onSelect(path) },
                    shape = SegmentedButtonDefaults.itemShape(index, StoryPath.entries.size)
                ) {
                    Text(path.label)
                }
            }
        }
        Text(
            text = selected.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
