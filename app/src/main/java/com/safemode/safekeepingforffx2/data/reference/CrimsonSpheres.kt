package com.safemode.safekeepingforffx2.data.reference

/**
 * The ten spheres that open the Den of Woe.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object CrimsonSpheres {

    const val CATEGORY_ID = "crimson_spheres"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Crimson Spheres",
        note = "You need all ten to open the Den of Woe in Chapter 5, and four of them can be missed. Watching them with Shinra is part of Story Completion.",
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "crimson_sphere_1",
            title = "Crimson Sphere 1",
            location = "Bevelle Underground",
            detail = "On the ground after the Malboro fight. It isn't there in Chapter 5.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "crimson_sphere_2",
            title = "Crimson Sphere 2",
            location = "Farplane",
            detail = "Yours after the scenes at the end of Chapter 3.",
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "crimson_sphere_3",
            title = "Crimson Sphere 3",
            location = "Farplane",
            detail = "Yours after the scenes at the end of Chapter 3.",
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "crimson_sphere_4",
            title = "Crimson Sphere 4",
            location = "Chateau Leblanc",
            detail = "Chest in the hidden passage. Take it while you're there for the Gaol Sphere in Chapter 3.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "crimson_sphere_5",
            title = "Crimson Sphere 5",
            location = "Celsius - Engine Room",
            detail = "Talk to Leblanc after the concert and before you speak to Shinra on the bridge.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "crimson_sphere_6",
            title = "Crimson Sphere 6",
            location = "Via Infinito - Cloister 0",
            detail = "On the first platform.",
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "crimson_sphere_7",
            title = "Crimson Sphere 7",
            location = "Den of Woe entrance",
            detail = "Nooj gives it to you at the north end of the ravine.",
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "crimson_sphere_8",
            title = "Crimson Sphere 8",
            location = "Via Infinito - Cloister 20",
            detail = "Pick it up after beating Aranea.",
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "crimson_sphere_9",
            title = "Crimson Sphere 9",
            location = "Den of Woe entrance",
            detail = "Ormi drops it at the sealed door during Foggy Fiend Frenzy. Walk the ravine to its north end in Chapter 1.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "crimson_sphere_10",
            title = "Crimson Sphere 10",
            location = "Chateau Leblanc",
            detail = "Found inside while you're in disguise.",
            storyStage = StoryStage.CHATEAU
        )
    )
}
