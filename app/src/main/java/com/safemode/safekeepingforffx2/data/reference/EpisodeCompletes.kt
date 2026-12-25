package com.safemode.safekeepingforffx2.data.reference

/**
 * The 15 locations that can each end in Episode Complete in Chapter 5. All of them together give the
 * Mascot dressphere.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object EpisodeCompletes {

    const val CATEGORY_ID = "episode_completes"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Episode Completes",
        note = "Finish all 15 to get the Mascot dressphere. If you see Episode Concluded instead of Episode Complete, a step from an earlier chapter was missed. " +
            "Leave any place except Zanarkand for last.",
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "episode_zanarkand",
            title = "Zanarkand Ruins",
            location = "Chapter 5",
            detail = "Plays on arrival. Needs Operation: Monkey! finished in Chapter 2 or 3. Don't do this one last: it leaves you on the ground, so the Mascot scene can't start.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_ZANARKAND
        ),
        ReferenceItem(
            id = "episode_besaid",
            title = "Besaid Island",
            location = "Chapter 5",
            detail = "Needs Beclem's departure scene from the third wave of CommSpheres in Chapter 4.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "episode_kilika",
            title = "Kilika Island",
            location = "Chapter 5",
            detail = "Follow Dona to the temple.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "episode_luca",
            title = "Luca",
            location = "Chapter 5",
            detail = "Follow the Moogle from the Highroad stairs to the docks.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_LUCA
        ),
        ReferenceItem(
            id = "episode_miihen",
            title = "Mi'ihen Highroad",
            location = "Chapter 5",
            detail = "Rin must name someone other than himself.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "episode_moonflow",
            title = "Moonflow",
            location = "Chapter 5",
            detail = "Join Tobli's musicians on stage.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "episode_guadosalam",
            title = "Guadosalam",
            location = "Chapter 5",
            detail = "Talk to Tromell twice outside the Chateau.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "episode_thunder",
            title = "Thunder Plains",
            location = "Chapter 5",
            detail = "Clear the towers, beat Humbaba, then save Cid from Machina Panzer.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "episode_macalania",
            title = "Macalania Woods",
            location = "Chapter 5",
            detail = "Finish the spring scenes. The agency at the lake adds its own if O'aka's debt was cleared in Chapter 2.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "episode_gagazet",
            title = "Mt. Gagazet",
            location = "Chapter 5",
            detail = "Beat Garik in Chapter 3. Lian and Ayde should have been advised on the Thunder Plains in Chapter 3 too.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "episode_calm",
            title = "Calm Lands",
            location = "Chapter 5",
            detail = "Needs over 400 Publicity points from Chapters 1 to 4.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "episode_djose",
            title = "Djose Temple",
            location = "Chapter 5",
            detail = "Beat Experiment, first at a low level and again at level 5.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "episode_bikanel",
            title = "Bikanel Desert",
            location = "Chapter 5",
            detail = "Find the ten gatekeepers, then beat Angra Mainyu.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "episode_bevelle",
            title = "Bevelle",
            location = "Chapter 5",
            detail = "Talk to Maroda at the entrance.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "episode_mushroom",
            title = "Mushroom Rock Road",
            location = "Chapter 5",
            detail = "Win the Youth League tournament on the road. With New Yevon there is no tournament, so walk up to headquarters.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MUSHROOM
        )
    )
}
