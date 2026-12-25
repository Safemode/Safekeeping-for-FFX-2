package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Playthrough
import com.safemode.safekeepingforffx2.data.reference.StoryCompletion
import com.safemode.safekeepingforffx2.data.reference.StoryPath
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.formatTenths
import com.safemode.safekeepingforffx2.domain.toChecklistItem
import com.safemode.safekeepingforffx2.ui.screens.checklist.SectionSummary
import com.safemode.safekeepingforffx2.ui.screens.checklist.sectionSummaries
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SectionSummaryTest {

    private fun item(id: String, section: String?, checked: Boolean, tenths: Int = 0) = ChecklistItem(
        id = id, title = id, location = "", detail = "", caution = null,
        isChecked = checked, section = section, tenths = tenths
    )

    @Test
    fun `each group counts its own entries`() {
        val sections = sectionSummaries(
            listOf(item("a", "One", true), item("b", "One", false), item("c", "Two", true)),
            notes = mapOf("Two" to "A note")
        )
        assertEquals(SectionSummary("One", 1, 2), sections["One"])
        assertEquals(SectionSummary("Two", 1, 1, "A note"), sections["Two"])
        assertTrue(sections.getValue("Two").isComplete)
    }

    @Test
    fun `entries with no group are left out`() {
        assertTrue(sectionSummaries(listOf(item("a", null, true))).isEmpty())
    }

    @Test
    fun `a percentage list says what the total comes to after each group`() {
        val sections = sectionSummaries(
            listOf(item("a", "One", false, 34), item("b", "Setup", false), item("c", "Two", false, 32))
        )
        assertEquals("3.4% when done", sections.getValue("One").note)
        assertEquals(null, sections.getValue("Setup").note)
        assertEquals("6.6% when done", sections.getValue("Two").note)
    }

    @Test
    fun `the last story stop reads 100 percent on the Youth League side`() {
        fun last(path: StoryPath) = sectionSummaries(
            StoryCompletion.category.forPlaythrough(Playthrough(path = path)).items
                .map { it.toChecklistItem(false) }
        ).values.last().note
        assertEquals("100.0% when done", last(StoryPath.YOUTH_LEAGUE))
        assertEquals("99.4% when done", last(StoryPath.NEW_YEVON))
    }

    @Test
    fun `tenths read as a percentage`() {
        assertEquals("0.0%", formatTenths(0))
        assertEquals("0.2%", formatTenths(2))
        assertEquals("72.4%", formatTenths(724))
        assertEquals("100.0%", formatTenths(1000))
    }
}
