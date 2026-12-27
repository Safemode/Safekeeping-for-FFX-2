package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.AlBhedPrimers
import com.safemode.safekeepingforffx2.data.reference.DressphereAbilities
import com.safemode.safekeepingforffx2.data.reference.GarmentGrids
import com.safemode.safekeepingforffx2.data.reference.SideQuests
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.toChecklistItem
import com.safemode.safekeepingforffx2.ui.screens.checklist.ChecklistSort
import com.safemode.safekeepingforffx2.ui.screens.checklist.inOrder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChecklistSortTest {

    private val quests: List<ChecklistItem> = SideQuests.items.map { it.toChecklistItem(isChecked = false) }

    @Test
    fun `lists where every entry has a stage offer story order`() {
        listOf(SideQuests.category, GarmentGrids.category, AlBhedPrimers.category).forEach {
            assertTrue(it.id, it.hasStoryOrder)
        }
        assertFalse(DressphereAbilities.category.hasStoryOrder)
    }

    @Test
    fun `grouped order leaves the sequence exactly as declared`() {
        assertEquals(quests, quests.inOrder(ChecklistSort.GROUPED))
    }

    @Test
    fun `chronological order never sends you backwards through the story`() {
        val stages = quests.inOrder(ChecklistSort.CHRONOLOGICAL).map { it.storyStage!!.ordinal }
        assertEquals(stages.sorted(), stages)
    }

    @Test
    fun `chronological order keeps every entry exactly once`() {
        val sorted = quests.inOrder(ChecklistSort.CHRONOLOGICAL)
        assertEquals(quests.map { it.id }.sorted(), sorted.map { it.id }.sorted())
    }

    @Test
    fun `chronological order groups by stage and badges the group it came from`() {
        val tower = quests.inOrder(ChecklistSort.CHRONOLOGICAL).first { it.id == "side_tower_1" }
        assertEquals("Chapter 2 - Thunder Plains and Macalania Woods", tower.section)
        assertEquals("Tower Calibration", tower.group)
    }

    @Test
    fun `chronological order badges the group even on an entry with a badge of its own`() {
        val pair = quests.inOrder(ChecklistSort.CHRONOLOGICAL).first { it.id == "side_monkey_birch_sequoia" }
        assertEquals("Operation: Monkey!", pair.group)
        assertEquals("Pair 1", pair.tag)
    }

    @Test
    fun `a saved order is read back by name`() {
        ChecklistSort.entries.forEach { assertEquals(it, ChecklistSort.fromStored(it.name)) }
    }

    @Test
    fun `an order that is missing or unreadable falls back to the default`() {
        listOf(null, "", "BY_PRICE", "chronological").forEach {
            assertEquals(ChecklistSort.DEFAULT, ChecklistSort.fromStored(it))
        }
    }
}
