package com.safemode.safekeepingforffx2.data.reference

/**
 * Where Al Bhed Primers come from. The game has 26, one per letter, and picks the letter itself.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object AlBhedPrimers {

    const val CATEGORY_ID = "al_bhed_primers"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Al Bhed Primers",
        note = "There are 26 primers, one for each letter, and the game decides which letter you get. These are the places that hand them out.",
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "primer_ch1_celsius",
            title = "Buddy and Brother (4 primers)",
            location = "Celsius - Bridge",
            detail = "Talk to both of them after the Luca opening.",
            section = "Chapter 1",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "primer_ch1_luca",
            title = "Rin in the stadium",
            location = "Luca Stadium - Basement",
            detail = "Talk to Rin.",
            section = "Chapter 1",
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "primer_ch1_djose",
            title = "Great Hall floor",
            location = "Djose Temple",
            detail = "Lying on the floor of the Great Hall.",
            section = "Chapter 1",
            storyStage = StoryStage.CH1_DJOSE
        ),
        ReferenceItem(
            id = "primer_ch1_macalania",
            title = "O'aka's escape",
            location = "Macalania Woods",
            detail = "Yours during the scene where O'aka slips past you.",
            section = "Chapter 1",
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "primer_ch1_bikanel",
            title = "First visit to the camp",
            location = "Bikanel Desert",
            detail = "Given to you when you arrive at the excavation camp.",
            section = "Chapter 1",
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "primer_ch1_dig",
            title = "Digging in the desert",
            location = "Bikanel Desert",
            detail = "Can turn up on excavation trips, so keep digging if you're short.",
            section = "Chapter 1",
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "primer_ch2_celsius",
            title = "The Awesome Sphere video",
            location = "Celsius - Bridge",
            detail = "Watch the sphere with Shinra.",
            section = "Chapter 2",
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "primer_ch3_macalania",
            title = "Travel agency defense",
            location = "Lake Macalania",
            detail = "Reward for the mission.",
            section = "Chapter 3",
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "primer_ch3_djose",
            title = "Djose mission",
            location = "Djose Temple",
            detail = "Given to you as the mission starts.",
            section = "Chapter 3",
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "primer_ch4_celsius",
            title = "Bridge conversation",
            location = "Celsius - Bridge",
            detail = "Talk with Buddy, Paine and Rikku at the start of the chapter.",
            section = "Chapter 4",
            storyStage = StoryStage.CH4_CELSIUS
        ),
        ReferenceItem(
            id = "primer_ch4_commsphere_man",
            title = "CommSphere: Al Bhed man",
            location = "Djose Temple CommSphere",
            detail = "Listen to the man who reports on the temple.",
            caution = Caution.Missable,
            section = "Chapter 4",
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "primer_ch4_commsphere_woman",
            title = "CommSphere: Al Bhed woman",
            location = "Djose Temple CommSphere",
            detail = "Listen to the woman who talks about a password.",
            caution = Caution.Missable,
            section = "Chapter 4",
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "primer_ch5_thunder",
            title = "Cid's thanks",
            location = "Thunder Plains - New Cave",
            detail = "Beat Machina Panzer.",
            section = "Chapter 5",
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "primer_ch5_djose",
            title = "Antechamber chest",
            location = "Djose Temple",
            detail = "Treasure chest in the Antechamber.",
            section = "Chapter 5",
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "primer_ch5_farplane",
            title = "End of the road",
            location = "Road to the Farplane",
            detail = "Yours when you reach the end of the road.",
            section = "Chapter 5",
            storyStage = StoryStage.CH5_ROAD
        )
    )
}
