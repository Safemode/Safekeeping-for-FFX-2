package com.safemode.safekeepingforffx2.data.reference

/**
 * Every scene that adds to the Story Completion percentage, plus the few steps worth nothing that
 * later scenes depend on. The percentages come to exactly 100.0% on the Youth League path and 99.4%
 * on the New Yevon path, which StoryCompletionTest checks.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object StoryCompletion {

    const val CATEGORY_ID = "story_completion"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Story Completion",
        note = "Each scene is worth 0.2%. The game only shows whole numbers and rounds down, so 25.2% reads as 25%. " +
            "Entries marked Setup are worth nothing on their own, but later scenes need them. " +
            "New Game Plus keeps your percentage, so anything you miss can be picked up on a second run.",
        collapsible = true,
        items = part1() + part2() + part3() + part4() + part5()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "story_ch1_the_impostors_concert",
            title = "The impostor's concert",
            location = "Luca",
            detail = "The opening concert and the chase down to the docks. Plays by itself.",
            tag = "+0.6%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_the_moogle",
            title = "Talk to the Moogle",
            location = "Luca - Docks",
            detail = "Interact with the Moogle on the docks before you finish the chase. Worth nothing now, but it unlocks a scene in the next Luca visit.",
            tag = "Setup",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "story_ch1_take_the_garment_grid_back",
            title = "Take the Garment Grid back",
            location = "Luca - Docks",
            detail = "The dock fights with Leblanc, Logos and Ormi.",
            tag = "+1.0%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 10
        ),
        ReferenceItem(
            id = "story_ch1_meet_the_gullwings",
            title = "Meet the Gullwings",
            location = "Celsius",
            detail = "Scenes on the bridge after the mission. Talk to Brother to move on.",
            tag = "+0.6%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_rikku",
            title = "Talk to Rikku",
            location = "Celsius - Bridge",
            detail = "Speak to Rikku before you leave the airship.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_paine",
            title = "Talk to Paine",
            location = "Celsius - Bridge",
            detail = "Speak to Paine before you leave the airship.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_shinra",
            title = "Talk to Shinra",
            location = "Celsius - Bridge",
            detail = "Speak to Shinra before you leave the airship.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_watch_journeys_start",
            title = "Watch Journey's Start",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu and play Journey's Start.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_barkeep",
            title = "Talk to Barkeep",
            location = "Celsius - Cabin",
            detail = "Speak to the Hypello behind the bar.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_rest_in_the_cabin_chapter_1",
            title = "Rest in the cabin (Chapter 1)",
            location = "Celsius - Cabin",
            detail = "Rest at least once in every chapter from 1 to 4. All four rests are needed for a 0.4% scene in Chapter 5.",
            tag = "Setup",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "story_ch1_a_sphere_wave_at_gagazet",
            title = "A sphere wave at Gagazet",
            location = "Celsius - Bridge",
            detail = "Return to the bridge after resting.",
            tag = "+0.2%",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_race_leblanc_to_the_sphere",
            title = "Race Leblanc to the sphere",
            location = "Mt. Gagazet - Floating Ruins",
            detail = "Climb the ruins, beat the syndicate on the way and defeat Boris at the top.",
            tag = "+2.6%",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS,
            tenths = 26
        ),
        ReferenceItem(
            id = "story_ch1_return_to_the_airship",
            title = "Return to the airship",
            location = "Celsius",
            detail = "Plays after the mission.",
            tag = "+0.2%",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_comfort_brother",
            title = "Comfort Brother",
            location = "Celsius - Bridge",
            detail = "Brother is sulking on the bridge. Talk to him before you talk to anyone who moves the story on.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_look_at_the_new_sphere",
            title = "Look at the new sphere",
            location = "Celsius - Bridge",
            detail = "Talk to Shinra. The world map opens afterwards.",
            tag = "+0.2%",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_home_again",
            title = "Home again",
            location = "Besaid Village",
            detail = "Arrive on Besaid and talk to Lulu in the village.",
            tag = "+0.8%",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch1_find_wakka_in_the_cave",
            title = "Find Wakka in the cave",
            location = "Besaid Cave",
            detail = "Collect the code digits, open the cave and finish the mission inside.",
            tag = "+0.8%",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch1_leave_besaid",
            title = "Leave Besaid",
            location = "Besaid Island",
            detail = "Scenes on the way back to the airship.",
            tag = "+0.6%",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_arrive_in_kilika",
            title = "Arrive in Kilika",
            location = "Kilika Port",
            detail = "Plays when you land.",
            tag = "+0.2%",
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_overhear_dona_and_barthello",
            title = "Overhear Dona and Barthello",
            location = "Kilika Port",
            detail = "Walk up to Dona's hut at the north end of the port.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_dona",
            title = "Talk to Dona",
            location = "Kilika Port - Dona's hut",
            detail = "Speak to Dona inside the hut.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_how_the_grid_was_stolen",
            title = "How the grid was stolen",
            location = "Luca",
            detail = "Yuna's flashback to the concert. Walk through Luca to play it.",
            tag = "+1.0%",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA,
            tenths = 10
        ),
        ReferenceItem(
            id = "story_ch1_rikku_in_the_moogle_suit",
            title = "Rikku in the Moogle suit",
            location = "Luca",
            detail = "Part of the same flashback. It only plays if you talked to the Moogle on the docks in the prologue.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_end_of_the_flashback",
            title = "End of the flashback",
            location = "Luca",
            detail = "Plays once the flashback is over.",
            tag = "+0.2%",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_rin",
            title = "Talk to Rin",
            location = "Luca",
            detail = "Speak to Rin before you head up to the Highroad.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_arrive_on_the_highroad",
            title = "Arrive on the Highroad",
            location = "Mi'ihen Highroad",
            detail = "Plays when you leave Luca for the Highroad.",
            tag = "+0.2%",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_meet_yaibal",
            title = "Meet Yaibal",
            location = "Mushroom Rock Road",
            detail = "Arrive at Mushroom Rock and join Foggy Fiend Frenzy.",
            tag = "+0.4%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch1_accept_the_fiend_hunt",
            title = "Accept the fiend hunt",
            location = "Mushroom Rock Road",
            detail = "Agree to help the Youth League clear the fiends.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_clasko_first_time",
            title = "Talk to Clasko (first time)",
            location = "Mushroom Rock Road",
            detail = "Speak to Clasko near Yaibal before you start the mission.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_catch_up_with_the_syndicate",
            title = "Catch up with the syndicate",
            location = "Mushroom Rock Ravine",
            detail = "Plays during Foggy Fiend Frenzy.",
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_watch_ormi_drop_a_sphere",
            title = "Watch Ormi drop a sphere",
            location = "Den of Woe entrance",
            detail = "Go to the far north end of the ravine, where Leblanc's crew is searching. Crimson Sphere 9 is found here.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_meet_the_man_at_the_sealed_cave",
            title = "Meet the man at the sealed cave",
            location = "Den of Woe entrance",
            detail = "Stay at the sealed door for the second scene.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_reach_youth_league_headquarters",
            title = "Reach Youth League Headquarters",
            location = "Mushroom Rock Road",
            detail = "Finish the mission and ride up to headquarters.",
            tag = "+0.4%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_lucil",
            title = "Talk to Lucil",
            location = "Youth League Headquarters",
            detail = "Speak to Lucil in front of the building.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_lucil_again",
            title = "Talk to Lucil again",
            location = "Youth League Headquarters",
            detail = "Speak to Lucil a second time. The two talks count separately.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_meet_maechen",
            title = "Meet Maechen",
            location = "Youth League Headquarters",
            detail = "Talk to Maechen outside headquarters and agree to listen.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_hear_maechens_whole_story",
            title = "Hear Maechen's whole story",
            location = "Youth League Headquarters",
            detail = "Seven separate scenes. Don't press anything to skip or cut him off, or you lose every scene after that point (1.4% in all).",
            caution = Caution.Missable,
            tag = "+1.4%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 14
        ),
        ReferenceItem(
            id = "story_ch1_shake_maechens_hand",
            title = "Shake Maechen's hand",
            location = "Youth League Headquarters",
            detail = "Let him finish and accept the handshake.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_watch_crimson_report_1",
            title = "Watch Crimson Report 1",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu. You need Crimson Sphere 9 from the ravine. It can also be watched in a later chapter.",
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_invite_clasko_aboard",
            title = "Invite Clasko aboard",
            location = "Mushroom Rock Road",
            detail = "After the mission, talk to Clasko again and let him join you. Scenes in Chapter 2 depend on this.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_clasko_on_the_airship",
            title = "Talk to Clasko on the airship",
            location = "Celsius",
            detail = "Speak to Clasko once after he comes aboard.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_interview_at_the_temple",
            title = "Interview at the temple",
            location = "Djose Temple",
            detail = "Arrive at Djose, wait in the queue and meet Gippal.",
            tag = "+0.8%",
            section = StoryStage.CH1_DJOSE.label,
            storyStage = StoryStage.CH1_DJOSE,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch1_walk_with_gippal",
            title = "Walk with Gippal",
            location = "Pilgrimage Road",
            detail = "Plays after the interview. You leave with Gippal's letter for the desert.",
            tag = "+0.2%",
            section = StoryStage.CH1_DJOSE.label,
            storyStage = StoryStage.CH1_DJOSE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_arrive_at_the_moonflow",
            title = "Arrive at the Moonflow",
            location = "Moonflow",
            detail = "Plays when you land.",
            tag = "+0.2%",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_tobli_first",
            title = "Talk to Tobli first",
            location = "Moonflow - South Wharf",
            detail = "Speak to Tobli before you talk to the Hypello beside him.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_toblis_thanks",
            title = "Tobli's thanks",
            location = "Moonflow",
            detail = "Plays with the escort job.",
            tag = "+0.2%",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_finish_shave_the_hypello",
            title = "Finish Shave the Hypello?",
            location = "Moonflow",
            detail = "Talk to the Hypello, then guard the wagon on its way back to Tobli. Worth nothing now, but Chapter 2's Moonflow scene needs it.",
            tag = "Setup",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "story_ch1_arrive_in_guadosalam",
            title = "Arrive in Guadosalam",
            location = "Guadosalam",
            detail = "Plays when you land.",
            tag = "+0.2%",
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_try_to_visit_the_farplane",
            title = "Try to visit the Farplane",
            location = "Guadosalam",
            detail = "Walk up to the Farplane entrance. It's blocked, and that is the scene you want.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_arrive_on_the_thunder_plains",
            title = "Arrive on the Thunder Plains",
            location = "Thunder Plains",
            detail = "Plays when you land.",
            tag = "+0.2%",
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_arrive_in_the_woods",
            title = "Arrive in the woods",
            location = "Macalania Woods",
            detail = "Walk in and meet Bayra, the first spirit musician.",
            tag = "+0.4%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_donga",
            title = "Talk to Donga",
            location = "Macalania Woods",
            detail = "Speak to the second spirit musician.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_pukutak",
            title = "Talk to Pukutak",
            location = "Macalania Woods",
            detail = "Speak to the third spirit musician.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_tromell",
            title = "Talk to Tromell",
            location = "Macalania Woods",
            detail = "Find Tromell near the spring and hear all three parts. Don't walk off early.",
            caution = Caution.Missable,
            tag = "+0.6%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_the_debt_collectors",
            title = "The debt collectors",
            location = "Lake Macalania",
            detail = "Go down to the travel agency and take on the search for O'aka.",
            tag = "+0.4%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch1_find_and_hide_oaka",
            title = "Find and hide O'aka",
            location = "Macalania Woods",
            detail = "Chase O'aka through the woods, then let him hide on the airship instead of handing him over.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_talk_to_oaka_on_the_airship",
            title = "Talk to O'aka on the airship",
            location = "Celsius - Cabin",
            detail = "Speak to O'aka once he has set up shop.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_meet_nhadala",
            title = "Meet Nhadala",
            location = "Bikanel Desert",
            detail = "Deliver Gippal's letter at the camp.",
            tag = "+0.6%",
            section = StoryStage.CH1_BIKANEL.label,
            storyStage = StoryStage.CH1_BIKANEL,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_first_dig",
            title = "First dig",
            location = "Bikanel Desert",
            detail = "Finish one excavation trip and report back to Nhadala.",
            tag = "+0.2%",
            section = StoryStage.CH1_BIKANEL.label,
            storyStage = StoryStage.CH1_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_meet_baralai",
            title = "Meet Baralai",
            location = "Bevelle",
            detail = "Visit Bevelle and speak with the New Yevon leader. Don't leave this for later: skipping it changes a Chapter 2 scene.",
            tag = "+0.6%",
            section = StoryStage.CH1_BEVELLE.label,
            storyStage = StoryStage.CH1_BEVELLE,
            tenths = 6
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "story_ch1_arrive_in_the_calm_lands",
            title = "Arrive in the Calm Lands",
            location = "Calm Lands",
            detail = "Plays when you land. Sign up for the Publicity and Marriage campaigns while you're here.",
            tag = "+0.2%",
            section = StoryStage.CH1_BEVELLE.label,
            storyStage = StoryStage.CH1_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_visit_kimahri",
            title = "Visit Kimahri",
            location = "Mt. Gagazet",
            detail = "Arrive at the mountain gate and talk to Kimahri.",
            tag = "+0.4%",
            section = StoryStage.CH1_GAGAZET.label,
            storyStage = StoryStage.CH1_GAGAZET,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch1_the_hunt_in_the_dome",
            title = "The hunt in the dome",
            location = "Zanarkand Ruins",
            detail = "Follow the syndicate through the ruins and into the cloister, where Cid is waiting.",
            tag = "+1.2%",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND,
            tenths = 12
        ),
        ReferenceItem(
            id = "story_ch1_tell_cid_youre_angry",
            title = "Tell Cid you're angry",
            location = "Zanarkand - Cloister",
            detail = "Pick \"You bet I do!\" when Cid asks. The other answer moves his next scene to the Thunder Plains in Chapter 3.",
            tag = "Setup",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "story_ch1_finish_the_cloister",
            title = "Finish the cloister",
            location = "Zanarkand - Cloister",
            detail = "Beat the Guardian Beast and take the sphere.",
            tag = "+0.6%",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_called_to_the_bridge",
            title = "Called to the bridge",
            location = "Celsius - Bridge",
            detail = "Plays when the airship picks up the Kilika sphere wave.",
            tag = "+0.2%",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch1_sneak_through_the_woods",
            title = "Sneak through the woods",
            location = "Kilika Woods",
            detail = "Return to Kilika when the hotspot appears and get past the guards.",
            tag = "+0.6%",
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch1_steal_the_sphere",
            title = "Steal the sphere",
            location = "Kilika Temple",
            detail = "Beat the guards at the temple and escape. Ends Chapter 1.",
            tag = "+0.4%",
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_look_at_the_awesome_sphere",
            title = "Look at the Awesome Sphere",
            location = "Celsius",
            detail = "Scenes on the bridge and in the cabin. Talk to Shinra, then Brother, then Barkeep, and push the three musicians into the lift for the party.",
            tag = "+2.2%",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            tenths = 22
        ),
        ReferenceItem(
            id = "story_ch2_choose_a_destination",
            title = "Choose a destination",
            location = "Celsius - Bridge",
            detail = "Plays when Brother asks where to go.",
            tag = "+0.2%",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_give_the_sphere_to_a_faction",
            title = "Give the sphere to a faction",
            location = "Celsius - Bridge",
            detail = "Your biggest choice in the game. Handing it to the Youth League is the path that reaches 100%. New Yevon tops out at 99.4%.",
            tag = "Setup",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "story_ch2_heros_welcome_at_the_youth_league",
            title = "Hero's welcome at the Youth League",
            location = "Youth League Headquarters",
            detail = "Deliver the sphere to Nooj.",
            tag = "+1.0%",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            tenths = 10,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch2_heros_welcome_at_new_yevon",
            title = "Hero's welcome at New Yevon",
            location = "Bevelle",
            detail = "Deliver the sphere to Baralai.",
            tag = "+0.6%",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            tenths = 6,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_the_airship_is_robbed",
            title = "The airship is robbed",
            location = "Celsius",
            detail = "Fight through the syndicate's goons on your way to the bridge.",
            tag = "+0.6%",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch2_rest_in_the_cabin_chapter_2",
            title = "Rest in the cabin (Chapter 2)",
            location = "Celsius - Cabin",
            detail = "The second of four rests. See Chapter 1.",
            tag = "Setup",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "story_ch2_dattos_verdict_youth_league",
            title = "Datto's verdict (Youth League)",
            location = "Besaid Island",
            detail = "Plays when you land.",
            tag = "+0.2%",
            section = StoryStage.CH2_BESAID.label,
            storyStage = StoryStage.CH2_BESAID,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch2_dattos_verdict_new_yevon",
            title = "Datto's verdict (New Yevon)",
            location = "Besaid Island",
            detail = "Plays when you land.",
            tag = "+0.2%",
            section = StoryStage.CH2_BESAID.label,
            storyStage = StoryStage.CH2_BESAID,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_meet_beclem",
            title = "Meet Beclem",
            location = "Besaid Island",
            detail = "Talk to Beclem and play Gunner's Gauntlet at least once. Beating his score wins the Enigma Plate.",
            tag = "+0.6%",
            section = StoryStage.CH2_BESAID.label,
            storyStage = StoryStage.CH2_BESAID,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch2_dona_takes_sides",
            title = "Dona takes sides",
            location = "Kilika Port",
            detail = "Plays near the Save Sphere when you land.",
            tag = "+0.2%",
            section = StoryStage.CH2_KILIKA.label,
            storyStage = StoryStage.CH2_KILIKA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_donas_warning",
            title = "Dona's warning",
            location = "Kilika Port",
            detail = "Plays in the same visit if you sided with New Yevon.",
            tag = "+0.2%",
            section = StoryStage.CH2_KILIKA.label,
            storyStage = StoryStage.CH2_KILIKA,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_shelindas_broadcast",
            title = "Shelinda's broadcast",
            location = "Luca",
            detail = "Land in Luca and let the interview play.",
            tag = "+0.8%",
            section = StoryStage.CH2_KILIKA.label,
            storyStage = StoryStage.CH2_KILIKA,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch2_meet_calli",
            title = "Meet Calli",
            location = "Mi'ihen Highroad",
            detail = "Talk to Calli and start Cuckoo for Chocobos.",
            tag = "+0.6%",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch2_rikku_runs_out_of_patience",
            title = "Rikku runs out of patience",
            location = "Mi'ihen Highroad",
            detail = "Lose the chocobo a few times on purpose. Guess right too early and this scene is skipped.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_help_at_the_agency",
            title = "Help at the agency",
            location = "Mi'ihen Highroad",
            detail = "Plays as the chase reaches the travel agency. Reach the Chocobo Eater before the timer runs out.",
            tag = "+0.2%",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_clasko_joins_the_chase",
            title = "Clasko joins the chase",
            location = "Mi'ihen Highroad",
            detail = "Only plays if Clasko is aboard the airship.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_calli_rides_again",
            title = "Calli rides again",
            location = "Mi'ihen Highroad",
            detail = "Beat the Chocobo Eater.",
            tag = "+0.2%",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_yaibals_greeting",
            title = "Yaibal's greeting",
            location = "Mushroom Rock Road",
            detail = "Plays when you arrive.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch2_the_league_is_hostile",
            title = "The League is hostile",
            location = "Mushroom Rock Road",
            detail = "Plays when you arrive.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_meet_nooj_at_the_sealed_cave",
            title = "Meet Nooj at the sealed cave",
            location = "Den of Woe entrance",
            detail = "Go to the north end of the ravine. Nooj hands over Crimson Sphere 7.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch2_face_nooj_at_the_sealed_cave",
            title = "Face Nooj at the sealed cave",
            location = "Den of Woe entrance",
            detail = "Go to the north end of the ravine.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_paine_knows_him",
            title = "Paine knows him",
            location = "Den of Woe entrance",
            detail = "Plays straight after Nooj.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_elma_turns_you_away",
            title = "Elma turns you away",
            location = "Mushroom Rock Road",
            detail = "Walk up to the lift that leads to headquarters.",
            tag = "+0.4%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 4,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_talk_to_elma",
            title = "Talk to Elma",
            location = "Youth League Headquarters",
            detail = "Ride up to headquarters and speak to Elma.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch2_watch_crimson_sphere_7",
            title = "Watch Crimson Sphere 7",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_dropped_on_the_road",
            title = "Dropped on the road",
            location = "Djose Highroad",
            detail = "Follow the goons looking for something, and take the uniform from Ormi's group.",
            tag = "+0.4%",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_sell_tickets_for_tobli",
            title = "Sell tickets for Tobli",
            location = "Moonflow",
            detail = "Agree to help Tobli sell his concert tickets. Needs Shave the Hypello? finished in Chapter 1.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH2_MOONFLOW.label,
            storyStage = StoryStage.CH2_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_get_turned_away_at_the_chateau",
            title = "Get turned away at the Chateau",
            location = "Guadosalam",
            detail = "Walk up to the Chateau Leblanc entrance before you have all three uniforms.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH2_GUADOSALAM.label,
            storyStage = StoryStage.CH2_GUADOSALAM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_clear_oakas_debt",
            title = "Clear O'aka's debt",
            location = "Celsius - Cabin",
            detail = "Buy from O'aka, or pay him, until his 100,000 gil debt is gone. Do it this chapter. It decides the Chapter 5 ending at Lake Macalania.",
            tag = "Setup",
            section = StoryStage.CH2_GUADOSALAM.label,
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "story_ch2_find_cid_sulking",
            title = "Find Cid sulking",
            location = "Thunder Plains",
            detail = "Only here if you told Cid you were angry in Zanarkand.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_the_band_is_missing",
            title = "The band is missing",
            location = "Macalania Woods",
            detail = "Talk to the Hypello and take the letter for the musicians.",
            tag = "+0.4%",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_gather_the_spirit_musicians",
            title = "Gather the spirit musicians",
            location = "Macalania Woods",
            detail = "Talk to Bayra, then follow the butterflies to find Donga and Pukutak.",
            tag = "+1.0%",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER,
            tenths = 10
        ),
        ReferenceItem(
            id = "story_ch2_check_the_oasis",
            title = "Check the Oasis",
            location = "Bikanel Desert",
            detail = "Talk to Nhadala and fight the goon at the Oasis for a uniform.",
            tag = "+0.2%",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_clasko_finds_the_ranch",
            title = "Clasko finds the ranch",
            location = "Calm Lands",
            detail = "Land in the Calm Lands with Clasko aboard and follow him to the old Monster Arena. Finish Clean Sweep to open the Chocobo Ranch.",
            caution = Caution.Missable,
            tag = "+0.6%",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch2_meet_lian_and_ayde",
            title = "Meet Lian and Ayde",
            location = "Calm Lands",
            detail = "Speak to the two Ronso children near the Gagazet end of the plain. Later scenes depend on this.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_kimahris_troubles",
            title = "Kimahri's troubles",
            location = "Mt. Gagazet",
            detail = "Talk to Kimahri at the gate.",
            tag = "+0.4%",
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_climb_to_the_hot_springs",
            title = "Climb to the hot springs",
            location = "Mt. Gagazet",
            detail = "Climb the cliff and win the uniform at the springs.",
            tag = "+0.6%",
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch2_brother_approves",
            title = "Brother approves",
            location = "Celsius",
            detail = "Plays back on the airship.",
            tag = "+0.2%",
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_tourists_in_zanarkand",
            title = "Tourists in Zanarkand",
            location = "Zanarkand Ruins",
            detail = "Arrive and talk to Isaaru.",
            tag = "+0.4%",
            section = StoryStage.CH2_ZANARKAND.label,
            storyStage = StoryStage.CH2_ZANARKAND,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_finish_operation_monkey",
            title = "Finish Operation: Monkey!",
            location = "Zanarkand Ruins",
            detail = "Pair up all the monkeys in Chapter 2 or 3. Chapter 5's Zanarkand scene needs it, and it pays out a Soul of Thamasa.",
            tag = "Setup",
            section = StoryStage.CH2_ZANARKAND.label,
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "story_ch2_go_in_disguise",
            title = "Go in disguise",
            location = "Guadosalam",
            detail = "Wear the three uniforms and enter the Chateau.",
            tag = "+0.4%",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_inside_the_chateau",
            title = "Inside the Chateau",
            location = "Chateau Leblanc",
            detail = "Massage Leblanc, look around and find the hidden passage.",
            tag = "+1.4%",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU,
            tenths = 14
        ),
        ReferenceItem(
            id = "story_ch2_the_other_half_of_the_sphere",
            title = "The other half of the sphere",
            location = "Chateau Leblanc",
            detail = "Beat Logos, Ormi and Leblanc, then see what's on the sphere.",
            tag = "+1.4%",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU,
            tenths = 14
        ),
        ReferenceItem(
            id = "story_ch2_a_new_alliance",
            title = "A new alliance",
            location = "Celsius",
            detail = "Plays after you leave the Chateau.",
            tag = "+0.6%",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch2_break_into_the_temple",
            title = "Break into the temple",
            location = "Bevelle",
            detail = "Enter Bevelle with Leblanc's crew.",
            tag = "+0.2%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch2_welcomed_inside",
            title = "Welcomed inside",
            location = "Bevelle",
            detail = "Plays at the entrance.",
            tag = "+0.2%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_taken_for_spies",
            title = "Taken for spies",
            location = "Bevelle",
            detail = "Plays at the entrance.",
            tag = "+0.2%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch2_fiends_in_the_temple",
            title = "Fiends in the temple",
            location = "Bevelle",
            detail = "Fight your way down.",
            tag = "+0.4%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_no_time_to_explain",
            title = "No time to explain",
            location = "Bevelle",
            detail = "Plays on the way down.",
            tag = "+0.2%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch2_the_place_from_the_sphere",
            title = "The place from the sphere",
            location = "Bevelle Underground",
            detail = "Search the lower levels.",
            tag = "+0.4%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch2_bahamut",
            title = "Bahamut",
            location = "Bevelle Underground",
            detail = "Go on to the chamber at the bottom and beat Bahamut.",
            tag = "+0.6%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 6
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "story_ch2_vegnagun_is_gone",
            title = "Vegnagun is gone",
            location = "Bevelle Underground",
            detail = "Ends Chapter 2.",
            tag = "+0.8%",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch3_fiends_everywhere",
            title = "Fiends everywhere",
            location = "Celsius",
            detail = "Scenes on the bridge at the start of the chapter.",
            tag = "+0.8%",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch3_see_gippal_again",
            title = "See Gippal again",
            location = "Djose Temple",
            detail = "Visit Djose before you finish both Besaid and Kilika. It's gone once Djose becomes a hotspot.",
            tag = "+0.2%",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_soldiers_search_for_baralai",
            title = "Soldiers search for Baralai",
            location = "Bevelle",
            detail = "Visit New Yevon Headquarters before you finish both Besaid and Kilika. It's gone once Djose becomes a hotspot.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch3_go_down_with_paine",
            title = "Go down with Paine",
            location = "Bevelle Underground",
            detail = "Warp back down and go to the bottom of the underground. Same deadline as the scene before it.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch3_rest_in_the_cabin_chapter_3",
            title = "Rest in the cabin (Chapter 3)",
            location = "Celsius - Cabin",
            detail = "The third of four rests. See Chapter 1.",
            tag = "Setup",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE
        ),
        ReferenceItem(
            id = "story_ch3_fiends_at_the_temple",
            title = "Fiends at the temple",
            location = "Besaid Village",
            detail = "Talk to everyone in front of the temple and let Shinra place a CommSphere.",
            tag = "+1.0%",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID,
            tenths = 10
        ),
        ReferenceItem(
            id = "story_ch3_go_in_with_wakka",
            title = "Go in with Wakka",
            location = "Besaid Temple",
            detail = "Fight down to the Chamber of the Fayth and beat Valefor.",
            tag = "+0.6%",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch3_beclem_steps_back",
            title = "Beclem steps back",
            location = "Besaid Temple",
            detail = "Plays after the fight.",
            tag = "+0.4%",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch3_dona_needs_help",
            title = "Dona needs help",
            location = "Kilika Port",
            detail = "Talk to Dona in her hut, then slip through the gate at the north end.",
            tag = "+0.4%",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch3_walk_the_treetops",
            title = "Walk the treetops",
            location = "Kilika Woods",
            detail = "Look at each blocked path, then take the hidden route from the bottom left.",
            tag = "+0.2%",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_ifrit",
            title = "Ifrit",
            location = "Kilika Temple",
            detail = "Save Barthello and beat Ifrit.",
            tag = "+0.4%",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch3_compare_notes",
            title = "Compare notes",
            location = "Celsius",
            detail = "Plays back on the airship.",
            tag = "+0.6%",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch3_the_sphere_break_tournament",
            title = "The Sphere Break tournament",
            location = "Luca",
            detail = "Win three qualifying games, then beat Shinra in the final for the Lady Luck dressphere.",
            tag = "+0.8%",
            section = StoryStage.CH3_LUCA.label,
            storyStage = StoryStage.CH3_LUCA,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch3_machina_mayhem",
            title = "Machina Mayhem",
            location = "Mi'ihen Highroad",
            detail = "Finish the mission. Destroy seven or more groups of machina and let Rin turn up at the end.",
            tag = "+0.6%",
            section = StoryStage.CH3_MIIHEN.label,
            storyStage = StoryStage.CH3_MIIHEN,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch3_yaibal_keeps_his_distance",
            title = "Yaibal keeps his distance",
            location = "Mushroom Rock Road",
            detail = "Plays when you arrive.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch3_yaibal_stands_guard",
            title = "Yaibal stands guard",
            location = "Mushroom Rock Road",
            detail = "Plays when you arrive.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch3_nooj_is_missing",
            title = "Nooj is missing",
            location = "Mushroom Rock Road",
            detail = "Lucil talks to you on the way to headquarters.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_toblis_show",
            title = "Tobli's show",
            location = "Moonflow",
            detail = "Go to the Moonflow and see how the concert went.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_cheer_leblanc_up",
            title = "Cheer Leblanc up",
            location = "Chateau Leblanc",
            detail = "Talk to Ormi and Logos, then Leblanc upstairs, then Ormi and Logos again.",
            tag = "+0.6%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch3_watch_logoss_sphere",
            title = "Watch Logos's sphere",
            location = "Chateau Leblanc",
            detail = "Take the hidden passage behind the living room to the second room.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_watch_ormis_sphere",
            title = "Watch Ormi's sphere",
            location = "Chateau Leblanc",
            detail = "Take the hidden passage behind the living room to the second room.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_watch_the_gaol_sphere",
            title = "Watch the Gaol Sphere",
            location = "Chateau Leblanc",
            detail = "It's on the stand beside the bed in the same room.",
            tag = "+0.4%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch3_ask_maechen_about_the_war",
            title = "Ask Maechen about the war",
            location = "Chateau Leblanc",
            detail = "Plays when Maechen comes in.",
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_talk_to_maechen_again",
            title = "Talk to Maechen again",
            location = "Chateau Leblanc",
            detail = "Speak to him again, ask him to go on and let him finish. Easy to walk past. Pick up Crimson Sphere 4 in the hidden passage while you're here.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_send_lian_and_ayde_to_guadosalam",
            title = "Send Lian and Ayde to Guadosalam",
            location = "Thunder Plains",
            detail = "Talk to the two Ronso children and give them advice. You must have met them in the Calm Lands in Chapter 2.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_save_the_travel_agency",
            title = "Save the travel agency",
            location = "Lake Macalania",
            detail = "Beat all six groups, then step away from the agency for the last scene with O'aka.",
            tag = "+0.8%",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch3_watch_crimson_sphere_4",
            title = "Watch Crimson Sphere 4",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_nhadalas_errand",
            title = "Nhadala's errand",
            location = "Bikanel Desert",
            detail = "Talk to Nhadala at the camp.",
            tag = "+0.2%",
            section = StoryStage.CH3_BIKANEL.label,
            storyStage = StoryStage.CH3_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_meet_marnela",
            title = "Meet Marnela",
            location = "Cactuar Nation",
            detail = "Travel to the Cactuar Nation with Benzo.",
            tag = "+0.2%",
            section = StoryStage.CH3_BIKANEL.label,
            storyStage = StoryStage.CH3_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_three_old_friends",
            title = "Three old friends",
            location = "Bevelle Underground",
            detail = "Find Nooj, Gippal and Baralai below the temple.",
            tag = "+1.0%",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE,
            tenths = 10
        ),
        ReferenceItem(
            id = "story_ch3_after_them",
            title = "After them",
            location = "Bevelle Underground",
            detail = "Plays at the end of the area. Beat the Malboro and take Crimson Sphere 1 on the way.",
            tag = "+0.4%",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch3_watch_crimson_sphere_1",
            title = "Watch Crimson Sphere 1",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_into_the_gorge",
            title = "Into the gorge",
            location = "Calm Lands - Gorge Bottom",
            detail = "Go down to the gorge.",
            tag = "+0.2%",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_search_the_cavern",
            title = "Search the cavern",
            location = "Cavern of the Stolen Fayth",
            detail = "Rescue the lost tourists. Yojimbo waits at the end.",
            tag = "+0.2%",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_gariks_anger",
            title = "Garik's anger",
            location = "Mt. Gagazet",
            detail = "Talk to Kimahri, then beat Garik.",
            tag = "+0.4%",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch3_isaarus_news",
            title = "Isaaru's news",
            location = "Zanarkand Ruins",
            detail = "Talk to Isaaru.",
            tag = "+0.2%",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch3_ixion",
            title = "Ixion",
            location = "Djose Temple",
            detail = "Return to Djose when the hotspot appears and beat Ixion.",
            tag = "+0.6%",
            section = StoryStage.CH3_DJOSE_FARPLANE.label,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch3_lost_in_the_farplane",
            title = "Lost in the Farplane",
            location = "Farplane",
            detail = "When Yuna is alone in the dark, keep pressing the button until you have heard four whistles. Ends Chapter 3.",
            tag = "+1.6%",
            section = StoryStage.CH3_DJOSE_FARPLANE.label,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE,
            tenths = 16
        ),
        ReferenceItem(
            id = "story_ch4_what_now",
            title = "What now?",
            location = "Celsius",
            detail = "Scenes on the bridge, in the cabin and on the deck at the start of the chapter.",
            tag = "+1.4%",
            section = StoryStage.CH4_CELSIUS.label,
            storyStage = StoryStage.CH4_CELSIUS,
            tenths = 14
        ),
        ReferenceItem(
            id = "story_ch4_rest_in_the_cabin_chapter_4",
            title = "Rest in the cabin (Chapter 4)",
            location = "Celsius - Cabin",
            detail = "The last of the four rests that unlock a 0.4% scene in Chapter 5.",
            tag = "Setup",
            section = StoryStage.CH4_CELSIUS.label,
            storyStage = StoryStage.CH4_CELSIUS
        ),
        ReferenceItem(
            id = "story_ch4_besaid_commsphere_wakka",
            title = "Besaid CommSphere: Wakka",
            location = "Besaid Island",
            detail = "Pan to Wakka's hut and wait for him to come out. Never leave a CommSphere scene early.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_kilika_commsphere_donas_tour",
            title = "Kilika CommSphere: Dona's tour",
            location = "Kilika Port",
            detail = "Let Dona carry the sphere around the port.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_mushroom_rock_commsphere_yaibal",
            title = "Mushroom Rock CommSphere: Yaibal",
            location = "Mushroom Rock Road",
            detail = "Talk with Yaibal about the trouble in Bevelle.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch4_bevelle_commsphere_maroda",
            title = "Bevelle CommSphere: Maroda",
            location = "Bevelle",
            detail = "Pan to the gate and listen to Maroda.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_watch_crimson_sphere_2",
            title = "Watch Crimson Sphere 2",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_watch_crimson_sphere_3",
            title = "Watch Crimson Sphere 3",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_plan_the_concert",
            title = "Plan the concert",
            location = "Celsius - Bridge",
            detail = "Talk to Buddy after the first wave.",
            tag = "+0.6%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch4_talk_to_paine_about_the_hymn",
            title = "Talk to Paine about the hymn",
            location = "Celsius - Bridge",
            detail = "Speak to Paine after Buddy and before you go to the Moonflow. It's gone once you meet Tobli there.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_besaid_commsphere_wakka_on_fatherhood",
            title = "Besaid CommSphere: Wakka on fatherhood",
            location = "Besaid Island",
            detail = "Keep checking in. Don't leave until Wakka walks off.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_besaid_commsphere_beclem_scolds_the_aurochs",
            title = "Besaid CommSphere: Beclem scolds the Aurochs",
            location = "Besaid Island",
            detail = "Sit through two rounds of blitzball practice first.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_kilika_temple_commsphere_barthello",
            title = "Kilika Temple CommSphere: Barthello",
            location = "Kilika Temple",
            detail = "Zoom in on the entrance and wait until he breaks the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_luca_commsphere_blitzball_season",
            title = "Luca CommSphere: blitzball season",
            location = "Luca",
            detail = "Watch all of Shelinda's interviews. The Al Bhed man is the one that counts.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_djose_commsphere",
            title = "Djose CommSphere",
            location = "Djose Temple",
            detail = "Listen to the Al Bhed at the temple.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_guadosalam_commsphere_ormi",
            title = "Guadosalam CommSphere: Ormi",
            location = "Guadosalam",
            detail = "Watch the Chateau entrance until Ormi speaks.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_thunder_plains_commsphere_the_chocoporter",
            title = "Thunder Plains CommSphere: the ChocoPorter",
            location = "Thunder Plains",
            detail = "Watch until Shinra explains his invention.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_macalania_woods_commsphere_bayra",
            title = "Macalania Woods CommSphere: Bayra",
            location = "Macalania Woods",
            detail = "Listen to Bayra.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_lake_macalania_commsphere_oaka",
            title = "Lake Macalania CommSphere: O'aka",
            location = "Lake Macalania",
            detail = "Zoom in on the agency door and wait for O'aka.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_bevelle_commsphere_the_kinderguardians",
            title = "Bevelle CommSphere: the Kinderguardians",
            location = "Bevelle",
            detail = "Keep checking in until the children look into the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch4_bikanel_commsphere_nhadala",
            title = "Bikanel CommSphere: Nhadala",
            location = "Bikanel Desert",
            detail = "Pan left and listen to Nhadala.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        )
    )

    private fun part4(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "story_ch4_calm_lands_commsphere_claskos_ranch",
            title = "Calm Lands CommSphere: Clasko's ranch",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Needs the ranch open and a chocobo caught before the end of Chapter 3.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_gagazet_gate_commsphere_kimahri",
            title = "Gagazet gate CommSphere: Kimahri",
            location = "Mt. Gagazet",
            detail = "Listen to Kimahri at the gate.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_tobli",
            title = "Hot springs CommSphere: Tobli",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Nine scenes come from this one sphere. Keep reopening it until you have all of them.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_buddy",
            title = "Hot springs CommSphere: Buddy",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_oaka",
            title = "Hot springs CommSphere: O'aka",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_isaaru_and_maroda",
            title = "Hot springs CommSphere: Isaaru and Maroda",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_elma",
            title = "Hot springs CommSphere: Elma",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_maechen",
            title = "Hot springs CommSphere: Maechen",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_nhadala_and_cid",
            title = "Hot springs CommSphere: Nhadala and Cid",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_hot_springs_commsphere_dona",
            title = "Hot springs CommSphere: Dona",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Keep reopening the sphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_highroad_commsphere_rins_case",
            title = "Highroad CommSphere: Rin's case",
            location = "Mi'ihen Highroad",
            detail = "Agree to help Rin and work through the investigation. Steer him to anyone except himself. If he names himself you lose Mi'ihen's Episode Complete and the Mascot dressphere. Needs the CommSphere placed in Chapter 3.",
            caution = Caution.Missable,
            tag = "+0.4%",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch4_wheres_tobli",
            title = "Where's Tobli?",
            location = "Moonflow",
            detail = "Chase Tobli past the debt collectors to the Guadosalam entrance. Finish Wave 2 before you start.",
            tag = "+0.8%",
            section = StoryStage.CH4_MOONFLOW.label,
            storyStage = StoryStage.CH4_MOONFLOW,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch4_get_ready_for_the_show",
            title = "Get ready for the show",
            location = "Celsius",
            detail = "Scenes on the airship. Agree to rehearse with Rikku.",
            tag = "+1.0%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 10
        ),
        ReferenceItem(
            id = "story_ch4_besaid_commsphere_beclem_is_leaving",
            title = "Besaid CommSphere: Beclem is leaving",
            location = "Besaid Island",
            detail = "The most important CommSphere scene. Miss it and Besaid ends in Episode Concluded in Chapter 5, which costs several scenes and the Mascot dressphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_besaid_commsphere_lulu_and_wakka",
            title = "Besaid CommSphere: Lulu and Wakka",
            location = "Besaid Island",
            detail = "Pan right to their hut.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_kilika_commsphere_donas_apology",
            title = "Kilika CommSphere: Dona's apology",
            location = "Kilika Port",
            detail = "Zoom in on Dona.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_kilika_commsphere_the_balloon",
            title = "Kilika CommSphere: the balloon",
            location = "Kilika Port",
            detail = "Keep checking in until Dona ties the sphere to a balloon.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_kilika_temple_commsphere_barthellos_balloons",
            title = "Kilika Temple CommSphere: Barthello's balloons",
            location = "Kilika Temple",
            detail = "Zoom in on Barthello.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_mushroom_rock_commsphere_lucil",
            title = "Mushroom Rock CommSphere: Lucil",
            location = "Mushroom Rock Road",
            detail = "Listen to Lucil.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch4_mushroom_rock_commsphere_yaibals_invitation",
            title = "Mushroom Rock CommSphere: Yaibal's invitation",
            location = "Mushroom Rock Road",
            detail = "Keep checking in until Yuna invites Yaibal.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch4_moonflow_commsphere_elma",
            title = "Moonflow CommSphere: Elma",
            location = "Moonflow",
            detail = "Watch until Elma speaks.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_guadosalam_commsphere_ormis_past",
            title = "Guadosalam CommSphere: Ormi's past",
            location = "Guadosalam",
            detail = "Watch until Ormi speaks.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_lake_macalania_commsphere_oakas_regret",
            title = "Lake Macalania CommSphere: O'aka's regret",
            location = "Lake Macalania",
            detail = "Watch until O'aka speaks.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_zanarkand_commsphere_isaaru",
            title = "Zanarkand CommSphere: Isaaru",
            location = "Zanarkand Ruins",
            detail = "Listen to Isaaru.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_zanarkand_commsphere_isaaru_has_doubts",
            title = "Zanarkand CommSphere: Isaaru has doubts",
            location = "Zanarkand Ruins",
            detail = "Check in again for the second scene.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_clear_the_stage",
            title = "Clear the stage",
            location = "Thunder Plains",
            detail = "Beat Zalamander in the Fiend Haunt.",
            tag = "+0.4%",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch4_on_with_the_show",
            title = "On with the show",
            location = "Celsius",
            detail = "Talk to Buddy or Brother, then Rikku, then Tobli when you're ready.",
            tag = "+1.8%",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT,
            tenths = 18
        ),
        ReferenceItem(
            id = "story_ch4_lennes_story",
            title = "Lenne's story",
            location = "Celsius",
            detail = "Plays after the concert.",
            tag = "+0.8%",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch4_talk_to_leblanc_in_the_engine_room",
            title = "Talk to Leblanc in the engine room",
            location = "Celsius - Engine Room",
            detail = "Go here before you talk to Shinra on the bridge. She hands over Crimson Sphere 5.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch4_set_a_course_for_the_farplane",
            title = "Set a course for the Farplane",
            location = "Celsius - Bridge",
            detail = "Talk to Shinra. Ends Chapter 4.",
            tag = "+0.8%",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch5_a_crew_meeting",
            title = "A crew meeting",
            location = "Celsius - Bridge",
            detail = "Plays at the start of the chapter.",
            tag = "+0.6%",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch5_watch_crimson_sphere_5",
            title = "Watch Crimson Sphere 5",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_news_from_besaid",
            title = "News from Besaid",
            location = "Celsius - Bridge",
            detail = "Plays with the meeting.",
            tag = "+0.2%",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_how_the_airship_was_found",
            title = "How the airship was found",
            location = "Celsius - Engine Room",
            detail = "Walk right up to the engine, then back towards the stairs. Buddy tells the story in three parts.",
            caution = Caution.Missable,
            tag = "+0.6%",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch5_brother_and_barkeep_at_the_bar",
            title = "Brother and Barkeep at the bar",
            location = "Celsius - Cabin",
            detail = "Rest, then walk to the railing and listen. Only plays if you rested in the cabin in each of Chapters 1 to 4.",
            caution = Caution.Missable,
            tag = "+0.4%",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_monkeys_everywhere",
            title = "Monkeys everywhere",
            location = "Zanarkand Ruins",
            detail = "Episode Complete plays on arrival. Needs Operation: Monkey! from Chapter 2 or 3. Don't make Zanarkand your last episode, or the Mascot scene won't trigger.",
            tag = "+0.2%",
            section = StoryStage.CH5_ZANARKAND.label,
            storyStage = StoryStage.CH5_ZANARKAND,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_maechens_farewell",
            title = "Maechen's farewell",
            location = "Zanarkand Ruins",
            detail = "Talk to him straight after the episode ends and before you use the Save Sphere. Say yes to hearing more. He leaves for good, with three scenes.",
            caution = Caution.Missable,
            tag = "+0.6%",
            section = StoryStage.CH5_ZANARKAND.label,
            storyStage = StoryStage.CH5_ZANARKAND,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch5_meet_the_baby",
            title = "Meet the baby",
            location = "Besaid Village",
            detail = "Follow Wakka to the village.",
            tag = "+0.4%",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_beclem_says_goodbye",
            title = "Beclem says goodbye",
            location = "Besaid Beach",
            detail = "Talk to Beclem on the beach. Only plays if you saw him announce his departure in Chapter 4's third wave.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_watch_the_war_buddy_sphere",
            title = "Watch the War Buddy Sphere",
            location = "Besaid - Promontory",
            detail = "Take the waterfall path back and talk to Wakka on the hill.",
            caution = Caution.Missable,
            tag = "+0.4%",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_vidinas_naming",
            title = "Vidina's naming",
            location = "Besaid Village",
            detail = "Enter the village at night. Only plays if you saw Beclem's Chapter 4 scene.",
            caution = Caution.Missable,
            tag = "+0.8%",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch5_dona_breaks_the_deadlock",
            title = "Dona breaks the deadlock",
            location = "Kilika Port",
            detail = "Go to the gate at the north end of the port, then on through the woods.",
            tag = "+0.4%",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_dona_and_barthello",
            title = "Dona and Barthello",
            location = "Kilika Temple",
            detail = "Climb to the temple.",
            tag = "+0.6%",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch5_blitzball_season_opens",
            title = "Blitzball season opens",
            location = "Luca",
            detail = "Plays when you enter the square.",
            tag = "+0.2%",
            section = StoryStage.CH5_LUCA.label,
            storyStage = StoryStage.CH5_LUCA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_follow_that_moogle",
            title = "Follow That Moogle!",
            location = "Luca",
            detail = "Go back up the stairs to the Highroad balcony, then follow the Moogle through town.",
            tag = "+0.4%",
            section = StoryStage.CH5_LUCA.label,
            storyStage = StoryStage.CH5_LUCA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_rin_names_the_culprit",
            title = "Rin names the culprit",
            location = "Mi'ihen Highroad",
            detail = "Meet Rin outside the travel agency.",
            tag = "+0.2%",
            section = StoryStage.CH5_MIIHEN.label,
            storyStage = StoryStage.CH5_MIIHEN,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_anyone_but_rin",
            title = "Anyone but Rin",
            location = "Mi'ihen Highroad",
            detail = "Tick this if Rin did not name himself. If he did, Mi'ihen has no Episode Complete and you can't get the Mascot dressphere.",
            tag = "Setup",
            section = StoryStage.CH5_MIIHEN.label,
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "story_ch5_toblis_encore",
            title = "Tobli's encore",
            location = "Moonflow",
            detail = "Talk to Tobli and go on stage.",
            tag = "+0.4%",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_a_new_leader_for_the_guado",
            title = "A new leader for the Guado",
            location = "Guadosalam",
            detail = "Walk up to the Chateau, then talk to Tromell again.",
            tag = "+0.6%",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch5_tromell_opens_the_locked_room",
            title = "Tromell opens the locked room",
            location = "Guadosalam",
            detail = "Come back after the episode ends and talk to Tromell by the locked door on the left.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_talk_to_the_guado_woman",
            title = "Talk to the Guado woman",
            location = "Guadosalam - Locked room",
            detail = "Speak to her inside. Only plays if you talked to Lian and Ayde on the Thunder Plains in Chapter 3.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_watch_yevons_secret",
            title = "Watch Yevon's Secret",
            location = "Celsius - Bridge",
            detail = "Take Baralai's Sphere from the locked room, then ask Shinra for the Treasure Spheres menu.",
            tag = "+0.2%",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_a_fallen_genius",
            title = "A Fallen Genius?",
            location = "Thunder Plains",
            detail = "Clear the fiends from the towers and beat Humbaba.",
            tag = "+0.2%",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_rescue_cid",
            title = "Rescue Cid",
            location = "Thunder Plains - New Cave",
            detail = "Find Cid in the first section of the cave and beat Machina Panzer.",
            tag = "+0.4%",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_talk_to_cid_on_the_deck",
            title = "Talk to Cid on the deck",
            location = "Celsius - Deck",
            detail = "Speak to Cid once he's aboard.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_talk_to_cid_and_brother",
            title = "Talk to Cid and Brother",
            location = "Celsius - Bridge",
            detail = "Go to the bridge afterwards and talk to them both.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_alone_at_the_spring",
            title = "Alone at the spring",
            location = "Macalania Woods",
            detail = "Talk to the robed figure at the north spring, then go to the south spring.",
            tag = "+0.4%",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_oaka_and_wantz",
            title = "O'aka and Wantz",
            location = "Lake Macalania - Travel Agency",
            detail = "Walk down to the agency. Only plays if you cleared O'aka's debt in Chapter 2.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_garik_looks_for_answers",
            title = "Garik looks for answers",
            location = "Mt. Gagazet",
            detail = "Walk towards the mountain, then go back and talk to Kimahri.",
            tag = "+0.4%",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_lian_and_ayde_come_home",
            title = "Lian and Ayde come home",
            location = "Mt. Gagazet",
            detail = "Only plays if you met them in the Calm Lands (Chapter 2) and the Thunder Plains (Chapter 3).",
            caution = Caution.Missable,
            tag = "+0.4%",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA,
            tenths = 4
        )
    )

    private fun part5(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "story_ch5_a_statue_for_the_mountain",
            title = "A statue for the mountain",
            location = "Mt. Gagazet",
            detail = "Follow Garik up the mountain.",
            tag = "+0.4%",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_tobli_settles_the_feud",
            title = "Tobli settles the feud",
            location = "Calm Lands",
            detail = "Needs more than 400 Publicity points when you arrive in Chapter 5.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_rescue_the_amazing_chocobo",
            title = "Rescue the Amazing Chocobo",
            location = "Calm Lands - Ruin Depths",
            detail = "Send a chocobo to the Calm Lands from the ranch to open the Ruin Depths, then beat Anything Eater and open the last door.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_the_experiment",
            title = "The Experiment",
            location = "Djose Temple",
            detail = "Accept the first fight now, while Experiment is still at a low level. A line of Paine's needs a win before it reaches level 5 in everything.",
            tag = "+0.2%",
            section = StoryStage.CH5_DJOSE.label,
            storyStage = StoryStage.CH5_DJOSE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_the_ten_gatekeepers",
            title = "The ten gatekeepers",
            location = "Cactuar Nation",
            detail = "Finish Cactuar Connection, find all ten gatekeepers and beat Jumbo Cactuar.",
            tag = "+0.8%",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch5_showdown_in_the_sands",
            title = "Showdown in the Sands",
            location = "Bikanel Desert",
            detail = "Beat Angra Mainyu.",
            tag = "+0.2%",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_go_back_to_the_cactuar_nation",
            title = "Go back to the Cactuar Nation",
            location = "Cactuar Nation",
            detail = "Visit once more after the fight.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_beat_experiment_below_maximum_level",
            title = "Beat Experiment below maximum level",
            location = "Djose Temple",
            detail = "Paine only says this line if Experiment hasn't reached Attack, Defense and Special level 5.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_beat_experiment_at_maximum_level",
            title = "Beat Experiment at maximum level",
            location = "Djose Temple",
            detail = "Dig up assemblies in the desert until all three stats are at level 5. You need a repair manual for the rematch, and one is in the room left of the temple stairs.",
            caution = Caution.Missable,
            tag = "+0.4%",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_pacce_and_maroda",
            title = "Pacce and Maroda",
            location = "Bevelle",
            detail = "Plays when you arrive.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch5_marodas_headaches",
            title = "Maroda's headaches",
            location = "Bevelle",
            detail = "Plays at the entrance and completes the episode.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_the_childrens_discovery",
            title = "The children's discovery",
            location = "New Yevon Headquarters",
            detail = "Return to Bevelle and go through the door on the right.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_enter_the_via_infinito",
            title = "Enter the Via Infinito",
            location = "Via Infinito",
            detail = "Jump in and see the opening scene.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_watch_crimson_sphere_6",
            title = "Watch Crimson Sphere 6",
            location = "Via Infinito - Cloister 0",
            detail = "Pick it up on the first platform.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_beat_aranea",
            title = "Beat Aranea",
            location = "Via Infinito - Cloister 20",
            detail = "The first boss of the dungeon.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_watch_crimson_sphere_8",
            title = "Watch Crimson Sphere 8",
            location = "Via Infinito - Cloister 20",
            detail = "Pick it up after the fight.",
            tag = "+0.2%",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_elma_liked_the_show",
            title = "Elma liked the show",
            location = "Mushroom Rock Road",
            detail = "Plays when you arrive.",
            tag = "+0.2%",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_youth_league_tournament",
            title = "Youth League Tournament",
            location = "Mushroom Rock Road",
            detail = "Beat every challenger on the way up to headquarters.",
            tag = "+0.8%",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            tenths = 8,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch5_a_special_bonus",
            title = "A special bonus",
            location = "Celsius",
            detail = "Plays when all 15 locations ended in Episode Complete. This is where you get the Mascot dressphere.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_orders_for_yaibal",
            title = "Orders for Yaibal",
            location = "Youth League Headquarters",
            detail = "Go back up to headquarters.",
            tag = "+0.2%",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch5_yaibal_opens_up",
            title = "Yaibal opens up",
            location = "Youth League Headquarters",
            detail = "Go up to headquarters.",
            tag = "+0.2%",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            tenths = 2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "story_ch5_the_den_of_woe",
            title = "The Den of Woe",
            location = "Den of Woe",
            detail = "Bring all ten Crimson Spheres to the sealed cave. Beat Baralai, Gippal and Nooj inside.",
            tag = "+1.6%",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            tenths = 16
        ),
        ReferenceItem(
            id = "story_ch5_watch_deathseeker",
            title = "Watch Deathseeker",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu before you leave.",
            tag = "+0.2%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 2,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "story_ch5_gullwings_attack",
            title = "Gullwings, attack!",
            location = "Celsius - Bridge",
            detail = "Talk to Brother and pick a hole to jump into.",
            tag = "+0.4%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_talk_to_shinra_before_the_end",
            title = "Talk to Shinra before the end",
            location = "Celsius - Bridge",
            detail = "Ask about his Farplane data. Return to the airship from the bottom of the Farplane if you've already jumped.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_buddy_cid_and_the_bridge",
            title = "Buddy, Cid and the bridge",
            location = "Celsius - Bridge",
            detail = "Talk to Buddy, then Cid. Your answer to Cid doesn't matter.",
            caution = Caution.Missable,
            tag = "+0.6%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 6
        ),
        ReferenceItem(
            id = "story_ch5_talk_to_rikku_about_change",
            title = "Talk to Rikku about change",
            location = "Celsius",
            detail = "Only there once your save reads 95%. That means going down to Leblanc in the Farplane Abyss first, then taking the way back up to the airship.",
            caution = Caution.Missable,
            tag = "+0.2%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_shiva_and_anima",
            title = "Shiva and Anima",
            location = "Road to the Farplane",
            detail = "Beat the aeons on the way down.",
            tag = "+0.4%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_leblanc_waits",
            title = "Leblanc waits",
            location = "Farplane Abyss",
            detail = "Beat the Magus Sisters, then talk to Leblanc at the bottom.",
            tag = "+0.4%",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            tenths = 4
        ),
        ReferenceItem(
            id = "story_ch5_reach_cloister_60",
            title = "Reach Cloister 60",
            location = "Via Infinito - Cloister 60",
            detail = "A scene about Trema plays on this floor.",
            tag = "+0.2%",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_reach_trema",
            title = "Reach Trema",
            location = "Via Infinito - Cloister 100",
            detail = "Beat Paragon at the bottom to meet him.",
            tag = "+0.2%",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_beat_trema",
            title = "Beat Trema",
            location = "Via Infinito - Cloister 100",
            detail = "The hardest fight in the game. He drops the Iron Duke, and this is the last optional 0.2%.",
            tag = "+0.2%",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME,
            tenths = 2
        ),
        ReferenceItem(
            id = "story_ch5_the_last_talk",
            title = "The last talk",
            location = "Heart of the Farplane",
            detail = "Enter the portal at the bottom of the Farplane.",
            tag = "+0.8%",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch5_climb_vegnagun",
            title = "Climb Vegnagun",
            location = "Heart of the Farplane",
            detail = "Beat the tail, leg, torso and head.",
            tag = "+2.0%",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART,
            tenths = 20
        ),
        ReferenceItem(
            id = "story_ch5_face_shuyin",
            title = "Face Shuyin",
            location = "Heart of the Farplane",
            detail = "Beat Shuyin.",
            tag = "+0.8%",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART,
            tenths = 8
        ),
        ReferenceItem(
            id = "story_ch5_a_new_song",
            title = "A new song",
            location = "Heart of the Farplane",
            detail = "After Shuyin falls, press the button while Yuna walks through the flowers and tell the fayth yes. Do neither and you only get the Normal ending. 100% here unlocks the Perfect ending.",
            tag = "+0.4%",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART,
            tenths = 4
        )
    )
}
