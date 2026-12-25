package com.safemode.safekeepingforffx2.data.reference

/**
 * The best answer to give each person in the Publicity and Marriage campaigns, chapter by chapter.
 * Kept out of the Home and drawer counts because nobody needs all of them.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object CampaignReplies {

    const val CATEGORY_ID = "campaign_replies"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Campaign Replies",
        note = "Sign up in the Calm Lands in Chapter 1 first. Each person offers five replies: the number here is the best one, counted from the top, and it is worth 5 points. " +
            "81 of them take you past the 400 Publicity points that 100% needs, and 15 women are enough for the Marriage Campaign. " +
            "Chapters 2 to 4 have 94 people, so there is no need to go back for Chapter 1. In Chapter 5, talk to them before you land in the Calm Lands.",
        showOnHome = false,
        countInDrawer = false,
        collapsible = true,
        items = part1() + part2() + part3() + part4()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "campaign_ch1_besaid_island_woman_by_the_first_hut",
            title = "Woman by the first hut",
            location = "Just inside the village",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 1 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_besaid_island_man_in_the_first_hut",
            title = "Man in the first hut",
            location = "Village, right side",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_besaid_island_woman_at_the_item_shop",
            title = "Woman at the item shop",
            location = "Village, front left hut",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 1 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_besaid_island_woman_walking_her_dog",
            title = "Woman walking her dog",
            location = "Around the village",
            detail = "Publicity: reply 4\nMarriage: reply 4",
            section = "Chapter 1 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_besaid_island_keepa",
            title = "Keepa",
            location = "Village, back left hut",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_besaid_island_boy_playing_with_a_girl",
            title = "Boy playing with a girl",
            location = "Outside the temple, or inside it",
            detail = "Publicity: reply 3",
            section = "Chapter 1 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_kilika_island_man_standing_with_a_woman",
            title = "Man standing with a woman",
            location = "South port, near the Save Sphere",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_kilika_island_man_in_blue_and_yellow_with_two_others",
            title = "Man in blue and yellow with two others",
            location = "South port, far east side",
            detail = "Publicity: reply 4",
            section = "Chapter 1 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_kilika_island_man_in_green_with_brown_pants",
            title = "Man in green with brown pants",
            location = "North port, southwest corner",
            detail = "Publicity: reply 4",
            section = "Chapter 1 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_kilika_island_man_in_blue_and_yellow_on_his_own",
            title = "Man in blue and yellow on his own",
            location = "Walking around the docks",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_kilika_island_man_with_no_shirt",
            title = "Man with no shirt",
            location = "North port, outside a hut near Dona's",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch1_kilika_island_woman_at_the_foot_of_the_stairs",
            title = "Woman at the foot of the stairs",
            location = "North port, next to a man",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 1 - Kilika Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_woman_on_the_first_bench",
            title = "Woman on the first bench",
            location = "By the Save Sphere and the Highroad stairs",
            detail = "Publicity: reply 3\nMarriage: reply 2",
            section = "Chapter 1 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_woman_on_the_second_bench",
            title = "Woman on the second bench",
            location = "One bench further east, next to a man",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 1 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_boy_by_the_balloon_cart",
            title = "Boy by the balloon cart",
            location = "Square",
            detail = "Publicity: reply 4",
            section = "Chapter 1 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_man_in_a_brown_robe",
            title = "Man in a brown robe",
            location = "Square, bench on the left side",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_man_in_yellow_and_green",
            title = "Man in yellow and green",
            location = "Near the ticket gate, comes and goes",
            detail = "Publicity: reply 3",
            section = "Chapter 1 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_woman_above_the_ticket_counter",
            title = "Woman above the ticket counter",
            location = "Bench outside the locker rooms",
            detail = "Publicity: reply 2\nMarriage: reply 2",
            section = "Chapter 1 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_woman_in_yellow",
            title = "Woman in yellow",
            location = "Walking across one of the docks",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 1 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_luca_man_in_white",
            title = "Man in white",
            location = "Back of the same docks",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_woman_in_blue",
            title = "Woman in blue",
            location = "South end, by the statue",
            detail = "Publicity: reply 1\nMarriage: reply 1",
            section = "Chapter 1 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_woman_in_yellow",
            title = "Woman in yellow",
            location = "South end, by the statue",
            detail = "Publicity: reply 2\nMarriage: reply 5",
            section = "Chapter 1 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_in_the_alcove",
            title = "Man in the alcove",
            location = "South end, right side further up the road",
            detail = "Publicity: reply 3",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_al_bhed_woman",
            title = "Al Bhed woman",
            location = "Oldroad Central, at the back near a hover",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 1 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_leaning_on_the_ruins",
            title = "Man leaning on the ruins",
            location = "Right side of the road",
            detail = "Publicity: reply 2",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_sitting_on_the_hill",
            title = "Man sitting on the hill",
            location = "Across from the travel agency",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_woman_sitting_inside",
            title = "Woman sitting inside",
            location = "Travel agency",
            detail = "Publicity: reply 2\nMarriage: reply 4",
            section = "Chapter 1 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_sitting_next_to_her",
            title = "Man sitting next to her",
            location = "Travel agency",
            detail = "Publicity: reply 3",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_woman_on_the_bridge",
            title = "Woman on the bridge",
            location = "Newroad",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 1 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_boy_under_the_ruins",
            title = "Boy under the ruins",
            location = "Between the Highroad and Mushroom Rock Road",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_in_a_purple_shirt",
            title = "Man in a purple shirt",
            location = "Newroad",
            detail = "Publicity: reply 2",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_woman_in_purple",
            title = "Woman in purple",
            location = "Newroad, near the Save Sphere and a machina",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 1 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_on_the_ground_upper",
            title = "Man on the ground, upper",
            location = "Newroad, sitting at the top of the screen",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_miihen_highroad_man_on_the_ground_lower",
            title = "Man on the ground, lower",
            location = "Newroad, sitting below the other one",
            detail = "Publicity: reply 3",
            section = "Chapter 1 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_woman_in_yellow",
            title = "Woman in yellow",
            location = "Near the Save Sphere",
            detail = "Publicity: reply 3\nMarriage: reply 4",
            section = "Chapter 1 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_al_bhed_woman_by_the_tent",
            title = "Al Bhed woman by the tent",
            location = "Outside the reception tent",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 1 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_man_with_an_older_woman",
            title = "Man with an older woman",
            location = "Outside the temple entrance",
            detail = "Publicity: reply 2",
            section = "Chapter 1 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_al_bhed_woman_on_the_road",
            title = "Al Bhed woman on the road",
            location = "Pilgrimage Road, south of the temple",
            detail = "Publicity: reply 3\nMarriage: reply 5",
            section = "Chapter 1 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_man_in_a_green_shirt",
            title = "Man in a green shirt",
            location = "On the bridge",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_man_in_orange_with_green_sleeves",
            title = "Man in orange with green sleeves",
            location = "On the bridge",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_man_in_a_yellow_shirt",
            title = "Man in a yellow shirt",
            location = "On the bridge",
            detail = "Publicity: reply 4",
            section = "Chapter 1 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch1_djose_temple_woman_in_purple",
            title = "Woman in purple",
            location = "On the bridge, further south",
            detail = "Publicity: reply 3\nMarriage: reply 5",
            section = "Chapter 1 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_moonflow_al_bhed_woman",
            title = "Al Bhed woman",
            location = "South bank road, left side near the start",
            detail = "Publicity: reply 3\nMarriage: reply 1",
            section = "Chapter 1 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_moonflow_boy_who_looks_like_shinra",
            title = "Boy who looks like Shinra",
            location = "By the Save Sphere and bench",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch1_moonflow_boy_in_red",
            title = "Boy in red",
            location = "Jumping by the stairs, one screen on",
            detail = "Publicity: reply 5",
            section = "Chapter 1 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch1_moonflow_woman_in_a_red_bandana",
            title = "Woman in a red bandana",
            location = "Across the river, bottom of the screen",
            detail = "Publicity: reply 5\nMarriage: reply 4",
            section = "Chapter 1 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_guadosalam_old_woman",
            title = "Old woman",
            location = "Outside the town entrance",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 1 - Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch1_guadosalam_boy_on_the_bench",
            title = "Boy on the bench",
            location = "Outside the inn",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch1_guadosalam_man_behind_the_inn_counter",
            title = "Man behind the inn counter",
            location = "Inn",
            detail = "Publicity: reply 2",
            section = "Chapter 1 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch1_guadosalam_hypello",
            title = "Hypello",
            location = "Upper level, outside one of the doors",
            detail = "Publicity: reply 3",
            section = "Chapter 1 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch1_guadosalam_heavyset_man",
            title = "Heavyset man",
            location = "Item shop",
            detail = "Publicity: reply 4",
            section = "Chapter 1 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch1_guadosalam_shopkeeper",
            title = "Shopkeeper",
            location = "Item shop counter",
            detail = "Publicity: reply 2",
            section = "Chapter 1 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch1_macalania_woods_guado_in_yellow",
            title = "Guado in yellow",
            location = "Right of the Save Sphere",
            detail = "Publicity: reply 1",
            section = "Chapter 1 - Macalania Woods"
        ),
        ReferenceItem(
            id = "campaign_ch1_macalania_woods_guado_in_green",
            title = "Guado in green",
            location = "Where you caught O'aka in Chapter 1",
            detail = "Publicity: reply 4",
            section = "Chapter 1 - Macalania Woods"
        ),
        ReferenceItem(
            id = "campaign_ch2_besaid_island_woman_by_the_first_hut",
            title = "Woman by the first hut",
            location = "Just inside the village",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 2 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_besaid_island_man_in_the_first_hut",
            title = "Man in the first hut",
            location = "Village, right side",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch2_besaid_island_woman_at_the_item_shop",
            title = "Woman at the item shop",
            location = "Village, front left hut",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 2 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_besaid_island_woman_walking_her_dog",
            title = "Woman walking her dog",
            location = "Around the village",
            detail = "Publicity: reply 4\nMarriage: reply 4",
            section = "Chapter 2 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_besaid_island_keepa",
            title = "Keepa",
            location = "Village, back left hut",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch2_besaid_island_boy_playing_with_a_girl",
            title = "Boy playing with a girl",
            location = "Outside the temple, or inside it",
            detail = "Publicity: reply 3",
            section = "Chapter 2 - Besaid Island"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "campaign_ch2_luca_woman_on_the_first_bench",
            title = "Woman on the first bench",
            location = "By the Save Sphere and the Highroad stairs",
            detail = "Publicity: reply 3\nMarriage: reply 2",
            section = "Chapter 2 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_woman_on_the_second_bench",
            title = "Woman on the second bench",
            location = "One bench further east, next to a man",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 2 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_boy_by_the_balloon_cart",
            title = "Boy by the balloon cart",
            location = "Square",
            detail = "Publicity: reply 4",
            section = "Chapter 2 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_man_in_a_brown_robe",
            title = "Man in a brown robe",
            location = "Square, bench on the left side",
            detail = "Publicity: reply 5",
            section = "Chapter 2 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_man_in_yellow_and_green",
            title = "Man in yellow and green",
            location = "Near the ticket gate, comes and goes",
            detail = "Publicity: reply 3",
            section = "Chapter 2 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_woman_above_the_ticket_counter",
            title = "Woman above the ticket counter",
            location = "Bench outside the locker rooms",
            detail = "Publicity: reply 2\nMarriage: reply 2",
            section = "Chapter 2 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_woman_in_yellow",
            title = "Woman in yellow",
            location = "Walking across one of the docks",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 2 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_luca_man_in_white",
            title = "Man in white",
            location = "Back of the same docks",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_woman_on_the_bridge",
            title = "Woman on the bridge",
            location = "Newroad",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 2 - Mi'ihen Highroad, before the mission",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_boy_under_the_ruins",
            title = "Boy under the ruins",
            location = "Between the Highroad and Mushroom Rock Road",
            detail = "Publicity: reply 5",
            section = "Chapter 2 - Mi'ihen Highroad, before the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_in_a_purple_shirt",
            title = "Man in a purple shirt",
            location = "Newroad",
            detail = "Publicity: reply 2",
            section = "Chapter 2 - Mi'ihen Highroad, before the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_woman_in_purple",
            title = "Woman in purple",
            location = "Newroad, near the Save Sphere and a machina",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 2 - Mi'ihen Highroad, before the mission",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_on_the_ground_upper",
            title = "Man on the ground, upper",
            location = "Newroad, sitting at the top of the screen",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Mi'ihen Highroad, before the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_on_the_ground_lower",
            title = "Man on the ground, lower",
            location = "Newroad, sitting below the other one",
            detail = "Publicity: reply 3",
            section = "Chapter 2 - Mi'ihen Highroad, before the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_woman_in_blue",
            title = "Woman in blue",
            location = "South end, by the statue",
            detail = "Publicity: reply 1\nMarriage: reply 1",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_woman_in_yellow",
            title = "Woman in yellow",
            location = "South end, by the statue",
            detail = "Publicity: reply 2\nMarriage: reply 5",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_in_the_alcove",
            title = "Man in the alcove",
            location = "South end, right side further up the road",
            detail = "Publicity: reply 3",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_al_bhed_woman",
            title = "Al Bhed woman",
            location = "Oldroad Central, at the back near a hover",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_leaning_on_the_ruins",
            title = "Man leaning on the ruins",
            location = "Right side of the road",
            detail = "Publicity: reply 2",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_sitting_on_the_hill",
            title = "Man sitting on the hill",
            location = "Across from the travel agency",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_woman_sitting_inside",
            title = "Woman sitting inside",
            location = "Travel agency",
            detail = "Publicity: reply 2\nMarriage: reply 4",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_miihen_man_sitting_next_to_her",
            title = "Man sitting next to her",
            location = "Travel agency",
            detail = "Publicity: reply 3",
            section = "Chapter 2 - Mi'ihen Highroad, after the mission"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_woman_in_yellow",
            title = "Woman in yellow",
            location = "Near the Save Sphere",
            detail = "Publicity: reply 3\nMarriage: reply 4",
            section = "Chapter 2 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_al_bhed_woman_by_the_tent",
            title = "Al Bhed woman by the tent",
            location = "Outside the reception tent",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 2 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_man_with_an_older_woman",
            title = "Man with an older woman",
            location = "Outside the temple entrance",
            detail = "Publicity: reply 2",
            section = "Chapter 2 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_al_bhed_woman_on_the_road",
            title = "Al Bhed woman on the road",
            location = "Pilgrimage Road, south of the temple",
            detail = "Publicity: reply 3\nMarriage: reply 5",
            section = "Chapter 2 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_man_in_a_green_shirt",
            title = "Man in a green shirt",
            location = "On the bridge",
            detail = "Publicity: reply 5",
            section = "Chapter 2 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_man_in_orange_with_green_sleeves",
            title = "Man in orange with green sleeves",
            location = "On the bridge",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_man_in_a_yellow_shirt",
            title = "Man in a yellow shirt",
            location = "On the bridge",
            detail = "Publicity: reply 4",
            section = "Chapter 2 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch2_djose_temple_woman_in_purple",
            title = "Woman in purple",
            location = "On the bridge, further south",
            detail = "Publicity: reply 3\nMarriage: reply 5",
            section = "Chapter 2 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_moonflow_boy_who_looks_like_shinra",
            title = "Boy who looks like Shinra",
            location = "By the Save Sphere and bench",
            detail = "Publicity: reply 5",
            section = "Chapter 2 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch2_moonflow_boy_in_red",
            title = "Boy in red",
            location = "Jumping by the stairs, one screen on",
            detail = "Publicity: reply 5",
            section = "Chapter 2 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch2_moonflow_woman_in_a_red_bandana",
            title = "Woman in a red bandana",
            location = "Across the river, bottom of the screen",
            detail = "Publicity: reply 5\nMarriage: reply 4",
            section = "Chapter 2 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_guadosalam_old_woman",
            title = "Old woman",
            location = "Outside the town entrance",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 2 - Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch2_macalania_woods_guado_in_yellow",
            title = "Guado in yellow",
            location = "Right of the Save Sphere",
            detail = "Publicity: reply 1",
            section = "Chapter 2 - Macalania Woods"
        ),
        ReferenceItem(
            id = "campaign_ch2_macalania_woods_guado_in_green",
            title = "Guado in green",
            location = "Where you caught O'aka in Chapter 1",
            detail = "Publicity: reply 4",
            section = "Chapter 2 - Macalania Woods"
        ),
        ReferenceItem(
            id = "campaign_ch3_besaid_island_woman_in_the_first_hut",
            title = "Woman in the first hut",
            location = "Just inside the village",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 3 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_besaid_island_man_in_the_first_hut",
            title = "Man in the first hut",
            location = "Village, right side",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_besaid_island_woman_at_the_item_shop",
            title = "Woman at the item shop",
            location = "Village, front left hut",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 3 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_besaid_island_woman_walking_her_dog",
            title = "Woman walking her dog",
            location = "Around the village",
            detail = "Publicity: reply 4\nMarriage: reply 4",
            section = "Chapter 3 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_besaid_island_keepa",
            title = "Keepa",
            location = "Village, back left hut",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_besaid_island_boy_playing_with_a_girl",
            title = "Boy playing with a girl",
            location = "Outside the temple, or inside it",
            detail = "Publicity: reply 3",
            section = "Chapter 3 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_woman_on_the_upper_level",
            title = "Woman on the upper level",
            location = "South port, east side across the docks",
            detail = "Publicity: reply 5\nMarriage: reply 1",
            section = "Chapter 3 - Kilika Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_man_next_to_her",
            title = "Man next to her",
            location = "South port, east side across the docks",
            detail = "Publicity: reply 5",
            section = "Chapter 3 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_man_in_blue_and_yellow_with_two_others",
            title = "Man in blue and yellow with two others",
            location = "South port, far east side",
            detail = "Publicity: reply 4",
            section = "Chapter 3 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_man_in_green_with_brown_pants",
            title = "Man in green with brown pants",
            location = "North port, southwest corner",
            detail = "Publicity: reply 4",
            section = "Chapter 3 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_man_in_blue_and_yellow_on_his_own",
            title = "Man in blue and yellow on his own",
            location = "Walking around the docks",
            detail = "Publicity: reply 5",
            section = "Chapter 3 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_man_with_no_shirt",
            title = "Man with no shirt",
            location = "North port, outside a hut near Dona's",
            detail = "Publicity: reply 5",
            section = "Chapter 3 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch3_kilika_island_woman_at_the_foot_of_the_stairs",
            title = "Woman at the foot of the stairs",
            location = "North port, next to a man",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 3 - Kilika Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_woman_in_pale_yellow",
            title = "Woman in pale yellow",
            location = "Near side of the bridge, on the left of a pair",
            detail = "Publicity: reply 3\nMarriage: reply 2",
            section = "Chapter 3 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_woman_in_pink_and_green",
            title = "Woman in pink and green",
            location = "Near side of the bridge, on the right of a pair",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 3 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_man_in_a_white_hat",
            title = "Man in a white hat",
            location = "Bridge past the square, back to the screen",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_child_waving_their_hands",
            title = "Child waving their hands",
            location = "Same bridge, running around",
            detail = "Publicity: reply 4",
            section = "Chapter 3 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_woman_with_red_hair",
            title = "Woman with red hair",
            location = "Same bridge, talking to a crowd",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 3 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_man_in_yellow_and_green_on_the_bridge",
            title = "Man in yellow and green on the bridge",
            location = "Comes and goes",
            detail = "Publicity: reply 5",
            section = "Chapter 3 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_woman_above_the_ticket_counter",
            title = "Woman above the ticket counter",
            location = "Bench outside the locker rooms",
            detail = "Publicity: reply 2\nMarriage: reply 2",
            section = "Chapter 3 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_luca_man_in_yellow_and_green_by_the_tickets",
            title = "Man in yellow and green by the tickets",
            location = "In front of the counter, comes and goes",
            detail = "Publicity: reply 3",
            section = "Chapter 3 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_woman_in_blue",
            title = "Woman in blue",
            location = "South end, by the statue",
            detail = "Publicity: reply 1\nMarriage: reply 1",
            section = "Chapter 3 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_woman_in_yellow",
            title = "Woman in yellow",
            location = "South end, by the statue",
            detail = "Publicity: reply 2\nMarriage: reply 5",
            section = "Chapter 3 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_in_the_alcove",
            title = "Man in the alcove",
            location = "South end, right side further up the road",
            detail = "Publicity: reply 3",
            section = "Chapter 3 - Mi'ihen Highroad"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_al_bhed_woman",
            title = "Al Bhed woman",
            location = "Oldroad Central, at the back near a hover",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 3 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_leaning_on_the_ruins",
            title = "Man leaning on the ruins",
            location = "Right side of the road",
            detail = "Publicity: reply 2",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_sitting_on_the_hill",
            title = "Man sitting on the hill",
            location = "Across from the travel agency",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_woman_sitting_inside",
            title = "Woman sitting inside",
            location = "Travel agency",
            detail = "Publicity: reply 2\nMarriage: reply 4",
            section = "Chapter 3 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_sitting_next_to_her",
            title = "Man sitting next to her",
            location = "Travel agency",
            detail = "Publicity: reply 3",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_woman_on_the_bridge",
            title = "Woman on the bridge",
            location = "Newroad",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 3 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_boy_under_the_ruins",
            title = "Boy under the ruins",
            location = "Between the Highroad and Mushroom Rock Road",
            detail = "Publicity: reply 5\nHe's gone after the mission.",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_in_a_purple_shirt",
            title = "Man in a purple shirt",
            location = "Newroad",
            detail = "Publicity: reply 2",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_woman_in_purple",
            title = "Woman in purple",
            location = "Newroad, near the Save Sphere and a machina",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 3 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_on_the_ground_upper",
            title = "Man on the ground, upper",
            location = "Newroad, sitting at the top of the screen",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_miihen_highroad_man_on_the_ground_lower",
            title = "Man on the ground, lower",
            location = "Newroad, sitting below the other one",
            detail = "Publicity: reply 3",
            section = "Chapter 3 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch3_moonflow_al_bhed_woman",
            title = "Al Bhed woman",
            location = "South bank road, left side near the start",
            detail = "Publicity: reply 3\nMarriage: reply 1",
            section = "Chapter 3 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_moonflow_boy_who_looks_like_shinra",
            title = "Boy who looks like Shinra",
            location = "By the Save Sphere and bench",
            detail = "Publicity: reply 5",
            section = "Chapter 3 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch3_moonflow_boy_in_red",
            title = "Boy in red",
            location = "Jumping by the stairs, one screen on",
            detail = "Publicity: reply 5",
            section = "Chapter 3 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch3_moonflow_woman_in_a_red_bandana",
            title = "Woman in a red bandana",
            location = "Across the river, bottom of the screen",
            detail = "Publicity: reply 5\nMarriage: reply 4",
            section = "Chapter 3 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_guadosalam_old_woman",
            title = "Old woman",
            location = "Outside the town entrance",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 3 - Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch3_guadosalam_boy_on_the_bench",
            title = "Boy on the bench",
            location = "Outside the inn",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch3_guadosalam_man_behind_the_inn_counter",
            title = "Man behind the inn counter",
            location = "Inn",
            detail = "Publicity: reply 2",
            section = "Chapter 3 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch3_guadosalam_hypello",
            title = "Hypello",
            location = "Upper level, outside one of the doors",
            detail = "Publicity: reply 3",
            section = "Chapter 3 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch3_guadosalam_heavyset_man",
            title = "Heavyset man",
            location = "Item shop",
            detail = "Publicity: reply 4",
            section = "Chapter 3 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch3_guadosalam_shopkeeper",
            title = "Shopkeeper",
            location = "Item shop counter",
            detail = "Publicity: reply 2",
            section = "Chapter 3 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch3_macalania_woods_guado_in_yellow",
            title = "Guado in yellow",
            location = "Right of the Save Sphere",
            detail = "Publicity: reply 1",
            section = "Chapter 3 - Macalania Woods"
        ),
        ReferenceItem(
            id = "campaign_ch3_macalania_woods_guado_in_green",
            title = "Guado in green",
            location = "Where you caught O'aka in Chapter 1",
            detail = "Publicity: reply 4",
            section = "Chapter 3 - Macalania Woods"
        ),
        ReferenceItem(
            id = "campaign_ch4_moonflow_and_guadosalam_al_bhed_woman",
            title = "Al Bhed woman",
            location = "South bank road, left side near the start",
            detail = "Publicity: reply 3\nMarriage: reply 1",
            section = "Chapter 4 - Moonflow and Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch4_moonflow_and_guadosalam_boy_who_looks_like_shinra",
            title = "Boy who looks like Shinra",
            location = "By the Save Sphere and bench",
            detail = "Publicity: reply 5",
            section = "Chapter 4 - Moonflow and Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch4_moonflow_and_guadosalam_boy_in_red",
            title = "Boy in red",
            location = "Jumping by the stairs, one screen on",
            detail = "Publicity: reply 5",
            section = "Chapter 4 - Moonflow and Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch4_moonflow_and_guadosalam_woman_in_a_red_bandana",
            title = "Woman in a red bandana",
            location = "Across the river, bottom of the screen",
            detail = "Publicity: reply 5\nMarriage: reply 4",
            section = "Chapter 4 - Moonflow and Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch4_moonflow_and_guadosalam_old_woman",
            title = "Old woman",
            location = "Outside the town entrance",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 4 - Moonflow and Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_besaid_island_woman_by_the_first_hut",
            title = "Woman by the first hut",
            location = "Just inside the village",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 5 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_besaid_island_man_in_the_first_hut",
            title = "Man in the first hut",
            location = "Village, right side",
            detail = "Publicity: reply 1",
            section = "Chapter 5 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_besaid_island_woman_at_the_item_shop",
            title = "Woman at the item shop",
            location = "Village, front left hut",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 5 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_besaid_island_woman_walking_her_dog",
            title = "Woman walking her dog",
            location = "Around the village",
            detail = "Publicity: reply 4\nMarriage: reply 4",
            section = "Chapter 5 - Besaid Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_besaid_island_boy_playing_with_a_girl",
            title = "Boy playing with a girl",
            location = "Outside the temple, or inside it",
            detail = "Publicity: reply 3",
            section = "Chapter 5 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_besaid_island_keepa",
            title = "Keepa",
            location = "Down on the beach",
            detail = "Publicity: reply 1",
            section = "Chapter 5 - Besaid Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_kilika_island_woman_standing_with_a_man",
            title = "Woman standing with a man",
            location = "South port, near the Save Sphere",
            detail = "Publicity: reply 5\nMarriage: reply 1",
            section = "Chapter 5 - Kilika Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_kilika_island_man_next_to_her",
            title = "Man next to her",
            location = "South port, near the Save Sphere",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_kilika_island_man_in_blue_and_yellow_with_two_others",
            title = "Man in blue and yellow with two others",
            location = "South port, far east side",
            detail = "Publicity: reply 4",
            section = "Chapter 5 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_kilika_island_man_in_green_with_brown_pants",
            title = "Man in green with brown pants",
            location = "North port, southwest corner",
            detail = "Publicity: reply 4",
            section = "Chapter 5 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_kilika_island_man_in_blue_and_yellow_on_his_own",
            title = "Man in blue and yellow on his own",
            location = "Walking around the docks",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Kilika Island"
        ),
        ReferenceItem(
            id = "campaign_ch5_kilika_island_woman_in_blue",
            title = "Woman in blue",
            location = "On the bridge",
            detail = "Publicity: reply 2\nMarriage: reply 3",
            section = "Chapter 5 - Kilika Island",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_boy_with_a_blitzball",
            title = "Boy with a blitzball",
            location = "Near the ticket counter",
            detail = "Publicity: reply 4",
            section = "Chapter 5 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_woman_in_white",
            title = "Woman in white",
            location = "Docks, between the boxes by the boat",
            detail = "Publicity: reply 2\nMarriage: reply 2",
            section = "Chapter 5 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_woman_in_yellow",
            title = "Woman in yellow",
            location = "Walking across one of the docks",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 5 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_man_in_white",
            title = "Man in white",
            location = "Back of the same docks",
            detail = "Publicity: reply 1",
            section = "Chapter 5 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_al_bhed_man",
            title = "Al Bhed man",
            location = "Docks, behind the stacks of boxes",
            detail = "Publicity: reply 3",
            section = "Chapter 5 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_man_in_a_brown_robe",
            title = "Man in a brown robe",
            location = "Square, bench on the left side",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Luca"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_woman_on_the_second_bench",
            title = "Woman on the second bench",
            location = "One bench further east, next to a man",
            detail = "Publicity: reply 5\nMarriage: reply 3",
            section = "Chapter 5 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_luca_woman_on_the_first_bench",
            title = "Woman on the first bench",
            location = "By the Save Sphere and the Highroad stairs",
            detail = "Publicity: reply 3\nMarriage: reply 2",
            section = "Chapter 5 - Luca",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_woman_in_blue",
            title = "Woman in blue",
            location = "South end, by the statue",
            detail = "Publicity: reply 1\nMarriage: reply 1",
            section = "Chapter 5 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_woman_in_yellow",
            title = "Woman in yellow",
            location = "South end, by the statue",
            detail = "Publicity: reply 2\nMarriage: reply 5",
            section = "Chapter 5 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_in_the_alcove",
            title = "Man in the alcove",
            location = "South end, right side further up the road",
            detail = "Publicity: reply 3",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_al_bhed_woman",
            title = "Al Bhed woman",
            location = "Oldroad Central, at the back near a hover",
            detail = "Publicity: reply 4\nMarriage: reply 2",
            section = "Chapter 5 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_leaning_on_the_ruins",
            title = "Man leaning on the ruins",
            location = "Right side of the road",
            detail = "Publicity: reply 2",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_sitting_on_the_hill",
            title = "Man sitting on the hill",
            location = "Across from the travel agency",
            detail = "Publicity: reply 1",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_woman_sitting_inside",
            title = "Woman sitting inside",
            location = "Travel agency",
            detail = "Publicity: reply 2\nMarriage: reply 4",
            section = "Chapter 5 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_sitting_next_to_her",
            title = "Man sitting next to her",
            location = "Travel agency",
            detail = "Publicity: reply 3",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_woman_on_the_bridge",
            title = "Woman on the bridge",
            location = "Newroad",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 5 - Mi'ihen Highroad",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_boy_under_the_ruins",
            title = "Boy under the ruins",
            location = "Between the Highroad and Mushroom Rock Road",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_in_a_purple_shirt",
            title = "Man in a purple shirt",
            location = "Newroad",
            detail = "Publicity: reply 2",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_woman_in_purple",
            title = "Woman in purple",
            location = "Newroad, near the Save Sphere and a machina",
            detail = "Publicity: reply 4\nMarriage: reply 1",
            section = "Chapter 5 - Mi'ihen Highroad",
            tag = "Both"
        )
    )

    private fun part4(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_on_the_ground_upper",
            title = "Man on the ground, upper",
            location = "Newroad, sitting at the top of the screen",
            detail = "Publicity: reply 1",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_miihen_highroad_man_on_the_ground_lower",
            title = "Man on the ground, lower",
            location = "Newroad, sitting below the other one",
            detail = "Publicity: reply 3",
            section = "Chapter 5 - Mi'ihen Highroad"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_al_bhed_woman_by_the_tent",
            title = "Al Bhed woman by the tent",
            location = "Outside the reception tent",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 5 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_woman_in_light_yellow",
            title = "Woman in light yellow",
            location = "Outside the reception tent",
            detail = "Publicity: reply 3\nMarriage: reply 4",
            section = "Chapter 5 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_man_sitting_on_the_ground",
            title = "Man sitting on the ground",
            location = "Near the reception tent",
            detail = "Publicity: reply 2",
            section = "Chapter 5 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_man_in_a_yellow_shirt",
            title = "Man in a yellow shirt",
            location = "On the bridge",
            detail = "Publicity: reply 4",
            section = "Chapter 5 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_man_in_orange_with_green_sleeves",
            title = "Man in orange with green sleeves",
            location = "On the bridge",
            detail = "Publicity: reply 1",
            section = "Chapter 5 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_woman_in_purple",
            title = "Woman in purple",
            location = "On the bridge, further south",
            detail = "Publicity: reply 3\nMarriage: reply 5",
            section = "Chapter 5 - Djose Temple",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_djose_temple_man_walking_in_circles",
            title = "Man walking in circles",
            location = "On the bridge",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Djose Temple"
        ),
        ReferenceItem(
            id = "campaign_ch5_moonflow_al_bhed_woman",
            title = "Al Bhed woman",
            location = "South bank road, left side near the start",
            detail = "Publicity: reply 3\nMarriage: reply 1",
            section = "Chapter 5 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_moonflow_boy_who_looks_like_shinra",
            title = "Boy who looks like Shinra",
            location = "By the Save Sphere and bench",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch5_moonflow_boy_in_red",
            title = "Boy in red",
            location = "Jumping by the stairs, one screen on",
            detail = "Publicity: reply 5",
            section = "Chapter 5 - Moonflow"
        ),
        ReferenceItem(
            id = "campaign_ch5_moonflow_woman_in_a_red_bandana",
            title = "Woman in a red bandana",
            location = "Across the river, bottom of the screen",
            detail = "Publicity: reply 5\nMarriage: reply 4",
            section = "Chapter 5 - Moonflow",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_guadosalam_old_woman",
            title = "Old woman",
            location = "Outside the town entrance",
            detail = "Publicity: reply 1\nMarriage: reply 5",
            section = "Chapter 5 - Guadosalam",
            tag = "Both"
        ),
        ReferenceItem(
            id = "campaign_ch5_guadosalam_man_behind_the_inn_counter",
            title = "Man behind the inn counter",
            location = "Inn",
            detail = "Publicity: reply 2",
            section = "Chapter 5 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch5_guadosalam_hypello",
            title = "Hypello",
            location = "Upper level, outside one of the doors",
            detail = "Publicity: reply 3",
            section = "Chapter 5 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch5_guadosalam_heavyset_man",
            title = "Heavyset man",
            location = "Item shop",
            detail = "Publicity: reply 4",
            section = "Chapter 5 - Guadosalam"
        ),
        ReferenceItem(
            id = "campaign_ch5_guadosalam_shopkeeper",
            title = "Shopkeeper",
            location = "Item shop counter",
            detail = "Publicity: reply 2",
            section = "Chapter 5 - Guadosalam"
        )
    )
}
