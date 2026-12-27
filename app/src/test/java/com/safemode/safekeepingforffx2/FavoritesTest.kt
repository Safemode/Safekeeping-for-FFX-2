package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.CampaignReplies
import com.safemode.safekeepingforffx2.data.reference.CrimsonSpheres
import com.safemode.safekeepingforffx2.data.reference.DressphereAbilities
import com.safemode.safekeepingforffx2.data.reference.GarmentGrids
import com.safemode.safekeepingforffx2.data.reference.StoryCompletion
import com.safemode.safekeepingforffx2.data.reference.Walkthrough
import com.safemode.safekeepingforffx2.data.repository.FavoritesRepository
import com.safemode.safekeepingforffx2.domain.ChecklistItem
import com.safemode.safekeepingforffx2.domain.asListedItem
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import com.safemode.safekeepingforffx2.ui.screens.favorites.FAVORITES_SORT_KEY
import com.safemode.safekeepingforffx2.ui.screens.favorites.FavoriteEntry
import com.safemode.safekeepingforffx2.ui.screens.favorites.FavoritesSort
import com.safemode.safekeepingforffx2.ui.screens.favorites.inOrder
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FavoritesTest {

    private val repository = FavoritesRepository(FakeFavoriteDao())
    private val grids = GarmentGrids.CATEGORY_ID
    private val spheres = CrimsonSpheres.CATEGORY_ID

    @Test
    fun `starring adds a favorite and unstarring takes it back out`() = runTest {
        repository.setFavorite(grids, "grid_vanguard", true)
        assertEquals(setOf("grid_vanguard"), repository.observeCategory(grids).first())

        repository.setFavorite(grids, "grid_vanguard", false)
        assertTrue(repository.observeAll().first().isEmpty())
    }

    @Test
    fun `starring the same entry twice leaves one favorite`() = runTest {
        repeat(2) { repository.setFavorite(grids, "grid_vanguard", true) }
        assertEquals(1, repository.observeAll().first().size)
    }

    @Test
    fun `a star in one list does not appear in another`() = runTest {
        // Item ids are only unique within a list, so the pair is what keeps them apart.
        repository.setFavorite(grids, "shared_id", true)
        assertTrue(repository.observeCategory(spheres).first().isEmpty())
    }

    private fun entry(category: String, id: String, addedAt: Long) = FavoriteEntry(
        categoryId = category,
        categoryLabel = category,
        item = ChecklistItem(
            id = id, title = id, location = "", detail = "", caution = null,
            isChecked = false, isFavorite = true
        ),
        addedAt = addedAt
    )

    /** As the ViewModel builds it: drawer order, oldest first inside each list. */
    private val grouped = listOf(entry(grids, "a", 300), entry(grids, "b", 100), entry(spheres, "c", 200))

    @Test
    fun `grouped order leaves the lists as they were built`() {
        assertEquals(grouped, grouped.inOrder(FavoritesSort.GROUPED))
    }

    @Test
    fun `recently added puts the newest star on top and mixes the lists`() {
        assertEquals(listOf("a", "c", "b"), grouped.inOrder(FavoritesSort.RECENT).map { it.item.id })
    }

    @Test
    fun `a saved order is read back by name and anything else falls back`() {
        FavoritesSort.entries.forEach { assertEquals(it, FavoritesSort.fromStored(it.name)) }
        assertEquals(FavoritesSort.GROUPED, FavoritesSort.fromStored(null))
        assertEquals(FavoritesSort.GROUPED, FavoritesSort.fromStored("BY_NAME"))
    }

    @Test
    fun `the Favorites order is stored under a key no list uses`() {
        assertFalse(FAVORITES_SORT_KEY in AllLists.categories.map { it.id })
    }

    @Test
    fun `outside its list an entry wears the group it came from`() {
        val ability = DressphereAbilities.items.first()
        val listed = ability.asListedItem(isChecked = true)
        assertEquals(ability.section, listed.group)
        assertNull(listed.section)
        assertTrue(listed.isChecked)

        // An entry with a badge of its own keeps it, next to the group.
        val reply = CampaignReplies.items.first { it.tag == "Both" }.asListedItem(false)
        assertEquals("Chapter 1 - Besaid Island", reply.group)
        assertEquals("Both", reply.tag)
    }

    @Test
    fun `an entry grouped by story stage gives its chapter`() {
        (Walkthrough.items + StoryCompletion.items).forEach {
            assertEquals(it.id, "Chapter ${it.storyStage!!.chapter}", it.asListedItem(false).group)
        }
    }
}
