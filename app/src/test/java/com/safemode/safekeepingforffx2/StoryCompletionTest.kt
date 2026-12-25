package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Playthrough
import com.safemode.safekeepingforffx2.data.reference.ReferenceItem
import com.safemode.safekeepingforffx2.data.reference.StoryCompletion
import com.safemode.safekeepingforffx2.data.reference.StoryPath
import com.safemode.safekeepingforffx2.data.reference.StoryStage
import com.safemode.safekeepingforffx2.domain.formatTenths
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The one list in the app where a wrong number would be a wrong promise: these percentages are what a
 * player checks their save file against.
 */
class StoryCompletionTest {

    private fun entriesOn(path: StoryPath): List<ReferenceItem> =
        StoryCompletion.category.forPlaythrough(Playthrough(path = path)).items

    private fun totalAfterChapter(path: StoryPath, chapter: Int): String =
        formatTenths(entriesOn(path).filter { it.storyStage!!.chapter <= chapter }.sumOf { it.tenths })

    private fun totalAfterStage(stage: StoryStage): String = formatTenths(
        entriesOn(StoryPath.YOUTH_LEAGUE).filter { it.storyStage!! <= stage }.sumOf { it.tenths }
    )

    @Test
    fun `the Youth League path comes to exactly 100 percent`() {
        assertEquals(1000, entriesOn(StoryPath.YOUTH_LEAGUE).sumOf { it.tenths })
    }

    @Test
    fun `the New Yevon path tops out at 99 point 4`() {
        assertEquals(994, entriesOn(StoryPath.NEW_YEVON).sumOf { it.tenths })
    }

    @Test
    fun `each chapter ends on the percentage a perfect save shows`() {
        assertEquals(
            listOf("25.2%", "44.8%", "59.6%", "75.6%", "100.0%"),
            (1..5).map { totalAfterChapter(StoryPath.YOUTH_LEAGUE, it) }
        )
    }

    @Test
    fun `a perfect save reads 96 percent going into the final area`() {
        assertEquals("96.0%", totalAfterStage(StoryStage.END_GAME))
        assertEquals("100.0%", totalAfterStage(StoryStage.HEART))
    }

    @Test
    fun `every scene is worth a whole number of fifths of a percent`() {
        StoryCompletion.items.forEach {
            assertTrue("${it.id} is worth ${it.tenths} tenths", it.tenths >= 0 && it.tenths % 2 == 0)
        }
    }

    @Test
    fun `the badge says what the entry is worth`() {
        StoryCompletion.items.forEach {
            val expected = if (it.tenths == 0) "Setup" else "+${formatTenths(it.tenths)}"
            assertEquals(it.id, expected, it.tag)
        }
    }

    @Test
    fun `entries run in story order, each under its own stage`() {
        val stages = StoryCompletion.items.map { it.storyStage!! }
        assertEquals(stages.sorted(), stages)
        StoryCompletion.items.forEach { assertEquals(it.id, it.storyStage!!.label, it.section) }
    }

    @Test
    fun `every stage has something in it`() {
        assertEquals(StoryStage.entries.toSet(), StoryCompletion.items.map { it.storyStage }.toSet())
    }

    @Test
    fun `only what differs between the sides is tied to a side`() {
        val sides = StoryCompletion.items.groupBy { it.path }
        assertTrue(sides.getValue(StoryPath.YOUTH_LEAGUE).isNotEmpty())
        assertTrue(sides.getValue(StoryPath.NEW_YEVON).isNotEmpty())
        // Nothing before the choice can depend on it.
        StoryCompletion.items.filter { it.path != null }.forEach {
            assertTrue(it.id, it.storyStage!! >= StoryStage.AWESOME_SPHERE)
        }
    }

    @Test
    fun `story order isn't offered, since the list is already in it`() {
        assertFalse(StoryCompletion.category.hasStoryOrder)
    }
}
