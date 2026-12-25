package com.safemode.safekeepingforffx2.data.reference

/**
 * Everything the Creature Creator can trap, with the pod to use and where to set it.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Creatures {

    const val CATEGORY_ID = "creatures"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Creatures",
        note = "You can keep eight creatures at a time. Releasing one gives you its Trap Pod back. " +
            "What a pod catches depends on the place, the pod and the chapter, so save before you check it and reload if it caught the wrong one.",
        collapsible = true,
        requiresInternational = true,
        items = part1() + part2() + part3()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "creature_aculeate",
            title = "Aculeate",
            location = "Bikanel Desert",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Wasp.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_agama",
            title = "Agama",
            location = "Luca, Djose Temple, Moonflow",
            detail = "Any chapter. Trap Pod S, or SP set to Reptile.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_ahriman",
            title = "Ahriman",
            location = "Luca, Calm Lands, Mt. Gagazet",
            detail = "Any chapter. Trap Pod S, or SP set to Evil Eye.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_anole",
            title = "Anole",
            location = "Luca, Thunder Plains, Zanarkand Ruins",
            detail = "Any chapter. Trap Pod S, or SP set to Reptile.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_aquila",
            title = "Aquila",
            location = "Bikanel Desert",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Bird.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_arast",
            title = "Arast",
            location = "Besaid Island, Djose Temple",
            detail = "Chapter 5. Trap Pod S, or SP set to Imp/Revenant.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_archaeothyris",
            title = "Archaeothyris",
            location = "Mushroom Rock Road, Djose Temple, Moonflow",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Reptile.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_armet",
            title = "Armet",
            location = "Luca, Thunder Plains",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Helm.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_assassin_bee",
            title = "Assassin Bee",
            location = "Kilika Island, Djose Temple, Thunder Plains",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Wasp.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_barbuta",
            title = "Barbuta",
            location = "Besaid Island, Luca, Mi'ihen Highroad, Moonflow, Thunder Plains, Macalania Woods",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Helm.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_bascinet",
            title = "Bascinet",
            location = "Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Helm.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_battlesnake",
            title = "Battlesnake",
            location = "Guadosalam",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Bandoleer.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_bicocette",
            title = "Bicocette",
            location = "Luca, Thunder Plains, Mt. Gagazet",
            detail = "Any chapter. Trap Pod S, or SP set to Helm.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_blue_elemental",
            title = "Blue Elemental",
            location = "Thunder Plains, Macalania Woods",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Elemental.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_bully_cap",
            title = "Bully Cap",
            location = "Luca, Mushroom Rock Road",
            detail = "Any chapter. Trap Pod S, or SP set to Fungus.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_cactuar",
            title = "Cactuar",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_canis_major",
            title = "Canis Major",
            location = "Bikanel Desert",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_chocobo",
            title = "Chocobo",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Any chapter. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_coyote",
            title = "Coyote",
            location = "Besaid Island, Luca, Mushroom Rock Road",
            detail = "Any chapter. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_creeper",
            title = "Creeper",
            location = "Mi'ihen Highroad",
            detail = "Chapter 5. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_dark_elemental",
            title = "Dark Elemental",
            location = "Besaid Island, Djose Temple",
            detail = "Chapter 5. Trap Pod S, or SP set to Elemental.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_death_dauber",
            title = "Death Dauber",
            location = "Kilika Island, Luca, Djose Temple, Calm Lands",
            detail = "Any chapter. Trap Pod S, or SP set to Wasp.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_divebeak",
            title = "Divebeak",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Any chapter. Trap Pod S, or SP set to Bird.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_dr_goon",
            title = "Dr. Goon",
            location = "Guadosalam",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Humanoid.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_fem_goon",
            title = "Fem-Goon",
            location = "Guadosalam",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Humanoid.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flak_python",
            title = "Flak Python",
            location = "Luca, Guadosalam",
            detail = "Any chapter. Trap Pod S, or SP set to Bandoleer.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_amarillo",
            title = "Flan Amarillo",
            location = "Luca, Bevelle, Mt. Gagazet",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Flan.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_azul",
            title = "Flan Azul",
            location = "Besaid Island, Luca, Moonflow",
            detail = "Any chapter. Trap Pod S, or SP set to Flan.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_blanco",
            title = "Flan Blanco",
            location = "Luca, Moonflow, Macalania Woods, Bevelle, Calm Lands",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Flan. Unlocks an aeon when released.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_palido",
            title = "Flan Palido",
            location = "Luca, Mi'ihen Highroad, Mt. Gagazet",
            detail = "Any chapter. Trap Pod S, or SP set to Flan.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_fly_eye",
            title = "Fly Eye",
            location = "Luca, Mi'ihen Highroad, Bikanel Desert",
            detail = "Any chapter. Trap Pod S, or SP set to Evil Eye.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_gecko",
            title = "Gecko",
            location = "Luca, Zanarkand Ruins",
            detail = "Any chapter. Trap Pod S, or SP set to Reptile.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_gold_elemental",
            title = "Gold Elemental",
            location = "Luca, Djose Temple, Thunder Plains, Macalania Woods",
            detail = "Any chapter. Trap Pod S, or SP set to Elemental.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_goon",
            title = "Goon",
            location = "Luca, Guadosalam",
            detail = "Any chapter. Trap Pod S, or SP set to Humanoid.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_grim_gaze",
            title = "Grim Gaze",
            location = "Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Evil Eye.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_haizhe",
            title = "Haizhe",
            location = "Luca, Macalania Woods",
            detail = "Any chapter. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_hexapod",
            title = "Hexapod",
            location = "Mi'ihen Highroad",
            detail = "Chapter 5. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_hug_bug",
            title = "Hug Bug",
            location = "Mi'ihen Highroad",
            detail = "Chapter 5. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_killer_hound",
            title = "Killer Hound",
            location = "Luca, Bikanel Desert",
            detail = "Any chapter. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_lacerta",
            title = "Lacerta",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_lupus",
            title = "Lupus",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_hunter",
            title = "Machina Hunter",
            location = "Luca, Bikanel Desert",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Machina.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_leader",
            title = "Machina Leader",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod S, or SP set to Machina.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_ranger",
            title = "Machina Ranger",
            location = "Luca, Mi'ihen Highroad",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Machina.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_soldier",
            title = "Machina Soldier",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod S, or SP set to Machina.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_mr_goon",
            title = "Mr. Goon",
            location = "Guadosalam",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Humanoid.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_ms_goon",
            title = "Ms. Goon",
            location = "Guadosalam",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Humanoid.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_mushroom_cloud",
            title = "Mushroom Cloud",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_mycotoxin",
            title = "Mycotoxin",
            location = "Luca, Mi'ihen Highroad, Zanarkand Ruins",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Fungus. Unlocks an aeon when released.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_peregrine",
            title = "Peregrine",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Bird.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_recoil",
            title = "Recoil",
            location = "Luca, Guadosalam",
            detail = "Any chapter. Trap Pod S, or SP set to Bandoleer.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_red_elemental",
            title = "Red Elemental",
            location = "Kilika Island, Luca, Mushroom Rock Road, Thunder Plains, Macalania Woods",
            detail = "Any chapter. Trap Pod S, or SP set to Elemental.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin",
            title = "Sahagin",
            location = "Besaid Island, Luca",
            detail = "Any chapter. Trap Pod S, or SP set to Sahagin/Dinofish.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin_prince",
            title = "Sahagin Prince",
            location = "Calm Lands",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Sahagin/Dinofish.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sallet",
            title = "Sallet",
            location = "Besaid Island, Luca, Djose Temple, Macalania Woods",
            detail = "Any chapter. Trap Pod S, or SP set to Helm.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_she_goon",
            title = "She-Goon",
            location = "Luca, Guadosalam",
            detail = "Any chapter. Trap Pod S, or SP set to Humanoid.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_skink",
            title = "Skink",
            location = "Luca, Djose Temple, Bevelle",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Reptile.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_tindalos",
            title = "Tindalos",
            location = "Besaid Island, Djose Temple",
            detail = "Chapter 5. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_tonberry",
            title = "Tonberry",
            location = "Luca, Mushroom Rock Road",
            detail = "Any chapter. Trap Pod S.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_varan",
            title = "Varan",
            location = "Moonflow, Calm Lands",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Imp/Revenant.",
            section = "Small fiends"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "creature_vertigo",
            title = "Vertigo",
            location = "Luca, Macalania Woods, Bevelle",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Evil Eye.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_vespa",
            title = "Vespa",
            location = "Calm Lands, Mt. Gagazet",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Wasp.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_viper_sniper",
            title = "Viper Sniper",
            location = "Guadosalam",
            detail = "Chapters 2 to 5. Trap Pod S, or SP set to Bandoleer.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_white_elemental",
            title = "White Elemental",
            location = "Luca, Zanarkand Ruins",
            detail = "Any chapter. Trap Pod S, or SP set to Elemental.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_white_fang",
            title = "White Fang",
            location = "Luca, Mt. Gagazet",
            detail = "Any chapter. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_wild_wolf",
            title = "Wild Wolf",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Any chapter. Trap Pod S, or SP set to Lupine.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_yellow_elemental",
            title = "Yellow Elemental",
            location = "Luca, Mt. Gagazet",
            detail = "Any chapter. Trap Pod S, or SP set to Elemental.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_zurvan",
            title = "Zurvan",
            location = "Calm Lands",
            detail = "Chapters 3 to 5. Trap Pod S, or SP set to Imp/Revenant.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_aeshma",
            title = "Aeshma",
            location = "Kilika Island, Luca",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_aka_manah",
            title = "Aka Manah",
            location = "Kilika Island, Luca",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_amorphous_gel",
            title = "Amorphous Gel",
            location = "Luca, Macalania Woods, Calm Lands",
            detail = "Any chapter. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_assault_machina",
            title = "Assault Machina",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod M, or SP set to Machina.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_balivarha",
            title = "Balivarha",
            location = "Moonflow, Thunder Plains, Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Ruminant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_barong",
            title = "Barong",
            location = "Luca, Bevelle",
            detail = "Chapters 2 to 5. Trap Pod M, or SP set to Blade.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_big_bully_cap",
            title = "Big Bully Cap",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod M, or SP set to Fungus.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_black_elemental",
            title = "Black Elemental",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod M, or SP set to Elemental.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_bolt_drake",
            title = "Bolt Drake",
            location = "Luca, Thunder Plains, Bikanel Desert",
            detail = "Any chapter. Trap Pod M, or SP set to Drake.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_bomb",
            title = "Bomb",
            location = "Luca, Mt. Gagazet",
            detail = "Any chapter. Trap Pod M, or SP set to Bomb.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_cephalotus",
            title = "Cephalotus",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Plant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_coeurl",
            title = "Coeurl",
            location = "Besaid Island, Luca, Calm Lands",
            detail = "Any chapter. Trap Pod M, or SP set to Chimera/Coeurl.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_critical_bug",
            title = "Critical Bug",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod M. Unlocks an aeon when released.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_daeva",
            title = "Daeva",
            location = "Kilika Island, Luca",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_deep_haizhe",
            title = "Deep Haizhe",
            location = "Luca, Macalania Woods",
            detail = "Any chapter. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_detonator",
            title = "Detonator",
            location = "Luca, Bevelle",
            detail = "Chapters 2 to 5. Trap Pod M, or SP set to Bomb.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_dinictus",
            title = "Dinictus",
            location = "Luca, Macalania Woods",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Sahagin/Dinofish.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_dolmen",
            title = "Dolmen",
            location = "Kilika Island, Djose Temple",
            detail = "Chapter 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_elder_drake",
            title = "Elder Drake",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod M, or SP set to Drake.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_flan_rojo",
            title = "Flan Rojo",
            location = "Besaid Island, Luca",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Flan.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gigas",
            title = "Gigas",
            location = "Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Ogre/Iron Giant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_greater_drake",
            title = "Greater Drake",
            location = "Luca, Djose Temple, Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Drake.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_guard_machina",
            title = "Guard Machina",
            location = "Luca, Bikanel Desert",
            detail = "Chapters 2 to 5. Trap Pod M, or SP set to Machina.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gucumatz",
            title = "Gucumatz",
            location = "Mushroom Rock Road, Thunder Plains, Bikanel Desert, Zanarkand Ruins",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Basilisk.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gug",
            title = "Gug",
            location = "Djose Temple",
            detail = "Chapter 5. Trap Pod M, or SP set to Ogre/Iron Giant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_haunt",
            title = "Haunt",
            location = "Kilika Island, Luca, Djose Temple",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Imp/Revenant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_hrimthurs",
            title = "Hrimthurs",
            location = "Luca, Bikanel Desert",
            detail = "Any chapter. Trap Pod M, or SP set to Ogre/Iron Giant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_insect_matriarch",
            title = "Insect Matriarch",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_iron_giant",
            title = "Iron Giant",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "Any chapter. Trap Pod M, or SP set to Ogre/Iron Giant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_jahi",
            title = "Jahi",
            location = "Kilika Island, Luca",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_killer_machina",
            title = "Killer Machina",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod M, or SP set to Machina.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_king_vermin",
            title = "King VERMIN!",
            location = "Mi'ihen Highroad",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_kukulcan",
            title = "Kukulcan",
            location = "Bevelle",
            detail = "Chapter 2. Trap Pod M, or SP set to Basilisk.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_lesser_drake",
            title = "Lesser Drake",
            location = "Luca, Thunder Plains, Bikanel Desert",
            detail = "Any chapter. Trap Pod M, or SP set to Drake.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_leucophylla",
            title = "Leucophylla",
            location = "Calm Lands",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Plant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_lich",
            title = "Lich",
            location = "Djose Temple",
            detail = "Chapter 5. Trap Pod M, or SP set to Imp/Revenant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_mega_tonberry",
            title = "Mega Tonberry",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_monolith",
            title = "Monolith",
            location = "Djose Temple",
            detail = "Chapter 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_nashorn",
            title = "Nashorn",
            location = "Luca, Calm Lands, Zanarkand Ruins",
            detail = "Any chapter. Trap Pod M, or SP set to Ruminant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_protean_gel",
            title = "Protean Gel",
            location = "Luca, Macalania Woods, Calm Lands",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_protochimera",
            title = "Protochimera",
            location = "Kilika Island, Luca, Moonflow, Mt. Gagazet",
            detail = "Any chapter. Trap Pod M, or SP set to Chimera/Coeurl.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_purpurea",
            title = "Purpurea",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "Any chapter. Trap Pod M, or SP set to Plant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_quadricorn",
            title = "Quadricorn",
            location = "Luca, Mi'ihen Highroad, Moonflow",
            detail = "Any chapter. Trap Pod M, or SP set to Ruminant.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_queen_coeurl",
            title = "Queen Coeurl",
            location = "Kilika Island, Luca",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Chimera/Coeurl.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_rhyos",
            title = "Rhyos",
            location = "Luca, Thunder Plains, Macalania Woods, Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Chimera/Coeurl.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_scout_machina",
            title = "Scout Machina",
            location = "Mi'ihen Highroad",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Machina.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_spine_drake",
            title = "Spine Drake",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod M, or SP set to Drake.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_takouba",
            title = "Takouba",
            location = "Luca, Moonflow, Mt. Gagazet",
            detail = "Any chapter. Trap Pod M, or SP set to Blade.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_tentacles",
            title = "Tentacles",
            location = "Luca, Macalania Woods",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_tomb",
            title = "Tomb",
            location = "Luca, Djose Temple",
            detail = "Chapters 3 to 5. Trap Pod M.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_volcano",
            title = "Volcano",
            location = "Besaid Island",
            detail = "Chapter 5. Trap Pod M, or SP set to Bomb.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_xiphactinus",
            title = "Xiphactinus",
            location = "Luca, Moonflow",
            detail = "Any chapter. Trap Pod M, or SP set to Sahagin/Dinofish.",
            section = "Medium fiends"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "creature_yac_13",
            title = "YAC-13",
            location = "Bevelle",
            detail = "Chapter 2. Trap Pod M, or SP set to Defender/Mech.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_yac_62",
            title = "YAC-62",
            location = "Luca, Bevelle",
            detail = "Chapters 2 to 5. Trap Pod M, or SP set to Defender/Mech.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_yau_28",
            title = "YAU-28",
            location = "Bevelle",
            detail = "Chapter 2. Trap Pod M, or SP set to Defender/Mech.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_yau_71",
            title = "YAU-71",
            location = "Kilika Island, Luca, Bevelle",
            detail = "Chapters 2 to 5. Trap Pod M, or SP set to Defender/Mech.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_ysls_99",
            title = "YSLS-99",
            location = "Bevelle",
            detail = "Chapter 2. Trap Pod M, or SP set to Defender/Mech.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_ysls_zero",
            title = "YSLS-Zero",
            location = "Luca, Zanarkand Ruins",
            detail = "Any chapter. Trap Pod M, or SP set to Defender/Mech.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_adamantoise",
            title = "Adamantoise",
            location = "Luca, Calm Lands",
            detail = "Any chapter. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_adamantortoise",
            title = "Adamantortoise",
            location = "Besaid Island",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_anything_eater",
            title = "Anything Eater",
            location = "Calm Lands",
            detail = "Chapters 2 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_aranea",
            title = "Aranea",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod L. Unlocks an aeon when released.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_azi_dahaka",
            title = "Azi Dahaka",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod L. Unlocks an aeon when released.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_behemoth",
            title = "Behemoth",
            location = "Luca, Zanarkand Ruins",
            detail = "Chapters 1, 2, 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_boris",
            title = "Boris",
            location = "Luca, Mt. Gagazet",
            detail = "Any chapter. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_chac",
            title = "Chac",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod L, or SP set to Basilisk.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_chocobo_eater",
            title = "Chocobo Eater",
            location = "Luca, Mi'ihen Highroad",
            detail = "Chapters 2 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_claret_dragon",
            title = "Claret Dragon",
            location = "Djose Temple",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_concherer",
            title = "Concherer",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_drowsy_ochu",
            title = "Drowsy Ochu",
            location = "Mushroom Rock Road",
            detail = "Chapters 2 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_elder_zurvan",
            title = "Elder Zurvan",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod L, or SP set to Imp/Revenant.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_flailing_ochu",
            title = "Flailing Ochu",
            location = "Zanarkand Ruins",
            detail = "Chapters 3 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_flame_dragon",
            title = "Flame Dragon",
            location = "Besaid Island, Luca",
            detail = "Any chapter. Trap Pod L. Unlocks an aeon when released.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_flan_azabache",
            title = "Flan Azabache",
            location = "Calm Lands",
            detail = "Chapters 2 to 5. Trap Pod L, or SP set to Flan.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_great_malboro",
            title = "Great Malboro",
            location = "Besaid Island",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_guardian_beast",
            title = "Guardian Beast",
            location = "Luca, Zanarkand Ruins",
            detail = "Chapters 2 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_heavy_sallet",
            title = "Heavy Sallet",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod L, or SP set to Helm.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_humbaba",
            title = "Humbaba",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_ironside",
            title = "Ironside",
            location = "Kilika Island, Zanarkand Ruins",
            detail = "Chapters 3 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_jumbo_cactuar",
            title = "Jumbo Cactuar",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod L. Unlocks an aeon when released.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_king_takouba",
            title = "King Takouba",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod L, or SP set to Blade.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_machina_panzer",
            title = "Machina Panzer",
            location = "Luca, Thunder Plains",
            detail = "Any chapter. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_machina_striker",
            title = "Machina Striker",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod L. Unlocks an aeon when released.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_malboro",
            title = "Malboro",
            location = "Besaid Island, Luca, Thunder Plains",
            detail = "Chapters 3 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_ochu",
            title = "Ochu",
            location = "Luca, Thunder Plains",
            detail = "Chapters 1, 2, 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_paragon",
            title = "Paragon",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_pop_fry",
            title = "Pop Fry",
            location = "Bikanel Desert",
            detail = "Chapters 3 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_rukh",
            title = "Rukh",
            location = "Djose Temple, Mt. Gagazet",
            detail = "Chapters 2 to 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin_chief",
            title = "Sahagin Chief",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod L, or SP set to Sahagin/Dinofish.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_shantak",
            title = "Shantak",
            location = "Luca, Mi'ihen Highroad",
            detail = "Chapters 1, 2, 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_shell_shocker",
            title = "Shell Shocker",
            location = "Moonflow",
            detail = "Any chapter. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_stalwart",
            title = "Stalwart",
            location = "Kilika Island, Luca, Thunder Plains",
            detail = "Chapters 1, 2, 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_wasp_queen",
            title = "Wasp Queen",
            location = "Bikanel Desert",
            detail = "Chapter 5. Trap Pod L, or SP set to Wasp.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_zalamander",
            title = "Zalamander",
            location = "Thunder Plains",
            detail = "Chapter 5. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_zu",
            title = "Zu",
            location = "Luca, Mi'ihen Highroad, Bikanel Desert",
            detail = "Any chapter. Trap Pod L.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_baralai",
            title = "Baralai",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_buddy",
            title = "Buddy",
            location = "Besaid Island, Kilika Island, Djose Temple, Mt. Gagazet",
            detail = "Chapters 3 to 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_elma",
            title = "Elma",
            location = "Mushroom Rock Road",
            detail = "Chapters 2 to 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_garik_ronso",
            title = "Garik Ronso",
            location = "Mt. Gagazet",
            detail = "Chapters 4, 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_gippal",
            title = "Gippal",
            location = "Djose Temple",
            detail = "Chapter 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_kimahri",
            title = "Kimahri",
            location = "Mt. Gagazet",
            detail = "Any chapter. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_leblanc",
            title = "Leblanc",
            location = "Guadosalam",
            detail = "Any chapter. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_logos",
            title = "Logos",
            location = "Guadosalam",
            detail = "Any chapter. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_lucil",
            title = "Lucil",
            location = "Mushroom Rock Road",
            detail = "Chapter 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_lulu",
            title = "Lulu",
            location = "Besaid Island",
            detail = "Any chapter. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_nooj",
            title = "Nooj",
            location = "Mushroom Rock Road",
            detail = "Chapter 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_ormi",
            title = "Ormi",
            location = "Guadosalam",
            detail = "Any chapter. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_trema",
            title = "Trema",
            location = "Bevelle",
            detail = "Chapter 5. Trap Pod SP set to Humanoid.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_yaibal",
            title = "Yaibal",
            location = "Mushroom Rock Road",
            detail = "Any chapter. Trap Pod SP set to Humanoid.",
            section = "People"
        )
    )
}
