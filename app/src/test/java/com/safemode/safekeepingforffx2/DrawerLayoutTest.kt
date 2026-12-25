package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import com.safemode.safekeepingforffx2.ui.navigation.DrawerEntry
import com.safemode.safekeepingforffx2.ui.navigation.Ffx2Destination
import com.safemode.safekeepingforffx2.ui.navigation.destinationForRoute
import com.safemode.safekeepingforffx2.ui.navigation.drawerDestinations
import com.safemode.safekeepingforffx2.ui.navigation.drawerLayout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DrawerLayoutTest {

    private val groups = drawerLayout.filterIsInstance<DrawerEntry.Group>()

    private fun labelsIn(groupId: String) = groups.single { it.id == groupId }.destinations.map { it.label }

    @Test
    fun `Home, Favorites and the Missables Timeline sit ungrouped at the top`() {
        assertEquals(
            listOf(Ffx2Destination.Home, Ffx2Destination.Favorites, Ffx2Destination.MissablesTimeline),
            drawerLayout.filterIsInstance<DrawerEntry.Single>().map { it.destination }
        )
        assertTrue(drawerLayout.take(3).all { it is DrawerEntry.Single })
    }

    @Test
    fun `100 percent completion comes first, led by the story`() {
        assertEquals("completion", groups.first().id)
        assertEquals(
            listOf("Story Completion", "Episode Completes", "Side Quests", "Trophies"),
            labelsIn("completion")
        )
    }

    @Test
    fun `only Reference goes without a count, and it holds only untracked lists`() {
        assertEquals(listOf("reference"), groups.filterNot { it.showProgress }.map { it.id })
        AllLists.categories.forEach { category ->
            assertEquals(category.id, category.label !in labelsIn("reference"), category.trackProgress)
        }
    }

    @Test
    fun `every screen appears once and Settings stays pinned outside the groups`() {
        assertEquals(drawerDestinations.size, drawerDestinations.map { it.route }.toSet().size)
        assertFalse(Ffx2Destination.Settings in drawerDestinations)
    }

    @Test
    fun `a route resolves to its screen with or without a focused entry`() {
        assertEquals("Garment Grids", destinationForRoute("garment_grids?focusId={focusId}").label)
        assertEquals("Garment Grids", destinationForRoute("garment_grids").label)
        assertEquals(Ffx2Destination.Home, destinationForRoute("no_such_screen"))
    }
}
