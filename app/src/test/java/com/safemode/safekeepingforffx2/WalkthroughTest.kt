package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Caution
import com.safemode.safekeepingforffx2.data.reference.Playthrough
import com.safemode.safekeepingforffx2.data.reference.StoryPath
import com.safemode.safekeepingforffx2.data.reference.StoryStage
import com.safemode.safekeepingforffx2.data.reference.Walkthrough
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WalkthroughTest {

    private val items = Walkthrough.items

    @Test
    fun `it stops everywhere, in story order, on both sides of the story`() {
        StoryPath.entries.forEach { path ->
            val stops = Walkthrough.category.forPlaythrough(Playthrough(path = path)).items
                .map { it.storyStage }.distinct()
            assertEquals(path.name, StoryStage.entries.toList(), stops)
        }
    }

    @Test
    fun `steps are grouped by their stop`() {
        items.forEach { assertEquals(it.id, it.storyStage?.label, it.section) }
        assertFalse(Walkthrough.category.hasStoryOrder)
    }

    @Test
    fun `a step for one side says so and disappears on the other`() {
        items.forEach { assertEquals(it.id, it.path, (it.caution as? Caution.PathOnly)?.path) }
        StoryPath.entries.forEach { path -> assertTrue(items.any { it.path == path }) }
    }

    @Test
    fun `steps carry one of four labels or none`() {
        val tags = items.mapNotNull { it.tag }.toSet()
        assertEquals(setOf("Boss", "Mission", "Treasure", "Optional"), tags)
    }

    @Test
    fun `it stays off Home and the timeline, and comes last in a search`() {
        assertFalse(Walkthrough.category.showOnHome)
        assertFalse(Walkthrough.category in AllLists.timelineCategories)
        assertEquals(Walkthrough.category, AllLists.searchCategories.last())
        assertEquals(AllLists.categories.toSet(), AllLists.searchCategories.toSet())
    }
}
