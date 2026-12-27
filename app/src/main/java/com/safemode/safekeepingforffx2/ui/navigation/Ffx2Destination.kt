package com.safemode.safekeepingforffx2.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsKabaddi
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.ui.graphics.vector.ImageVector
import com.safemode.safekeepingforffx2.data.reference.Accessories
import com.safemode.safekeepingforffx2.data.reference.AlBhedPrimers
import com.safemode.safekeepingforffx2.data.reference.ArenaCups
import com.safemode.safekeepingforffx2.data.reference.AutoAbilities
import com.safemode.safekeepingforffx2.data.reference.Bestiary
import com.safemode.safekeepingforffx2.data.reference.BlueBullets
import com.safemode.safekeepingforffx2.data.reference.CampaignReplies
import com.safemode.safekeepingforffx2.data.reference.ChecklistCategory
import com.safemode.safekeepingforffx2.data.reference.Creatures
import com.safemode.safekeepingforffx2.data.reference.CrimsonSpheres
import com.safemode.safekeepingforffx2.data.reference.DressphereAbilities
import com.safemode.safekeepingforffx2.data.reference.Dresspheres
import com.safemode.safekeepingforffx2.data.reference.EpisodeCompletes
import com.safemode.safekeepingforffx2.data.reference.FiendTales
import com.safemode.safekeepingforffx2.data.reference.GarmentGrids
import com.safemode.safekeepingforffx2.data.reference.Bribes
import com.safemode.safekeepingforffx2.data.reference.ItemList
import com.safemode.safekeepingforffx2.data.reference.KeyItems
import com.safemode.safekeepingforffx2.data.reference.Shops
import com.safemode.safekeepingforffx2.data.reference.SideQuests
import com.safemode.safekeepingforffx2.data.reference.StoryCompletion
import com.safemode.safekeepingforffx2.data.reference.Trophies
import com.safemode.safekeepingforffx2.data.reference.Walkthrough

/**
 * Everything the drawer needs to know about a screen.
 *
 * Adding a future tracker category is now a data change: write the reference object, then add one
 * [Checklist] entry to a group in [drawerLayout]. The NavHost picks it up automatically.
 */
sealed class Ffx2Destination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Home : Ffx2Destination("home", "Home", Icons.Filled.Home)

    /**
     * Not a list of its own - it shows what has been starred in the other lists, so it owns no
     * reference data and nothing can be starred here that wasn't starred somewhere else first.
     */
    data object Favorites : Ffx2Destination("favorites", "Favorites", Icons.Filled.Star)

    data object Settings : Ffx2Destination("settings", "Settings", Icons.Filled.Settings)

    /**
     * A cross-cutting read-only view rather than a list of its own: it gathers every item the other
     * lists have flagged, in story order, and links back to each one
     * where it lives. Like [Favorites] it owns no reference data.
     */
    data object MissablesTimeline :
        Ffx2Destination("missables_timeline", "Missables Timeline", Icons.Filled.Timeline)

    /** A lookup tool rather than a list, so it isn't a [Checklist] and has nothing to track. */
    data object MixCalculator :
        Ffx2Destination("mix_calculator", "Mix Calculator", Icons.Filled.Science)

    class Checklist(
        val category: ChecklistCategory,
        icon: ImageVector
    ) : Ffx2Destination(category.id, category.label, icon)
}

/** One line of the drawer: a screen on its own, or a collapsible group of related screens. */
sealed interface DrawerEntry {

    data class Single(val destination: Ffx2Destination) : DrawerEntry

    data class Group(
        /** Stable key for remembering which groups are open and for looking up their count. */
        val id: String,
        val label: String,
        val icon: ImageVector,
        val destinations: List<Ffx2Destination>,
        /** False for a group of tools and lookups, which has nothing to count. */
        val showProgress: Boolean = true
    ) : DrawerEntry {
        /** The lists that make up the group's count. */
        val countedCategories: List<ChecklistCategory>
            get() = if (!showProgress) emptyList() else destinations
                .filterIsInstance<Ffx2Destination.Checklist>()
                .map { it.category }
                .filter { it.trackProgress && it.countInDrawer }
    }
}

/**
 * The main body of the drawer, grouped by game system. The walkthrough and the cross-cutting views
 * that draw on every list stay ungrouped at the top; everything else sits in a group that starts collapsed.
 */
