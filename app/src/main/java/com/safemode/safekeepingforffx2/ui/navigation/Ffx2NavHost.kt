package com.safemode.safekeepingforffx2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.safemode.safekeepingforffx2.ui.screens.checklist.ChecklistScreen
import com.safemode.safekeepingforffx2.ui.screens.favorites.FavoritesScreen
import com.safemode.safekeepingforffx2.ui.screens.home.HomeScreen
import com.safemode.safekeepingforffx2.ui.screens.missables.MissablesTimelineScreen
import com.safemode.safekeepingforffx2.ui.screens.mix.MixCalculatorScreen
import com.safemode.safekeepingforffx2.ui.screens.settings.SettingsScreen
import com.safemode.safekeepingforffx2.ui.components.HelpTip

private val checklistDestinations = allDestinations.filterIsInstance<Ffx2Destination.Checklist>()

/** Optional nav argument naming the item a category should open scrolled to and highlighted. */
const val FOCUS_ARG = "focusId"

/** The pattern NavHost registers: matches both `alBhed` and `alBhed?focusId=primer_3`. */
private fun checklistRoutePattern(categoryId: String) = "$categoryId?$FOCUS_ARG={$FOCUS_ARG}"

/** The concrete route to navigate to. Without a focus it stays the bare id. */
private fun routeFor(categoryId: String, focusId: String?) =
    if (focusId == null) categoryId else "$categoryId?$FOCUS_ARG=$focusId"

/**
 * Single place that knows how to move between top-level destinations, so the drawer and the Home
 * progress cards can't drift apart on back-stack behaviour.
 *
 * [focusId] carries a search result through to the category screen, which scrolls to that item.
 */
fun NavHostController.navigateToDestination(route: String, focusId: String? = null) {
    // Re-navigating to the screen you are already on is a no-op, unless a focus is being applied -
    // that has to go through even from within the same category, or tapping a search result for
    // the open list would do nothing.
    val currentBase = currentDestination?.route?.substringBefore('?')
    if (focusId == null && route == currentBase) return
    navigate(routeFor(route, focusId)) {
        // Keep the back stack flat: browsing categories shouldn't mean a dozen back presses to
        // leave the app.
        //
        // Deliberately no saveState/restoreState. Those are what carried a category's scroll
        // position across a visit, so leaving one and coming back dropped you mid-list. Without
        // them the destination is rebuilt fresh and starts at the top. Rotation is unaffected:
        // that restores through the activity's saved state, not through here.
        popUpTo(graph.startDestinationId)
        launchSingleTop = true
    }
}

/**
 * Opens a favorite in the list that owns it, scrolled to it.
 *
 * Deliberately not [navigateToDestination]: Favorites
 * is a shortlist you work through, so leaving it to look at one entry is a trip you come back from,
 * not a move to a different part of the app. Flattening the stack here would send back to Home and
 * make you re-open Favorites for every item on it.
 *
 * The stack this grows is still bounded: reaching Favorites is itself a drawer destination, so
 * opening it again from the menu pops back to Home first and starts over.
 */
fun NavHostController.navigateToFavorite(categoryId: String, itemId: String) {
    navigate(routeFor(categoryId, focusId = itemId)) { launchSingleTop = true }
}

@Composable
fun Ffx2NavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    /**
     * Lets a screen claim the back press while it has something to dismiss. Keyed by the screen's
     * route so a screen being torn down can only ever retract its own registration.
     */
    onScreenBackHandlerChange: (key: String, handler: (() -> Unit)?) -> Unit = { _, _ -> },
    /**
     * Lets a screen offer tips for the top bar's help button. Keyed by route like the back handler,
     * so a screen being torn down only ever withdraws its own.
     */
    onScreenHelpChange: (key: String, tips: List<HelpTip>?) -> Unit = { _, _ -> }
) {
    NavHost(
        navController = navController,
        startDestination = Ffx2Destination.Home.route,
        modifier = modifier
    ) {
        composable(Ffx2Destination.Home.route) {
            HomeScreen(
                categories = checklistDestinations.map { it.category }
                    .filter { it.trackProgress && it.showOnHome },
                // Search covers every category, including the ones with no card on Home.
                searchCategories = AllLists.searchCategories,
                // The drawer's own order, so an untouched Home and the Reset button both match the
                // sidebar. Routes with no Home card are ignored when it's applied.
                defaultHomeOrder = drawerDestinations.map { it.route },
                onCategoryClick = { route -> navController.navigateToDestination(route) },
                onResultClick = { categoryId, itemId ->
                    navController.navigateToDestination(categoryId, focusId = itemId)
                },
                onBackHandlerChange = { handler ->
                    onScreenBackHandlerChange(Ffx2Destination.Home.route, handler)
                }
            )
        }

        composable(Ffx2Destination.Favorites.route) {
            FavoritesScreen(
                // Straight to the item in the list that owns it, using the same focus argument a
                // Home search result travels on - but keeping Favorites on the stack, so back
                // returns to the shortlist you were working through.
                onOpen = { categoryId, itemId ->
                    navController.navigateToFavorite(categoryId, itemId)
                }
            )
        }

        composable(Ffx2Destination.MissablesTimeline.route) {
            MissablesTimelineScreen(
                categories = AllLists.timelineCategories,
                // Keeps the timeline on the stack, the same as Favorites: it is a worklist you open
                // an item from and come back to, not a jump that flattens the app.
                onOpen = { categoryId, itemId ->
                    navController.navigateToFavorite(categoryId, itemId)
                },
                onHelpChange = { tips ->
                    onScreenHelpChange(Ffx2Destination.MissablesTimeline.route, tips)
                }
            )
        }

        composable(Ffx2Destination.Settings.route) { SettingsScreen() }

        composable(Ffx2Destination.MixCalculator.route) {
            MixCalculatorScreen(
                onBackHandlerChange = { handler ->
                    onScreenBackHandlerChange(Ffx2Destination.MixCalculator.route, handler)
                },
                onHelpChange = { tips ->
                    onScreenHelpChange(Ffx2Destination.MixCalculator.route, tips)
                }
            )
        }

        // Every checklist category is the same screen with different data.
        checklistDestinations.forEach { destination ->
            composable(
                route = checklistRoutePattern(destination.route),
                arguments = listOf(
                    navArgument(FOCUS_ARG) {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { backStackEntry ->
                ChecklistScreen(
                    category = destination.category,
                    focusItemId = backStackEntry.arguments?.getString(FOCUS_ARG),
                    onSearchDismissChange = { handler ->
                        onScreenBackHandlerChange(destination.route, handler)
                    },
                    onHelpChange = { tips ->
                        onScreenHelpChange(destination.route, tips)
                    }
                )
            }
        }
    }
}
