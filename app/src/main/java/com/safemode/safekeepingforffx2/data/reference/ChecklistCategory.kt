package com.safemode.safekeepingforffx2.data.reference

/**
 * One trackable list - Story Completion, Garment Grids, Crimson Spheres.
 *
 * [id] is written to the progress table as `categoryId` and must never change once shipped.
 * [note] is optional advice, for categories where *when* you collect things matters as much as
 * where. It is one of the list's tips behind the help button in the top bar.
 */
data class ChecklistCategory(
    val id: String,
    val label: String,
    val items: List<ReferenceItem>,
    val note: String? = null,
    /**
     * False for pure reference lists that aren't a to-do: no checkboxes, no progress bar, no
     * reset, and they stay off the Home screen summary because "0 of 68" would be meaningless.
     */
    val trackProgress: Boolean = true,
    /**
     * False to keep a fully tracked list off the Home screen summary. The list still has
     * checkboxes, a progress bar on its own screen, and a reset - it just isn't one of the
     * headline collections Home reports on.
     */
    val showOnHome: Boolean = true,
    /**
     * False for a list nobody needs to finish, like the campaign replies, where a fraction of the
     * entries is enough. Its drawer group leaves it out of the count, which could never fill up
     * otherwise.
     */
    val countInDrawer: Boolean = true,
    /**
     * An item that stands for "everything else in this list", like the platinum trophy. It ticks
     * itself when the last of the others is ticked, and unticks when one of them is unticked.
     */
    val completionItemId: String? = null,
    /**
     * True for a list every character works through on their own, like the dressphere abilities: the
     * screen gets a character picker and each character's ticks are stored apart. Stars stay shared,
     * since a favorite marks the entry rather than one character's progress on it.
     */
    val perCharacter: Boolean = false,
    /**
     * True for a list that only exists in the International version and the HD Remaster. On the
     * original release it drops off the Home summary, card and totals both, but keeps its place in
     * the drawer.
     */
    val requiresInternational: Boolean = false,
    /**
     * True for a list long enough that its groups start folded, each header showing how much of the
     * group is done. A search, or a link to one entry, opens whatever it needs to.
     */
    val collapsible: Boolean = false,
    /**
     * True for the walkthrough. Its steps point at things the other lists already track, so it opens
     * at the first unfinished stop, stays off the Missables Timeline and comes last in a search.
     */
    val isWalkthrough: Boolean = false,
    /** A line of its own under some group headers, keyed by [ReferenceItem.section]. */
    val sectionNotes: Map<String, String> = emptyMap()
) {
    /** Whether this list has anything to collect on [version]. See [requiresInternational]. */
    fun isAvailableOn(version: GameVersion): Boolean =
        !requiresInternational || version.hasInternationalContent

    /**
     * This list as it stands in [playthrough], without the entries that game doesn't have. Everything
     * that counts or shows a list goes through here, so the totals agree wherever they appear.
     *
     * A list that is International through and through keeps its entries: its screen can still be
     * opened from the drawer, and says why it isn't counted.
     */
    fun forPlaythrough(playthrough: Playthrough): ChecklistCategory {
        val present = items.filter { it.existsIn(playthrough) }
        return if (present.size == items.size) this else copy(items = present)
    }

    /**
     * Where [character]'s ticks for this list are stored. A list that isn't [perCharacter] keeps its
     * progress under [id] and ignores the character.
     *
     * Per-character progress is a suffixed key rather than a column of its own, so the progress
     * table, backups and "reset all" handle it with no changes at all.
     */
    fun progressKey(character: Gullwing?): String =
        if (perCharacter && character != null) "${id}_${character.name.lowercase()}" else id

    /** What [character] has to do in this list. Everything, unless it is [perCharacter]. */
    fun itemsFor(character: Gullwing?): List<ReferenceItem> =
        if (perCharacter && character != null) items.filter { it.appliesTo(character) } else items

    /** Each key this list's progress is stored under, with the entries it covers. */
    val progressParts: List<Pair<String, List<ReferenceItem>>>
        get() = if (perCharacter) {
            Gullwing.entries.map { progressKey(it) to itemsFor(it) }
        } else {
            listOf(id to items)
        }

    /** How many ticks finish the list, counting each character's copy of a shared entry. */
    val totalCount: Int get() = progressParts.sumOf { (_, part) -> part.size }

    /**
     * The items ticked under every key they belong to, given ticks grouped by key. For a
     * per-character list that means learned by everyone who can; for any other list it is just its
     * ticks.
     */
    fun checkedEverywhere(checkedByKey: Map<String, Set<String>>): Set<String> {
        val parts = progressParts.map { (key, part) ->
            part.mapTo(HashSet()) { it.id } to checkedByKey[key].orEmpty()
        }
        return items.mapNotNullTo(LinkedHashSet()) { item ->
            item.id.takeIf { id -> parts.all { (ids, checked) -> id !in ids || id in checked } }
        }
    }

    /** True when the entries add up to a percentage, which only Story Completion's do. */
    val hasPercentage: Boolean get() = items.any { it.tenths > 0 }

    /**
     * Whether this list can also be shown in story order. Every item has to carry a stage or the
     * ordering would silently strand the ones that don't, so it is all or nothing. A list already
     * grouped by stage has nothing to gain from it.
     */
    val hasStoryOrder: Boolean = items.isNotEmpty() &&
        items.all { it.storyStage != null } &&
        items.any { it.section != it.storyStage?.label }

    /**
     * What [completionItemId] should be set to now that [changedItemId] has been ticked or unticked,
     * given [checkedIds] - everything ticked *after* that change. Null means leave it as it is.
     *
     * Ticking or unticking the completion item by hand is never overridden: it only follows the
     * others when one of the others moves. Only an untick can clear it, so a completion item ticked
     * by hand on a partial list isn't wiped by the next thing you tick.
     */
    fun completionUpdate(checkedIds: Set<String>, changedItemId: String): Boolean? {
        val completionId = completionItemId ?: return null
        if (changedItemId == completionId) return null

        val othersDone = items.all { it.id == completionId || it.id in checkedIds }
        val completionChecked = completionId in checkedIds
        val wasUntick = changedItemId !in checkedIds

        return when {
            othersDone && !completionChecked -> true
            !othersDone && completionChecked && wasUntick -> false
            else -> null
        }
    }
}
