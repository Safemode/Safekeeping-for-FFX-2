package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Caution
import com.safemode.safekeepingforffx2.data.reference.StoryPath
import com.safemode.safekeepingforffx2.data.reference.StoryStage
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.toChecklistItem
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import com.safemode.safekeepingforffx2.ui.screens.missables.TimelineItem
import com.safemode.safekeepingforffx2.ui.screens.missables.UNSTAGED_LABEL
import com.safemode.safekeepingforffx2.ui.screens.missables.buildTimelineStages
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MissablesTimelineTest {

    private fun item(id: String, stage: StoryStage?, caution: Caution?) = TimelineItem(
        categoryId = "cat",
        categoryLabel = "Cat",
        item = ChecklistItem(
            id = id, title = id, location = "", detail = "", caution = caution,
            isChecked = false, storyStage = stage
        )
    )

    private val sample = listOf(
        item("late", StoryStage.CH4_CONCERT, Caution.Missable),
        item("early", StoryStage.CH1_BESAID, Caution.Missable),
        item("unstaged", null, Caution.Missable),
        item("plain", StoryStage.CH1_LUCA, caution = null),
        item("yevon", StoryStage.CH5_BEVELLE, Caution.PathOnly(StoryPath.NEW_YEVON)),
        item("league", StoryStage.CH5_MUSHROOM, Caution.PathOnly(StoryPath.YOUTH_LEAGUE))
    )

    private fun idsOn(path: StoryPath) =
        buildTimelineStages(sample, path).flatMap { it.items }.map { it.item.id }

    @Test
    fun `entries come out in story order with the unstaged ones last`() {
        assertEquals(listOf("early", "late", "league", "unstaged"), idsOn(StoryPath.YOUTH_LEAGUE))
        assertEquals(UNSTAGED_LABEL, buildTimelineStages(sample, StoryPath.YOUTH_LEAGUE).last().label)
    }

    @Test
    fun `what the other side offers is left out`() {
        assertEquals(listOf("early", "late", "yevon", "unstaged"), idsOn(StoryPath.NEW_YEVON))
    }

    @Test
    fun `everything the app flags has a place in the story`() {
        val unstaged = AllLists.timelineCategories.flatMap { it.items }
            .filter { it.caution != null && it.storyStage == null }
        assertEquals(emptyList<Any>(), unstaged)
    }

    @Test
    fun `the real lists put something on the timeline in every chapter`() {
        val stages = buildTimelineStages(
            AllLists.timelineCategories.flatMap { category ->
                category.items.map { TimelineItem(category.id, category.label, it.toChecklistItem(false)) }
            },
            StoryPath.YOUTH_LEAGUE
        )
        val chapters = stages.flatMap { it.items }.map { it.item.storyStage!!.chapter }.toSet()
        assertEquals(setOf(1, 2, 3, 4, 5), chapters)
        assertTrue(stages.map { it.label }.let { it.size == it.toSet().size })
    }
}