val drawerLayout: List<DrawerEntry> = listOf(
    DrawerEntry.Single(Ffx2Destination.Home),
    DrawerEntry.Single(Ffx2Destination.Checklist(Walkthrough.category, Icons.Filled.Map)),
    DrawerEntry.Single(Ffx2Destination.Favorites),
    DrawerEntry.Single(Ffx2Destination.MissablesTimeline),
    DrawerEntry.Group(
        id = "completion",
        label = "100% Completion",
        icon = Icons.Filled.MilitaryTech,
        destinations = listOf(
            Ffx2Destination.Checklist(StoryCompletion.category, Icons.Filled.AutoStories),
            Ffx2Destination.Checklist(EpisodeCompletes.category, Icons.Filled.Flag),
            Ffx2Destination.Checklist(SideQuests.category, Icons.Filled.Explore),
            Ffx2Destination.Checklist(CampaignReplies.category, Icons.Filled.Campaign),
            Ffx2Destination.Checklist(Trophies.category, Icons.Filled.EmojiEvents)
        )
    ),
    DrawerEntry.Group(
        id = "dresspheres",
        label = "Dresspheres & Grids",
        icon = Icons.Filled.Checkroom,
        destinations = listOf(
            Ffx2Destination.Checklist(Dresspheres.category, Icons.Filled.Checkroom),
            Ffx2Destination.Checklist(DressphereAbilities.category, Icons.Filled.Bolt),
            Ffx2Destination.Checklist(BlueBullets.category, Icons.Filled.Adjust),
            Ffx2Destination.Checklist(GarmentGrids.category, Icons.Filled.GridView)
        )
    ),
    DrawerEntry.Group(
        id = "collectibles",
        label = "Collectibles",
        icon = Icons.Filled.CollectionsBookmark,
        destinations = listOf(
            Ffx2Destination.Checklist(CrimsonSpheres.category, Icons.Filled.Movie),
            Ffx2Destination.Checklist(AlBhedPrimers.category, Icons.Filled.Translate),
            Ffx2Destination.Checklist(KeyItems.category, Icons.Filled.VpnKey),
            Ffx2Destination.Checklist(Accessories.category, Icons.Filled.Diamond)
        )
    ),
    DrawerEntry.Group(
        id = "fiends",
        label = "Fiends & Creatures",
        icon = Icons.Filled.Pets,
        destinations = listOf(
            Ffx2Destination.Checklist(Bestiary.category, Icons.AutoMirrored.Filled.MenuBook),
            Ffx2Destination.Checklist(Creatures.category, Icons.Filled.Pets),
            Ffx2Destination.Checklist(FiendTales.category, Icons.Filled.HistoryEdu),
            Ffx2Destination.Checklist(ArenaCups.category, Icons.Filled.SportsKabaddi)
        )
    ),
    DrawerEntry.Group(
        id = "reference",
        label = "Tools & Reference",
        icon = Icons.Filled.Handyman,
        destinations = listOf(
            Ffx2Destination.MixCalculator,
            Ffx2Destination.Checklist(Bribes.category, Icons.Filled.Payments),
            Ffx2Destination.Checklist(Shops.category, Icons.Filled.Storefront),
            Ffx2Destination.Checklist(ItemList.category, Icons.Filled.Inventory2),
            Ffx2Destination.Checklist(AutoAbilities.category, Icons.Filled.Build)
        ),
        showProgress = false
    )
)

/**
 * Every drawer screen in the order the drawer reads, groups flattened. Favorites orders its sections
 * by this, and the NavHost registers routes from it, so neither has to know the drawer is grouped.
 */
val drawerDestinations: List<Ffx2Destination> = drawerLayout.flatMap { entry ->
    when (entry) {
        is DrawerEntry.Single -> listOf(entry.destination)
        is DrawerEntry.Group -> entry.destinations
    }
}

/** Pinned to the bottom of the drawer, below a divider. */
val settingsDestination = Ffx2Destination.Settings

val allDestinations: List<Ffx2Destination> = drawerDestinations + settingsDestination

/**
 * Every list, in drawer order. Defined by what the drawer holds rather than by naming them again, so a
 * category added there can be starred, searched and counted without anyone remembering to add it here.
 */
object AllLists {
    val categories: List<ChecklistCategory> = drawerDestinations
        .filterIsInstance<Ffx2Destination.Checklist>()
        .map { it.category }

    /** What the Missables Timeline draws on. See [ChecklistCategory.isWalkthrough]. */
    val timelineCategories: List<ChecklistCategory> = categories.filterNot { it.isWalkthrough }

    /** Every list in the order a search shows its matches. See [ChecklistCategory.isWalkthrough]. */
    val searchCategories: List<ChecklistCategory> = categories.sortedBy { it.isWalkthrough }
}

/**
 * Checklist routes carry an optional `?focusId=` argument, so the pattern NavHost reports back is
 * not the bare category id. Everything before the `?` is the destination.
 */
fun destinationForRoute(route: String?): Ffx2Destination {
    val base = route?.substringBefore('?')
    return allDestinations.firstOrNull { it.route == base } ?: Ffx2Destination.Home
}
