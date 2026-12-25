package com.safemode.safekeepingforffx2.data.reference

/**
 * Why an item needs attention.
 *
 * - [Missable] is about time: once the chapter or scene has passed, it is gone for this playthrough.
 * - [PathOnly] is about a choice: it only exists if the Awesome Sphere went to that side at the start
 *   of Chapter 2, so no single playthrough can have everything. New Game Plus is how to get the rest.
 */
sealed class Caution {

    data object Missable : Caution()

    data class PathOnly(val path: StoryPath) : Caution()

    val label: String
        get() = when (this) {
            Missable -> "Missable"
            is PathOnly -> path.label + " only"
        }
}
