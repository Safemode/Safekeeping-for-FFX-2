package com.safemode.safekeepingforffx2.data.reference

/** What kind of game the player is on. Together these decide which entries exist at all. */
data class Playthrough(
    val version: GameVersion = GameVersion.DEFAULT,
    val path: StoryPath = StoryPath.DEFAULT
)
