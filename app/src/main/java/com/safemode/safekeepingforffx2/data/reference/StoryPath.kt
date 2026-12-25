package com.safemode.safekeepingforffx2.data.reference

/**
 * Who gets the Awesome Sphere at the start of Chapter 2. It changes which scenes exist for the rest of
 * the game, so the Story Completion list follows it.
 */
enum class StoryPath(val label: String, val description: String) {

    YOUTH_LEAGUE(
        label = "Youth League",
        description = "The only side that reaches 100% in one playthrough."
    ),

    NEW_YEVON(
        label = "New Yevon",
        description = "Tops out at 99.4% in one playthrough. Has two garment grids of its own."
    );

    companion object {
        val DEFAULT = YOUTH_LEAGUE
    }
}
