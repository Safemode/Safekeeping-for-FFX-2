package com.safemode.safekeepingforffx2.ui.screens.mix

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.safemode.safekeepingforffx2.data.reference.MixCombination
import com.safemode.safekeepingforffx2.data.reference.MixIngredient
import com.safemode.safekeepingforffx2.data.reference.MixResult
import com.safemode.safekeepingforffx2.data.reference.MixTable
import com.safemode.safekeepingforffx2.ui.components.HelpTip
import com.safemode.safekeepingforffx2.ui.components.ScreenHelpEffect
import com.safemode.safekeepingforffx2.ui.components.SearchField

/**
 * Wide enough to set the two item slots side by side, as on a phone held sideways. Below it they
 * stack, which is what a phone held upright has room for.
 */
private val SIDE_BY_SIDE_MIN_WIDTH = 600.dp

/** The picker's header and search field with a few rows under them. */
private val MIN_PICKER_HEIGHT_ABOVE_KEYBOARD = 240.dp

/** What the open picker is choosing. */
private sealed interface PickTarget {
    /** An item for one of the two slots. */
    data class Slot(val slot: MixSlot) : PickTarget

    /** A result to look up in reverse. */
    data object Result : PickTarget

    /** Which of a combination's partners to pair with its shared item, named by the combination's id. */
    data class Partner(val combinationId: String) : PickTarget
}

/** Keeps the open picker across a rotation. */
private val PickTargetSaver = Saver<PickTarget?, String>(
    save = { target ->
        when (target) {
            null -> null
            is PickTarget.Slot -> "slot:${target.slot.name}"
            PickTarget.Result -> "result"
            is PickTarget.Partner -> "partner:${target.combinationId}"
        }
    },
    restore = { saved ->
        val kind = saved.substringBefore(':')
        val arg = saved.substringAfter(':', "")
        when (kind) {
            "slot" -> MixSlot.entries.firstOrNull { it.name == arg }?.let(PickTarget::Slot)
            "result" -> PickTarget.Result
            "partner" -> arg.takeIf { it.isNotEmpty() }?.let(PickTarget::Partner)
            else -> null
        }
    }
)

/**
 * The Alchemist's Mix, asked either way round: pick two items to see what they make, or pick a result
 * to see every pair that makes it. Purely informational - nothing here is checkable or counted, so
 * the screen has no progress header and no reset.
 */
