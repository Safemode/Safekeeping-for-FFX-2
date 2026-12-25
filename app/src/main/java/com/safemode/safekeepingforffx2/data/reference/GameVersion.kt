package com.safemode.safekeepingforffx2.data.reference

/**
 * Which release the player is on. The International version added the Creature Creator, the Fiend
 * Arena, two dresspheres and four garment grids, and the HD Remaster kept all of it. The original
 * release has none of these, so on [ORIGINAL_PS2] they drop out of every list and total.
 */
enum class GameVersion(val label: String, val description: String) {

    INTERNATIONAL_HD(
        label = "International / HD Remaster",
        description = "Includes the Creature Creator, the Fiend Arena, the Psychic and Festivalist " +
            "dresspheres and trophies. This covers the PS3, PS4, Vita, Switch and PC versions."
    ),

    ORIGINAL_PS2(
        label = "Original PS2 release",
        description = "Leaves out everything the International version added, so your totals match " +
            "your game."
    );

    val hasInternationalContent: Boolean get() = this == INTERNATIONAL_HD

    companion object {
        val DEFAULT = INTERNATIONAL_HD
    }
}
