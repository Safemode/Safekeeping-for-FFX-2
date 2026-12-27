package com.safemode.safekeepingforffx2.data.reference

/**
 * What each fiend gives when it takes a bribe, and how much gil it takes. Nothing to track, so it has
 * no checkboxes.
 *
 * The gil is the amount that always works, 6.25 times the fiend's max HP rounded up. An oversouled
 * fiend has its own bribes: only the accessories are known, and they match the ones in [Accessories].
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Bribes {

    const val CATEGORY_ID = "bribes"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Bribes",
        note = "Bribe is a Lady Luck ability. The gil shown always works, and a smaller offer can fail: at two thirds of it, the odds are a little better than even. " +
            "Search for an item to see who gives it. An Oversouled line names accessories that fiend can give once it is oversouled, when it usually has more HP and costs more.",
        trackProgress = false,
        items = part1() + part2() + part3()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "bribe_aculeate",
            title = "Aculeate",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Star Pendant.",
            tag = "4,850 gil"
        ),
        ReferenceItem(
            id = "bribe_adamantoise",
            title = "Adamantoise",
            location = "Calm Lands, Floating Ruins, Via Infinito",
            detail = "Gives X-Potion x10, rarely x12.\nOversouled: Defense Bracer.",
            tag = "49,063 gil"
        ),
        ReferenceItem(
            id = "bribe_adamantortoise",
            title = "Adamantortoise",
            location = "Farplane, Via Infinito",
            detail = "Gives White Lore x3, rarely Black Lore x3.\nOversouled: Defense Bracer.",
            tag = "91,125 gil"
        ),
        ReferenceItem(
            id = "bribe_aeshma",
            title = "Aeshma",
            location = "Farplane, Via Infinito",
            detail = "Gives System Shock, rarely Black Lore.",
            tag = "54,925 gil"
        ),
        ReferenceItem(
            id = "bribe_agama",
            title = "Agama",
            location = "Mushroom Rock Road, Moonflow, Via Infinito",
            detail = "Gives Antidote x12, rarely x15.",
            tag = "832 gil"
        ),
        ReferenceItem(
            id = "bribe_ahriman",
            title = "Ahriman",
            location = "Calm Lands, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Gives Remedy, rarely Eye Drops x2.",
            tag = "619 gil"
        ),
        ReferenceItem(
            id = "bribe_aka_manah",
            title = "Aka Manah",
            location = "Mi'ihen Highroad, Thunder Plains, Calm Lands",
            detail = "Gives Lag Shock.",
            tag = "39,513 gil"
        ),
        ReferenceItem(
            id = "bribe_amorphous_gel",
            title = "Amorphous Gel",
            location = "Macalania Woods, Calm Lands, Via Infinito",
            detail = "Gives Blue Ring.\nOversouled: Cerulean Ring, Short Circuit.",
            tag = "6,082 gil"
        ),
        ReferenceItem(
            id = "bribe_anole",
            title = "Anole",
            location = "Thunder Plains, Zanarkand Ruins, Via Infinito",
            detail = "Gives Dispel Tonic x20, rarely x24.",
            tag = "4,588 gil"
        ),
        ReferenceItem(
            id = "bribe_anything_eater",
            title = "Anything Eater",
            location = "Calm Lands, Via Infinito",
            detail = "Gives White Lore x3, rarely x4.\nOversouled: Kaiser Knuckles.",
            tag = "72,500 gil"
        ),
        ReferenceItem(
            id = "bribe_aquila",
            title = "Aquila",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Hi-Potion x20, rarely x24.",
            tag = "11,857 gil"
        ),
        ReferenceItem(
            id = "bribe_aranea",
            title = "Aranea",
            location = "Via Infinito",
            detail = "Gives Black Lore x5, rarely Sword Tome x8.",
            tag = "114,250 gil"
        ),
        ReferenceItem(
            id = "bribe_arast",
            title = "Arast",
            location = "Farplane, Via Infinito",
            detail = "Gives Turbo Ether x6, rarely x8.",
            tag = "17,138 gil"
        ),
        ReferenceItem(
            id = "bribe_archaeothyris",
            title = "Archaeothyris",
            location = "Mushroom Rock Road, Moonflow, Chateau Leblanc, Thunder Plains, Via Infinito",
            detail = "Gives Star Pendant, rarely x2.\nOversouled: Haste Bangle.",
            tag = "8,325 gil"
        ),
        ReferenceItem(
            id = "bribe_armet",
            title = "Armet",
            location = "Thunder Plains, Calm Lands, Via Infinito",
            detail = "Gives Light Curtain x16, rarely x20.\nOversouled: Shining Bracer.",
            tag = "4,925 gil"
        ),
        ReferenceItem(
            id = "bribe_assassin_bee",
            title = "Assassin Bee",
            location = "Kilika Island, Mushroom Rock Road, Thunder Plains, Via Infinito",
            detail = "Gives Poison Fang x8.\nOversouled: Twist Headband.",
            tag = "1,457 gil"
        ),
        ReferenceItem(
            id = "bribe_balivarha",
            title = "Balivarha",
            location = "Moonflow, Thunder Plains, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Gives NulBlaze Ring, rarely Crimson Ring.\nOversouled: Crystal Bangle.",
            tag = "23,050 gil"
        ),
        ReferenceItem(
            id = "bribe_bandit",
            title = "Bandit",
            location = "Moonflow",
            detail = "Gives Grenade x3, rarely x4.",
            tag = "825 gil"
        ),
        ReferenceItem(
            id = "bribe_barbuta",
            title = "Barbuta",
            location = "Besaid Island, Mi'ihen Highroad, Moonflow, Thunder Plains, Lake Macalania, Via Infinito",
            detail = "Gives Lunar Curtain x12, rarely x15.\nOversouled: Star Bracer.",
            tag = "3,513 gil"
        ),
        ReferenceItem(
            id = "bribe_barong",
            title = "Barong",
            location = "Bevelle, Via Infinito",
            detail = "Gives Angel Earrings, rarely x2.",
            tag = "17,082 gil"
        ),
        ReferenceItem(
            id = "bribe_bascinet",
            title = "Bascinet",
            location = "Chateau Leblanc, Mt. Gagazet, Via Infinito",
            detail = "Gives Wall Ring.\nOversouled: Moon Bracer.",
            tag = "8,388 gil"
        ),
        ReferenceItem(
            id = "bribe_behemoth",
            title = "Behemoth",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Gives Hypno Crown.\nOversouled: Ochre Ring.",
            tag = "8,875 gil"
        ),
        ReferenceItem(
            id = "bribe_bicocette",
            title = "Bicocette",
            location = "Thunder Plains, Mt. Gagazet, Via Infinito",
            detail = "Gives Light Curtain x3, rarely x6.",
            tag = "1,138 gil"
        ),
        ReferenceItem(
            id = "bribe_big_bully_cap",
            title = "Big Bully Cap",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Potpourri, rarely x2.",
            tag = "30,500 gil"
        ),
        ReferenceItem(
            id = "bribe_black_elemental",
            title = "Black Elemental",
            location = "Via Infinito",
            detail = "Gives Arcane Lore.",
            tag = "62,494 gil"
        ),
        ReferenceItem(
            id = "bribe_blackguard",
            title = "Blackguard",
            location = "Moonflow",
            detail = "Gives Mega Phoenix, rarely x2.",
            tag = "4,750 gil"
        ),
        ReferenceItem(
            id = "bribe_blue_elemental",
            title = "Blue Elemental",
            location = "Chateau Leblanc, Thunder Plains, Macalania Woods, Lake Macalania, Calm Lands, Via Infinito",
            detail = "Gives Water Gem x6, rarely x8.\nOversouled: Gold Hairpin.",
            tag = "2,269 gil"
        ),
        ReferenceItem(
            id = "bribe_bolt_drake",
            title = "Bolt Drake",
            location = "Thunder Plains, Bikanel Desert, Floating Ruins, Via Infinito",
            detail = "Gives Lightning Gleam.\nOversouled: NulShock Ring, Ochre Ring.",
            tag = "3,894 gil"
        ),
        ReferenceItem(
            id = "bribe_bomb",
            title = "Bomb",
            location = "Floating Ruins, Via Infinito",
            detail = "Gives Fire Gem x3, rarely x4.\nOversouled: Red Ring.",
            tag = "875 gil"
        ),
        ReferenceItem(
            id = "bribe_boris",
            title = "Boris",
            location = "Floating Ruins, Via Infinito",
            detail = "Gives Antidote x30, rarely Pretty Orb.\nOversouled: Star Pendant.",
            tag = "3,000 gil"
        ),
        ReferenceItem(
            id = "bribe_bully_cap",
            title = "Bully Cap",
            location = "Mi'ihen Highroad, Mushroom Rock Road, Bikanel Desert, Mt. Gagazet, Via Infinito",
            detail = "Gives Eye Drops x10, rarely Remedy.",
            tag = "588 gil"
        ),
        ReferenceItem(
            id = "bribe_canis_major",
            title = "Canis Major",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Hi-Potion x8, rarely x10.\nOversouled: Haste Bangle.",
            tag = "5,894 gil"
        ),
        ReferenceItem(
            id = "bribe_cephalotus",
            title = "Cephalotus",
            location = "Besaid Island, Mi'ihen Highroad, Calm Lands, Via Infinito",
            detail = "Gives White Cape x2, rarely x3.",
            tag = "11,438 gil"
        ),
        ReferenceItem(
            id = "bribe_chac",
            title = "Chac",
            location = "Via Infinito",
            detail = "Gives Supreme Gem x3, rarely x6.",
            tag = "2,736,563 gil"
        ),
        ReferenceItem(
            id = "bribe_chocobo",
            title = "Chocobo",
            location = "Besaid Island, Kilika Island, Mushroom Rock Road, Moonflow, Thunder Plains, Macalania Woods, Bikanel Desert, Calm Lands",
            detail = "Gives Chocobo Feather x12, rarely Chocobo Wing x4.",
            tag = "2,288 gil"
        ),
        ReferenceItem(
            id = "bribe_claret_dragon",
            title = "Claret Dragon",
            location = "Farplane, Via Infinito",
            detail = "Gives Sublimator x2, rarely x3.\nOversouled: Black Tome.",
            tag = "108,250 gil"
        ),
        ReferenceItem(
            id = "bribe_coeurl",
            title = "Coeurl",
            location = "Besaid Island, Calm Lands, Via Infinito",
            detail = "Gives Farplane Shadow x8, rarely x10.\nOversouled: Angel Earrings.",
            tag = "2,000 gil"
        ),
        ReferenceItem(
            id = "bribe_concherer",
            title = "Concherer",
            location = "Via Infinito",
            detail = "Gives White Lore x28, rarely Bushido Tome x30.",
            tag = "2,145,500 gil"
        ),
        ReferenceItem(
            id = "bribe_coyote",
            title = "Coyote",
            location = "Besaid Island, Mushroom Rock Road, Via Infinito",
            detail = "Gives Phoenix Down x6, rarely x7.",
            tag = "463 gil"
        ),
        ReferenceItem(
            id = "bribe_creeper",
            title = "Creeper",
            location = "Fiend Colony, Via Infinito",
            detail = "Gives S-Bomb x16, rarely x20.",
            tag = "12,338 gil"
        ),
        ReferenceItem(
            id = "bribe_critical_bug",
            title = "Critical Bug",
            location = "Via Infinito",
            detail = "Gives Tetra Bracelet, rarely Black Tome x2.",
            tag = "357,713 gil"
        ),
        ReferenceItem(
            id = "bribe_daeva",
            title = "Daeva",
            location = "Kilika Island, Calm Lands, Via Infinito",
            detail = "Gives Safety Bit.",
            tag = "20,188 gil"
        ),
        ReferenceItem(
            id = "bribe_dark_elemental",
            title = "Dark Elemental",
            location = "Farplane, Via Infinito",
            detail = "Gives Turbo Ether, rarely x2.\nOversouled: Crystal Ball.",
            tag = "2,707 gil"
        ),
        ReferenceItem(
            id = "bribe_death_dauber",
            title = "Death Dauber",
            location = "Kilika Island, Mushroom Rock Road, Bikanel Desert, Calm Lands, Via Infinito",
            detail = "Gives Remedy x2, rarely Silver Glasses.",
            tag = "488 gil"
        ),
        ReferenceItem(
            id = "bribe_deep_haizhe",
            title = "Deep Haizhe",
            location = "Macalania Woods, Via Infinito",
            detail = "Gives Dragonfly Orb.\nOversouled: Kinesis Badge.",
            tag = "6,438 gil"
        ),
        ReferenceItem(
            id = "bribe_detonator",
            title = "Detonator",
            location = "Bevelle, Via Infinito",
            detail = "Gives Candle of Life x80, rarely x99.\nOversouled: Soul of Thamasa.",
            tag = "11,625 gil"
        ),
        ReferenceItem(
            id = "bribe_dinictus",
            title = "Dinictus",
            location = "Macalania Woods, Calm Lands, Via Infinito",
            detail = "Gives Blue Ring, rarely Cerulean Ring.\nOversouled: Short Circuit.",
            tag = "11,707 gil"
        ),
        ReferenceItem(
            id = "bribe_divebeak",
            title = "Divebeak",
            location = "Mi'ihen Highroad, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Gives Antidote, rarely Ether.",
            tag = "63 gil"
        ),
        ReferenceItem(
            id = "bribe_dolmen",
            title = "Dolmen",
            location = "Besaid Island, Kilika Island, Mushroom Rock Road, Farplane, Via Infinito",
            detail = "Gives Gris-Gris Bag x2, rarely Black Lore.",
            tag = "33,250 gil"
        ),
        ReferenceItem(
            id = "bribe_dr_goon",
            title = "Dr. Goon",
            location = "Mushroom Rock Road, Chateau Leblanc, Floating Ruins",
            detail = "Gives S-Bomb x4, rarely M-Bomb x4.",
            tag = "1,450 gil"
        ),
        ReferenceItem(
            id = "bribe_earth_worm",
            title = "Earth Worm",
            location = "Farplane, Via Infinito",
            detail = "Gives Megalixir x5, rarely x20.\nOversouled: Crystal Bangle.",
            tag = "226,457 gil"
        ),
        ReferenceItem(
            id = "bribe_elder_drake",
            title = "Elder Drake",
            location = "Via Infinito",
            detail = "Gives Mega-Potion x99, rarely Arcane Tome x4.",
            tag = "240,625 gil"
        ),
        ReferenceItem(
            id = "bribe_elder_zurvan",
            title = "Elder Zurvan",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Remedy x99.",
            tag = "47,000 gil"
        ),
        ReferenceItem(
            id = "bribe_epitaph",
            title = "Epitaph",
            location = "Fiend Colony, Via Infinito",
            detail = "Gives Faerie Earrings x4, rarely x5.",
            tag = "108,957 gil"
        ),
        ReferenceItem(
            id = "bribe_fem_goon",
            title = "Fem-Goon",
            location = "Mushroom Rock Road, Chateau Leblanc, Bikanel Desert, Floating Ruins",
            detail = "Gives S-Bomb x4, rarely M-Bomb x4.",
            tag = "1,044 gil"
        ),
        ReferenceItem(
            id = "bribe_flailing_ochu",
            title = "Flailing Ochu",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Gives Beaded Brooch.\nOversouled: Faerie Earrings, Ribbon.",
            tag = "61,625 gil"
        ),
        ReferenceItem(
            id = "bribe_flame_dragon",
            title = "Flame Dragon",
            location = "Besaid Island, Via Infinito",
            detail = "Gives Fire Gem x30, rarely x40.\nOversouled: NulBlaze Ring, Crimson Ring.",
            tag = "6,125 gil"
        ),
        ReferenceItem(
            id = "bribe_flan_amarillo",
            title = "Flan Amarillo",
            location = "Bevelle, Floating Ruins, Via Infinito",
            detail = "Gives Lightning Gem x3, rarely x4.\nOversouled: NulShock Ring.",
            tag = "1,894 gil"
        ),
        ReferenceItem(
            id = "bribe_flan_azabache",
            title = "Flan Azabache",
            location = "Calm Lands, Via Infinito",
            detail = "Gives Ether x99, rarely Turbo Ether x40.",
            tag = "48,313 gil"
        ),
        ReferenceItem(
            id = "bribe_flan_azul",
            title = "Flan Azul",
            location = "Besaid Island, Moonflow, Macalania Woods, Via Infinito",
            detail = "Gives Fish Scale x2, rarely x3.",
            tag = "344 gil"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "bribe_flan_blanco",
            title = "Flan Blanco",
            location = "Moonflow, Macalania Woods, Lake Macalania, Bevelle, Calm Lands, Via Infinito",
            detail = "Gives Hypno Crown.\nOversouled: Rune Bracer.",
            tag = "3,907 gil"
        ),
        ReferenceItem(
            id = "bribe_flan_palido",
            title = "Flan Palido",
            location = "Mi'ihen Highroad, Mt. Gagazet, Via Infinito",
            detail = "Gives Antarctic Wind x8.",
            tag = "1,175 gil"
        ),
        ReferenceItem(
            id = "bribe_flan_rojo",
            title = "Flan Rojo",
            location = "Mi'ihen Highroad, Thunder Plains, Calm Lands, Via Infinito",
            detail = "Gives Fire Gem x12, rarely x14.\nOversouled: Crimson Ring.",
            tag = "7,625 gil"
        ),
        ReferenceItem(
            id = "bribe_fly_eye",
            title = "Fly Eye",
            location = "Mi'ihen Highroad, Bikanel Desert, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Gives Remedy, rarely x2.",
            tag = "1,613 gil"
        ),
        ReferenceItem(
            id = "bribe_gecko",
            title = "Gecko",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Gives Antidote x30, rarely x40.",
            tag = "1,425 gil"
        ),
        ReferenceItem(
            id = "bribe_gemini",
            title = "Gemini",
            location = "Besaid Island, Thunder Plains, Mt. Gagazet, Via Infinito",
            detail = "Gives Wall Ring.\nOversouled: Shining Bracer.",
            tag = "12,775 gil"
        ),
        ReferenceItem(
            id = "bribe_gigas",
            title = "Gigas",
            location = "Thunder Plains, Bikanel Desert, Calm Lands, Via Infinito",
            detail = "Gives Champion Belt.\nOversouled: Power Gloves, Kaiser Knuckles.",
            tag = "14,313 gil"
        ),
        ReferenceItem(
            id = "bribe_gold_elemental",
            title = "Gold Elemental",
            location = "Mushroom Rock Road, Thunder Plains, Macalania Woods, Via Infinito",
            detail = "Gives Lightning Gem x2, rarely Yellow Ring.",
            tag = "525 gil"
        ),
        ReferenceItem(
            id = "bribe_goon",
            title = "Goon",
            location = "Luca, Floating Ruins",
            detail = "Gives Budget Grenade, rarely Phoenix Down.",
            tag = "82 gil"
        ),
        ReferenceItem(
            id = "bribe_great_haunt",
            title = "Great Haunt",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Gold Hairpin x3.",
            tag = "53,019 gil"
        ),
        ReferenceItem(
            id = "bribe_great_malboro",
            title = "Great Malboro",
            location = "Farplane, Via Infinito",
            detail = "Gives White Lore x2.\nOversouled: White Tome.",
            tag = "81,175 gil"
        ),
        ReferenceItem(
            id = "bribe_greater_drake",
            title = "Greater Drake",
            location = "Mushroom Rock Road, Calm Lands, Mt. Gagazet, Via Infinito",
            detail = "Gives NulBlaze Ring.\nOversouled: Sublimator.",
            tag = "11,369 gil"
        ),
        ReferenceItem(
            id = "bribe_grim_gaze",
            title = "Grim Gaze",
            location = "Calm Lands, Mt. Gagazet, Via Infinito",
            detail = "Gives Silver Glasses.",
            tag = "10,750 gil"
        ),
        ReferenceItem(
            id = "bribe_guardian_beast",
            title = "Guardian Beast",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Gives Oath Veil.",
            tag = "18,038 gil"
        ),
        ReferenceItem(
            id = "bribe_gucumatz",
            title = "Gucumatz",
            location = "Mushroom Rock Road, Thunder Plains, Bikanel Desert, Calm Lands, Zanarkand Ruins, Via Infinito",
            detail = "Gives Stone Shock.",
            tag = "23,250 gil"
        ),
        ReferenceItem(
            id = "bribe_gug",
            title = "Gug",
            location = "Farplane, Via Infinito",
            detail = "Gives Power Gloves, rarely Kaiser Knuckles.\nOversouled: Sword Tome.",
            tag = "40,207 gil"
        ),
        ReferenceItem(
            id = "bribe_haizhe",
            title = "Haizhe",
            location = "Macalania Woods, Via Infinito",
            detail = "Gives Pretty Orb.\nOversouled: Kinesis Badge.",
            tag = "4,082 gil"
        ),
        ReferenceItem(
            id = "bribe_haunt",
            title = "Haunt",
            location = "Besaid Island, Kilika Island, Djose Temple, Bikanel Desert, Calm Lands",
            detail = "Gives Star Pendant.",
            tag = "5,082 gil"
        ),
        ReferenceItem(
            id = "bribe_heavy_sallet",
            title = "Heavy Sallet",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Shining Bracer x2, rarely x3.\nOversouled: Defense Bracer.",
            tag = "70,000 gil"
        ),
        ReferenceItem(
            id = "bribe_hexapod",
            title = "Hexapod",
            location = "Fiend Colony, Via Infinito",
            detail = "Gives L-Bomb x16, rarely x20.",
            tag = "17,532 gil"
        ),
        ReferenceItem(
            id = "bribe_hrimthurs",
            title = "Hrimthurs",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Phoenix Down x6, rarely x8.\nOversouled: Power Gloves.",
            tag = "3,450 gil"
        ),
        ReferenceItem(
            id = "bribe_hug_bug",
            title = "Hug Bug",
            location = "Fiend Colony, Via Infinito",
            detail = "Gives M-Bomb x16, rarely x20.",
            tag = "14,688 gil"
        ),
        ReferenceItem(
            id = "bribe_humbaba",
            title = "Humbaba",
            location = "Thunder Plains, Via Infinito",
            detail = "Gives Nature's Lore, rarely x2.",
            tag = "173,575 gil"
        ),
        ReferenceItem(
            id = "bribe_insect_matriarch",
            title = "Insect Matriarch",
            location = "Via Infinito",
            detail = "Gives Tetra Gloves, rarely White Tome x2.",
            tag = "304,975 gil"
        ),
        ReferenceItem(
            id = "bribe_iron_giant",
            title = "Iron Giant",
            location = "Besaid Island, Mi'ihen Highroad, Via Infinito",
            detail = "Gives Grenade x18, rarely x20.\nOversouled: Mythril Gloves.",
            tag = "1,388 gil"
        ),
        ReferenceItem(
            id = "bribe_ironside",
            title = "Ironside",
            location = "Kilika Island, Thunder Plains, Zanarkand Ruins, Via Infinito",
            detail = "Gives Shining Gem x16, rarely x20.",
            tag = "52,700 gil"
        ),
        ReferenceItem(
            id = "bribe_jahi",
            title = "Jahi",
            location = "Farplane, Via Infinito",
            detail = "Gives Mana Spring x30, rarely x40.",
            tag = "12,707 gil"
        ),
        ReferenceItem(
            id = "bribe_killer_hound",
            title = "Killer Hound",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Hi-Potion x2.",
            tag = "1,263 gil"
        ),
        ReferenceItem(
            id = "bribe_king_takouba",
            title = "King Takouba",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Angel Earrings x6, rarely x10.\nOversouled: Glass Buckle.",
            tag = "112,525 gil"
        ),
        ReferenceItem(
            id = "bribe_king_vermin",
            title = "King VERMIN!",
            location = "Fiend Colony, Via Infinito",
            detail = "Gives Turbo Ether x80, rarely x99.",
            tag = "249,107 gil"
        ),
        ReferenceItem(
            id = "bribe_kukulcan",
            title = "Kukulcan",
            location = "Bevelle, Via Infinito",
            detail = "Gives Stone Shock.",
            tag = "20,125 gil"
        ),
        ReferenceItem(
            id = "bribe_lacerta",
            title = "Lacerta",
            location = "Via Infinito",
            detail = "Gives Bushido Lore, rarely x2.",
            tag = "77,025 gil"
        ),
        ReferenceItem(
            id = "bribe_league_fighter",
            title = "League Fighter",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives Phoenix Down x12, rarely x16.",
            tag = "1,050 gil"
        ),
        ReferenceItem(
            id = "bribe_league_mage",
            title = "League Mage",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives Talisman.",
            tag = "6,375 gil"
        ),
        ReferenceItem(
            id = "bribe_league_master",
            title = "League Master",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives Ether x12, rarely x14.",
            tag = "10,825 gil"
        ),
        ReferenceItem(
            id = "bribe_league_raider",
            title = "League Raider",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives Phoenix Down x16, rarely x24.",
            tag = "1,832 gil"
        ),
        ReferenceItem(
            id = "bribe_league_ranger",
            title = "League Ranger",
            location = "Mushroom Rock Road",
            detail = "Gives S-Bomb x2, rarely Ether.",
            tag = "1,438 gil"
        ),
        ReferenceItem(
            id = "bribe_league_scout",
            title = "League Scout",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives Phoenix Down x10, rarely Mega-Potion.",
            tag = "800 gil"
        ),
        ReferenceItem(
            id = "bribe_league_slasher",
            title = "League Slasher",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives Ether x16, rarely x20.",
            tag = "10,313 gil"
        ),
        ReferenceItem(
            id = "bribe_league_soldier",
            title = "League Soldier",
            location = "Mushroom Rock Road",
            detail = "Gives S-Bomb x2, rarely M-Bomb x2.",
            tag = "1,113 gil"
        ),
        ReferenceItem(
            id = "bribe_league_trooper",
            title = "League Trooper",
            location = "Mushroom Rock Road",
            detail = "Gives S-Bomb x2, rarely M-Bomb x2.",
            tag = "1,525 gil"
        ),
        ReferenceItem(
            id = "bribe_league_veteran",
            title = "League Veteran",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives L-Bomb x14, rarely x20.",
            tag = "10,750 gil"
        ),
        ReferenceItem(
            id = "bribe_league_warrior",
            title = "League Warrior",
            location = "Kilika Island, Mushroom Rock Road",
            detail = "Gives M-Bomb x4, rarely x5.",
            tag = "2,638 gil"
        ),
        ReferenceItem(
            id = "bribe_lesser_drake",
            title = "Lesser Drake",
            location = "Besaid Island, Thunder Plains, Bikanel Desert, Via Infinito",
            detail = "Gives Fiery Gleam.\nOversouled: Crimson Ring.",
            tag = "3,607 gil"
        ),
        ReferenceItem(
            id = "bribe_leucophylla",
            title = "Leucophylla",
            location = "Calm Lands, Floating Ruins, Via Infinito",
            detail = "Gives Hi-Potion x40, rarely x60.",
            tag = "13,963 gil"
        ),
        ReferenceItem(
            id = "bribe_lich",
            title = "Lich",
            location = "Mi'ihen Highroad, Mushroom Rock Road, Macalania Woods, Calm Lands, Farplane, Via Infinito",
            detail = "Gives Soul Spring x16, rarely x18.",
            tag = "21,525 gil"
        ),
        ReferenceItem(
            id = "bribe_lupus",
            title = "Lupus",
            location = "Mushroom Rock Road, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Gives X-Potion x3.\nOversouled: Haste Bangle.",
            tag = "7,888 gil"
        ),
        ReferenceItem(
            id = "bribe_malboro",
            title = "Malboro",
            location = "Besaid Island, Thunder Plains, Bevelle, Via Infinito",
            detail = "Gives Remedy x40, rarely x60.\nOversouled: Beaded Brooch.",
            tag = "36,732 gil"
        ),
        ReferenceItem(
            id = "bribe_mega_tonberry",
            title = "Mega Tonberry",
            location = "Via Infinito",
            detail = "Gives Sword Lore x3, rarely x4.",
            tag = "303,750 gil"
        ),
        ReferenceItem(
            id = "bribe_monolith",
            title = "Monolith",
            location = "Farplane, Via Infinito",
            detail = "Gives Safety Bit x2, rarely x3.",
            tag = "44,644 gil"
        ),
        ReferenceItem(
            id = "bribe_mr_goon",
            title = "Mr. Goon",
            location = "Zanarkand Ruins",
            detail = "Gives Grenade x2, rarely S-Bomb x2.",
            tag = "750 gil"
        ),
        ReferenceItem(
            id = "bribe_ms_goon",
            title = "Ms. Goon",
            location = "Zanarkand Ruins",
            detail = "Gives Grenade x2, rarely S-Bomb x2.",
            tag = "500 gil"
        ),
        ReferenceItem(
            id = "bribe_mushroom_cloud",
            title = "Mushroom Cloud",
            location = "Via Infinito",
            detail = "Gives Regal Crown x7, rarely Nature's Tome.",
            tag = "62,494 gil"
        ),
        ReferenceItem(
            id = "bribe_mycotoxin",
            title = "Mycotoxin",
            location = "Mi'ihen Highroad, Mt. Gagazet, Floating Ruins, Zanarkand Ruins, Via Infinito",
            detail = "Gives Star Pendant.",
            tag = "5,063 gil"
        ),
        ReferenceItem(
            id = "bribe_nashorn",
            title = "Nashorn",
            location = "Bikanel Desert, Calm Lands, Zanarkand Ruins, Via Infinito",
            detail = "Gives Hi-Potion x6.\nOversouled: NulBlaze Ring, Crimson Ring.",
            tag = "3,013 gil"
        ),
        ReferenceItem(
            id = "bribe_ochu",
            title = "Ochu",
            location = "Thunder Plains, Via Infinito",
            detail = "Gives Black Choker.\nOversouled: Faerie Earrings.",
            tag = "9,250 gil"
        ),
        ReferenceItem(
            id = "bribe_omega_weapon",
            title = "Omega Weapon",
            location = "Farplane, Via Infinito",
            detail = "Gives Three Stars x30, rarely Ribbon.",
            tag = "151,250 gil"
        ),
        ReferenceItem(
            id = "bribe_pairika",
            title = "Pairika",
            location = "Besaid Island, Kilika Island, Djose Temple, Calm Lands, Via Infinito",
            detail = "Gives Lightning Gleam.",
            tag = "7,063 gil"
        ),
        ReferenceItem(
            id = "bribe_paragon",
            title = "Paragon",
            location = "Via Infinito",
            detail = "Gives Dark Matter x10, rarely x20.",
            tag = "1,250,000 gil"
        ),
        ReferenceItem(
            id = "bribe_peregrine",
            title = "Peregrine",
            location = "Mi'ihen Highroad, Calm Lands, Via Infinito",
            detail = "Gives Phoenix Down x36, rarely x40.",
            tag = "4,594 gil"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "bribe_phantom",
            title = "Phantom",
            location = "Calm Lands, Via Infinito",
            detail = "Gives Mega-Potion x5, rarely x6.",
            tag = "10,969 gil"
        ),
        ReferenceItem(
            id = "bribe_protean_gel",
            title = "Protean Gel",
            location = "Macalania Woods, Calm Lands, Via Infinito",
            detail = "Gives Black Lore.",
            tag = "41,750 gil"
        ),
        ReferenceItem(
            id = "bribe_protochimera",
            title = "Protochimera",
            location = "Kilika Island, Moonflow, Mt. Gagazet, Via Infinito",
            detail = "Gives Fire Gem x2, rarely Red Ring.\nOversouled: NulShock Ring, Tetra Band.",
            tag = "2,625 gil"
        ),
        ReferenceItem(
            id = "bribe_purpurea",
            title = "Purpurea",
            location = "Besaid Island, Mi'ihen Highroad, Via Infinito",
            detail = "Gives Remedy, rarely x2.",
            tag = "1,225 gil"
        ),
        ReferenceItem(
            id = "bribe_quadricorn",
            title = "Quadricorn",
            location = "Mi'ihen Highroad, Moonflow, Floating Ruins, Via Infinito",
            detail = "Gives Budget Grenade x20, rarely x24.",
            tag = "1,175 gil"
        ),
        ReferenceItem(
            id = "bribe_queen_coeurl",
            title = "Queen Coeurl",
            location = "Besaid Island, Kilika Island, Mi'ihen Highroad, Chateau Leblanc, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Gives Ether x30, rarely x40.",
            tag = "20,438 gil"
        ),
        ReferenceItem(
            id = "bribe_red_elemental",
            title = "Red Elemental",
            location = "Kilika Island, Mushroom Rock Road, Thunder Plains, Macalania Woods, Lake Macalania, Via Infinito",
            detail = "Gives Bomb Fragment x4, rarely Bomb Core x4.",
            tag = "619 gil"
        ),
        ReferenceItem(
            id = "bribe_rhyos",
            title = "Rhyos",
            location = "Thunder Plains, Lake Macalania, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Gives Electrocutioner.\nOversouled: Tetra Gloves.",
            tag = "27,250 gil"
        ),
        ReferenceItem(
            id = "bribe_ruffian",
            title = "Ruffian",
            location = "Moonflow",
            detail = "Gives Mega Phoenix x3.",
            tag = "9,250 gil"
        ),
        ReferenceItem(
            id = "bribe_rukh",
            title = "Rukh",
            location = "Mushroom Rock Road, Floating Ruins, Via Infinito",
            detail = "Gives Mega Phoenix x30, rarely x35.",
            tag = "80,313 gil"
        ),
        ReferenceItem(
            id = "bribe_sahagin",
            title = "Sahagin",
            location = "Besaid Island, Bikanel Desert, Via Infinito",
            detail = "Gives Fish Scale x3, rarely x4.",
            tag = "375 gil"
        ),
        ReferenceItem(
            id = "bribe_sahagin_chief",
            title = "Sahagin Chief",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Cerulean Ring.",
            tag = "60,375 gil"
        ),
        ReferenceItem(
            id = "bribe_sahagin_prince",
            title = "Sahagin Prince",
            location = "Calm Lands, Via Infinito",
            detail = "Gives X-Potion x20, rarely x30.",
            tag = "40,188 gil"
        ),
        ReferenceItem(
            id = "bribe_sallet",
            title = "Sallet",
            location = "Besaid Island, Mushroom Rock Road, Lake Macalania, Bikanel Desert, Via Infinito",
            detail = "Gives Light Curtain, rarely x2.",
            tag = "375 gil"
        ),
        ReferenceItem(
            id = "bribe_sand_worm",
            title = "Sand Worm",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Black Ring x2, rarely x3.\nOversouled: Bushido Lore.",
            tag = "79,513 gil"
        ),
        ReferenceItem(
            id = "bribe_shantak",
            title = "Shantak",
            location = "Mi'ihen Highroad, Floating Ruins, Via Infinito",
            detail = "Gives Silver Glasses.\nOversouled: Blind Shock.",
            tag = "7,063 gil"
        ),
        ReferenceItem(
            id = "bribe_she_goon",
            title = "She-Goon",
            location = "Luca, Floating Ruins",
            detail = "Gives Budget Grenade, rarely Phoenix Down.",
            tag = "44 gil"
        ),
        ReferenceItem(
            id = "bribe_shell_shocker",
            title = "Shell Shocker",
            location = "Moonflow, Via Infinito",
            detail = "Gives Black Ring, rarely x2.\nOversouled: Tetra Guard.",
            tag = "29,375 gil"
        ),
        ReferenceItem(
            id = "bribe_skink",
            title = "Skink",
            location = "Bevelle, Calm Lands, Via Infinito",
            detail = "Gives Remedy x4, rarely x5.",
            tag = "5,513 gil"
        ),
        ReferenceItem(
            id = "bribe_spine_drake",
            title = "Spine Drake",
            location = "Besaid Island, Mushroom Rock Road, Thunder Plains, Floating Ruins, Via Infinito",
            detail = "Gives NulFrost Ring.\nOversouled: Snow Ring.",
            tag = "16,138 gil"
        ),
        ReferenceItem(
            id = "bribe_stalwart",
            title = "Stalwart",
            location = "Kilika Island, Thunder Plains, Via Infinito",
            detail = "Gives Shadow Gem x30, rarely x40.\nOversouled: Black Ring.",
            tag = "7,750 gil"
        ),
        ReferenceItem(
            id = "bribe_takouba",
            title = "Takouba",
            location = "Moonflow, Bikanel Desert, Mt. Gagazet, Via Infinito",
            detail = "Gives Candle of Life x30, rarely x40.\nOversouled: Safety Bit.",
            tag = "6,150 gil"
        ),
        ReferenceItem(
            id = "bribe_taromaiti",
            title = "Taromaiti",
            location = "Kilika Island, Mushroom Rock Road, Moonflow, Thunder Plains, Macalania Woods, Calm Lands, Farplane, Via Infinito",
            detail = "Gives Stamina Spring x60, rarely x99.",
            tag = "11,138 gil"
        ),
        ReferenceItem(
            id = "bribe_tentacles",
            title = "Tentacles",
            location = "Macalania Woods, Via Infinito",
            detail = "Gives Blue Ring, rarely Cerulean Ring.",
            tag = "15,813 gil"
        ),
        ReferenceItem(
            id = "bribe_tindalos",
            title = "Tindalos",
            location = "Farplane, Via Infinito",
            detail = "Gives Chocobo Feather x20, rarely x30.",
            tag = "20,775 gil"
        ),
        ReferenceItem(
            id = "bribe_tomb",
            title = "Tomb",
            location = "Djose Temple, Calm Lands, Via Infinito",
            detail = "Gives Faerie Earrings.",
            tag = "30,125 gil"
        ),
        ReferenceItem(
            id = "bribe_tonberry",
            title = "Tonberry",
            location = "Mushroom Rock Road, Via Infinito",
            detail = "Gives Ether x99.\nOversouled: Sword Lore.",
            tag = "62,494 gil"
        ),
        ReferenceItem(
            id = "bribe_ultima_weapon",
            title = "Ultima Weapon",
            location = "Calm Lands, Via Infinito",
            detail = "Gives Defense Bracer x8, rarely Ribbon.",
            tag = "214,375 gil"
        ),
        ReferenceItem(
            id = "bribe_varan",
            title = "Varan",
            location = "Besaid Island, Moonflow, Thunder Plains, Macalania Woods, Calm Lands, Farplane, Via Infinito",
            detail = "Gives Dispel Tonic x24, rarely x30.",
            tag = "7,075 gil"
        ),
        ReferenceItem(
            id = "bribe_vertigo",
            title = "Vertigo",
            location = "Lake Macalania, Bevelle, Via Infinito",
            detail = "Gives Silver Glasses.",
            tag = "4,300 gil"
        ),
        ReferenceItem(
            id = "bribe_vespa",
            title = "Vespa",
            location = "Calm Lands, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Gives Remedy x5, rarely x6.\nOversouled: Faerie Earrings.",
            tag = "6,144 gil"
        ),
        ReferenceItem(
            id = "bribe_volcano",
            title = "Volcano",
            location = "Farplane, Via Infinito",
            detail = "Gives Crimson Ring x2, rarely Soul of Thamasa.",
            tag = "38,813 gil"
        ),
        ReferenceItem(
            id = "bribe_wasp_queen",
            title = "Wasp Queen",
            location = "Bikanel Desert, Via Infinito",
            detail = "Gives Poison Fang x99.",
            tag = "45,838 gil"
        ),
        ReferenceItem(
            id = "bribe_white_elemental",
            title = "White Elemental",
            location = "Lake Macalania, Zanarkand Ruins, Via Infinito",
            detail = "Gives Ice Gem, rarely x2.",
            tag = "482 gil"
        ),
        ReferenceItem(
            id = "bribe_white_fang",
            title = "White Fang",
            location = "Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Gives Hi-Potion x4, rarely x5.",
            tag = "2,363 gil"
        ),
        ReferenceItem(
            id = "bribe_wight",
            title = "Wight",
            location = "Farplane, Via Infinito",
            detail = "Gives Soul Spring x18, rarely x24.",
            tag = "26,738 gil"
        ),
        ReferenceItem(
            id = "bribe_wild_wolf",
            title = "Wild Wolf",
            location = "Mi'ihen Highroad, Calm Lands, Via Infinito",
            detail = "Gives Phoenix Down x12, rarely x16.",
            tag = "1,157 gil"
        ),
        ReferenceItem(
            id = "bribe_xiphactinus",
            title = "Xiphactinus",
            location = "Macalania Woods, Via Infinito",
            detail = "Gives Water Gem x24, rarely x30.\nOversouled: Cerulean Ring.",
            tag = "4,832 gil"
        ),
        ReferenceItem(
            id = "bribe_yellow_elemental",
            title = "Yellow Elemental",
            location = "Floating Ruins, Via Infinito",
            detail = "Gives Electro Marble, rarely Lightning Marble.",
            tag = "75 gil"
        ),
        ReferenceItem(
            id = "bribe_yevon_defender",
            title = "Yevon Defender",
            location = "Kilika Island, Bevelle",
            detail = "Gives Phoenix Down x12, rarely X-Potion.",
            tag = "1,163 gil"
        ),
        ReferenceItem(
            id = "bribe_yevon_guard",
            title = "Yevon Guard",
            location = "Kilika Island, Bevelle",
            detail = "Gives Phoenix Down x12, rarely x16.",
            tag = "1,394 gil"
        ),
        ReferenceItem(
            id = "bribe_yevon_striker",
            title = "Yevon Striker",
            location = "Kilika Island",
            detail = "Gives Ether x10, rarely x12.",
            tag = "10,813 gil"
        ),
        ReferenceItem(
            id = "bribe_yevons_finest",
            title = "Yevon's Finest",
            location = "Kilika Island",
            detail = "Gives X-Potion x4, rarely x5.",
            tag = "10,763 gil"
        ),
        ReferenceItem(
            id = "bribe_zalamander",
            title = "Zalamander",
            location = "Thunder Plains, Via Infinito",
            detail = "Gives Crimson Ring x2, rarely x3.\nOversouled: Tetra Band, Tetra Bracelet.",
            tag = "80,313 gil"
        ),
        ReferenceItem(
            id = "bribe_zu",
            title = "Zu",
            location = "Mi'ihen Highroad, Bikanel Desert, Via Infinito",
            detail = "Gives Blind Shock, rarely x3.\nOversouled: Sublimator.",
            tag = "58,363 gil"
        ),
        ReferenceItem(
            id = "bribe_zurvan",
            title = "Zurvan",
            location = "Besaid Island, Kilika Island, Bikanel Desert, Calm Lands, Via Infinito",
            detail = "Gives Dispel Tonic x10, rarely x12.",
            tag = "3,644 gil"
        )
    )
}