@Composable
fun MixCalculatorScreen(
    modifier: Modifier = Modifier,
    /**
     * Claims the back press while a picker is open, so back closes the picker rather than leaving the
     * calculator. Handled by the app scaffold, whose own handler would pre-empt one registered here.
     */
    onBackHandlerChange: ((() -> Unit)?) -> Unit = {},
    /** Offers this screen's tips to the top bar's help button. */
    onHelpChange: (List<HelpTip>?) -> Unit = {},
    viewModel: MixViewModel = viewModel(factory = MixViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var picking by rememberSaveable(stateSaver = PickTargetSaver) { mutableStateOf<PickTarget?>(null) }

    val pickerOpen = picking != null
    DisposableEffect(pickerOpen) {
        onBackHandlerChange(if (pickerOpen) ({ picking = null }) else null)
        onDispose { onBackHandlerChange(null) }
    }

    ScreenHelpEffect(
        tips = listOf(
            HelpTip(
                Icons.Outlined.Info,
                "For the Alchemist's Mix command. The stronger of the two items decides what you get. When " +
                    "they are equally strong, the one you pick first does, so the order can matter."
            )
        ),
        onHelpChange = onHelpChange
    )

    // The picker takes the whole screen rather than a dialog, so a long list has room on a phone held
    // sideways and with the keyboard up, where a dialog left space for only a few rows.
    when (val target = picking) {
        is PickTarget.Slot -> {
            ItemPicker(
                target = target,
                title = if (target.slot == MixSlot.FIRST) "Choose the first item" else "Choose the second item",
                placeholder = "Search items",
                entries = MixTable.ingredients,
                label = { it.name },
                key = { it.id },
                onPick = { ingredient ->
                    viewModel.choose(target.slot, ingredient)
                    picking = null
                },
                onClose = { picking = null },
                modifier = modifier
            )
            return
        }

        PickTarget.Result -> {
            ItemPicker(
                target = target,
                title = "Choose a result",
                placeholder = "Search results",
                entries = MixTable.results,
                label = { it.label },
                key = { it.name },
                onPick = { result ->
                    viewModel.browse(result)
                    picking = null
                },
                onClose = { picking = null },
                modifier = modifier
            )
            return
        }

        is PickTarget.Partner -> {
            // Looked up rather than held, so it follows the lookup it came from. One that has since
            // changed simply closes the picker.
            val combination = state.combinations.firstOrNull { it.id == target.combinationId }
            if (combination != null) {
                ItemPicker(
                    target = target,
                    title = "Mix ${combination.anchor.name} with",
                    placeholder = "Search items",
                    entries = combination.partners,
                    label = { it.name },
                    key = { it.id },
                    onPick = { partner ->
                        viewModel.useCombination(combination.anchor, partner)
                        picking = null
                    },
                    onClose = { picking = null },
                    modifier = modifier
                )
                return
            }
        }

        null -> Unit
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ModeSwitch(selected = state.mode, onSelect = viewModel::setMode)

        when (state.mode) {
            MixMode.COMBINE -> CombinePane(
                state = state,
                onPickSlot = { picking = PickTarget.Slot(it) },
                onSwap = viewModel::swap,
                onClear = viewModel::clear,
                onFindOtherWays = { result ->
                    viewModel.browse(result)
                    viewModel.setMode(MixMode.FIND_RECIPE)
                }
            )

            MixMode.FIND_RECIPE -> FindRecipePane(
                state = state,
                onPickResult = { picking = PickTarget.Result },
                onClear = viewModel::stopBrowsing,
                onUseCombination = { combination ->
                    // A single partner leaves nothing to choose, so it goes straight in.
                    val only = combination.partners.singleOrNull()
                    if (only != null) {
                        viewModel.useCombination(combination.anchor, only)
                    } else {
                        picking = PickTarget.Partner(combination.id)
                    }
                }
            )
        }
    }
}

/** The two questions as one control, so it is plain which one the screen is answering. */
@Composable
private fun ModeSwitch(selected: MixMode, onSelect: (MixMode) -> Unit) {
    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        MixMode.entries.forEachIndexed { index, mode ->
            SegmentedButton(
                selected = mode == selected,
                onClick = { onSelect(mode) },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = MixMode.entries.size)
            ) {
                Text(mode.label)
            }
        }
    }
}

/** Two items in, one result out. */
@Composable
private fun CombinePane(
    state: MixUiState,
    onPickSlot: (MixSlot) -> Unit,
    onSwap: () -> Unit,
    onClear: () -> Unit,
    onFindOtherWays: (MixResult) -> Unit
) {
    // Side by side when there is the width for it, so on a phone held sideways the result card is
    // still on screen without scrolling.
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val first = @Composable { slotModifier: Modifier ->
            IngredientSlot(
                label = "First item",
                ingredient = state.first,
                onClick = { onPickSlot(MixSlot.FIRST) },
                modifier = slotModifier
            )
        }
        val second = @Composable { slotModifier: Modifier ->
            IngredientSlot(
                label = "Second item",
                ingredient = state.second,
                onClick = { onPickSlot(MixSlot.SECOND) },
                modifier = slotModifier
            )
        }
        if (maxWidth >= SIDE_BY_SIDE_MIN_WIDTH) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                first(Modifier.weight(1f))
                second(Modifier.weight(1f))
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                first(Modifier.fillMaxWidth())
                second(Modifier.fillMaxWidth())
            }
        }
    }

    ResultCard(state = state, onFindOtherWays = onFindOtherWays)

    if (state.first != null || state.second != null) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            if (state.first != state.second) {
                TextButton(onClick = onSwap) { Text("Swap") }
            }
            TextButton(onClick = onClear) { Text("Clear") }
        }
    }
}

