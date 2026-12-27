package com.safemode.safekeepingforffx2.domain

import com.safemode.safekeepingforffx2.data.reference.Caution
import com.safemode.safekeepingforffx2.data.reference.ReferenceItem
import com.safemode.safekeepingforffx2.data.reference.StoryStage

/**
 * Static reference data merged with the player's progress - what the UI actually renders.
 */
data class ChecklistItem(
    val id: String,
    val title: String,
    val location: String,
    val detail: String,
    val caution: Caution?,
    val isChecked: Boolean,
    /** Starred, so it also appears in Favorites. Independent of [isChecked]. */
    val isFavorite: Boolean = false,
    val section: String? = null,
    /**
     * The group the item came from, shown as a badge where no header above the row says it. Null
     * inside the item's own list.
     */
    val group: String? = null,
    val tag: String? = null,
    /** Earliest point in the story this is reachable, when the category tracks that. */
    val storyStage: StoryStage? = null,
    /** What it adds to Story Completion, in tenths of a percent. */
    val tenths: Int = 0
)

fun ReferenceItem.toChecklistItem(isChecked: Boolean) = ChecklistItem(
    id = id,
    title = title,
    location = location,
    detail = detail,
    caution = caution,
    isChecked = isChecked,
    section = section,
    tag = tag,
    storyStage = storyStage,
    tenths = tenths
)

/**
 * An entry as it looks outside its own list, on a screen that gathers from several. The list's name is
 * the header there, so the group it came from rides along as a badge: "Cure" alone could be from any of
 * four dresspheres. A list grouped by story stage gives just the chapter, since a stage's full name is
 * too long for a badge and the location says the rest.
 */
fun ReferenceItem.asListedItem(isChecked: Boolean): ChecklistItem =
    toChecklistItem(isChecked).copy(
        section = null,
        group = if (storyStage != null && section == storyStage.label) "Chapter ${storyStage.chapter}" else section
    )
