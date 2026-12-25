package com.safemode.safekeepingforffx2.data.reference

/**
 * Every fiend with an oversoul entry in Shinra's Bestiary, grouped by the family whose kills count
 * together.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Bestiary {

    const val CATEGORY_ID = "bestiary"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Shinra's Bestiary",
        note = "Kill enough of one family and the next one you meet comes back oversouled. Running away still counts as seeing it, and an oversoul stays ready until you meet it. " +
            "A full bestiary gives The End garment grid and the Monster Master trophy. Finish what you can on the way down the Via Infinito.",
        collapsible = true,
        sectionNotes = mapOf(
            "Adamant" to "Oversoul after 9 kills",
            "Arachnid" to "Oversoul after 8 kills",
            "Armor" to "Oversoul after 18 kills",
            "Basilisk" to "Oversoul after 10 kills",
            "Behemoth" to "Oversoul after 20 kills",
            "Bird" to "Oversoul after 12 kills",
            "Blade" to "Oversoul after 14 kills",
            "Bomb" to "Oversoul after 14 kills",
            "Cactuar" to "Oversoul after 15 kills",
            "Cephalopod" to "Oversoul after 8 kills",
            "Chimera" to "Oversoul after 12 kills",
            "Coeurl" to "Oversoul after 14 kills",
            "Defender" to "Oversoul after 14 kills",
            "Dinofish" to "Oversoul after 16 kills",
            "Dragon" to "Oversoul after 6 kills",
            "Drake" to "Oversoul after 18 kills",
            "Eater" to "Oversoul after 6 kills",
            "Elemental" to "Oversoul after 16 kills",
            "Evil Eye" to "Oversoul after 10 kills",
            "Flan" to "Oversoul after 20 kills",
            "Fungus" to "Oversoul after 12 kills",
            "Gel" to "Oversoul after 22 kills",
            "Geo" to "Oversoul after 4 kills",
            "Haizhe" to "Oversoul after 14 kills",
            "Helm" to "Oversoul after 14 kills",
            "Hermit" to "Oversoul after 7 kills",
            "Iron Giant" to "Oversoul after 10 kills",
            "Lupine" to "Oversoul after 22 kills",
            "Malboro" to "Oversoul after 24 kills",
            "Ochu" to "Oversoul after 12 kills",
            "Ogre" to "Oversoul after 8 kills",
            "Plant" to "Oversoul after 12 kills",
            "Reptile" to "Oversoul after 18 kills",
            "Roc" to "Oversoul after 12 kills",
            "Ruminant" to "Oversoul after 12 kills",
            "Sacred Beast" to "Oversoul after 10 kills",
            "Sahagin" to "Oversoul after 12 kills",
            "Spirit Beast" to "Oversoul after 6 kills",
            "Tonberry" to "Oversoul after 16 kills",
            "Vermin" to "Oversoul after 12 kills",
            "Wasp" to "Oversoul after 18 kills",
            "Weapon" to "Oversoul after 10 kills",
            "Worm" to "Oversoul after 24 kills"
        ),
        items = part1() + part2() + part3()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_adamantoise",
            title = "Adamantoise",
            location = "",
            detail = "Calm Lands: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 33 to 35",
            section = "Adamant"
        ),
        ReferenceItem(
            id = "oversoul_adamantortoise",
            title = "Adamantortoise",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 70 to 74",
            section = "Adamant"
        ),
        ReferenceItem(
            id = "oversoul_boris",
            title = "Boris",
            location = "",
            detail = "Floating Ruins: Ch. 1, 3, 5\nVia Infinito: cloisters 4 to 6",
            section = "Arachnid"
        ),
        ReferenceItem(
            id = "oversoul_aranea",
            title = "Aranea",
            location = "Via Infinito",
            detail = "Cloisters 20 and 81 to 99.",
            section = "Arachnid"
        ),
        ReferenceItem(
            id = "oversoul_ironside",
            title = "Ironside",
            location = "",
            detail = "Kilika Island: Ch. 3, 5\nThunder Plains: Ch. 4, 5\nZanarkand Ruins: Ch. 3, 5\nVia Infinito: cloisters 30 to 32",
            section = "Armor"
        ),
        ReferenceItem(
            id = "oversoul_stalwart",
            title = "Stalwart",
            location = "",
            detail = "Kilika Island: Ch. 1\nThunder Plains: Ch. 1, 2\nVia Infinito: cloisters 4 to 6",
            section = "Armor"
        ),
        ReferenceItem(
            id = "oversoul_kukulcan",
            title = "Kukulcan",
            location = "",
            detail = "Bevelle: Ch. 2\nVia Infinito: cloisters 16 to 19",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_gucumatz",
            title = "Gucumatz",
            location = "",
            detail = "Mushroom Rock Road: Ch. 3\nThunder Plains: Ch. 3\nBikanel Desert: Ch. 3, 5\nCalm Lands: Ch. 5\nZanarkand Ruins: Ch. 3, 5\nVia Infinito: cloisters 33 to 35",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_chac",
            title = "Chac",
            location = "Via Infinito",
            detail = "Cloisters 80 to 84.",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_humbaba",
            title = "Humbaba",
            location = "",
            detail = "Thunder Plains: Ch. 5\nVia Infinito: cloisters 36 to 39",
            section = "Behemoth"
        ),
        ReferenceItem(
            id = "oversoul_behemoth",
            title = "Behemoth",
            location = "",
            detail = "Zanarkand Ruins: Ch. 1, 2\nVia Infinito: cloisters 7 to 9",
            section = "Behemoth"
        ),
        ReferenceItem(
            id = "oversoul_peregrine",
            title = "Peregrine",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 2, 3, 5\nCalm Lands: Ch. 2, 3, 5\nVia Infinito: cloisters 21 to 23",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_divebeak",
            title = "Divebeak",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nCalm Lands: Ch. 1, 2\nFloating Ruins: Ch. 1\nVia Infinito: cloisters 1 to 3",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_aquila",
            title = "Aquila",
            location = "",
            detail = "Bikanel Desert: Ch. 3, 5\nVia Infinito: cloisters 44 to 46",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_takouba",
            title = "Takouba",
            location = "",
            detail = "Moonflow: Ch. 1, 2\nBikanel Desert: Ch. 5\nMt. Gagazet: Ch. 1, 2\nVia Infinito: cloisters 7 to 9",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_king_takouba",
            title = "King Takouba",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 50 to 59",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_barong",
            title = "Barong",
            location = "",
            detail = "Bevelle: Ch. 3, 5\nVia Infinito: cloisters 47 to 49",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_detonator",
            title = "Detonator",
            location = "",
            detail = "Bevelle: Ch. 3, 5\nVia Infinito: cloisters 24 to 26",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_bomb",
            title = "Bomb",
            location = "",
            detail = "Floating Ruins: Ch. 1\nVia Infinito: cloisters 4 to 6",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_volcano",
            title = "Volcano",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 65 to 69",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_jumbo_cactuar",
            title = "Jumbo Cactuar",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 50 to 59, once you've fought it in the Cactuar Hollow",
            section = "Cactuar"
        ),
        ReferenceItem(
            id = "oversoul_cactuar",
            title = "Cactuar",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 47 to 59",
            section = "Cactuar"
        ),
        ReferenceItem(
            id = "oversoul_tentacles",
            title = "Tentacles",
            location = "",
            detail = "Macalania Woods: Ch. 3, 5\nVia Infinito: cloisters 36 to 39",
            section = "Cephalopod"
        ),
        ReferenceItem(
            id = "oversoul_rhyos",
            title = "Rhyos",
            location = "",
            detail = "Thunder Plains: Ch. 5\nLake Macalania: Ch. 3\nCalm Lands: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 41 to 43",
            section = "Chimera"
        ),
        ReferenceItem(
            id = "oversoul_protochimera",
            title = "Protochimera",
            location = "",
            detail = "Kilika Island: Ch. 1\nMoonflow: Ch. 1 to 3\nMt. Gagazet: Ch. 1, 2\nVia Infinito: cloisters 16 to 19",
            section = "Chimera"
        ),
        ReferenceItem(
            id = "oversoul_queen_coeurl",
            title = "Queen Coeurl",
            location = "",
            detail = "Besaid Island: Ch. 3, 5\nKilika Island: Ch. 3, 5\nMi'ihen Highroad: Ch. 3, 5\nChateau Leblanc: Ch. 3, 5\nCalm Lands: Ch. 2\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 27 to 29",
            section = "Coeurl"
        ),
        ReferenceItem(
            id = "oversoul_coeurl",
            title = "Coeurl",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nCalm Lands: Ch. 1, 2\nVia Infinito: cloisters 7 to 9",
            section = "Coeurl"
        ),
        ReferenceItem(
            id = "oversoul_ysls_zero",
            title = "YSLS-Zero",
            location = "",
            detail = "Kilika Island: Ch. 1\nBevelle: Ch. 2\nVia Infinito: cloisters 10 to 12",
            section = "Defender"
        ),
        ReferenceItem(
            id = "oversoul_ysls_99",
            title = "YSLS-99",
            location = "",
            detail = "Bevelle: Ch. 2\nVia Infinito: cloisters 21 to 23",
            section = "Defender"
        ),
        ReferenceItem(
            id = "oversoul_dinictus",
            title = "Dinictus",
            location = "",
            detail = "Macalania Woods: Ch. 3, 5\nCalm Lands: Ch. 5\nVia Infinito: cloisters 41 to 43",
            section = "Dinofish"
        ),
        ReferenceItem(
            id = "oversoul_xiphactinus",
            title = "Xiphactinus",
            location = "",
            detail = "Macalania Woods: Ch. 1, 2\nVia Infinito: cloisters 13 to 15",
            section = "Dinofish"
        ),
        ReferenceItem(
            id = "oversoul_zalamander",
            title = "Zalamander",
            location = "",
            detail = "Thunder Plains: Ch. 4\nVia Infinito: cloisters 41 to 43",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_flame_dragon",
            title = "Flame Dragon",
            location = "",
            detail = "Besaid Island: Ch. 1, 3, 5\nVia Infinito: cloisters 7 to 9",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_claret_dragon",
            title = "Claret Dragon",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 61 to 64",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_spine_drake",
            title = "Spine Drake",
            location = "",
            detail = "Besaid Island: Ch. 3, 5\nMushroom Rock Road: Ch. 3\nThunder Plains: Ch. 4, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 36 to 39",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_greater_drake",
            title = "Greater Drake",
            location = "",
            detail = "Mushroom Rock Road: Ch. 3, 5\nCalm Lands: Ch. 5\nMt. Gagazet: Ch. 3, 5\nVia Infinito: cloisters 47 to 49",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_lesser_drake",
            title = "Lesser Drake",
            location = "",
            detail = "Besaid Island: Ch. 2\nThunder Plains: Ch. 1, 2\nBikanel Desert: Ch. 2\nVia Infinito: cloisters 7 to 9",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_bolt_drake",
            title = "Bolt Drake",
            location = "",
            detail = "Thunder Plains: Ch. 2 to 5\nBikanel Desert: Ch. 1, 2, 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 24 to 26",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_elder_drake",
            title = "Elder Drake",
            location = "Via Infinito",
            detail = "Cloisters 1 to 60 as fiends you can see, 81 to 99 as random battles.",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_chocobo_eater",
            title = "Chocobo Eater",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 2\nVia Infinito: cloisters 16 to 19, once you've fought it on the Mi'ihen Highroad",
            section = "Eater"
        ),
        ReferenceItem(
            id = "oversoul_anything_eater",
            title = "Anything Eater",
            location = "",
            detail = "Calm Lands: Ch. 5\nVia Infinito: cloisters 75 to 79, once you've fought it in the Ruin Depths",
            section = "Eater"
        ),
        ReferenceItem(
            id = "oversoul_white_elemental",
            title = "White Elemental",
            location = "",
            detail = "Lake Macalania: Ch. 1, 2\nZanarkand Ruins: Ch. 1, 2\nVia Infinito: cloisters 7 to 9",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_gold_elemental",
            title = "Gold Elemental",
            location = "",
            detail = "Mushroom Rock Road: Ch. 1 to 3\nThunder Plains: Ch. 1, 2\nMacalania Woods: Ch. 1 to 3\nVia Infinito: cloisters 10 to 12",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_dark_elemental",
            title = "Dark Elemental",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 61 to 64",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_yellow_elemental",
            title = "Yellow Elemental",
            location = "",
            detail = "Floating Ruins: Ch. 1\nVia Infinito: cloisters 4 to 6",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_red_elemental",
            title = "Red Elemental",
            location = "",
            detail = "Kilika Island: Ch. 1\nMushroom Rock Road: Ch. 1, 2\nThunder Plains: Ch. 1, 2\nMacalania Woods: Ch. 1, 2\nLake Macalania: Ch. 1, 2\nVia Infinito: cloisters 4 to 6",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_blue_elemental",
            title = "Blue Elemental",
            location = "",
            detail = "Chateau Leblanc: Ch. 3, 5\nThunder Plains: Ch. 4, 5\nMacalania Woods: Ch. 3, 5\nLake Macalania: Ch. 3, 5\nCalm Lands: Ch. 2, 5\nVia Infinito: cloisters 32 to 35",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_black_elemental",
            title = "Black Elemental",
            location = "Via Infinito",
            detail = "Cloisters 40 and 81 to 99.",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_fly_eye",
            title = "Fly Eye",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nBikanel Desert: Ch. 1, 2\nMt. Gagazet: Ch. 1, 2\nFloating Ruins: Ch. 2\nVia Infinito: cloisters 10 to 12",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_grim_gaze",
            title = "Grim Gaze",
            location = "",
            detail = "Calm Lands: Ch. 3, 5\nMt. Gagazet: Ch. 3, 5\nVia Infinito: cloisters 41 to 43",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_ahriman",
            title = "Ahriman",
            location = "",
            detail = "Calm Lands: Ch. 1, 2\nMt. Gagazet: Ch. 1, 2\nFloating Ruins: Ch. 1\nVia Infinito: cloisters 1 to 3",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_vertigo",
            title = "Vertigo",
            location = "",
            detail = "Lake Macalania: Ch. 3\nBevelle: Ch. 2\nVia Infinito: cloisters 13 to 15",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_flan_azul",
            title = "Flan Azul",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nMoonflow: Ch. 1\nMacalania Woods: Ch. 2\nVia Infinito: cloisters 1 to 3",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_palido",
            title = "Flan Palido",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nMt. Gagazet: Ch. 1, 2\nVia Infinito: cloisters 13 to 15",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_rojo",
            title = "Flan Rojo",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 3, 5\nThunder Plains: Ch. 4, 5\nCalm Lands: Ch. 3, 5\nVia Infinito: cloisters 36 to 39",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_amarillo",
            title = "Flan Amarillo",
            location = "",
            detail = "Bevelle: Ch. 2\nFloating Ruins: Ch. 2\nVia Infinito: cloisters 10 to 12",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_blanco",
            title = "Flan Blanco",
            location = "",
            detail = "Moonflow: Ch. 2 to 5\nMacalania Woods: Ch. 3, 5\nLake Macalania: Ch. 3, 5\nBevelle: Ch. 2, 3, 5\nCalm Lands: Ch. 2, 3, 5\nVia Infinito: cloisters 21 to 23",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_azabache",
            title = "Flan Azabache",
            location = "",
            detail = "Calm Lands: Ch. 5\nVia Infinito: cloisters 65 to 69",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_mycotoxin",
            title = "Mycotoxin",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 3, 5\nMt. Gagazet: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nZanarkand Ruins: Ch. 3, 5\nVia Infinito: cloisters 36 to 39",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_big_bully_cap",
            title = "Big Bully Cap",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 50 to 59",
            section = "Fungus"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_bully_cap",
            title = "Bully Cap",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nMushroom Rock Road: Ch. 1, 2\nBikanel Desert: Ch. 5\nMt. Gagazet: Ch. 1, 2\nVia Infinito: cloisters 13 to 15",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_mushroom_cloud",
            title = "Mushroom Cloud",
            location = "Via Infinito",
            detail = "Cloisters 81 to 99.",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_protean_gel",
            title = "Protean Gel",
            location = "",
            detail = "Macalania Woods: Ch. 3\nCalm Lands: Ch. 3, 5\nVia Infinito: cloisters 75 to 79",
            section = "Gel"
        ),
        ReferenceItem(
            id = "oversoul_amorphous_gel",
            title = "Amorphous Gel",
            location = "",
            detail = "Macalania Woods: Ch. 1, 2, 3, 5\nCalm Lands: Ch. 1, 2, 3, 5\nVia Infinito: cloisters 27 to 29",
            section = "Gel"
        ),
        ReferenceItem(
            id = "oversoul_georapella",
            title = "Georapella",
            location = "Bevelle",
            detail = "Ch. 2.\nNot in the Via Infinito. Go back to the tower puzzle in Bevelle Underground and use the matching tower to fight one.",
            section = "Geo"
        ),
        ReferenceItem(
            id = "oversoul_deep_haizhe",
            title = "Deep Haizhe",
            location = "",
            detail = "Macalania Woods: Ch. 1, 2, 3, 5\nVia Infinito: cloisters 24 to 26",
            section = "Haizhe"
        ),
        ReferenceItem(
            id = "oversoul_haizhe",
            title = "Haizhe",
            location = "",
            detail = "Macalania Woods: Ch. 1, 2\nVia Infinito: cloisters 16 to 19",
            section = "Haizhe"
        ),
        ReferenceItem(
            id = "oversoul_sallet",
            title = "Sallet",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nMushroom Rock Road: Ch. 1, 2\nLake Macalania: Ch. 1, 2\nBikanel Desert: Ch. 5\nVia Infinito: cloisters 7 to 9",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_barbuta",
            title = "Barbuta",
            location = "",
            detail = "Besaid Island: Ch. 2, 3, 5\nMi'ihen Highroad: Ch. 3, 5\nMoonflow: Ch. 3 to 5\nThunder Plains: Ch. 3 to 5\nLake Macalania: Ch. 2, 3, 5\nVia Infinito: cloisters 21 to 23",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_bascinet",
            title = "Bascinet",
            location = "",
            detail = "Chateau Leblanc: Ch. 3, 5\nMt. Gagazet: Ch. 3, 5\nVia Infinito: cloisters 41 to 43",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_bicocette",
            title = "Bicocette",
            location = "",
            detail = "Thunder Plains: Ch. 1, 2\nMt. Gagazet: Ch. 1 to 3\nVia Infinito: cloisters 10 to 12",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_armet",
            title = "Armet",
            location = "",
            detail = "Thunder Plains: Ch. 2 to 5\nCalm Lands: Ch. 2\nVia Infinito: cloisters 24 to 26",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_heavy_sallet",
            title = "Heavy Sallet",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 41 to 43",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_shell_shocker",
            title = "Shell Shocker",
            location = "",
            detail = "Moonflow: any chapter\nVia Infinito: cloisters 27 to 29",
            section = "Hermit"
        ),
        ReferenceItem(
            id = "oversoul_concherer",
            title = "Concherer",
            location = "Via Infinito",
            detail = "Cloisters 60 and 81 to 99.",
            section = "Hermit"
        ),
        ReferenceItem(
            id = "oversoul_iron_giant",
            title = "Iron Giant",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nMi'ihen Highroad: Ch. 1, 2\nVia Infinito: cloisters 1 to 3",
            section = "Iron Giant"
        ),
        ReferenceItem(
            id = "oversoul_gemini",
            title = "Gemini",
            location = "",
            detail = "Besaid Island: Ch. 3, 5\nThunder Plains: Ch. 3 to 5\nMt. Gagazet: Ch. 3, 5\nVia Infinito: cloisters 21 to 23",
            section = "Iron Giant"
        ),
        ReferenceItem(
            id = "oversoul_coyote",
            title = "Coyote",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nMushroom Rock Road: Ch. 1, 2\nVia Infinito: cloisters 1 to 3",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_killer_hound",
            title = "Killer Hound",
            location = "",
            detail = "Bikanel Desert: Ch. 1 to 3\nVia Infinito: cloisters 13 to 15",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_canis_major",
            title = "Canis Major",
            location = "",
            detail = "Bikanel Desert: Ch. 3, 5\nVia Infinito: cloisters 36 to 39",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_tindalos",
            title = "Tindalos",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 61 to 64",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_wild_wolf",
            title = "Wild Wolf",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nCalm Lands: Ch. 1 to 3\nVia Infinito: cloisters 10 to 12",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_white_fang",
            title = "White Fang",
            location = "",
            detail = "Mt. Gagazet: Ch. 1, 2\nFloating Ruins: Ch. 2\nVia Infinito: cloisters 16 to 19",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_lupus",
            title = "Lupus",
            location = "",
            detail = "Mushroom Rock Road: Ch. 3\nMt. Gagazet: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 47 to 49",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_great_malboro",
            title = "Great Malboro",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 70 to 74",
            section = "Malboro"
        ),
        ReferenceItem(
            id = "oversoul_malboro",
            title = "Malboro",
            location = "",
            detail = "Besaid Island: Ch. 3, 5\nThunder Plains: Ch. 3 to 5\nBevelle: Ch. 3\nVia Infinito: cloisters 24 to 26",
            section = "Malboro"
        ),
        ReferenceItem(
            id = "oversoul_ochu",
            title = "Ochu",
            location = "",
            detail = "Thunder Plains: Ch. 1, 2\nVia Infinito: cloisters 4 to 6",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_flailing_ochu",
            title = "Flailing Ochu",
            location = "",
            detail = "Zanarkand Ruins: Ch. 3, 5\nVia Infinito: cloisters 47 to 49",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_drowsy_ochu",
            title = "Drowsy Ochu",
            location = "",
            detail = "Mushroom Rock Road: Ch. 2\nVia Infinito: cloisters 27 to 29",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_gigas",
            title = "Gigas",
            location = "",
            detail = "Thunder Plains: Ch. 4, 5\nBikanel Desert: Ch. 3, 5\nCalm Lands: Ch. 5\nVia Infinito: cloisters 30 to 32",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_hrimthurs",
            title = "Hrimthurs",
            location = "",
            detail = "Bikanel Desert: Ch. 1, 2, 5\nVia Infinito: cloisters 10 to 12",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_gug",
            title = "Gug",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 70 to 74",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_purpurea",
            title = "Purpurea",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nMi'ihen Highroad: Ch. 1, 2\nVia Infinito: cloisters 4 to 6",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_leucophylla",
            title = "Leucophylla",
            location = "",
            detail = "Calm Lands: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 24 to 26",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_cephalotus",
            title = "Cephalotus",
            location = "",
            detail = "Besaid Island: Ch. 3, 5\nMi'ihen Highroad: Ch. 3, 5\nCalm Lands: Ch. 5\nVia Infinito: cloisters 30 to 32",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_gecko",
            title = "Gecko",
            location = "",
            detail = "Zanarkand Ruins: Ch. 1, 2\nVia Infinito: cloisters 4 to 6",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_agama",
            title = "Agama",
            location = "",
            detail = "Mushroom Rock Road: Ch. 1 to 3\nMoonflow: Ch. 1 to 4\nVia Infinito: cloisters 13 to 15",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_anole",
            title = "Anole",
            location = "",
            detail = "Thunder Plains: Ch. 3 to 5\nZanarkand Ruins: Ch. 2, 3, 5\nVia Infinito: cloisters 24 to 26",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_lacerta",
            title = "Lacerta",
            location = "Via Infinito",
            detail = "Cloisters 81 to 99.",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_skink",
            title = "Skink",
            location = "",
            detail = "Bevelle: Ch. 2, 3, 5\nCalm Lands: Ch. 2\nVia Infinito: cloisters 21 to 23",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_archaeothyris",
            title = "Archaeothyris",
            location = "",
            detail = "Mushroom Rock Road: Ch. 3, 5\nMoonflow: Ch. 3 to 5\nChateau Leblanc: Ch. 3, 5\nThunder Plains: Ch. 4, 5\nVia Infinito: cloisters 33 to 35",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_shantak",
            title = "Shantak",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nFloating Ruins: Ch. 2\nVia Infinito: cloisters 13 to 15",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_rukh",
            title = "Rukh",
            location = "",
            detail = "Mushroom Rock Road: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 50 to 59",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_zu",
            title = "Zu",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 3, 5\nBikanel Desert: Ch. 2, 3, 5\nVia Infinito: cloisters 27 to 29",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_nashorn",
            title = "Nashorn",
            location = "",
            detail = "Bikanel Desert: Ch. 2\nCalm Lands: Ch. 1, 2\nZanarkand Ruins: Ch. 1, 2\nVia Infinito: cloisters 1 to 3",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_balivarha",
            title = "Balivarha",
            location = "",
            detail = "Moonflow: Ch. 3 to 5\nThunder Plains: Ch. 4, 5\nCalm Lands: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 41 to 43",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_quadricorn",
            title = "Quadricorn",
            location = "",
            detail = "Mi'ihen Highroad: Ch. 1, 2\nMoonflow: Ch. 1, 2\nFloating Ruins: Ch. 1\nVia Infinito: cloisters 1 to 3",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_azi_dahaka",
            title = "Azi Dahaka",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 70 to 74, once you've fought it in the Heart of the Farplane\nEasiest at the magic barriers on the way to Vegnagun, after beating 10 Guardian Beasts.",
            section = "Sacred Beast"
        ),
        ReferenceItem(
            id = "oversoul_guardian_beast",
            title = "Guardian Beast",
            location = "",
            detail = "Zanarkand Ruins: Ch. 1, 3, 5\nVia Infinito: cloisters 7 to 9",
            section = "Sacred Beast"
        ),
        ReferenceItem(
            id = "oversoul_sahagin_prince",
            title = "Sahagin Prince",
            location = "",
            detail = "Calm Lands: Ch. 5\nVia Infinito: cloisters 30 to 32",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_sahagin",
            title = "Sahagin",
            location = "",
            detail = "Besaid Island: Ch. 1, 2\nBikanel Desert: Ch. 5\nVia Infinito: cloisters 4 to 6",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_sahagin_chief",
            title = "Sahagin Chief",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 50 to 59",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_precepts_guard",
            title = "Precepts Guard",
            location = "Bevelle",
            detail = "Ch. 2.\nNot in the Via Infinito. Go back to the tower puzzle in Bevelle Underground and use the matching tower to fight one.",
            section = "Spirit Beast"
        ),
        ReferenceItem(
            id = "oversoul_mega_tonberry",
            title = "Mega Tonberry",
            location = "Via Infinito",
            detail = "Cloisters 41 to 99.\nYou can also fight one as an exhibition match in the Fiend Arena once you have met it in a cup.",
            section = "Tonberry"
        ),
        ReferenceItem(
            id = "oversoul_tonberry",
            title = "Tonberry",
            location = "",
            detail = "Mushroom Rock Road: Ch. 1, 2\nVia Infinito: only as fiends you can see on the floor",
            section = "Tonberry"
        ),
        ReferenceItem(
            id = "oversoul_hug_bug",
            title = "Hug Bug",
            location = "",
            detail = "Fiend Colony: Ch. 5\nVia Infinito: cloisters 59 to 69",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_creeper",
            title = "Creeper",
            location = "",
            detail = "Fiend Colony: Ch. 5\nVia Infinito: cloisters 56 to 69",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_hexapod",
            title = "Hexapod",
            location = "",
            detail = "Fiend Colony: Ch. 5\nVia Infinito: cloisters 59 to 69",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_king_vermin",
            title = "King VERMIN!",
            location = "",
            detail = "Fiend Colony: Ch. 5\nVia Infinito: cloisters 59 to 69, once you've fought it at the Fiend Colony",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_assassin_bee",
            title = "Assassin Bee",
            location = "",
            detail = "Kilika Island: Ch. 3, 5\nMushroom Rock Road: Ch. 2, 3, 5\nThunder Plains: Ch. 3 to 5\nVia Infinito: cloisters 24 to 26",
            section = "Wasp"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_vespa",
            title = "Vespa",
            location = "",
            detail = "Calm Lands: Ch. 3, 5\nMt. Gagazet: Ch. 3, 5\nFloating Ruins: Ch. 3, 5\nVia Infinito: cloisters 36 to 39",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_death_dauber",
            title = "Death Dauber",
            location = "",
            detail = "Kilika Island: Ch. 1\nMushroom Rock Road: Ch. 1, 2\nBikanel Desert: Ch. 5\nCalm Lands: Ch. 1, 2\nVia Infinito: cloisters 4 to 6",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_aculeate",
            title = "Aculeate",
            location = "",
            detail = "Bikanel Desert: Ch. 3, 5\nVia Infinito: cloisters 30 to 32",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_wasp_queen",
            title = "Wasp Queen",
            location = "",
            detail = "Bikanel Desert: Ch. 5\nVia Infinito: cloisters 50 to 59",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_ultima_weapon",
            title = "Ultima Weapon",
            location = "",
            detail = "Calm Lands: Ch. 5\nVia Infinito: cloisters 47 to 49",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_paragon",
            title = "Paragon",
            location = "Via Infinito",
            detail = "Cloister 100.\nYou only get one fight, so have the Weapon family ready first: beat 10 Ultima Weapons on cloisters 47 to 49 and run from Omega Weapon.",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_omega_weapon",
            title = "Omega Weapon",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 75 to 79",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_earth_worm",
            title = "Earth Worm",
            location = "",
            detail = "Farplane: Ch. 5\nVia Infinito: cloisters 65 to 69",
            section = "Worm"
        ),
        ReferenceItem(
            id = "oversoul_sand_worm",
            title = "Sand Worm",
            location = "",
            detail = "Bikanel Desert: Ch. 2, 3, 5\nVia Infinito: cloisters 24 to 26",
            section = "Worm"
        ),
        ReferenceItem(
            id = "oversoul_critical_bug",
            title = "Critical Bug",
            location = "Via Infinito",
            detail = "Cloisters 85 to 99.",
            section = "Always oversouled or unique"
        ),
        ReferenceItem(
            id = "oversoul_insect_matriarch",
            title = "Insect Matriarch",
            location = "Via Infinito",
            detail = "Cloisters 85 to 99.",
            section = "Always oversouled or unique"
        )
    )
}
