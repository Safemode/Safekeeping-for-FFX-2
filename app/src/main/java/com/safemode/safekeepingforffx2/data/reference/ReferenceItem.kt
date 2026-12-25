package com.safemode.safekeepingforffx2.data.reference

/**
 * Static description of one trackable thing in the game. Shared by every category.
 *
 * [id] is the storage contract: it is what gets written to the progress table. Never renumber or
 * rename an existing id, or players silently lose their checkmarks on update.
 */
data class ReferenceItem(
    val id: String,
    val title: String,
    val location: String,
    val detail: String,
    /** Null when the item can be picked up whenever you reach it. */
    val caution: Caution? = null,
    /** Optional grouping header, e.g. "Gunner's Gauntlet". Null means the list is flat. */
    val section: String? = null,
    /** Optional neutral label shown beside the title, e.g. "+0.2%". */
    val tag: String? = null,
    /**
     * Earliest point in the story this becomes reachable. Set it on every item in a category to
     * offer that list in story order as well as in its groups; leave it null and the category has
     * only its groups. See [ChecklistCategory.hasStoryOrder].
     */
    val storyStage: StoryStage? = null,
    /** True for something the International version added. See [GameVersion]. */
    val requiresInternational: Boolean = false,
    /** Set when the entry only exists on one side of the Awesome Sphere choice. */
    val path: StoryPath? = null,
    /**
     * What the entry adds to Story Completion, in tenths of a percent, so 0.2% is 2. Whole numbers
     * because five hundred additions of 0.2 don't come to 100 in floating point.
     */
    val tenths: Int = 0,
    /**
     * Who the entry applies to, for a [ChecklistCategory.perCharacter] list. Null means everyone.
     * Only Yuna can wear Floral Fallal, for example, so nobody else has its abilities to learn.
     */
    val characters: Set<Gullwing>? = null
) {
    /** Whether this entry exists at all in [playthrough]. */
    fun existsIn(playthrough: Playthrough): Boolean =
        (!requiresInternational || playthrough.version.hasInternationalContent) &&
            (path == null || path == playthrough.path)

    fun appliesTo(character: Gullwing): Boolean = characters == null || character in characters
}
