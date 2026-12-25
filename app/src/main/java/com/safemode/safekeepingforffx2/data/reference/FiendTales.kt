package com.safemode.safekeepingforffx2.data.reference

/**
 * Creatures with a story to finish or an aeon fragment inside, and what releasing them gives.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object FiendTales {

    const val CATEGORY_ID = "fiend_tales"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Fiend Tales",
        note = "A tale moves on when its creature gains a level, so don't trap creatures at level 99: they can't gain any more. " +
            "Fiend Tale bonuses at the end of each chapter and from cup wins also raise a level. Tick a tale once you've released the creature and seen the ending.",
        collapsible = true,
        requiresInternational = true,
        items = part1() + part2() + part3()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "tale_aranea",
            title = "Aranea",
            location = "Bevelle",
            detail = "Raise it five levels and release it: adds Anima to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_azi_dahaka",
            title = "Azi Dahaka",
            location = "Bevelle",
            detail = "Raise it five levels and release it: adds Bahamut to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_critical_bug",
            title = "Critical Bug",
            location = "Bevelle",
            detail = "Raise it five levels and release it: adds Yojimbo to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_flame_dragon",
            title = "Flame Dragon",
            location = "Besaid Island, Luca",
            detail = "Raise it five levels and release it: adds Ifrit to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_flan_blanco",
            title = "Flan Blanco",
            location = "Luca, Moonflow, Macalania Woods, Bevelle, Calm Lands",
            detail = "Raise it five levels and release it: adds Shiva to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_jumbo_cactuar",
            title = "Jumbo Cactuar",
            location = "Bikanel Desert",
            detail = "Raise it five levels and release it: adds Magus Sisters (Cindy, Mindy, Sandy) to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_machina_striker",
            title = "Machina Striker",
            location = "Thunder Plains",
            detail = "Raise it five levels and release it: adds Ixion to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_mycotoxin",
            title = "Mycotoxin",
            location = "Luca, Mi'ihen Highroad, Zanarkand Ruins",
            detail = "Raise it five levels and release it: adds Valefor to the Fiend Arena.",
            section = "Aeon fragments"
        ),
        ReferenceItem(
            id = "tale_daeva",
            title = "Daeva",
            location = "Kilika Island, Luca",
            detail = "3 story levels. When released: turns into Aka Manah.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_aka_manah",
            title = "Aka Manah",
            location = "Kilika Island, Luca",
            detail = "3 story levels. When released: turns into Aeshma.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_aeshma",
            title = "Aeshma",
            location = "Kilika Island, Luca",
            detail = "3 story levels. When released: turns into Jahi.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_jahi",
            title = "Jahi",
            location = "Kilika Island, Luca",
            detail = "3 story levels. When released: starts the \"Capture the Fiend Traitor!\" mission, and you can now trap Tomb.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_tomb",
            title = "Tomb",
            location = "Luca, Djose Temple",
            detail = "3 story levels. When released: lets you trap Dolmen.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_dolmen",
            title = "Dolmen",
            location = "Kilika Island, Djose Temple",
            detail = "3 story levels. When released: lets you trap Monolith.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_monolith",
            title = "Monolith",
            location = "Djose Temple",
            detail = "3 story levels. When released: turns into Ultima Weapon.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_ultima_weapon",
            title = "Ultima Weapon",
            location = "Creature Creator",
            detail = "4 story levels. When released: starts the \"Fiend Deathmatch!\" mission and unlocks the Fiend Portal cup.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_omega_weapon",
            title = "Omega Weapon",
            location = "Fiend Portal",
            detail = "3 story levels. When released: starts the Almighty Shinra Cup.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_almighty_shinra",
            title = "Almighty Shinra",
            location = "Fiend Arena",
            detail = "5 story levels. When released: gives the Last Resort Garment Grid.",
            section = "Road to Almighty Shinra"
        ),
        ReferenceItem(
            id = "tale_haizhe",
            title = "Haizhe",
            location = "Luca, Macalania Woods",
            detail = "5 story levels. When released: lets you trap Deep Haizhe.",
            section = "Unlock a creature"
        ),
        ReferenceItem(
            id = "tale_killer_hound",
            title = "Killer Hound",
            location = "Luca, Bikanel Desert",
            detail = "4 story levels. When released: lets you trap YSLS-Zero.",
            section = "Unlock a creature"
        ),
        ReferenceItem(
            id = "tale_spine_drake",
            title = "Spine Drake",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "5 story levels. When released: lets you trap Balivarha.",
            section = "Unlock a creature"
        ),
        ReferenceItem(
            id = "tale_ysls_zero",
            title = "YSLS-Zero",
            location = "Luca, Zanarkand Ruins",
            detail = "4 story levels. When released: lets you trap Machina Panzer.",
            section = "Unlock a creature"
        ),
        ReferenceItem(
            id = "tale_archaeothyris",
            title = "Archaeothyris",
            location = "Mushroom Rock Road, Djose Temple, Moonflow",
            detail = "5 story levels. When released: gives Shining Bracer.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_bully_cap",
            title = "Bully Cap",
            location = "Luca, Mushroom Rock Road",
            detail = "5 story levels. When released: gives Glass Buckle.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_flak_python",
            title = "Flak Python",
            location = "Luca, Guadosalam",
            detail = "5 story levels. When released: gives Mortal Shock.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_flan_azabache",
            title = "Flan Azabache",
            location = "Calm Lands",
            detail = "5 story levels. When released: gives Rune Bracer.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_flan_rojo",
            title = "Flan Rojo",
            location = "Besaid Island, Luca",
            detail = "5 story levels. When released: gives Freezerburn.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_gigas",
            title = "Gigas",
            location = "Mt. Gagazet",
            detail = "5 story levels. When released: gives Kaiser Knuckles.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_haunt",
            title = "Haunt",
            location = "Kilika Island, Luca, Djose Temple",
            detail = "5 story levels. When released: gives Safety Bit.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_lupus",
            title = "Lupus",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "5 story levels. When released: gives Sublimator.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_machina_panzer",
            title = "Machina Panzer",
            location = "Luca, Thunder Plains",
            detail = "4 story levels. When released: gives Adamantite.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_mega_tonberry",
            title = "Mega Tonberry",
            location = "Bevelle",
            detail = "5 story levels. When released: gives Defense Bracer.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_purpurea",
            title = "Purpurea",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "5 story levels. When released: gives Glass Buckle.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_red_elemental",
            title = "Red Elemental",
            location = "Kilika Island, Luca, Mushroom Rock Road, Thunder Plains, Macalania Woods",
            detail = "5 story levels. When released: gives Megalixir.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_varan",
            title = "Varan",
            location = "Moonflow, Calm Lands",
            detail = "5 story levels. When released: adds a Sphere Break match in Luca with the Enterprise as its prize.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_viper_sniper",
            title = "Viper Sniper",
            location = "Guadosalam",
            detail = "5 story levels. When released: gives Faerie Earrings.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_white_elemental",
            title = "White Elemental",
            location = "Luca, Zanarkand Ruins",
            detail = "5 story levels. When released: gives Beaded Brooch.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_zu",
            title = "Zu",
            location = "Luca, Mi'ihen Highroad, Bikanel Desert",
            detail = "5 story levels. When released: gives Crystal Ball.",
            section = "Item rewards"
        ),
        ReferenceItem(
            id = "tale_aquila",
            title = "Aquila",
            location = "Bikanel Desert",
            detail = "5 story levels. When released: adds the Ark Legend team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_balivarha",
            title = "Balivarha",
            location = "Moonflow, Thunder Plains, Mt. Gagazet",
            detail = "3 story levels. When released: adds the Calm Avengers team to the Fiend Arena, once you've seen Spine Drake's ending too.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_barong",
            title = "Barong",
            location = "Luca, Bevelle",
            detail = "5 story levels. When released: adds the Sharp Order team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_battlesnake",
            title = "Battlesnake",
            location = "Guadosalam",
            detail = "5 story levels. When released: adds the Peacekeeper team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_chocobo_eater",
            title = "Chocobo Eater",
            location = "Luca, Mi'ihen Highroad",
            detail = "5 story levels. When released: adds the Iron Stomach team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_deep_haizhe",
            title = "Deep Haizhe",
            location = "Luca, Macalania Woods",
            detail = "4 story levels. When released: adds the Clear Aqua Squad team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_dr_goon",
            title = "Dr. Goon",
            location = "Guadosalam",
            detail = "3 story levels. When released: one of six goon tales that add the Weak Squad team.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_fem_goon",
            title = "Fem-Goon",
            location = "Guadosalam",
            detail = "3 story levels. When released: one of six goon tales that add the Weak Squad team.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_goon",
            title = "Goon",
            location = "Luca, Guadosalam",
            detail = "3 story levels. When released: one of six goon tales that add the Weak Squad team.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_guardian_beast",
            title = "Guardian Beast",
            location = "Luca, Zanarkand Ruins",
            detail = "5 story levels. When released: adds the Zanarkand Guard team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_hrimthurs",
            title = "Hrimthurs",
            location = "Luca, Bikanel Desert",
            detail = "5 story levels. When released: adds the Superpants team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_hug_bug",
            title = "Hug Bug",
            location = "Mi'ihen Highroad",
            detail = "5 story levels. When released: adds the Papa Eaters team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_iron_giant",
            title = "Iron Giant",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "5 story levels. When released: adds the Empty Heart team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_lacerta",
            title = "Lacerta",
            location = "Bevelle",
            detail = "5 story levels. When released: adds the God Wife team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_mr_goon",
            title = "Mr. Goon",
            location = "Guadosalam",
            detail = "3 story levels. When released: one of six goon tales that add the Weak Squad team.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_ms_goon",
            title = "Ms. Goon",
            location = "Guadosalam",
            detail = "3 story levels. When released: one of six goon tales that add the Weak Squad team.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_protochimera",
            title = "Protochimera",
            location = "Kilika Island, Luca, Moonflow, Mt. Gagazet",
            detail = "5 story levels. When released: adds the Ushie Family team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_she_goon",
            title = "She-Goon",
            location = "Luca, Guadosalam",
            detail = "3 story levels. When released: one of six goon tales that add the Weak Squad team.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_shell_shocker",
            title = "Shell Shocker",
            location = "Moonflow",
            detail = "5 story levels. When released: adds the Sleepy Sneaky team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_stalwart",
            title = "Stalwart",
            location = "Kilika Island, Luca, Thunder Plains",
            detail = "5 story levels. When released: adds the Brigade Newcomer team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_tentacles",
            title = "Tentacles",
            location = "Luca, Macalania Woods",
            detail = "5 story levels. When released: adds the Lonely Tentacles team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_vertigo",
            title = "Vertigo",
            location = "Luca, Macalania Woods, Bevelle",
            detail = "5 story levels. When released: adds the Stowaways team to the Fiend Arena.",
            section = "Arena teams"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "tale_white_fang",
            title = "White Fang",
            location = "Luca, Mt. Gagazet",
            detail = "5 story levels. When released: adds the Silver Brothers team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_ysls_99",
            title = "YSLS-99",
            location = "Bevelle",
            detail = "5 story levels. When released: adds the Hard Rock team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_zalamander",
            title = "Zalamander",
            location = "Thunder Plains",
            detail = "5 story levels. When released: adds the Dragon King Jr. team to the Fiend Arena.",
            section = "Arena teams"
        ),
        ReferenceItem(
            id = "tale_aculeate",
            title = "Aculeate",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_adamantoise",
            title = "Adamantoise",
            location = "Luca, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_adamantortoise",
            title = "Adamantortoise",
            location = "Besaid Island",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_agama",
            title = "Agama",
            location = "Luca, Djose Temple, Moonflow",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_ahriman",
            title = "Ahriman",
            location = "Luca, Calm Lands, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_amorphous_gel",
            title = "Amorphous Gel",
            location = "Luca, Macalania Woods, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_anole",
            title = "Anole",
            location = "Luca, Thunder Plains, Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_anything_eater",
            title = "Anything Eater",
            location = "Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_arast",
            title = "Arast",
            location = "Besaid Island, Djose Temple",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_armet",
            title = "Armet",
            location = "Luca, Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_assassin_bee",
            title = "Assassin Bee",
            location = "Kilika Island, Djose Temple, Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_assault_machina",
            title = "Assault Machina",
            location = "Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_bascinet",
            title = "Bascinet",
            location = "Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_behemoth",
            title = "Behemoth",
            location = "Luca, Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_bicocette",
            title = "Bicocette",
            location = "Luca, Thunder Plains, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_big_bully_cap",
            title = "Big Bully Cap",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_black_elemental",
            title = "Black Elemental",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_blue_elemental",
            title = "Blue Elemental",
            location = "Thunder Plains, Macalania Woods",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_bolt_drake",
            title = "Bolt Drake",
            location = "Luca, Thunder Plains, Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_bomb",
            title = "Bomb",
            location = "Luca, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_boris",
            title = "Boris",
            location = "Luca, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_cactuar",
            title = "Cactuar",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_canis_major",
            title = "Canis Major",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_cephalotus",
            title = "Cephalotus",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_chac",
            title = "Chac",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_chocobo",
            title = "Chocobo",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_claret_dragon",
            title = "Claret Dragon",
            location = "Djose Temple",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_coeurl",
            title = "Coeurl",
            location = "Besaid Island, Luca, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_concherer",
            title = "Concherer",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_coyote",
            title = "Coyote",
            location = "Besaid Island, Luca, Mushroom Rock Road",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_creeper",
            title = "Creeper",
            location = "Mi'ihen Highroad",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_dark_elemental",
            title = "Dark Elemental",
            location = "Besaid Island, Djose Temple",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_death_dauber",
            title = "Death Dauber",
            location = "Kilika Island, Luca, Djose Temple, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_detonator",
            title = "Detonator",
            location = "Luca, Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_dinictus",
            title = "Dinictus",
            location = "Luca, Macalania Woods",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_divebeak",
            title = "Divebeak",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_drowsy_ochu",
            title = "Drowsy Ochu",
            location = "Mushroom Rock Road",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_elder_drake",
            title = "Elder Drake",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_elder_zurvan",
            title = "Elder Zurvan",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_flailing_ochu",
            title = "Flailing Ochu",
            location = "Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_flan_amarillo",
            title = "Flan Amarillo",
            location = "Luca, Bevelle, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_flan_azul",
            title = "Flan Azul",
            location = "Besaid Island, Luca, Moonflow",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_flan_palido",
            title = "Flan Palido",
            location = "Luca, Mi'ihen Highroad, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_fly_eye",
            title = "Fly Eye",
            location = "Luca, Mi'ihen Highroad, Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_gecko",
            title = "Gecko",
            location = "Luca, Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_gold_elemental",
            title = "Gold Elemental",
            location = "Luca, Djose Temple, Thunder Plains, Macalania Woods",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_great_malboro",
            title = "Great Malboro",
            location = "Besaid Island",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_greater_drake",
            title = "Greater Drake",
            location = "Luca, Djose Temple, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_grim_gaze",
            title = "Grim Gaze",
            location = "Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_guard_machina",
            title = "Guard Machina",
            location = "Luca, Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_gucumatz",
            title = "Gucumatz",
            location = "Mushroom Rock Road, Thunder Plains, Bikanel Desert, Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_gug",
            title = "Gug",
            location = "Djose Temple",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_heavy_sallet",
            title = "Heavy Sallet",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_humbaba",
            title = "Humbaba",
            location = "Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_insect_matriarch",
            title = "Insect Matriarch",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_ironside",
            title = "Ironside",
            location = "Kilika Island, Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_killer_machina",
            title = "Killer Machina",
            location = "Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "tale_king_takouba",
            title = "King Takouba",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_king_vermin",
            title = "King VERMIN!",
            location = "Mi'ihen Highroad",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_kukulcan",
            title = "Kukulcan",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_lesser_drake",
            title = "Lesser Drake",
            location = "Luca, Thunder Plains, Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_leucophylla",
            title = "Leucophylla",
            location = "Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_lich",
            title = "Lich",
            location = "Djose Temple",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_machina_hunter",
            title = "Machina Hunter",
            location = "Luca, Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_machina_leader",
            title = "Machina Leader",
            location = "Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_machina_ranger",
            title = "Machina Ranger",
            location = "Luca, Mi'ihen Highroad",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_machina_soldier",
            title = "Machina Soldier",
            location = "Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_malboro",
            title = "Malboro",
            location = "Besaid Island, Luca, Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_mushroom_cloud",
            title = "Mushroom Cloud",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_nashorn",
            title = "Nashorn",
            location = "Luca, Calm Lands, Zanarkand Ruins",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_ochu",
            title = "Ochu",
            location = "Luca, Thunder Plains",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_peregrine",
            title = "Peregrine",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_pop_fry",
            title = "Pop Fry",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_protean_gel",
            title = "Protean Gel",
            location = "Luca, Macalania Woods, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_quadricorn",
            title = "Quadricorn",
            location = "Luca, Mi'ihen Highroad, Moonflow",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_queen_coeurl",
            title = "Queen Coeurl",
            location = "Kilika Island, Luca",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_recoil",
            title = "Recoil",
            location = "Luca, Guadosalam",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_rhyos",
            title = "Rhyos",
            location = "Luca, Thunder Plains, Macalania Woods, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_rukh",
            title = "Rukh",
            location = "Djose Temple, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_sahagin",
            title = "Sahagin",
            location = "Besaid Island, Luca",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_sahagin_chief",
            title = "Sahagin Chief",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_sahagin_prince",
            title = "Sahagin Prince",
            location = "Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_sallet",
            title = "Sallet",
            location = "Besaid Island, Luca, Djose Temple, Macalania Woods",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_scout_machina",
            title = "Scout Machina",
            location = "Mi'ihen Highroad",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_shantak",
            title = "Shantak",
            location = "Luca, Mi'ihen Highroad",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_skink",
            title = "Skink",
            location = "Luca, Djose Temple, Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_takouba",
            title = "Takouba",
            location = "Luca, Moonflow, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_tonberry",
            title = "Tonberry",
            location = "Luca, Mushroom Rock Road",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_vespa",
            title = "Vespa",
            location = "Calm Lands, Mt. Gagazet",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_volcano",
            title = "Volcano",
            location = "Besaid Island",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_wasp_queen",
            title = "Wasp Queen",
            location = "Bikanel Desert",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_wild_wolf",
            title = "Wild Wolf",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_xiphactinus",
            title = "Xiphactinus",
            location = "Luca, Moonflow",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_yac_13",
            title = "YAC-13",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_yac_62",
            title = "YAC-62",
            location = "Luca, Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_yau_28",
            title = "YAU-28",
            location = "Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_yau_71",
            title = "YAU-71",
            location = "Kilika Island, Luca, Bevelle",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        ),
        ReferenceItem(
            id = "tale_zurvan",
            title = "Zurvan",
            location = "Calm Lands",
            detail = "5 story levels. Release it to see the ending.",
            section = "Other tales"
        )
    )
}
