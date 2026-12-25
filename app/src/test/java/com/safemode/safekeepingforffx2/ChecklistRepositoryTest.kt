package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.local.ChecklistProgressEntity
import com.safemode.safekeepingforffx2.data.reference.AlBhedPrimers
import com.safemode.safekeepingforffx2.data.reference.CrimsonSpheres
import com.safemode.safekeepingforffx2.data.reference.Playthrough
import com.safemode.safekeepingforffx2.data.reference.StoryCompletion
import com.safemode.safekeepingforffx2.data.reference.Trophies
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.domain.ProgressCount
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChecklistRepositoryTest {

    private fun row(categoryId: String, itemId: String, checked: Boolean = true) =
        ChecklistProgressEntity(categoryId, itemId, checked, updatedAt = 0L)

    private val spheres = CrimsonSpheres.category

    @Test
    fun `merges stored progress onto reference data`() = runTest {
        val repository = ChecklistRepository(
            FakeChecklistDao(listOf(row(spheres.id, "crimson_sphere_1"), row(spheres.id, "crimson_sphere_9", false)))
        )

        val items = repository.observeCategory(spheres.id, spheres.items).first()

        assertEquals(10, items.size)
        assertEquals(listOf("crimson_sphere_1"), items.filter { it.isChecked }.map { it.id })
    }

    @Test
    fun `progress in one list does not leak into another`() = runTest {
        val repository = ChecklistRepository(FakeChecklistDao(listOf(row(spheres.id, "crimson_sphere_1"))))

        val primers = AlBhedPrimers.category
        assertEquals(0, repository.observeProgress(primers).first().found)
        assertEquals(ProgressCount(1, 10), repository.observeProgress(spheres).first())
    }

    @Test
    fun `clearing one list leaves the others alone`() = runTest {
        val primer = AlBhedPrimers.items.first().id
        val repository = ChecklistRepository(
            FakeChecklistDao(listOf(row(spheres.id, "crimson_sphere_1"), row(AlBhedPrimers.CATEGORY_ID, primer)))
        )

        repository.clearCategory(spheres.id)

        assertEquals(0, repository.observeProgress(spheres).first().found)
        assertEquals(1, repository.observeProgress(AlBhedPrimers.category).first().found)
    }

    @Test
    fun `story progress carries its percentage`() = runTest {
        val story = StoryCompletion.category.forPlaythrough(Playthrough())
        val dao = FakeChecklistDao()
        val repository = ChecklistRepository(dao)
        assertEquals(0, repository.observeProgress(story).first().tenths)

        repository.setAllChecked(story.id, story.items.map { it.id }, true)

        assertEquals(ProgressCount(story.items.size, story.items.size, tenths = 1000), repository.observeProgress(story).first())
        assertEquals(null, repository.observeProgress(spheres).first().tenths)
    }

    @Test
    fun `ticks for the other side of the story don't count`() = runTest {
        val story = StoryCompletion.category.forPlaythrough(Playthrough())
        val otherSide = StoryCompletion.items.first { it !in story.items && it.tenths > 0 }
        val repository = ChecklistRepository(FakeChecklistDao(listOf(row(story.id, otherSide.id))))

        assertEquals(ProgressCount(0, story.items.size, tenths = 0), repository.observeProgress(story).first())
    }

    @Test
    fun `a whole group is ticked and unticked together`() = runTest {
        val repository = ChecklistRepository(FakeChecklistDao())
        val ids = spheres.items.take(3).map { it.id }

        repository.setAllChecked(spheres.id, ids, true)
        assertEquals(3, repository.observeProgress(spheres).first().found)

        repository.setAllChecked(spheres.id, ids.take(2), false)
        assertEquals(1, repository.observeProgress(spheres).first().found)
    }

    @Test
    fun `the last trophy ticks the platinum and unticking one takes it back`() = runTest {
        val trophies = Trophies.category
        val platinum = trophies.completionItemId!!
        val others = trophies.items.map { it.id } - platinum
        val repository = ChecklistRepository(FakeChecklistDao(others.drop(1).map { row(trophies.id, it) }))
        suspend fun platinumTicked() = repository.observeCategory(trophies.id, trophies.items).first()
            .single { it.id == platinum }.isChecked

        repository.setChecked(trophies, trophies.id, others.first(), true)
        assertTrue(platinumTicked())

        repository.setChecked(trophies, trophies.id, others.last(), false)
        assertFalse(platinumTicked())
    }
}
