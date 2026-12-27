package com.safemode.safekeepingforffx2.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Badge
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.safemode.safekeepingforffx2.data.reference.Caution
import com.safemode.safekeepingforffx2.domain.ChecklistItem

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChecklistItemRow(
    item: ChecklistItem,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    trackProgress: Boolean = true,
    /**
     * Where a reference row leads, for the lists that have somewhere to send you. Null leaves the
     * row inert, which is still the normal case.
     */
    onClick: (() -> Unit)? = null,
    /** Spoken after the title when [onClick] is set, so the destination isn't a surprise. */
    onClickLabel: String? = null,
    /**
     * Toggles the star. Null leaves the row without one - the reserved width goes away with it, so a
     * list that doesn't favorite reads exactly as it did before.
     */
    onFavoriteChange: ((Boolean) -> Unit)? = null,
    /**
     * Ticks the item from a screen that gathers items from other lists, where a tap on the row opens
     * the item rather than ticking it. Shows a checkbox of its own with its own touch target, so the
     * two taps can't be confused. Ignored where [trackProgress] already makes the whole row tick.
     */
    onTickInPlace: ((Boolean) -> Unit)? = null,
    /**
     * Which list this row came from, for the screens that mix several. Styled apart from the item's
     * own [ChecklistItem.tag] so "Item List" and "Restorative" don't read as the same kind of fact.
     * Null wherever a header already says it.
     */
    sourceLabel: String? = null
) {
    val interaction = when {
        // The whole row toggles, not just the checkbox - a wall of tiny tap targets is the
        // main usability failure mode for lists this long.
        trackProgress -> Modifier.toggleable(
            value = item.isChecked,
            role = Role.Checkbox,
            onValueChange = onCheckedChange
        )

        onClick != null -> Modifier.clickable(
            role = Role.Button,
            onClickLabel = onClickLabel,
            onClick = onClick
        )

        // Reference-only lists with nowhere to go take no clicks at all rather than looking
        // interactive and doing nothing.
        else -> Modifier
    }

    // A checkbox that takes its own taps brings 48dp of touch target, so the row gives back its start
    // inset to keep the box and the title where a list row has them.
    val tickInPlace = !trackProgress && onTickInPlace != null
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(interaction)
            // The star brings its own 48dp of padding, so the row gives back its end inset rather
            // than pushing the icon a thumb's width in from the edge.
            .padding(
                start = if (tickInPlace) 4.dp else 16.dp,
                end = if (onFavoriteChange != null) 4.dp else 16.dp,
                top = 12.dp,
                bottom = 12.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (trackProgress) {
            Checkbox(checked = item.isChecked, onCheckedChange = null)
        } else if (onTickInPlace != null) {
            Checkbox(
                checked = item.isChecked,
                onCheckedChange = onTickInPlace,
                modifier = Modifier.semantics { contentDescription = "Done: ${item.title}" }
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(
                    start = when {
                        trackProgress -> 16.dp
                        tickInPlace -> 4.dp
                        else -> 0.dp
                    }
                )
        ) {
            // Flows rather than a plain Row: a title can carry a tag, a list name and a warning at
            // once, and wrapping beats clipping the warning.
            FlowRow(itemVerticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    textDecoration = if (item.isChecked) TextDecoration.LineThrough else null
                )
                sourceLabel?.let {
                    // Quieter than the item's own tag on purpose: it says where the row is filed,
                    // not what it is, and every row on the screen carries one.
                    Badge(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(it)
                    }
                }
                item.group?.let {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(it)
                    }
                }
                item.tag?.let {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(it)
                    }
                }
                item.caution?.let { CautionBadge(it) }
            }
            // Reference lists such as the item list have no place to go and nothing to find, so
            // their rows leave these blank rather than rendering an empty line.
            if (item.location.isNotBlank()) {
                Text(
                    text = item.location,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            if (item.detail.isNotBlank()) {
                Text(
                    text = item.detail,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        // Outside the text column so it pins to the row's end and lines up all the way down the
        // list, whatever height the row above it happened to be.
        if (onFavoriteChange != null) {
            FavoriteStar(
                isFavorite = item.isFavorite,
                onFavoriteChange = onFavoriteChange,
                itemName = item.title
            )
        }
    }
}

/**
 * Red for gone-forever, a calmer colour for something the other choice would have given you. Using one
 * for both would say a New Yevon grid is lost, when another playthrough picks it up.
 */
@Composable
private fun CautionBadge(caution: Caution) {
    val container = when (caution) {
        Caution.Missable -> MaterialTheme.colorScheme.error
        is Caution.PathOnly -> MaterialTheme.colorScheme.tertiary
    }
    val content = when (caution) {
        Caution.Missable -> MaterialTheme.colorScheme.onError
        is Caution.PathOnly -> MaterialTheme.colorScheme.onTertiary
    }
    Badge(
        containerColor = container,
        contentColor = content,
        modifier = Modifier.padding(start = 8.dp)
    ) {
        Text(caution.label)
    }
}