/** One result in, every pair that makes it out. */
@Composable
private fun FindRecipePane(
    state: MixUiState,
    onPickResult: () -> Unit,
    onClear: () -> Unit,
    onUseCombination: (MixCombination) -> Unit
) {
    val browsed = state.browsedResult
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClickLabel = "Choose a result", onClick = onPickResult),
        colors = CardDefaults.cardColors(
            containerColor = if (browsed != null) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Result",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (browsed != null) {
                Text(
                    text = browsed.label,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = browsed.effect,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            } else {
                Text(
                    text = "Tap to choose",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }

    if (browsed == null) {
        Text(
            text = "Choose a result to see every pair of items that makes it.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        return
    }

    CombinationsSection(
        result = browsed,
        combinations = state.combinations,
        onUseCombination = onUseCombination,
        onClear = onClear
    )
}

@Composable
private fun IngredientSlot(
    label: String,
    ingredient: MixIngredient?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.clickable(onClickLabel = "Choose the ${label.lowercase()}", onClick = onClick)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = ingredient?.name ?: "Tap to choose",
                style = MaterialTheme.typography.titleMedium,
                color = if (ingredient == null) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun ResultCard(
    state: MixUiState,
    onFindOtherWays: (MixResult) -> Unit,
    modifier: Modifier = Modifier
) {
    val result = state.result

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (result != null) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Result",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            when {
                result != null -> {
                    Text(
                        text = result.label,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        text = result.effect,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    // Only shown when it is true, so the usual pair stays free of the warning.
                    state.swappedResult?.let { swapped ->
                        Text(
                            text = "Order matters: with ${state.second?.name} first, you get ${swapped.label}.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                    // The way across to the other question, already answered for this result. Pulled
                    // left by the button's own inset so its label lines up with the text above.
                    TextButton(
                        onClick = { onFindOtherWays(result) },
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .offset(x = (-12).dp)
                    ) {
                        Text("Other ways to make ${result.label}")
                    }
                }

                else -> Text(
                    text = "Choose two items to see what they make.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

/**
 * The reverse lookup: every way to make one result. Rendered as plain rows inside the screen's
 * existing scroll rather than a nested lazy list, which would fight it for scroll gestures. Each row
 * loads into Combine, asking which partner first when the row offers more than one.
 */
@Composable
private fun CombinationsSection(
    result: MixResult,
    combinations: List<MixCombination>,
    onUseCombination: (MixCombination) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Ways to make ${result.label}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onClear) { Text("Clear") }
        }

        Text(
            text = "Tap a combination to load it into Combine.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp, bottom = 8.dp)
        )

        combinations.forEach { combination ->
            HorizontalDivider()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        role = Role.Button,
                        onClickLabel = "Load ${combination.anchor.name} into Combine",
                        onClick = { onUseCombination(combination) }
                    )
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = combination.anchor.name + if (combination.anchorFirst) " (pick first)" else "",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "+ ${combination.partners.joinToString(", ") { it.name }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

/**
 * A searchable list that fills the screen while it is open. [target] keys the search text, so each
 * picker opens empty while a rotation keeps what was typed.
 */
@Composable
private fun <T> ItemPicker(
    target: PickTarget,
    title: String,
    placeholder: String,
    entries: List<T>,
    label: (T) -> String,
    key: (T) -> String,
    onPick: (T) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var query by rememberSaveable(target) { mutableStateOf("") }
    val matches = remember(query, entries) {
        val needle = query.trim()
        if (needle.isEmpty()) {
            entries
        } else {
            entries.filter { label(it).contains(needle, ignoreCase = true) }
        }
    }

    // The scaffold already pads for the navigation bar, so only the keyboard's height above it counts.
    val keyboard = WindowInsets.ime.exclude(WindowInsets.systemBars)
    val density = LocalDensity.current
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val keyboardHeight = with(density) { keyboard.getBottom(density).toDp() }
        // Making room for the keyboard keeps the last matches above it, which is worth it only
        // while the search field and some rows still fit there. A phone held sideways has no such
        // room: there the window slides up to keep the field in view instead, the way it does for
        // any text field.
        val roomAboveKeyboard = maxHeight - keyboardHeight >= MIN_PICKER_HEIGHT_ABOVE_KEYBOARD
        Column(
            modifier = Modifier
                .fillMaxSize()
                .then(if (roomAboveKeyboard) Modifier.windowInsetsPadding(keyboard) else Modifier)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 4.dp, top = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onClose) {
                    Icon(
                        Icons.Filled.Close,
                        contentDescription = "Close without choosing",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            SearchField(
                query = query,
                onQueryChange = { query = it },
                placeholder = placeholder
            )
            HorizontalDivider()

            if (matches.isEmpty()) {
                Text(
                    text = "Nothing matches \"${query.trim()}\".",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(matches, key = { key(it) }) { entry ->
                        Text(
                            text = label(entry),
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(role = Role.Button) { onPick(entry) }
                                .padding(horizontal = 16.dp, vertical = 14.dp)
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
