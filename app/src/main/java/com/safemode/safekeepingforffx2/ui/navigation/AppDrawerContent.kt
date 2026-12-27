package com.safemode.safekeepingforffx2.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.safemode.safekeepingforffx2.domain.ProgressCount

@Composable
fun AppDrawerContent(
    currentRoute: String?,
    onDestinationClick: (Ffx2Destination) -> Unit,
    /** Found and total per group id. A group missing from the map shows no count. */
    groupProgress: Map<String, ProgressCount>,
    /** The ids of the groups that are open. Every other group is collapsed. */
    expandedGroups: Set<String>,
    onToggleGroup: (groupId: String) -> Unit,
    /** Opens the feedback options. Not a screen, so it never shows as selected. */
    onFeedbackClick: () -> Unit
) {
    // Checklist routes are registered with a `?focusId=` pattern, so compare only the part before
    // it. Matching the raw route left every checklist screen unhighlighted in the drawer.
    val currentBase = currentRoute?.substringBefore('?')

    ModalDrawerSheet {
        Text(
            text = "Safekeeping for FFX-2",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 28.dp, vertical = 24.dp)
        )
        HorizontalDivider()

        // Takes the available space and scrolls when the screen is too short to show every
        // destination, so nothing is clipped on low-resolution devices. On tall screens the
        // weight still pushes Settings to the bottom, matching the previous layout.
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            drawerLayout.forEach { entry ->
                when (entry) {
                    is DrawerEntry.Single ->
                        DrawerItem(entry.destination, currentBase, onDestinationClick)

                    is DrawerEntry.Group -> DrawerGroup(
                        group = entry,
                        expanded = entry.id in expandedGroups,
                        progress = groupProgress[entry.id]?.takeIf { entry.showProgress },
                        currentBase = currentBase,
                        onToggle = { onToggleGroup(entry.id) },
                        onDestinationClick = onDestinationClick
                    )
                }
            }
        }

        HorizontalDivider()
        DrawerRow(
            label = "Feedback",
            icon = Icons.Filled.Feedback,
            selected = false,
            onClick = onFeedbackClick
        )
        DrawerItem(settingsDestination, currentBase, onDestinationClick)
        Spacer(modifier = Modifier.height(8.dp))
    }
}

/**
 * A collapsible header and the screens under it. The header toggles rather than navigating, since a
 * group is not a screen of its own.
 */
@Composable
private fun DrawerGroup(
    group: DrawerEntry.Group,
    expanded: Boolean,
    progress: ProgressCount?,
    currentBase: String?,
    onToggle: () -> Unit,
    onDestinationClick: (Ffx2Destination) -> Unit
) {
    val containsCurrent = group.destinations.any { it.route == currentBase }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "drawerGroupChevron"
    )

    DrawerRow(
        label = group.label,
        icon = group.icon,
        badge = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                progress?.let {
                    Text(
                        text = "${it.found} / ${it.total}",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                Icon(
                    imageVector = Icons.Filled.ExpandMore,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .rotate(chevronRotation)
                )
            }
        },
        // A collapsed group carries the highlight for the screen inside it, so the drawer always
        // shows where you are without having to open anything. Once open, the screen's own row does.
        selected = containsCurrent && !expanded,
        onClick = onToggle,
        modifier = Modifier.semantics { stateDescription = if (expanded) "Expanded" else "Collapsed" }
    )

    AnimatedVisibility(
        visible = expanded,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut()
    ) {
        Column {
            group.destinations.forEach { destination ->
                // Indented so the rows read as belonging to the header above them.
                DrawerItem(destination, currentBase, onDestinationClick, indent = 16.dp)
            }
        }
    }
}

@Composable
private fun DrawerItem(
    destination: Ffx2Destination,
    currentBase: String?,
    onClick: (Ffx2Destination) -> Unit,
    indent: Dp = 0.dp
) {
    DrawerRow(
        label = destination.label,
        icon = destination.icon,
        selected = destination.route == currentBase,
        onClick = { onClick(destination) },
        indent = indent
    )
}

/**
 * One tappable line of the drawer. A label that wraps, as the longer ones do at a large text size, gets
 * a taller row instead of losing its second line.
 */
@Composable
private fun DrawerRow(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    indent: Dp = 0.dp,
    badge: (@Composable () -> Unit)? = null
) {
    var wraps by remember { mutableStateOf(false) }
    NavigationDrawerItem(
        label = {
            Text(
                text = label,
                onTextLayout = { wraps = it.lineCount > 1 },
                modifier = Modifier.padding(vertical = if (wraps) 6.dp else 0.dp)
            )
        },
        icon = { Icon(icon, contentDescription = null) },
        badge = badge,
        selected = selected,
        onClick = onClick,
        modifier = Modifier
            .drawerRow(indent, wraps)
            .then(modifier)
    )
}

/** Height of the highlight pill. Slimmer than the stock 56dp, but still a full 48dp touch target. */
private val DrawerPillHeight = 48.dp

/** The stock row height, kept so the list's spacing is unchanged by the slimmer pill. */
private val DrawerRowHeight = 56.dp

/**
 * Lays out one drawer row: inset from the sheet's edges like the stock item, pushed in by [indent]
 * for rows inside a group, and drawn [DrawerPillHeight] tall centred in a [DrawerRowHeight] slot -
 * the highlight is the item's own background, so shrinking the item is what slims the highlight.
 * With [wraps] set the row is as tall as its label needs instead.
 */
private fun Modifier.drawerRow(indent: Dp, wraps: Boolean): Modifier =
    padding(NavigationDrawerItemDefaults.ItemPadding)
        .padding(start = indent)
        .padding(vertical = (DrawerRowHeight - DrawerPillHeight) / 2)
        .then(if (wraps) Modifier.heightIn(min = DrawerPillHeight) else Modifier.height(DrawerPillHeight))
