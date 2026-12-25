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
        note = "You can keep eight creatures at a time. Releasing one gives you a Trap Pod if its tale is finished. " +
            "What a pod catches depends on the place, the pod and the chapter, so save before you check it and reload if it caught the wrong one. Luca only takes sized pods, not SP.",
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
            detail = "Trap Pod S, or SP set to Wasp. Ch. 3 to 5 (gone in Ch. 5 once Cactuar Hollow opens).",
            caution = Caution.Missable,
            section = "Small fiends",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "creature_agama",
            title = "Agama",
            location = "Luca, Djose Temple, Moonflow",
            detail = "Trap Pod S, or SP set to Reptile. Luca: any chapter. Djose Temple: any chapter (S stops in Ch. 5 once you enter the Farplane). Moonflow: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_ahriman",
            title = "Ahriman",
            location = "Luca, Calm Lands, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Evil Eye. Luca: any chapter. Calm Lands: Ch. 1. Mt. Gagazet: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_anole",
            title = "Anole",
            location = "Luca, Thunder Plains, Zanarkand Ruins",
            detail = "Trap Pod S, or SP set to Reptile. Luca, Zanarkand Ruins: any chapter. Thunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_aquila",
            title = "Aquila",
            location = "Bikanel Desert",
            detail = "Trap Pod S, or SP set to Bird. Ch. 3 to 5 (S stops in Ch. 5 once Cactuar Hollow opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_arast",
            title = "Arast",
            location = "Besaid Island, Djose Temple",
            detail = "Trap Pod S, or SP set to Imp/Revenant. Besaid Island: Ch. 5. Djose Temple: Ch. 5 (after you enter the Farplane).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_archaeothyris",
            title = "Archaeothyris",
            location = "Mushroom Rock Road, Djose Temple, Moonflow",
            detail = "Trap Pod S, or SP set to Reptile. Mushroom Rock Road, Moonflow: Ch. 3 to 5. Djose Temple: Ch. 3 to 5 (S stops in Ch. 5 once you enter the Farplane).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_armet",
            title = "Armet",
            location = "Luca, Thunder Plains",
            detail = "Trap Pod S, or SP set to Helm. Luca: Ch. 2 to 5. Thunder Plains: Ch. 2 to 5 (S stops in Ch. 5 once the New Cave opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_assassin_bee",
            title = "Assassin Bee",
            location = "Kilika Island, Djose Temple, Thunder Plains",
            detail = "Trap Pod S, or SP set to Wasp. Kilika Island: Ch. 3 to 5. Djose Temple: Ch. 3 to 5 (S stops in Ch. 5 once you enter the Farplane). Thunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_barbuta",
            title = "Barbuta",
            location = "Besaid Island, Luca, Mi'ihen Highroad, Moonflow, Thunder Plains, Macalania Woods",
            detail = "Trap Pod S, or SP set to Helm. Besaid Island: Ch. 3, 4. Luca, Moonflow, Macalania Woods: Ch. 3 to 5. Mi'ihen Highroad: Ch. 3 to 5 (S stops in Ch. 5 once the Fiend Colony opens). Thunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_bascinet",
            title = "Bascinet",
            location = "Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Helm. Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_battlesnake",
            title = "Battlesnake",
            location = "Guadosalam",
            detail = "Trap Pod S, or SP set to Bandoleer. Ch. 2 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_bicocette",
            title = "Bicocette",
            location = "Luca, Thunder Plains, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Helm. Luca: any chapter. Thunder Plains, Mt. Gagazet: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_blue_elemental",
            title = "Blue Elemental",
            location = "Thunder Plains, Macalania Woods",
            detail = "Trap Pod S, or SP set to Elemental. Thunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens). Macalania Woods: Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_bully_cap",
            title = "Bully Cap",
            location = "Luca, Mushroom Rock Road",
            detail = "Trap Pod S, or SP set to Fungus. Any chapter.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_cactuar",
            title = "Cactuar",
            location = "Bikanel Desert",
            detail = "Trap Pod S. Ch. 5 (after Cactuar Hollow opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_canis_major",
            title = "Canis Major",
            location = "Bikanel Desert",
            detail = "Trap Pod S, or SP set to Lupine. Ch. 3 to 5 (S stops in Ch. 5 once Cactuar Hollow opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_chocobo",
            title = "Chocobo",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Trap Pod S. Luca: any chapter. Mi'ihen Highroad: any chapter (gone in Ch. 5 once the Fiend Colony opens). Calm Lands: any chapter (gone in Ch. 5 once the Ruin Depths open).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_coyote",
            title = "Coyote",
            location = "Besaid Island, Luca, Mushroom Rock Road",
            detail = "Trap Pod S, or SP set to Lupine. Besaid Island: Ch. 1 to 4 (SP only in Ch. 1, 2). Luca: any chapter. Mushroom Rock Road: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_creeper",
            title = "Creeper",
            location = "Mi'ihen Highroad",
            detail = "Trap Pod S. Ch. 5 (after the Fiend Colony opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_dark_elemental",
            title = "Dark Elemental",
            location = "Besaid Island, Djose Temple",
            detail = "Trap Pod S, or SP set to Elemental. Besaid Island: Ch. 5. Djose Temple: Ch. 5 (after you enter the Farplane).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_death_dauber",
            title = "Death Dauber",
            location = "Kilika Island, Luca, Djose Temple, Calm Lands",
            detail = "Trap Pod S, or SP set to Wasp. Kilika Island, Djose Temple: Ch. 1, 2. Luca: any chapter. Calm Lands: Ch. 2 to 4.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_divebeak",
            title = "Divebeak",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Trap Pod S, or SP set to Bird. Luca: any chapter. Mi'ihen Highroad, Calm Lands: Ch. 1.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_dr_goon",
            title = "Dr. Goon",
            location = "Guadosalam",
            detail = "Trap Pod S, or SP set to Humanoid. Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_fem_goon",
            title = "Fem-Goon",
            location = "Guadosalam",
            detail = "Trap Pod S, or SP set to Humanoid. Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flak_python",
            title = "Flak Python",
            location = "Luca, Guadosalam",
            detail = "Trap Pod S, or SP set to Bandoleer. Luca: any chapter. Guadosalam: any chapter (SP only in Ch. 1).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_amarillo",
            title = "Flan Amarillo",
            location = "Luca, Bevelle, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Flan. Luca: Ch. 2 to 5. Bevelle: Ch. 2 to 5 (S stops in Ch. 5 once you start the Via Infinito). Mt. Gagazet: Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_azul",
            title = "Flan Azul",
            location = "Besaid Island, Luca, Moonflow",
            detail = "Trap Pod S, or SP set to Flan. Besaid Island: Ch. 1 to 4. Luca: any chapter. Moonflow: Ch. 1.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_blanco",
            title = "Flan Blanco",
            location = "Luca, Moonflow, Macalania Woods, Bevelle, Calm Lands",
            detail = "Trap Pod S, or SP set to Flan. Luca, Moonflow: Ch. 2 to 5. Macalania Woods: Ch. 3 to 5. Bevelle: Ch. 2 to 5 (S stops in Ch. 5 once you start the Via Infinito). Calm Lands: Ch. 2 to 5 (S stops in Ch. 5 once the Ruin Depths open; SP only in Ch. 3 to 5, until the Ruin Depths open). Holds an aeon fragment.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_palido",
            title = "Flan Palido",
            location = "Luca, Mi'ihen Highroad, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Flan. Luca: any chapter. Mi'ihen Highroad, Mt. Gagazet: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_fly_eye",
            title = "Fly Eye",
            location = "Luca, Mi'ihen Highroad, Bikanel Desert",
            detail = "Trap Pod S, or SP set to Evil Eye. Luca: any chapter. Mi'ihen Highroad: Ch. 1, 2. Bikanel Desert: Ch. 1.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_gecko",
            title = "Gecko",
            location = "Luca, Zanarkand Ruins",
            detail = "Trap Pod S, or SP set to Reptile. Luca: any chapter. Zanarkand Ruins: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_gold_elemental",
            title = "Gold Elemental",
            location = "Luca, Djose Temple, Thunder Plains, Macalania Woods",
            detail = "Trap Pod S, or SP set to Elemental. Luca: any chapter. Djose Temple, Thunder Plains, Macalania Woods: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_goon",
            title = "Goon",
            location = "Luca, Guadosalam",
            detail = "Trap Pod S, or SP set to Humanoid. Luca: any chapter. Guadosalam: Ch. 1, 2 (SP only in Ch. 1).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_grim_gaze",
            title = "Grim Gaze",
            location = "Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Evil Eye. Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_haizhe",
            title = "Haizhe",
            location = "Luca, Macalania Woods",
            detail = "Trap Pod S. Luca: any chapter. Macalania Woods: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_hexapod",
            title = "Hexapod",
            location = "Mi'ihen Highroad",
            detail = "Trap Pod S. Ch. 5 (after the Fiend Colony opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_hug_bug",
            title = "Hug Bug",
            location = "Mi'ihen Highroad",
            detail = "Trap Pod S. Ch. 5 (after the Fiend Colony opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_killer_hound",
            title = "Killer Hound",
            location = "Luca, Bikanel Desert",
            detail = "Trap Pod S, or SP set to Lupine. Luca: any chapter. Bikanel Desert: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_lacerta",
            title = "Lacerta",
            location = "Bevelle",
            detail = "Trap Pod S. Ch. 5 (after you start the Via Infinito).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_lupus",
            title = "Lupus",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Lupine. Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_hunter",
            title = "Machina Hunter",
            location = "Luca, Bikanel Desert",
            detail = "Trap Pod S, or SP set to Machina. Luca: Ch. 2 to 5. Bikanel Desert: Ch. 2 to 5 (S stops in Ch. 5 once Cactuar Hollow opens).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_leader",
            title = "Machina Leader",
            location = "Thunder Plains",
            detail = "Trap Pod S, or SP set to Machina. Ch. 5 (after the New Cave is cleared).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_ranger",
            title = "Machina Ranger",
            location = "Luca, Mi'ihen Highroad",
            detail = "Trap Pod S, or SP set to Machina. Luca: Ch. 3 to 5. Mi'ihen Highroad: Ch. 3 to 5 (S only in Ch. 3, 4).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_machina_soldier",
            title = "Machina Soldier",
            location = "Thunder Plains",
            detail = "Trap Pod S, or SP set to Machina. Ch. 5 (after the New Cave is cleared).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_mr_goon",
            title = "Mr. Goon",
            location = "Guadosalam",
            detail = "Trap Pod S, or SP set to Humanoid. Ch. 2 to 5 (SP only in Ch. 2).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_ms_goon",
            title = "Ms. Goon",
            location = "Guadosalam",
            detail = "Trap Pod S, or SP set to Humanoid. Ch. 2 to 5 (SP only in Ch. 2).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_mushroom_cloud",
            title = "Mushroom Cloud",
            location = "Bevelle",
            detail = "Trap Pod S. Ch. 5 (after you start the Via Infinito).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_mycotoxin",
            title = "Mycotoxin",
            location = "Luca, Mi'ihen Highroad, Zanarkand Ruins",
            detail = "Trap Pod S, or SP set to Fungus. Luca, Zanarkand Ruins: Ch. 3 to 5. Mi'ihen Highroad: Ch. 3 to 5 (S stops in Ch. 5 once the Fiend Colony opens). Holds an aeon fragment.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_peregrine",
            title = "Peregrine",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Trap Pod S, or SP set to Bird. Luca: Ch. 2 to 5. Mi'ihen Highroad: Ch. 2 to 5 (S stops in Ch. 5 once the Fiend Colony opens). Calm Lands: Ch. 2 to 4 (SP only in Ch. 2).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_recoil",
            title = "Recoil",
            location = "Luca, Guadosalam",
            detail = "Trap Pod S, or SP set to Bandoleer. Luca: any chapter. Guadosalam: any chapter (SP only in Ch. 1).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_red_elemental",
            title = "Red Elemental",
            location = "Kilika Island, Luca, Mushroom Rock Road, Thunder Plains, Macalania Woods",
            detail = "Trap Pod S, or SP set to Elemental. Kilika Island, Luca: any chapter. Mushroom Rock Road, Macalania Woods: Ch. 1, 2. Thunder Plains: Ch. 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin",
            title = "Sahagin",
            location = "Besaid Island, Luca",
            detail = "Trap Pod S, or SP set to Sahagin/Dinofish. Besaid Island: Ch. 1 to 4. Luca: any chapter.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin_prince",
            title = "Sahagin Prince",
            location = "Calm Lands",
            detail = "Trap Pod S, or SP set to Sahagin/Dinofish. Ch. 3 to 5 (after the Ruin Depths open; S only in Ch. 5).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sallet",
            title = "Sallet",
            location = "Besaid Island, Luca, Djose Temple, Macalania Woods",
            detail = "Trap Pod S, or SP set to Helm. Besaid Island, Djose Temple, Macalania Woods: Ch. 1, 2. Luca: any chapter.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_she_goon",
            title = "She-Goon",
            location = "Luca, Guadosalam",
            detail = "Trap Pod S, or SP set to Humanoid. Luca: any chapter. Guadosalam: Ch. 1, 2 (SP only in Ch. 1).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_skink",
            title = "Skink",
            location = "Luca, Djose Temple, Bevelle",
            detail = "Trap Pod S, or SP set to Reptile. Luca: Ch. 2 to 5. Djose Temple: Ch. 3 to 5 (S stops in Ch. 5 once you enter the Farplane). Bevelle: Ch. 2 to 5 (S stops in Ch. 5 once you start the Via Infinito).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_tindalos",
            title = "Tindalos",
            location = "Besaid Island, Djose Temple",
            detail = "Trap Pod S, or SP set to Lupine. Besaid Island: Ch. 5. Djose Temple: Ch. 5 (after you enter the Farplane).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_tonberry",
            title = "Tonberry",
            location = "Luca, Mushroom Rock Road",
            detail = "Trap Pod S. Any chapter.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_varan",
            title = "Varan",
            location = "Moonflow, Calm Lands",
            detail = "Trap Pod S, or SP set to Imp/Revenant. Moonflow: Ch. 3 to 5. Calm Lands: Ch. 3 to 5 (S stops in Ch. 5 once the Ruin Depths open).",
            section = "Small fiends"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "creature_vertigo",
            title = "Vertigo",
            location = "Luca, Macalania Woods, Bevelle",
            detail = "Trap Pod S, or SP set to Evil Eye. Luca: Ch. 2 to 5. Macalania Woods: Ch. 3 to 5. Bevelle: Ch. 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_vespa",
            title = "Vespa",
            location = "Calm Lands, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Wasp. Calm Lands: Ch. 2 to 5 (S stops in Ch. 5 once the Ruin Depths open). Mt. Gagazet: Ch. 3 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_viper_sniper",
            title = "Viper Sniper",
            location = "Guadosalam",
            detail = "Trap Pod S, or SP set to Bandoleer. Ch. 2 to 5.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_white_elemental",
            title = "White Elemental",
            location = "Luca, Zanarkand Ruins",
            detail = "Trap Pod S, or SP set to Elemental. Luca: any chapter. Zanarkand Ruins: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_white_fang",
            title = "White Fang",
            location = "Luca, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Lupine. Luca: any chapter. Mt. Gagazet: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_wild_wolf",
            title = "Wild Wolf",
            location = "Luca, Mi'ihen Highroad, Calm Lands",
            detail = "Trap Pod S, or SP set to Lupine. Luca: any chapter. Mi'ihen Highroad: Ch. 1, 2. Calm Lands: Ch. 1 to 4 (SP only in Ch. 1, 2).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_yellow_elemental",
            title = "Yellow Elemental",
            location = "Luca, Mt. Gagazet",
            detail = "Trap Pod S, or SP set to Elemental. Luca: any chapter. Mt. Gagazet: Ch. 1, 2.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_zurvan",
            title = "Zurvan",
            location = "Calm Lands",
            detail = "Trap Pod S, or SP set to Imp/Revenant. Ch. 3 to 5 (S stops in Ch. 5 once the Ruin Depths open).",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_aeshma",
            title = "Aeshma",
            location = "From Aka Manah",
            detail = "Can't be trapped. Finish Aka Manah's tale and release it, and it turns into this one.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_aka_manah",
            title = "Aka Manah",
            location = "From Daeva",
            detail = "Can't be trapped. Finish Daeva's tale and release it, and it turns into this one.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_amorphous_gel",
            title = "Amorphous Gel",
            location = "Luca, Macalania Woods, Calm Lands",
            detail = "Trap Pod M. Any chapter.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_assault_machina",
            title = "Assault Machina",
            location = "Thunder Plains",
            detail = "Trap Pod M, or SP set to Machina. Ch. 5 (after the New Cave is cleared).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_balivarha",
            title = "Balivarha",
            location = "Moonflow, Thunder Plains, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Ruminant. Moonflow, Mt. Gagazet: Ch. 3 to 5 (after you release Spine Drake). Thunder Plains: Ch. 3 to 5 (after you release Spine Drake; M stops in Ch. 5 once the New Cave opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_barong",
            title = "Barong",
            location = "Luca, Bevelle",
            detail = "Trap Pod M, or SP set to Blade. Luca: Ch. 2 to 5. Bevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_big_bully_cap",
            title = "Big Bully Cap",
            location = "Bikanel Desert",
            detail = "Trap Pod M, or SP set to Fungus. Ch. 5 (after Cactuar Hollow opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_black_elemental",
            title = "Black Elemental",
            location = "Bevelle",
            detail = "Trap Pod M, or SP set to Elemental. Ch. 5 (after you pass Cloister 40 of the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_bolt_drake",
            title = "Bolt Drake",
            location = "Luca, Thunder Plains, Bikanel Desert",
            detail = "Trap Pod M, or SP set to Drake. Luca: any chapter. Thunder Plains: Ch. 2 to 5 (M stops in Ch. 5 once the New Cave opens). Bikanel Desert: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_bomb",
            title = "Bomb",
            location = "Luca, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Bomb. Luca: any chapter. Mt. Gagazet: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_cephalotus",
            title = "Cephalotus",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "Trap Pod M, or SP set to Plant. Besaid Island, Luca: Ch. 3 to 5. Mi'ihen Highroad: Ch. 3 to 5 (M stops in Ch. 5 once the Fiend Colony opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_coeurl",
            title = "Coeurl",
            location = "Besaid Island, Luca, Calm Lands",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl. Besaid Island: Ch. 1 to 4. Luca: any chapter. Calm Lands: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_critical_bug",
            title = "Critical Bug",
            location = "Bevelle",
            detail = "Trap Pod M. Ch. 5 (after you start the Via Infinito). Holds an aeon fragment.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_daeva",
            title = "Daeva",
            location = "Kilika Island, Luca",
            detail = "Trap Pod M. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_deep_haizhe",
            title = "Deep Haizhe",
            location = "Luca, Macalania Woods",
            detail = "Trap Pod M. Any chapter (after you release Haizhe).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_detonator",
            title = "Detonator",
            location = "Luca, Bevelle",
            detail = "Trap Pod M, or SP set to Bomb. Luca: Ch. 2 to 5. Bevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_dinictus",
            title = "Dinictus",
            location = "Luca, Macalania Woods",
            detail = "Trap Pod M, or SP set to Sahagin/Dinofish. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_dolmen",
            title = "Dolmen",
            location = "Kilika Island, Djose Temple",
            detail = "Trap Pod M. Kilika Island: Ch. 5 (after you release Tomb). Djose Temple: Ch. 5 (after you release Tomb; gone once you enter the Farplane).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_elder_drake",
            title = "Elder Drake",
            location = "Bevelle",
            detail = "Trap Pod M, or SP set to Drake. Ch. 5 (M after you start the Via Infinito; SP after you pass Cloister 1 of the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_flan_rojo",
            title = "Flan Rojo",
            location = "Besaid Island, Luca",
            detail = "Trap Pod M, or SP set to Flan. Besaid Island: Ch. 3, 4. Luca: Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gigas",
            title = "Gigas",
            location = "Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Ogre/Iron Giant. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_greater_drake",
            title = "Greater Drake",
            location = "Luca, Djose Temple, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Drake. Luca, Mt. Gagazet: Ch. 3 to 5. Djose Temple: Ch. 3 to 5 (M stops in Ch. 5 once you enter the Farplane).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_guard_machina",
            title = "Guard Machina",
            location = "Luca, Bikanel Desert",
            detail = "Trap Pod M, or SP set to Machina. Luca: Ch. 2 to 5. Bikanel Desert: Ch. 2 to 5 (M stops in Ch. 5 once Cactuar Hollow opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gucumatz",
            title = "Gucumatz",
            location = "Mushroom Rock Road, Thunder Plains, Bikanel Desert, Zanarkand Ruins",
            detail = "Trap Pod M, or SP set to Basilisk. Mushroom Rock Road, Zanarkand Ruins: Ch. 3 to 5. Thunder Plains: Ch. 3 to 5 (M stops in Ch. 5 once the New Cave opens). Bikanel Desert: Ch. 3 to 5 (M stops in Ch. 5 once Cactuar Hollow opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gug",
            title = "Gug",
            location = "Djose Temple",
            detail = "Trap Pod M, or SP set to Ogre/Iron Giant. Ch. 5 (after you enter the Farplane).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_haunt",
            title = "Haunt",
            location = "Kilika Island, Luca, Djose Temple",
            detail = "Trap Pod M, or SP set to Imp/Revenant. Kilika Island, Djose Temple: Ch. 3, 4. Luca: Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_hrimthurs",
            title = "Hrimthurs",
            location = "Luca, Bikanel Desert",
            detail = "Trap Pod M, or SP set to Ogre/Iron Giant. Luca: any chapter. Bikanel Desert: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_insect_matriarch",
            title = "Insect Matriarch",
            location = "Bevelle",
            detail = "Trap Pod M. Ch. 5 (after you start the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_iron_giant",
            title = "Iron Giant",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "Trap Pod M, or SP set to Ogre/Iron Giant. Besaid Island, Mi'ihen Highroad: Ch. 1, 2. Luca: any chapter.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_jahi",
            title = "Jahi",
            location = "From Aeshma",
            detail = "Can't be trapped. Finish Aeshma's tale and release it, and it turns into this one.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_killer_machina",
            title = "Killer Machina",
            location = "Thunder Plains",
            detail = "Trap Pod M, or SP set to Machina. Ch. 5 (after the New Cave is cleared).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_king_vermin",
            title = "King VERMIN!",
            location = "Mi'ihen Highroad",
            detail = "Trap Pod M. Ch. 3 to 5 (after the Fiend Colony opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_kukulcan",
            title = "Kukulcan",
            location = "Bevelle",
            detail = "Trap Pod M, or SP set to Basilisk. Ch. 2.",
            caution = Caution.Missable,
            section = "Medium fiends",
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "creature_lesser_drake",
            title = "Lesser Drake",
            location = "Luca, Thunder Plains, Bikanel Desert",
            detail = "Trap Pod M, or SP set to Drake. Luca: any chapter. Thunder Plains: Ch. 1, 2. Bikanel Desert: Ch. 2 to 5 (M stops in Ch. 5 once Cactuar Hollow opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_leucophylla",
            title = "Leucophylla",
            location = "Calm Lands",
            detail = "Trap Pod M, or SP set to Plant. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_lich",
            title = "Lich",
            location = "Djose Temple",
            detail = "Trap Pod M, or SP set to Imp/Revenant. Ch. 5 (gone once you enter the Farplane).",
            caution = Caution.Missable,
            section = "Medium fiends",
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "creature_mega_tonberry",
            title = "Mega Tonberry",
            location = "Bevelle",
            detail = "Trap Pod M. Ch. 5 (after you start the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_monolith",
            title = "Monolith",
            location = "Djose Temple",
            detail = "Trap Pod M. Ch. 5 (after you release Dolmen; after you enter the Farplane).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_nashorn",
            title = "Nashorn",
            location = "Luca, Calm Lands, Zanarkand Ruins",
            detail = "Trap Pod M, or SP set to Ruminant. Luca, Zanarkand Ruins: any chapter. Calm Lands: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_protean_gel",
            title = "Protean Gel",
            location = "Luca, Macalania Woods, Calm Lands",
            detail = "Trap Pod M. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_protochimera",
            title = "Protochimera",
            location = "Kilika Island, Luca, Moonflow, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl. Kilika Island, Mt. Gagazet: Ch. 1, 2. Luca, Moonflow: any chapter.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_purpurea",
            title = "Purpurea",
            location = "Besaid Island, Luca, Mi'ihen Highroad",
            detail = "Trap Pod M, or SP set to Plant. Besaid Island, Mi'ihen Highroad: Ch. 1, 2. Luca: any chapter.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_quadricorn",
            title = "Quadricorn",
            location = "Luca, Mi'ihen Highroad, Moonflow",
            detail = "Trap Pod M, or SP set to Ruminant. Luca: any chapter. Mi'ihen Highroad, Moonflow: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_queen_coeurl",
            title = "Queen Coeurl",
            location = "Kilika Island, Luca",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl. Kilika Island: Ch. 3 to 5 (M only in Ch. 3, 4). Luca: Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_rhyos",
            title = "Rhyos",
            location = "Luca, Thunder Plains, Macalania Woods, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl. Luca, Mt. Gagazet: Ch. 3 to 5. Thunder Plains: Ch. 5 (after the New Cave is cleared). Macalania Woods: Ch. 3 to 5 (M only in Ch. 3, 4).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_scout_machina",
            title = "Scout Machina",
            location = "Mi'ihen Highroad",
            detail = "Trap Pod M, or SP set to Machina. Ch. 3 to 5 (M stops in Ch. 5 once the Fiend Colony opens).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_spine_drake",
            title = "Spine Drake",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Drake. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_takouba",
            title = "Takouba",
            location = "Luca, Moonflow, Mt. Gagazet",
            detail = "Trap Pod M, or SP set to Blade. Luca: any chapter. Moonflow, Mt. Gagazet: Ch. 1, 2.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_tentacles",
            title = "Tentacles",
            location = "Luca, Macalania Woods",
            detail = "Trap Pod M. Ch. 3 to 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_tomb",
            title = "Tomb",
            location = "Luca, Djose Temple",
            detail = "Trap Pod M. Ch. 3 to 5 (after you release Jahi).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_volcano",
            title = "Volcano",
            location = "Besaid Island",
            detail = "Trap Pod M, or SP set to Bomb. Ch. 5.",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_xiphactinus",
            title = "Xiphactinus",
            location = "Luca, Moonflow",
            detail = "Trap Pod M, or SP set to Sahagin/Dinofish. Luca: any chapter. Moonflow: Ch. 1, 2.",
            section = "Medium fiends"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "creature_yac_13",
            title = "YAC-13",
            location = "Bevelle",
            detail = "Trap Pod M, or SP set to Defender/Mech. Ch. 2.",
            caution = Caution.Missable,
            section = "Medium fiends",
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "creature_yac_62",
            title = "YAC-62",
            location = "Luca, Bevelle",
            detail = "Trap Pod M, or SP set to Defender/Mech. Luca: Ch. 2 to 5. Bevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_yau_28",
            title = "YAU-28",
            location = "Bevelle",
            detail = "Trap Pod M, or SP set to Defender/Mech. Ch. 2.",
            caution = Caution.Missable,
            section = "Medium fiends",
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "creature_yau_71",
            title = "YAU-71",
            location = "Kilika Island, Luca, Bevelle",
            detail = "Trap Pod M, or SP set to Defender/Mech. Kilika Island: Ch. 5. Luca: Ch. 2 to 5. Bevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_ysls_99",
            title = "YSLS-99",
            location = "Bevelle",
            detail = "Trap Pod M, or SP set to Defender/Mech. Ch. 2.",
            caution = Caution.Missable,
            section = "Medium fiends",
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "creature_ysls_zero",
            title = "YSLS-Zero",
            location = "Luca, Zanarkand Ruins",
            detail = "Trap Pod M, or SP set to Defender/Mech. Any chapter (after you release Killer Hound).",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_adamantoise",
            title = "Adamantoise",
            location = "Luca, Calm Lands",
            detail = "Trap Pod L. Luca: Ch. 5. Calm Lands: any chapter (gone once the Ruin Depths open).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_adamantortoise",
            title = "Adamantortoise",
            location = "Besaid Island",
            detail = "Trap Pod L. Ch. 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_anything_eater",
            title = "Anything Eater",
            location = "Calm Lands",
            detail = "Trap Pod L. Ch. 2 to 5 (after the Ruin Depths open).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_aranea",
            title = "Aranea",
            location = "Bevelle",
            detail = "Trap Pod L. Ch. 5 (after you pass Cloister 20 of the Via Infinito). Holds an aeon fragment.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_azi_dahaka",
            title = "Azi Dahaka",
            location = "Bevelle",
            detail = "Trap Pod L. Ch. 5. Holds an aeon fragment.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_behemoth",
            title = "Behemoth",
            location = "Luca, Zanarkand Ruins",
            detail = "Trap Pod L. Luca: Ch. 5. Zanarkand Ruins: Ch. 1, 2.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_boris",
            title = "Boris",
            location = "Luca, Mt. Gagazet",
            detail = "Trap Pod L. Luca: Ch. 5. Mt. Gagazet: any chapter.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_chac",
            title = "Chac",
            location = "Bevelle",
            detail = "Trap Pod L, or SP set to Basilisk. Ch. 5 (SP after you clear the Via Infinito; L after you pass Cloister 80 of the Via Infinito).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_chocobo_eater",
            title = "Chocobo Eater",
            location = "Luca, Mi'ihen Highroad",
            detail = "Trap Pod L. Luca: Ch. 5. Mi'ihen Highroad: Ch. 2 to 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_claret_dragon",
            title = "Claret Dragon",
            location = "Djose Temple",
            detail = "Trap Pod L. Ch. 5 (after you enter the Farplane).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_concherer",
            title = "Concherer",
            location = "Bevelle",
            detail = "Trap Pod L. Ch. 5 (after you pass Cloister 60 of the Via Infinito).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_drowsy_ochu",
            title = "Drowsy Ochu",
            location = "Mushroom Rock Road",
            detail = "Trap Pod L. Ch. 2 to 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_elder_zurvan",
            title = "Elder Zurvan",
            location = "Bikanel Desert",
            detail = "Trap Pod L, or SP set to Imp/Revenant. Ch. 5 (after Cactuar Hollow opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_flailing_ochu",
            title = "Flailing Ochu",
            location = "Zanarkand Ruins",
            detail = "Trap Pod L. Ch. 3 to 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_flame_dragon",
            title = "Flame Dragon",
            location = "Besaid Island, Luca",
            detail = "Trap Pod L. Besaid Island: Ch. 1 to 4. Luca: Ch. 5. Holds an aeon fragment.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_flan_azabache",
            title = "Flan Azabache",
            location = "Calm Lands",
            detail = "Trap Pod L, or SP set to Flan. Ch. 2 to 5 (after the Ruin Depths open; SP only in Ch. 3 to 5).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_great_malboro",
            title = "Great Malboro",
            location = "Besaid Island",
            detail = "Trap Pod L. Ch. 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_guardian_beast",
            title = "Guardian Beast",
            location = "Luca, Zanarkand Ruins",
            detail = "Trap Pod L. Luca: Ch. 5. Zanarkand Ruins: Ch. 2 to 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_heavy_sallet",
            title = "Heavy Sallet",
            location = "Bikanel Desert",
            detail = "Trap Pod L, or SP set to Helm. Ch. 5 (after Cactuar Hollow opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_humbaba",
            title = "Humbaba",
            location = "Thunder Plains",
            detail = "Trap Pod L. Ch. 5 (after the New Cave is cleared).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_ironside",
            title = "Ironside",
            location = "Kilika Island, Zanarkand Ruins",
            detail = "Trap Pod L. Ch. 3 to 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_jumbo_cactuar",
            title = "Jumbo Cactuar",
            location = "Bikanel Desert",
            detail = "Trap Pod L. Ch. 5 (after Cactuar Hollow opens). Holds an aeon fragment.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_king_takouba",
            title = "King Takouba",
            location = "Bikanel Desert",
            detail = "Trap Pod L, or SP set to Blade. Ch. 5 (after Cactuar Hollow opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_machina_panzer",
            title = "Machina Panzer",
            location = "Luca, Thunder Plains",
            detail = "Trap Pod L. Luca: Ch. 5 (after you release YSLS-Zero). Thunder Plains: any chapter (after you release YSLS-Zero).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_machina_striker",
            title = "Machina Striker",
            location = "Thunder Plains",
            detail = "Trap Pod L. Ch. 5 (after the New Cave is cleared). Holds an aeon fragment.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_malboro",
            title = "Malboro",
            location = "Besaid Island, Luca, Thunder Plains",
            detail = "Trap Pod L. Besaid Island: Ch. 3, 4. Luca: Ch. 5. Thunder Plains: Ch. 3 to 5 (gone in Ch. 5 once the New Cave opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_ochu",
            title = "Ochu",
            location = "Luca, Thunder Plains",
            detail = "Trap Pod L. Luca: Ch. 5. Thunder Plains: Ch. 1, 2.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_paragon",
            title = "Paragon",
            location = "Bevelle",
            detail = "Trap Pod L. Ch. 5 (after you clear the Via Infinito).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_pop_fry",
            title = "Pop Fry",
            location = "Bikanel Desert",
            detail = "Trap Pod L. Ch. 3 to 5 (gone in Ch. 5 once Cactuar Hollow opens).",
            caution = Caution.Missable,
            section = "Large fiends",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "creature_rukh",
            title = "Rukh",
            location = "Djose Temple, Mt. Gagazet",
            detail = "Trap Pod L. Djose Temple: Ch. 3 to 5 (gone in Ch. 5 once you enter the Farplane). Mt. Gagazet: Ch. 2 to 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin_chief",
            title = "Sahagin Chief",
            location = "Bikanel Desert",
            detail = "Trap Pod L, or SP set to Sahagin/Dinofish. Ch. 5 (after Cactuar Hollow opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_shantak",
            title = "Shantak",
            location = "Luca, Mi'ihen Highroad",
            detail = "Trap Pod L. Luca: Ch. 5. Mi'ihen Highroad: Ch. 1, 2.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_shell_shocker",
            title = "Shell Shocker",
            location = "Moonflow",
            detail = "Trap Pod L. Any chapter.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_stalwart",
            title = "Stalwart",
            location = "Kilika Island, Luca, Thunder Plains",
            detail = "Trap Pod L. Kilika Island, Thunder Plains: Ch. 1, 2. Luca: Ch. 5.",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_wasp_queen",
            title = "Wasp Queen",
            location = "Bikanel Desert",
            detail = "Trap Pod L, or SP set to Wasp. Ch. 5 (after Cactuar Hollow opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_zalamander",
            title = "Zalamander",
            location = "Thunder Plains",
            detail = "Trap Pod L. Ch. 5 (gone once the New Cave opens).",
            caution = Caution.Missable,
            section = "Large fiends",
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "creature_zu",
            title = "Zu",
            location = "Luca, Mi'ihen Highroad, Bikanel Desert",
            detail = "Trap Pod L. Luca: Ch. 5. Mi'ihen Highroad: Ch. 3 to 5. Bikanel Desert: any chapter (gone in Ch. 5 once Cactuar Hollow opens).",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_baralai",
            title = "Baralai",
            location = "Bevelle",
            detail = "Trap Pod SP set to Humanoid. Ch. 5 (after you clear the Den of Woe).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_buddy",
            title = "Buddy",
            location = "Besaid Island, Kilika Island, Djose Temple, Mt. Gagazet",
            detail = "Trap Pod SP set to Humanoid. Besaid Island, Kilika Island, Djose Temple: Ch. 3. Mt. Gagazet: Ch. 4, 5.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_elma",
            title = "Elma",
            location = "Mushroom Rock Road",
            detail = "Trap Pod SP set to Humanoid. Ch. 2 to 5 (Youth League path only; gone in Ch. 5 once you clear the Den of Woe).",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = "People",
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "creature_garik_ronso",
            title = "Garik Ronso",
            location = "Mt. Gagazet",
            detail = "Trap Pod SP set to Humanoid. Ch. 4, 5.",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_gippal",
            title = "Gippal",
            location = "Djose Temple",
            detail = "Trap Pod SP set to Humanoid. Ch. 5 (after you clear the Den of Woe).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_kimahri",
            title = "Kimahri",
            location = "Mt. Gagazet",
            detail = "Trap Pod SP set to Humanoid. Any chapter (New Game Plus only).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_leblanc",
            title = "Leblanc",
            location = "Guadosalam",
            detail = "Trap Pod SP set to Humanoid. Any chapter (New Game Plus only).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_logos",
            title = "Logos",
            location = "Guadosalam",
            detail = "Trap Pod SP set to Humanoid. Any chapter (New Game Plus only).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_lucil",
            title = "Lucil",
            location = "Mushroom Rock Road",
            detail = "Trap Pod SP set to Humanoid. Ch. 5 (Youth League path only).",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = "People",
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "creature_lulu",
            title = "Lulu",
            location = "Besaid Island",
            detail = "Trap Pod SP set to Humanoid. Any chapter (New Game Plus only).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_nooj",
            title = "Nooj",
            location = "Mushroom Rock Road",
            detail = "Trap Pod SP set to Humanoid. Ch. 5 (after you clear the Den of Woe).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_ormi",
            title = "Ormi",
            location = "Guadosalam",
            detail = "Trap Pod SP set to Humanoid. Any chapter (New Game Plus only).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_trema",
            title = "Trema",
            location = "Bevelle",
            detail = "Trap Pod SP set to Humanoid. Ch. 5 (after you clear the Via Infinito).",
            section = "People"
        ),
        ReferenceItem(
            id = "creature_yaibal",
            title = "Yaibal",
            location = "Mushroom Rock Road",
            detail = "Trap Pod SP set to Humanoid. Any chapter (gone in Ch. 5 once you clear the Den of Woe; Youth League path only in Ch. 2 to 4).",
            caution = Caution.Missable,
            section = "People",
            storyStage = StoryStage.CH5_MUSHROOM
        )
    )
}
