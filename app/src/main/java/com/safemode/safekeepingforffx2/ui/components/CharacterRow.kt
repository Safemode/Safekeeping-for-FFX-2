package com.safemode.safekeepingforffx2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.safemode.safekeepingforffx2.data.reference.Gullwing

/** Smallest height of every slot, so each one is a full-size tap target. */
private val SLOT_HEIGHT = 48.dp

/** Smallest height of a pill. It grows with the text size. */
private val PILL_HEIGHT = 32.dp

/** Outline on every pill, so a pale one (Rikku's yellow) still shows on a light theme. */
private val PILL_BORDER = 1.dp

/** A heavier outline on the selected pill, which also has a check mark. */
private val SELECTED_BORDER = 2.dp

/**
 * The characters in one row, each one tap away: a pill in their own colour with their name, and a
 * check mark on the selected one. The row scrolls on anything too narrow for it.
 */
@Composable
fun CharacterRow(
    selected: Gullwing,
    onSelect: (Gullwing) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp)
            .selectableGroup(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Gullwing.entries.forEach { character ->
            val isSelected = character == selected
            Box(
                modifier = Modifier
                    .heightIn(min = SLOT_HEIGHT)
                    .selectable(
                        selected = isSelected,
                        onClick = { onSelect(character) },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                CharacterPill(character, isSelected)
            }
        }
    }
}

@Composable
private fun CharacterPill(character: Gullwing, isSelected: Boolean) {
    val color = character.badgeColor()
    val contentColor = contentColorOn(color)
    val borderWidth = if (isSelected) SELECTED_BORDER else PILL_BORDER
    val borderColor =
        if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outline
    Row(
        modifier = Modifier
            .heightIn(min = PILL_HEIGHT)
            .background(color, CircleShape)
            .border(borderWidth, borderColor, CircleShape)
            .padding(horizontal = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isSelected) {
            // The row already announces itself as selected.
            Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(16.dp)
            )
        }
        Text(
            text = character.displayName,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = contentColor,
            maxLines = 1
        )
    }
}

/**
 * Text that reads on a character's colour. These sit on the character's own fixed colour rather than
 * a themed surface, so the choice follows that colour, not the theme: dark on the light ones
 * (Yuna, Rikku), white on the rest.
 */
private fun contentColorOn(background: Color): Color =
    if (background.luminance() > 0.4f) Color.Black.copy(alpha = 0.87f) else Color.White

/** Fixed rather than themed: the colour stands for the character, whatever the theme is doing. */
private fun Gullwing.badgeColor(): Color = when (this) {
    Gullwing.YUNA -> Color(0xFFF3A6C4)
    Gullwing.RIKKU -> Color(0xFFF5D25D)
    Gullwing.PAINE -> Color(0xFF6B3FA0)
}
