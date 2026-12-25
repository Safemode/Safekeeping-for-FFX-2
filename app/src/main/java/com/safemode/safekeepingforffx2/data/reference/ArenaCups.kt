package com.safemode.safekeepingforffx2.data.reference

/**
 * Each cup win that pays out a new prize.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object ArenaCups {

    const val CATEGORY_ID = "arena_cups"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Fiend Arena Cups",
        note = "Wins past the last one listed repeat an earlier prize. Cup progress carries over into New Game Plus.",
        collapsible = true,
        requiresInternational = true,
        sectionNotes = mapOf(
            "Standard Cup" to "Open from the start.",
            "Standard Cup: Hard" to "Win the Standard Cup three times.",
            "Grand Cup" to "Win the Standard Cup: Hard once.",
            "Grand Cup: Hard" to "Win the Grand Cup three times.",
            "Chocobo Cup" to "Win the Grand Cup: Hard once and bring a Chocobo.",
            "Cactuar Cup" to "Win the Grand Cup: Hard four times and bring a Cactuar.",
            "Youth League Tournament" to "Win the Grand Cup: Hard six times.",
            "Aeon Cup" to "Release all eight creatures that hold an aeon fragment.",
            "Fiend World Cup" to "Follow the tales from Daeva to Ultima Weapon, win the Fiend Portal and recruit Omega Weapon.",
            "Farplane Cup" to "Win every other cup."
        ),
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "cup_standard_cup_1",
            title = "Standard Cup: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Psychic Dressphere.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_2",
            title = "Standard Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: X-Potion x4.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_3",
            title = "Standard Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Intrepid Garment Grid.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_4",
            title = "Standard Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: X-Potion x4.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_5",
            title = "Standard Cup: win 5",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Ether x8.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_6",
            title = "Standard Cup: win 6",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Titanium Bangle.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_7",
            title = "Standard Cup: win 7",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Silver Bracer.",
            section = "Standard Cup"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_1",
            title = "Standard Cup: Hard: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Power Wrist.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_2",
            title = "Standard Cup: Hard: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Tarot Card.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_3",
            title = "Standard Cup: Hard: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Defense Veil.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_4",
            title = "Standard Cup: Hard: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Mythril Gloves.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_5",
            title = "Standard Cup: Hard: win 5",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Mythril Bangle.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_6",
            title = "Standard Cup: Hard: win 6",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Gold Bracer.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_7",
            title = "Standard Cup: Hard: win 7",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Hyper Wrist.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_standard_cup_hard_8",
            title = "Standard Cup: Hard: win 8",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Talisman.",
            section = "Standard Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_2",
            title = "Grand Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Mega-Potion x4.",
            section = "Grand Cup"
        ),
        ReferenceItem(
            id = "cup_grand_cup_3",
            title = "Grand Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Mega Phoenix x4.",
            section = "Grand Cup"
        ),
        ReferenceItem(
            id = "cup_grand_cup_4",
            title = "Grand Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Elixir x2.",
            section = "Grand Cup"
        ),
        ReferenceItem(
            id = "cup_grand_cup_5",
            title = "Grand Cup: win 5",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Remedy x30.",
            section = "Grand Cup"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_1",
            title = "Grand Cup: Hard: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Abominable Garment Grid.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_2",
            title = "Grand Cup: Hard: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Crimson Ring.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_3",
            title = "Grand Cup: Hard: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Snow Ring.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_4",
            title = "Grand Cup: Hard: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Ochre Ring.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_5",
            title = "Grand Cup: Hard: win 5",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Cerulean Ring.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_6",
            title = "Grand Cup: Hard: win 6",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Black Ring.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_7",
            title = "Grand Cup: Hard: win 7",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Tetra Guard.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_8",
            title = "Grand Cup: Hard: win 8",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Tetra Gloves.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_grand_cup_hard_9",
            title = "Grand Cup: Hard: win 9",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Megalixir.",
            section = "Grand Cup: Hard"
        ),
        ReferenceItem(
            id = "cup_chocobo_cup_1",
            title = "Chocobo Cup: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Regal Crown.",
            section = "Chocobo Cup"
        ),
        ReferenceItem(
            id = "cup_chocobo_cup_2",
            title = "Chocobo Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Champion Belt.",
            section = "Chocobo Cup"
        ),
        ReferenceItem(
            id = "cup_chocobo_cup_3",
            title = "Chocobo Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Rabite's Foot.",
            section = "Chocobo Cup"
        ),
        ReferenceItem(
            id = "cup_chocobo_cup_4",
            title = "Chocobo Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Minerva's Plate.",
            section = "Chocobo Cup"
        ),
        ReferenceItem(
            id = "cup_cactuar_cup_1",
            title = "Cactuar Cup: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Power Gloves.",
            section = "Cactuar Cup"
        ),
        ReferenceItem(
            id = "cup_cactuar_cup_2",
            title = "Cactuar Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Crystal Gloves.",
            section = "Cactuar Cup"
        ),
        ReferenceItem(
            id = "cup_cactuar_cup_3",
            title = "Cactuar Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Pixie Dust.",
            section = "Cactuar Cup"
        ),
        ReferenceItem(
            id = "cup_cactuar_cup_4",
            title = "Cactuar Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Oath Veil.",
            section = "Cactuar Cup"
        ),
        ReferenceItem(
            id = "cup_youth_league_tournament_1",
            title = "Youth League Tournament: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Mascot Dressphere.",
            section = "Youth League Tournament"
        ),
        ReferenceItem(
            id = "cup_youth_league_tournament_2",
            title = "Youth League Tournament: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Tetra Bracelet.",
            section = "Youth League Tournament"
        ),
        ReferenceItem(
            id = "cup_youth_league_tournament_3",
            title = "Youth League Tournament: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Defense Bracer.",
            section = "Youth League Tournament"
        ),
        ReferenceItem(
            id = "cup_youth_league_tournament_4",
            title = "Youth League Tournament: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Speed Bracer.",
            section = "Youth League Tournament"
        ),
        ReferenceItem(
            id = "cup_youth_league_tournament_5",
            title = "Youth League Tournament: win 5",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Shmooth Shailing.",
            section = "Youth League Tournament"
        ),
        ReferenceItem(
            id = "cup_aeon_cup_1",
            title = "Aeon Cup: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Kaiser Knuckles.",
            section = "Aeon Cup"
        ),
        ReferenceItem(
            id = "cup_aeon_cup_2",
            title = "Aeon Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Crystal Ball.",
            section = "Aeon Cup"
        ),
        ReferenceItem(
            id = "cup_aeon_cup_3",
            title = "Aeon Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Peerless Garment Grid.",
            section = "Aeon Cup"
        ),
        ReferenceItem(
            id = "cup_aeon_cup_4",
            title = "Aeon Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Crystal Bangle.",
            section = "Aeon Cup"
        ),
        ReferenceItem(
            id = "cup_aeon_cup_5",
            title = "Aeon Cup: win 5",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Rune Bracer.",
            section = "Aeon Cup"
        ),
        ReferenceItem(
            id = "cup_fiend_world_cup_1",
            title = "Fiend World Cup: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: AP Egg.",
            section = "Fiend World Cup"
        ),
        ReferenceItem(
            id = "cup_fiend_world_cup_2",
            title = "Fiend World Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Gold Hairpin.",
            section = "Fiend World Cup"
        ),
        ReferenceItem(
            id = "cup_fiend_world_cup_3",
            title = "Fiend World Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Soul of Thamasa.",
            section = "Fiend World Cup"
        ),
        ReferenceItem(
            id = "cup_fiend_world_cup_4",
            title = "Fiend World Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Adamantite.",
            section = "Fiend World Cup"
        ),
        ReferenceItem(
            id = "cup_almighty_shinra",
            title = "Beat Almighty Shinra",
            location = "Celsius - Fiend Arena",
            detail = "Finish Omega Weapon's tale to turn Shinra into Almighty Shinra, then win the cup and recruit him.",
            section = "Fiend World Cup"
        ),
        ReferenceItem(
            id = "cup_farplane_cup_1",
            title = "Farplane Cup: win 1",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Ragnarok.",
            section = "Farplane Cup"
        ),
        ReferenceItem(
            id = "cup_farplane_cup_2",
            title = "Farplane Cup: win 2",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Key to Success.",
            section = "Farplane Cup"
        ),
        ReferenceItem(
            id = "cup_farplane_cup_3",
            title = "Farplane Cup: win 3",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Force of Nature.",
            section = "Farplane Cup"
        ),
        ReferenceItem(
            id = "cup_farplane_cup_4",
            title = "Farplane Cup: win 4",
            location = "Celsius - Fiend Arena",
            detail = "Prize: Iron Duke.",
            section = "Farplane Cup"
        )
    )
}
