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
            location = "",
            detail = "Trap Pod S, or SP set to Reptile.\nLuca: any chapter\nDjose Temple: any chapter (S stops in Ch. 5 once you enter the Farplane)\nMoonflow: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_ahriman",
            title = "Ahriman",
            location = "",
            detail = "Trap Pod S, or SP set to Evil Eye.\nLuca: any chapter\nCalm Lands: Ch. 1\nMt. Gagazet: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_anole",
            title = "Anole",
            location = "",
            detail = "Trap Pod S, or SP set to Reptile.\nLuca: any chapter\nThunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens)\nZanarkand Ruins: any chapter",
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
            location = "",
            detail = "Trap Pod S, or SP set to Imp/Revenant.\nBesaid Island: Ch. 5\nDjose Temple: Ch. 5 (after you enter the Farplane)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_archaeothyris",
            title = "Archaeothyris",
            location = "",
            detail = "Trap Pod S, or SP set to Reptile.\nMushroom Rock Road: Ch. 3 to 5\nDjose Temple: Ch. 3 to 5 (S stops in Ch. 5 once you enter the Farplane)\nMoonflow: Ch. 3 to 5",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_armet",
            title = "Armet",
            location = "",
            detail = "Trap Pod S, or SP set to Helm.\nLuca: Ch. 2 to 5\nThunder Plains: Ch. 2 to 5 (S stops in Ch. 5 once the New Cave opens)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_assassin_bee",
            title = "Assassin Bee",
            location = "",
            detail = "Trap Pod S, or SP set to Wasp.\nKilika Island: Ch. 3 to 5\nDjose Temple: Ch. 3 to 5 (S stops in Ch. 5 once you enter the Farplane)\nThunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_barbuta",
            title = "Barbuta",
            location = "",
            detail = "Trap Pod S, or SP set to Helm.\nBesaid Island: Ch. 3, 4\nLuca: Ch. 3 to 5\nMi'ihen Highroad: Ch. 3 to 5 (S stops in Ch. 5 once the Fiend Colony opens)\nMoonflow: Ch. 3 to 5\nThunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens)\nMacalania Woods: Ch. 3 to 5",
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
            location = "",
            detail = "Trap Pod S, or SP set to Helm.\nLuca: any chapter\nThunder Plains: Ch. 1, 2\nMt. Gagazet: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_blue_elemental",
            title = "Blue Elemental",
            location = "",
            detail = "Trap Pod S, or SP set to Elemental.\nThunder Plains: Ch. 3 to 5 (S stops in Ch. 5 once the New Cave opens)\nMacalania Woods: Ch. 3 to 5",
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
            location = "",
            detail = "Trap Pod S.\nLuca: any chapter\nMi'ihen Highroad: any chapter (gone in Ch. 5 once the Fiend Colony opens)\nCalm Lands: any chapter (gone in Ch. 5 once the Ruin Depths open)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_coyote",
            title = "Coyote",
            location = "",
            detail = "Trap Pod S, or SP set to Lupine.\nBesaid Island: Ch. 1 to 4 (SP only in Ch. 1, 2)\nLuca: any chapter\nMushroom Rock Road: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod S, or SP set to Elemental.\nBesaid Island: Ch. 5\nDjose Temple: Ch. 5 (after you enter the Farplane)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_death_dauber",
            title = "Death Dauber",
            location = "",
            detail = "Trap Pod S, or SP set to Wasp.\nKilika Island: Ch. 1, 2\nLuca: any chapter\nDjose Temple: Ch. 1, 2\nCalm Lands: Ch. 2 to 4",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_divebeak",
            title = "Divebeak",
            location = "",
            detail = "Trap Pod S, or SP set to Bird.\nLuca: any chapter\nMi'ihen Highroad: Ch. 1\nCalm Lands: Ch. 1",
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
            location = "",
            detail = "Trap Pod S, or SP set to Bandoleer.\nLuca: any chapter\nGuadosalam: any chapter (SP only in Ch. 1)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_amarillo",
            title = "Flan Amarillo",
            location = "",
            detail = "Trap Pod S, or SP set to Flan.\nLuca: Ch. 2 to 5\nBevelle: Ch. 2 to 5 (S stops in Ch. 5 once you start the Via Infinito)\nMt. Gagazet: Ch. 3 to 5",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_azul",
            title = "Flan Azul",
            location = "",
            detail = "Trap Pod S, or SP set to Flan.\nBesaid Island: Ch. 1 to 4\nLuca: any chapter\nMoonflow: Ch. 1",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_blanco",
            title = "Flan Blanco",
            location = "",
            detail = "Trap Pod S, or SP set to Flan.\nLuca: Ch. 2 to 5\nMoonflow: Ch. 2 to 5\nMacalania Woods: Ch. 3 to 5\nBevelle: Ch. 2 to 5 (S stops in Ch. 5 once you start the Via Infinito)\nCalm Lands: Ch. 2 to 5 (S stops in Ch. 5 once the Ruin Depths open; SP only in Ch. 3 to 5, until the Ruin Depths open)\nHolds an aeon fragment.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_flan_palido",
            title = "Flan Palido",
            location = "",
            detail = "Trap Pod S, or SP set to Flan.\nLuca: any chapter\nMi'ihen Highroad: Ch. 1, 2\nMt. Gagazet: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_fly_eye",
            title = "Fly Eye",
            location = "",
            detail = "Trap Pod S, or SP set to Evil Eye.\nLuca: any chapter\nMi'ihen Highroad: Ch. 1, 2\nBikanel Desert: Ch. 1",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_gecko",
            title = "Gecko",
            location = "",
            detail = "Trap Pod S, or SP set to Reptile.\nLuca: any chapter\nZanarkand Ruins: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_gold_elemental",
            title = "Gold Elemental",
            location = "",
            detail = "Trap Pod S, or SP set to Elemental.\nLuca: any chapter\nDjose Temple: Ch. 1, 2\nThunder Plains: Ch. 1, 2\nMacalania Woods: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_goon",
            title = "Goon",
            location = "",
            detail = "Trap Pod S, or SP set to Humanoid.\nLuca: any chapter\nGuadosalam: Ch. 1, 2 (SP only in Ch. 1)",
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
            location = "",
            detail = "Trap Pod S.\nLuca: any chapter\nMacalania Woods: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod S, or SP set to Lupine.\nLuca: any chapter\nBikanel Desert: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod S, or SP set to Machina.\nLuca: Ch. 2 to 5\nBikanel Desert: Ch. 2 to 5 (S stops in Ch. 5 once Cactuar Hollow opens)",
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
            location = "",
            detail = "Trap Pod S, or SP set to Machina.\nLuca: Ch. 3 to 5\nMi'ihen Highroad: Ch. 3 to 5 (S only in Ch. 3, 4)",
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
            location = "",
            detail = "Trap Pod S, or SP set to Fungus.\nLuca: Ch. 3 to 5\nMi'ihen Highroad: Ch. 3 to 5 (S stops in Ch. 5 once the Fiend Colony opens)\nZanarkand Ruins: Ch. 3 to 5\nHolds an aeon fragment.",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_peregrine",
            title = "Peregrine",
            location = "",
            detail = "Trap Pod S, or SP set to Bird.\nLuca: Ch. 2 to 5\nMi'ihen Highroad: Ch. 2 to 5 (S stops in Ch. 5 once the Fiend Colony opens)\nCalm Lands: Ch. 2 to 4 (SP only in Ch. 2)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_recoil",
            title = "Recoil",
            location = "",
            detail = "Trap Pod S, or SP set to Bandoleer.\nLuca: any chapter\nGuadosalam: any chapter (SP only in Ch. 1)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_red_elemental",
            title = "Red Elemental",
            location = "",
            detail = "Trap Pod S, or SP set to Elemental.\nKilika Island: any chapter\nLuca: any chapter\nMushroom Rock Road: Ch. 1, 2\nThunder Plains: Ch. 2\nMacalania Woods: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_sahagin",
            title = "Sahagin",
            location = "",
            detail = "Trap Pod S, or SP set to Sahagin/Dinofish.\nBesaid Island: Ch. 1 to 4\nLuca: any chapter",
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
            location = "",
            detail = "Trap Pod S, or SP set to Helm.\nBesaid Island: Ch. 1, 2\nLuca: any chapter\nDjose Temple: Ch. 1, 2\nMacalania Woods: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_she_goon",
            title = "She-Goon",
            location = "",
            detail = "Trap Pod S, or SP set to Humanoid.\nLuca: any chapter\nGuadosalam: Ch. 1, 2 (SP only in Ch. 1)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_skink",
            title = "Skink",
            location = "",
            detail = "Trap Pod S, or SP set to Reptile.\nLuca: Ch. 2 to 5\nDjose Temple: Ch. 3 to 5 (S stops in Ch. 5 once you enter the Farplane)\nBevelle: Ch. 2 to 5 (S stops in Ch. 5 once you start the Via Infinito)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_tindalos",
            title = "Tindalos",
            location = "",
            detail = "Trap Pod S, or SP set to Lupine.\nBesaid Island: Ch. 5\nDjose Temple: Ch. 5 (after you enter the Farplane)",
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
            location = "",
            detail = "Trap Pod S, or SP set to Imp/Revenant.\nMoonflow: Ch. 3 to 5\nCalm Lands: Ch. 3 to 5 (S stops in Ch. 5 once the Ruin Depths open)",
            section = "Small fiends"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "creature_vertigo",
            title = "Vertigo",
            location = "",
            detail = "Trap Pod S, or SP set to Evil Eye.\nLuca: Ch. 2 to 5\nMacalania Woods: Ch. 3 to 5\nBevelle: Ch. 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_vespa",
            title = "Vespa",
            location = "",
            detail = "Trap Pod S, or SP set to Wasp.\nCalm Lands: Ch. 2 to 5 (S stops in Ch. 5 once the Ruin Depths open)\nMt. Gagazet: Ch. 3 to 5",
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
            location = "",
            detail = "Trap Pod S, or SP set to Elemental.\nLuca: any chapter\nZanarkand Ruins: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_white_fang",
            title = "White Fang",
            location = "",
            detail = "Trap Pod S, or SP set to Lupine.\nLuca: any chapter\nMt. Gagazet: Ch. 1, 2",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_wild_wolf",
            title = "Wild Wolf",
            location = "",
            detail = "Trap Pod S, or SP set to Lupine.\nLuca: any chapter\nMi'ihen Highroad: Ch. 1, 2\nCalm Lands: Ch. 1 to 4 (SP only in Ch. 1, 2)",
            section = "Small fiends"
        ),
        ReferenceItem(
            id = "creature_yellow_elemental",
            title = "Yellow Elemental",
            location = "",
            detail = "Trap Pod S, or SP set to Elemental.\nLuca: any chapter\nMt. Gagazet: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod M, or SP set to Ruminant.\nMoonflow: Ch. 3 to 5 (after you release Spine Drake)\nThunder Plains: Ch. 3 to 5 (after you release Spine Drake; M stops in Ch. 5 once the New Cave opens)\nMt. Gagazet: Ch. 3 to 5 (after you release Spine Drake)",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_barong",
            title = "Barong",
            location = "",
            detail = "Trap Pod M, or SP set to Blade.\nLuca: Ch. 2 to 5\nBevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito)",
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
            location = "",
            detail = "Trap Pod M, or SP set to Drake.\nLuca: any chapter\nThunder Plains: Ch. 2 to 5 (M stops in Ch. 5 once the New Cave opens)\nBikanel Desert: Ch. 1, 2",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_bomb",
            title = "Bomb",
            location = "",
            detail = "Trap Pod M, or SP set to Bomb.\nLuca: any chapter\nMt. Gagazet: Ch. 1, 2",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_cephalotus",
            title = "Cephalotus",
            location = "",
            detail = "Trap Pod M, or SP set to Plant.\nBesaid Island: Ch. 3 to 5\nLuca: Ch. 3 to 5\nMi'ihen Highroad: Ch. 3 to 5 (M stops in Ch. 5 once the Fiend Colony opens)",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_coeurl",
            title = "Coeurl",
            location = "",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl.\nBesaid Island: Ch. 1 to 4\nLuca: any chapter\nCalm Lands: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod M, or SP set to Bomb.\nLuca: Ch. 2 to 5\nBevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito)",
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
            location = "",
            detail = "Trap Pod M.\nKilika Island: Ch. 5 (after you release Tomb)\nDjose Temple: Ch. 5 (after you release Tomb; gone once you enter the Farplane)",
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
            location = "",
            detail = "Trap Pod M, or SP set to Flan.\nBesaid Island: Ch. 3, 4\nLuca: Ch. 3 to 5",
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
            location = "",
            detail = "Trap Pod M, or SP set to Drake.\nLuca: Ch. 3 to 5\nDjose Temple: Ch. 3 to 5 (M stops in Ch. 5 once you enter the Farplane)\nMt. Gagazet: Ch. 3 to 5",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_guard_machina",
            title = "Guard Machina",
            location = "",
            detail = "Trap Pod M, or SP set to Machina.\nLuca: Ch. 2 to 5\nBikanel Desert: Ch. 2 to 5 (M stops in Ch. 5 once Cactuar Hollow opens)",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_gucumatz",
            title = "Gucumatz",
            location = "",
            detail = "Trap Pod M, or SP set to Basilisk.\nMushroom Rock Road: Ch. 3 to 5\nThunder Plains: Ch. 3 to 5 (M stops in Ch. 5 once the New Cave opens)\nBikanel Desert: Ch. 3 to 5 (M stops in Ch. 5 once Cactuar Hollow opens)\nZanarkand Ruins: Ch. 3 to 5",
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
            location = "",
            detail = "Trap Pod M, or SP set to Imp/Revenant.\nKilika Island: Ch. 3, 4\nLuca: Ch. 3 to 5\nDjose Temple: Ch. 3, 4",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_hrimthurs",
            title = "Hrimthurs",
            location = "",
            detail = "Trap Pod M, or SP set to Ogre/Iron Giant.\nLuca: any chapter\nBikanel Desert: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod M, or SP set to Ogre/Iron Giant.\nBesaid Island: Ch. 1, 2\nLuca: any chapter\nMi'ihen Highroad: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod M, or SP set to Drake.\nLuca: any chapter\nThunder Plains: Ch. 1, 2\nBikanel Desert: Ch. 2 to 5 (M stops in Ch. 5 once Cactuar Hollow opens)",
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
            location = "",
            detail = "Trap Pod M, or SP set to Ruminant.\nLuca: any chapter\nCalm Lands: Ch. 1, 2\nZanarkand Ruins: any chapter",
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
            location = "",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl.\nKilika Island: Ch. 1, 2\nLuca: any chapter\nMoonflow: any chapter\nMt. Gagazet: Ch. 1, 2",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_purpurea",
            title = "Purpurea",
            location = "",
            detail = "Trap Pod M, or SP set to Plant.\nBesaid Island: Ch. 1, 2\nLuca: any chapter\nMi'ihen Highroad: Ch. 1, 2",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_quadricorn",
            title = "Quadricorn",
            location = "",
            detail = "Trap Pod M, or SP set to Ruminant.\nLuca: any chapter\nMi'ihen Highroad: Ch. 1, 2\nMoonflow: Ch. 1, 2",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_queen_coeurl",
            title = "Queen Coeurl",
            location = "",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl.\nKilika Island: Ch. 3 to 5 (M only in Ch. 3, 4)\nLuca: Ch. 3 to 5",
            section = "Medium fiends"
        ),
        ReferenceItem(
            id = "creature_rhyos",
            title = "Rhyos",
            location = "",
            detail = "Trap Pod M, or SP set to Chimera/Coeurl.\nLuca: Ch. 3 to 5\nThunder Plains: Ch. 5 (after the New Cave is cleared)\nMacalania Woods: Ch. 3 to 5 (M only in Ch. 3, 4)\nMt. Gagazet: Ch. 3 to 5",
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
            location = "",
            detail = "Trap Pod M, or SP set to Blade.\nLuca: any chapter\nMoonflow: Ch. 1, 2\nMt. Gagazet: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod M, or SP set to Sahagin/Dinofish.\nLuca: any chapter\nMoonflow: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod M, or SP set to Defender/Mech.\nLuca: Ch. 2 to 5\nBevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito)",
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
            location = "",
            detail = "Trap Pod M, or SP set to Defender/Mech.\nKilika Island: Ch. 5\nLuca: Ch. 2 to 5\nBevelle: Ch. 3 to 5 (M stops in Ch. 5 once you start the Via Infinito)",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nCalm Lands: any chapter (gone once the Ruin Depths open)",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nZanarkand Ruins: Ch. 1, 2",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_boris",
            title = "Boris",
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nMt. Gagazet: any chapter",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nMi'ihen Highroad: Ch. 2 to 5",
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
            location = "",
            detail = "Trap Pod L.\nBesaid Island: Ch. 1 to 4\nLuca: Ch. 5\nHolds an aeon fragment.",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nZanarkand Ruins: Ch. 2 to 5",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5 (after you release YSLS-Zero)\nThunder Plains: any chapter (after you release YSLS-Zero)",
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
            location = "",
            detail = "Trap Pod L.\nBesaid Island: Ch. 3, 4\nLuca: Ch. 5\nThunder Plains: Ch. 3 to 5 (gone in Ch. 5 once the New Cave opens)",
            section = "Large fiends"
        ),
        ReferenceItem(
            id = "creature_ochu",
            title = "Ochu",
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nThunder Plains: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod L.\nDjose Temple: Ch. 3 to 5 (gone in Ch. 5 once you enter the Farplane)\nMt. Gagazet: Ch. 2 to 5",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nMi'ihen Highroad: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod L.\nKilika Island: Ch. 1, 2\nLuca: Ch. 5\nThunder Plains: Ch. 1, 2",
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
            location = "",
            detail = "Trap Pod L.\nLuca: Ch. 5\nMi'ihen Highroad: Ch. 3 to 5\nBikanel Desert: any chapter (gone in Ch. 5 once Cactuar Hollow opens)",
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
            location = "",
            detail = "Trap Pod SP set to Humanoid.\nBesaid Island: Ch. 3\nKilika Island: Ch. 3\nDjose Temple: Ch. 3\nMt. Gagazet: Ch. 4, 5",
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
