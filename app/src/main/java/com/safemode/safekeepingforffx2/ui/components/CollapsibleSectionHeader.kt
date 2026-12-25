package com.safemode.safekeepingforffx2.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.outlined.DoneAll
import androidx.compose.material.icons.outlined.RemoveDone
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp

/**
 * [SectionHeader] for a list whose groups fold away. Tapping it opens or closes the group; while it
 * is open and [onTickAll] is given, a button ticks or unticks the whole group.
 */
@Composable
fun CollapsibleSectionHeader(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    /** A quieter second line, such as how many kills a family takes. */
    note: String? = null,
    /** How much of the group is done, e.g. "3 / 12". Null on a list with nothing to tick. */
    count: String? = null,
    isComplete: Boolean = false,
    onTickAll: (() -> Unit)? = null
) {
    val chevron by animateFloatAsState(if (expanded) 180f else 0f, label = "sectionChevron")
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .clickable(
                    role = Role.Button,
                    onClickLabel = if (expanded) "Collapse" else "Expand",
                    onClick = onToggle
                )
                .semantics { stateDescription = if (expanded) "Expanded" else "Collapsed" }
                .heightIn(min = 48.dp)
                .padding(start = 16.dp, end = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 8.dp)
            ) {
                Text(text = title, style = MaterialTheme.typography.titleSmall)
                note?.let { Text(text = it, style = MaterialTheme.typography.bodySmall) }
            }
            if (expanded && onTickAll != null) {
                IconButton(onClick = onTickAll) {
                    Icon(
                        imageVector = if (isComplete) Icons.Outlined.RemoveDone else Icons.Outlined.DoneAll,
                        contentDescription = if (isComplete) "Untick all of $title" else "Tick all of $title",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            if (isComplete) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Complete",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .size(18.dp)
                )
            }
            count?.let { Text(text = it, style = MaterialTheme.typography.titleSmall) }
            Icon(
                imageVector = Icons.Filled.ExpandMore,
                contentDescription = null,
                modifier = Modifier
                    .padding(start = 4.dp)
                    .rotate(chevron)
            )
        }
    }
}
