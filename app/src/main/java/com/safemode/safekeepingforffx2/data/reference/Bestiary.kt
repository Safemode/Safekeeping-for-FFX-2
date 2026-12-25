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
            location = "Calm Lands, Floating Ruins, Via Infinito",
            detail = "Calm Lands, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 33 to 35.",
            section = "Adamant"
        ),
        ReferenceItem(
            id = "oversoul_adamantortoise",
            title = "Adamantortoise",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 70 to 74.",
            section = "Adamant"
        ),
        ReferenceItem(
            id = "oversoul_boris",
            title = "Boris",
            location = "Floating Ruins, Via Infinito",
            detail = "Floating Ruins: Ch. 1, 3, 5. Via Infinito: cloisters 4 to 6.",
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
            location = "Kilika Island, Thunder Plains, Zanarkand Ruins, Via Infinito",
            detail = "Kilika Island, Zanarkand Ruins: Ch. 3, 5. Thunder Plains: Ch. 4, 5. Via Infinito: cloisters 30 to 32.",
            section = "Armor"
        ),
        ReferenceItem(
            id = "oversoul_stalwart",
            title = "Stalwart",
            location = "Kilika Island, Thunder Plains, Via Infinito",
            detail = "Kilika Island: Ch. 1. Thunder Plains: Ch. 1, 2. Via Infinito: cloisters 4 to 6.",
            section = "Armor"
        ),
        ReferenceItem(
            id = "oversoul_kukulcan",
            title = "Kukulcan",
            location = "Bevelle, Via Infinito",
            detail = "Bevelle: Ch. 2. Via Infinito: cloisters 16 to 19.",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_gucumatz",
            title = "Gucumatz",
            location = "Mushroom Rock Road, Thunder Plains, Bikanel Desert, Calm Lands, Zanarkand Ruins, Via Infinito",
            detail = "Mushroom Rock Road, Thunder Plains: Ch. 3. Bikanel Desert, Zanarkand Ruins: Ch. 3, 5. Calm Lands: Ch. 5. Via Infinito: cloisters 33 to 35.",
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
            location = "Thunder Plains, Via Infinito",
            detail = "Thunder Plains: Ch. 5. Via Infinito: cloisters 36 to 39.",
            section = "Behemoth"
        ),
        ReferenceItem(
            id = "oversoul_behemoth",
            title = "Behemoth",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Zanarkand Ruins: Ch. 1, 2. Via Infinito: cloisters 7 to 9.",
            section = "Behemoth"
        ),
        ReferenceItem(
            id = "oversoul_peregrine",
            title = "Peregrine",
            location = "Mi'ihen Highroad, Calm Lands, Via Infinito",
            detail = "Mi'ihen Highroad, Calm Lands: Ch. 2, 3, 5. Via Infinito: cloisters 21 to 23.",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_divebeak",
            title = "Divebeak",
            location = "Mi'ihen Highroad, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Mi'ihen Highroad, Calm Lands: Ch. 1, 2. Floating Ruins: Ch. 1. Via Infinito: cloisters 1 to 3.",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_aquila",
            title = "Aquila",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 3, 5. Via Infinito: cloisters 44 to 46.",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_takouba",
            title = "Takouba",
            location = "Moonflow, Bikanel Desert, Mt. Gagazet, Via Infinito",
            detail = "Moonflow, Mt. Gagazet: Ch. 1, 2. Bikanel Desert: Ch. 5. Via Infinito: cloisters 7 to 9.",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_king_takouba",
            title = "King Takouba",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 50 to 59.",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_barong",
            title = "Barong",
            location = "Bevelle, Via Infinito",
            detail = "Bevelle: Ch. 3, 5. Via Infinito: cloisters 47 to 49.",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_detonator",
            title = "Detonator",
            location = "Bevelle, Via Infinito",
            detail = "Bevelle: Ch. 3, 5. Via Infinito: cloisters 24 to 26.",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_bomb",
            title = "Bomb",
            location = "Floating Ruins, Via Infinito",
            detail = "Floating Ruins: Ch. 1. Via Infinito: cloisters 4 to 6.",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_volcano",
            title = "Volcano",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 65 to 69.",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_jumbo_cactuar",
            title = "Jumbo Cactuar",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 50 to 59, once you've fought it in the Cactuar Hollow.",
            section = "Cactuar"
        ),
        ReferenceItem(
            id = "oversoul_cactuar",
            title = "Cactuar",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 47 to 59.",
            section = "Cactuar"
        ),
        ReferenceItem(
            id = "oversoul_tentacles",
            title = "Tentacles",
            location = "Macalania Woods, Via Infinito",
            detail = "Macalania Woods: Ch. 3, 5. Via Infinito: cloisters 36 to 39.",
            section = "Cephalopod"
        ),
        ReferenceItem(
            id = "oversoul_rhyos",
            title = "Rhyos",
            location = "Thunder Plains, Lake Macalania, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Thunder Plains: Ch. 5. Lake Macalania: Ch. 3. Calm Lands, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 41 to 43.",
            section = "Chimera"
        ),
        ReferenceItem(
            id = "oversoul_protochimera",
            title = "Protochimera",
            location = "Kilika Island, Moonflow, Mt. Gagazet, Via Infinito",
            detail = "Kilika Island: Ch. 1. Moonflow: Ch. 1 to 3. Mt. Gagazet: Ch. 1, 2. Via Infinito: cloisters 16 to 19.",
            section = "Chimera"
        ),
        ReferenceItem(
            id = "oversoul_queen_coeurl",
            title = "Queen Coeurl",
            location = "Besaid Island, Kilika Island, Mi'ihen Highroad, Chateau Leblanc, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Besaid Island, Kilika Island, Mi'ihen Highroad, Chateau Leblanc, Floating Ruins: Ch. 3, 5. Calm Lands: Ch. 2. Via Infinito: cloisters 27 to 29.",
            section = "Coeurl"
        ),
        ReferenceItem(
            id = "oversoul_coeurl",
            title = "Coeurl",
            location = "Besaid Island, Calm Lands, Via Infinito",
            detail = "Besaid Island, Calm Lands: Ch. 1, 2. Via Infinito: cloisters 7 to 9.",
            section = "Coeurl"
        ),
        ReferenceItem(
            id = "oversoul_ysls_zero",
            title = "YSLS-Zero",
            location = "Kilika Island, Bevelle, Via Infinito",
            detail = "Kilika Island: Ch. 1. Bevelle: Ch. 2. Via Infinito: cloisters 10 to 12.",
            section = "Defender"
        ),
        ReferenceItem(
            id = "oversoul_ysls_99",
            title = "YSLS-99",
            location = "Bevelle, Via Infinito",
            detail = "Bevelle: Ch. 2. Via Infinito: cloisters 21 to 23.",
            section = "Defender"
        ),
        ReferenceItem(
            id = "oversoul_dinictus",
            title = "Dinictus",
            location = "Macalania Woods, Calm Lands, Via Infinito",
            detail = "Macalania Woods: Ch. 3, 5. Calm Lands: Ch. 5. Via Infinito: cloisters 41 to 43.",
            section = "Dinofish"
        ),
        ReferenceItem(
            id = "oversoul_xiphactinus",
            title = "Xiphactinus",
            location = "Macalania Woods, Via Infinito",
            detail = "Macalania Woods: Ch. 1, 2. Via Infinito: cloisters 13 to 15.",
            section = "Dinofish"
        ),
        ReferenceItem(
            id = "oversoul_zalamander",
            title = "Zalamander",
            location = "Thunder Plains, Via Infinito",
            detail = "Thunder Plains: Ch. 4. Via Infinito: cloisters 41 to 43.",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_flame_dragon",
            title = "Flame Dragon",
            location = "Besaid Island, Via Infinito",
            detail = "Besaid Island: Ch. 1, 3, 5. Via Infinito: cloisters 7 to 9.",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_claret_dragon",
            title = "Claret Dragon",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 61 to 64.",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_spine_drake",
            title = "Spine Drake",
            location = "Besaid Island, Mushroom Rock Road, Thunder Plains, Floating Ruins, Via Infinito",
            detail = "Besaid Island, Floating Ruins: Ch. 3, 5. Mushroom Rock Road: Ch. 3. Thunder Plains: Ch. 4, 5. Via Infinito: cloisters 36 to 39.",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_greater_drake",
            title = "Greater Drake",
            location = "Mushroom Rock Road, Calm Lands, Mt. Gagazet, Via Infinito",
            detail = "Mushroom Rock Road, Mt. Gagazet: Ch. 3, 5. Calm Lands: Ch. 5. Via Infinito: cloisters 47 to 49.",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_lesser_drake",
            title = "Lesser Drake",
            location = "Besaid Island, Thunder Plains, Bikanel Desert, Via Infinito",
            detail = "Besaid Island, Bikanel Desert: Ch. 2. Thunder Plains: Ch. 1, 2. Via Infinito: cloisters 7 to 9.",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_bolt_drake",
            title = "Bolt Drake",
            location = "Thunder Plains, Bikanel Desert, Floating Ruins, Via Infinito",
            detail = "Thunder Plains: Ch. 2 to 5. Bikanel Desert: Ch. 1, 2, 3, 5. Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 24 to 26.",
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
            location = "Mi'ihen Highroad, Via Infinito",
            detail = "Mi'ihen Highroad: Ch. 2. Via Infinito: cloisters 16 to 19, once you've fought it on the Mi'ihen Highroad.",
            section = "Eater"
        ),
        ReferenceItem(
            id = "oversoul_anything_eater",
            title = "Anything Eater",
            location = "Calm Lands, Via Infinito",
            detail = "Calm Lands: Ch. 5. Via Infinito: cloisters 75 to 79, once you've fought it in the Ruin Depths.",
            section = "Eater"
        ),
        ReferenceItem(
            id = "oversoul_white_elemental",
            title = "White Elemental",
            location = "Lake Macalania, Zanarkand Ruins, Via Infinito",
            detail = "Lake Macalania, Zanarkand Ruins: Ch. 1, 2. Via Infinito: cloisters 7 to 9.",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_gold_elemental",
            title = "Gold Elemental",
            location = "Mushroom Rock Road, Thunder Plains, Macalania Woods, Via Infinito",
            detail = "Mushroom Rock Road, Macalania Woods: Ch. 1 to 3. Thunder Plains: Ch. 1, 2. Via Infinito: cloisters 10 to 12.",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_dark_elemental",
            title = "Dark Elemental",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 61 to 64.",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_yellow_elemental",
            title = "Yellow Elemental",
            location = "Floating Ruins, Via Infinito",
            detail = "Floating Ruins: Ch. 1. Via Infinito: cloisters 4 to 6.",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_red_elemental",
            title = "Red Elemental",
            location = "Kilika Island, Mushroom Rock Road, Thunder Plains, Macalania Woods, Lake Macalania, Via Infinito",
            detail = "Kilika Island: Ch. 1. Mushroom Rock Road, Thunder Plains, Macalania Woods, Lake Macalania: Ch. 1, 2. Via Infinito: cloisters 4 to 6.",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_blue_elemental",
            title = "Blue Elemental",
            location = "Chateau Leblanc, Thunder Plains, Macalania Woods, Lake Macalania, Calm Lands, Via Infinito",
            detail = "Chateau Leblanc, Macalania Woods, Lake Macalania: Ch. 3, 5. Thunder Plains: Ch. 4, 5. Calm Lands: Ch. 2, 5. Via Infinito: cloisters 32 to 35.",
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
            location = "Mi'ihen Highroad, Bikanel Desert, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Mi'ihen Highroad, Bikanel Desert, Mt. Gagazet: Ch. 1, 2. Floating Ruins: Ch. 2. Via Infinito: cloisters 10 to 12.",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_grim_gaze",
            title = "Grim Gaze",
            location = "Calm Lands, Mt. Gagazet, Via Infinito",
            detail = "Calm Lands, Mt. Gagazet: Ch. 3, 5. Via Infinito: cloisters 41 to 43.",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_ahriman",
            title = "Ahriman",
            location = "Calm Lands, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Calm Lands, Mt. Gagazet: Ch. 1, 2. Floating Ruins: Ch. 1. Via Infinito: cloisters 1 to 3.",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_vertigo",
            title = "Vertigo",
            location = "Lake Macalania, Bevelle, Via Infinito",
            detail = "Lake Macalania: Ch. 3. Bevelle: Ch. 2. Via Infinito: cloisters 13 to 15.",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_flan_azul",
            title = "Flan Azul",
            location = "Besaid Island, Moonflow, Macalania Woods, Via Infinito",
            detail = "Besaid Island: Ch. 1, 2. Moonflow: Ch. 1. Macalania Woods: Ch. 2. Via Infinito: cloisters 1 to 3.",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_palido",
            title = "Flan Palido",
            location = "Mi'ihen Highroad, Mt. Gagazet, Via Infinito",
            detail = "Mi'ihen Highroad, Mt. Gagazet: Ch. 1, 2. Via Infinito: cloisters 13 to 15.",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_rojo",
            title = "Flan Rojo",
            location = "Mi'ihen Highroad, Thunder Plains, Calm Lands, Via Infinito",
            detail = "Mi'ihen Highroad, Calm Lands: Ch. 3, 5. Thunder Plains: Ch. 4, 5. Via Infinito: cloisters 36 to 39.",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_amarillo",
            title = "Flan Amarillo",
            location = "Bevelle, Floating Ruins, Via Infinito",
            detail = "Bevelle, Floating Ruins: Ch. 2. Via Infinito: cloisters 10 to 12.",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_blanco",
            title = "Flan Blanco",
            location = "Moonflow, Macalania Woods, Lake Macalania, Bevelle, Calm Lands, Via Infinito",
            detail = "Moonflow: Ch. 2 to 5. Macalania Woods, Lake Macalania: Ch. 3, 5. Bevelle, Calm Lands: Ch. 2, 3, 5. Via Infinito: cloisters 21 to 23.",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_azabache",
            title = "Flan Azabache",
            location = "Calm Lands, Via Infinito",
            detail = "Calm Lands: Ch. 5. Via Infinito: cloisters 65 to 69.",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_mycotoxin",
            title = "Mycotoxin",
            location = "Mi'ihen Highroad, Mt. Gagazet, Floating Ruins, Zanarkand Ruins, Via Infinito",
            detail = "Mi'ihen Highroad, Mt. Gagazet, Floating Ruins, Zanarkand Ruins: Ch. 3, 5. Via Infinito: cloisters 36 to 39.",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_big_bully_cap",
            title = "Big Bully Cap",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 50 to 59.",
            section = "Fungus"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_bully_cap",
            title = "Bully Cap",
            location = "Mi'ihen Highroad, Mushroom Rock Road, Bikanel Desert, Mt. Gagazet, Via Infinito",
            detail = "Mi'ihen Highroad, Mushroom Rock Road, Mt. Gagazet: Ch. 1, 2. Bikanel Desert: Ch. 5. Via Infinito: cloisters 13 to 15.",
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
            location = "Macalania Woods, Calm Lands, Via Infinito",
            detail = "Macalania Woods: Ch. 3. Calm Lands: Ch. 3, 5. Via Infinito: cloisters 75 to 79.",
            section = "Gel"
        ),
        ReferenceItem(
            id = "oversoul_amorphous_gel",
            title = "Amorphous Gel",
            location = "Macalania Woods, Calm Lands, Via Infinito",
            detail = "Macalania Woods, Calm Lands: Ch. 1, 2, 3, 5. Via Infinito: cloisters 27 to 29.",
            section = "Gel"
        ),
        ReferenceItem(
            id = "oversoul_georapella",
            title = "Georapella",
            location = "Bevelle",
            detail = "Ch. 2. Not in the Via Infinito. Go back to the tower puzzle in Bevelle Underground and use the matching tower to fight one.",
            section = "Geo"
        ),
        ReferenceItem(
            id = "oversoul_deep_haizhe",
            title = "Deep Haizhe",
            location = "Macalania Woods, Via Infinito",
            detail = "Macalania Woods: Ch. 1, 2, 3, 5. Via Infinito: cloisters 24 to 26.",
            section = "Haizhe"
        ),
        ReferenceItem(
            id = "oversoul_haizhe",
            title = "Haizhe",
            location = "Macalania Woods, Via Infinito",
            detail = "Macalania Woods: Ch. 1, 2. Via Infinito: cloisters 16 to 19.",
            section = "Haizhe"
        ),
        ReferenceItem(
            id = "oversoul_sallet",
            title = "Sallet",
            location = "Besaid Island, Mushroom Rock Road, Lake Macalania, Bikanel Desert, Via Infinito",
            detail = "Besaid Island, Mushroom Rock Road, Lake Macalania: Ch. 1, 2. Bikanel Desert: Ch. 5. Via Infinito: cloisters 7 to 9.",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_barbuta",
            title = "Barbuta",
            location = "Besaid Island, Mi'ihen Highroad, Moonflow, Thunder Plains, Lake Macalania, Via Infinito",
            detail = "Besaid Island, Lake Macalania: Ch. 2, 3, 5. Mi'ihen Highroad: Ch. 3, 5. Moonflow, Thunder Plains: Ch. 3 to 5. Via Infinito: cloisters 21 to 23.",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_bascinet",
            title = "Bascinet",
            location = "Chateau Leblanc, Mt. Gagazet, Via Infinito",
            detail = "Chateau Leblanc, Mt. Gagazet: Ch. 3, 5. Via Infinito: cloisters 41 to 43.",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_bicocette",
            title = "Bicocette",
            location = "Thunder Plains, Mt. Gagazet, Via Infinito",
            detail = "Thunder Plains: Ch. 1, 2. Mt. Gagazet: Ch. 1 to 3. Via Infinito: cloisters 10 to 12.",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_armet",
            title = "Armet",
            location = "Thunder Plains, Calm Lands, Via Infinito",
            detail = "Thunder Plains: Ch. 2 to 5. Calm Lands: Ch. 2. Via Infinito: cloisters 24 to 26.",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_heavy_sallet",
            title = "Heavy Sallet",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 41 to 43.",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_shell_shocker",
            title = "Shell Shocker",
            location = "Moonflow, Via Infinito",
            detail = "Moonflow: any chapter. Via Infinito: cloisters 27 to 29.",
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
            location = "Besaid Island, Mi'ihen Highroad, Via Infinito",
            detail = "Besaid Island, Mi'ihen Highroad: Ch. 1, 2. Via Infinito: cloisters 1 to 3.",
            section = "Iron Giant"
        ),
        ReferenceItem(
            id = "oversoul_gemini",
            title = "Gemini",
            location = "Besaid Island, Thunder Plains, Mt. Gagazet, Via Infinito",
            detail = "Besaid Island, Mt. Gagazet: Ch. 3, 5. Thunder Plains: Ch. 3 to 5. Via Infinito: cloisters 21 to 23.",
            section = "Iron Giant"
        ),
        ReferenceItem(
            id = "oversoul_coyote",
            title = "Coyote",
            location = "Besaid Island, Mushroom Rock Road, Via Infinito",
            detail = "Besaid Island, Mushroom Rock Road: Ch. 1, 2. Via Infinito: cloisters 1 to 3.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_killer_hound",
            title = "Killer Hound",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 1 to 3. Via Infinito: cloisters 13 to 15.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_canis_major",
            title = "Canis Major",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 3, 5. Via Infinito: cloisters 36 to 39.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_tindalos",
            title = "Tindalos",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 61 to 64.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_wild_wolf",
            title = "Wild Wolf",
            location = "Mi'ihen Highroad, Calm Lands, Via Infinito",
            detail = "Mi'ihen Highroad: Ch. 1, 2. Calm Lands: Ch. 1 to 3. Via Infinito: cloisters 10 to 12.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_white_fang",
            title = "White Fang",
            location = "Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Mt. Gagazet: Ch. 1, 2. Floating Ruins: Ch. 2. Via Infinito: cloisters 16 to 19.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_lupus",
            title = "Lupus",
            location = "Mushroom Rock Road, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Mushroom Rock Road: Ch. 3. Mt. Gagazet, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 47 to 49.",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_great_malboro",
            title = "Great Malboro",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 70 to 74.",
            section = "Malboro"
        ),
        ReferenceItem(
            id = "oversoul_malboro",
            title = "Malboro",
            location = "Besaid Island, Thunder Plains, Bevelle, Via Infinito",
            detail = "Besaid Island: Ch. 3, 5. Thunder Plains: Ch. 3 to 5. Bevelle: Ch. 3. Via Infinito: cloisters 24 to 26.",
            section = "Malboro"
        ),
        ReferenceItem(
            id = "oversoul_ochu",
            title = "Ochu",
            location = "Thunder Plains, Via Infinito",
            detail = "Thunder Plains: Ch. 1, 2. Via Infinito: cloisters 4 to 6.",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_flailing_ochu",
            title = "Flailing Ochu",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Zanarkand Ruins: Ch. 3, 5. Via Infinito: cloisters 47 to 49.",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_drowsy_ochu",
            title = "Drowsy Ochu",
            location = "Mushroom Rock Road, Via Infinito",
            detail = "Mushroom Rock Road: Ch. 2. Via Infinito: cloisters 27 to 29.",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_gigas",
            title = "Gigas",
            location = "Thunder Plains, Bikanel Desert, Calm Lands, Via Infinito",
            detail = "Thunder Plains: Ch. 4, 5. Bikanel Desert: Ch. 3, 5. Calm Lands: Ch. 5. Via Infinito: cloisters 30 to 32.",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_hrimthurs",
            title = "Hrimthurs",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 1, 2, 5. Via Infinito: cloisters 10 to 12.",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_gug",
            title = "Gug",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 70 to 74.",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_purpurea",
            title = "Purpurea",
            location = "Besaid Island, Mi'ihen Highroad, Via Infinito",
            detail = "Besaid Island, Mi'ihen Highroad: Ch. 1, 2. Via Infinito: cloisters 4 to 6.",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_leucophylla",
            title = "Leucophylla",
            location = "Calm Lands, Floating Ruins, Via Infinito",
            detail = "Calm Lands, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 24 to 26.",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_cephalotus",
            title = "Cephalotus",
            location = "Besaid Island, Mi'ihen Highroad, Calm Lands, Via Infinito",
            detail = "Besaid Island, Mi'ihen Highroad: Ch. 3, 5. Calm Lands: Ch. 5. Via Infinito: cloisters 30 to 32.",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_gecko",
            title = "Gecko",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Zanarkand Ruins: Ch. 1, 2. Via Infinito: cloisters 4 to 6.",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_agama",
            title = "Agama",
            location = "Mushroom Rock Road, Moonflow, Via Infinito",
            detail = "Mushroom Rock Road: Ch. 1 to 3. Moonflow: Ch. 1 to 4. Via Infinito: cloisters 13 to 15.",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_anole",
            title = "Anole",
            location = "Thunder Plains, Zanarkand Ruins, Via Infinito",
            detail = "Thunder Plains: Ch. 3 to 5. Zanarkand Ruins: Ch. 2, 3, 5. Via Infinito: cloisters 24 to 26.",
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
            location = "Bevelle, Calm Lands, Via Infinito",
            detail = "Bevelle: Ch. 2, 3, 5. Calm Lands: Ch. 2. Via Infinito: cloisters 21 to 23.",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_archaeothyris",
            title = "Archaeothyris",
            location = "Mushroom Rock Road, Moonflow, Chateau Leblanc, Thunder Plains, Via Infinito",
            detail = "Mushroom Rock Road, Chateau Leblanc: Ch. 3, 5. Moonflow: Ch. 3 to 5. Thunder Plains: Ch. 4, 5. Via Infinito: cloisters 33 to 35.",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_shantak",
            title = "Shantak",
            location = "Mi'ihen Highroad, Floating Ruins, Via Infinito",
            detail = "Mi'ihen Highroad: Ch. 1, 2. Floating Ruins: Ch. 2. Via Infinito: cloisters 13 to 15.",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_rukh",
            title = "Rukh",
            location = "Mushroom Rock Road, Floating Ruins, Via Infinito",
            detail = "Mushroom Rock Road, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 50 to 59.",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_zu",
            title = "Zu",
            location = "Mi'ihen Highroad, Bikanel Desert, Via Infinito",
            detail = "Mi'ihen Highroad: Ch. 3, 5. Bikanel Desert: Ch. 2, 3, 5. Via Infinito: cloisters 27 to 29.",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_nashorn",
            title = "Nashorn",
            location = "Bikanel Desert, Calm Lands, Zanarkand Ruins, Via Infinito",
            detail = "Bikanel Desert: Ch. 2. Calm Lands, Zanarkand Ruins: Ch. 1, 2. Via Infinito: cloisters 1 to 3.",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_balivarha",
            title = "Balivarha",
            location = "Moonflow, Thunder Plains, Calm Lands, Floating Ruins, Via Infinito",
            detail = "Moonflow: Ch. 3 to 5. Thunder Plains: Ch. 4, 5. Calm Lands, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 41 to 43.",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_quadricorn",
            title = "Quadricorn",
            location = "Mi'ihen Highroad, Moonflow, Floating Ruins, Via Infinito",
            detail = "Mi'ihen Highroad, Moonflow: Ch. 1, 2. Floating Ruins: Ch. 1. Via Infinito: cloisters 1 to 3.",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_azi_dahaka",
            title = "Azi Dahaka",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 70 to 74, once you've fought it in the Heart of the Farplane. Easiest at the magic barriers on the way to Vegnagun, after beating 10 Guardian Beasts.",
            section = "Sacred Beast"
        ),
        ReferenceItem(
            id = "oversoul_guardian_beast",
            title = "Guardian Beast",
            location = "Zanarkand Ruins, Via Infinito",
            detail = "Zanarkand Ruins: Ch. 1, 3, 5. Via Infinito: cloisters 7 to 9.",
            section = "Sacred Beast"
        ),
        ReferenceItem(
            id = "oversoul_sahagin_prince",
            title = "Sahagin Prince",
            location = "Calm Lands, Via Infinito",
            detail = "Calm Lands: Ch. 5. Via Infinito: cloisters 30 to 32.",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_sahagin",
            title = "Sahagin",
            location = "Besaid Island, Bikanel Desert, Via Infinito",
            detail = "Besaid Island: Ch. 1, 2. Bikanel Desert: Ch. 5. Via Infinito: cloisters 4 to 6.",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_sahagin_chief",
            title = "Sahagin Chief",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 50 to 59.",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_precepts_guard",
            title = "Precepts Guard",
            location = "Bevelle",
            detail = "Ch. 2. Not in the Via Infinito. Go back to the tower puzzle in Bevelle Underground and use the matching tower to fight one.",
            section = "Spirit Beast"
        ),
        ReferenceItem(
            id = "oversoul_mega_tonberry",
            title = "Mega Tonberry",
            location = "Via Infinito",
            detail = "Cloisters 41 to 99. You can also fight one as an exhibition match in the Fiend Arena once you have met it in a cup.",
            section = "Tonberry"
        ),
        ReferenceItem(
            id = "oversoul_tonberry",
            title = "Tonberry",
            location = "Mushroom Rock Road, Via Infinito",
            detail = "Mushroom Rock Road: Ch. 1, 2. Via Infinito: only as fiends you can see on the floor.",
            section = "Tonberry"
        ),
        ReferenceItem(
            id = "oversoul_hug_bug",
            title = "Hug Bug",
            location = "Fiend Colony, Via Infinito",
            detail = "Fiend Colony: Ch. 5. Via Infinito: cloisters 59 to 69.",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_creeper",
            title = "Creeper",
            location = "Fiend Colony, Via Infinito",
            detail = "Fiend Colony: Ch. 5. Via Infinito: cloisters 56 to 69.",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_hexapod",
            title = "Hexapod",
            location = "Fiend Colony, Via Infinito",
            detail = "Fiend Colony: Ch. 5. Via Infinito: cloisters 59 to 69.",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_king_vermin",
            title = "King VERMIN!",
            location = "Fiend Colony, Via Infinito",
            detail = "Fiend Colony: Ch. 5. Via Infinito: cloisters 59 to 69, once you've fought it at the Fiend Colony.",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_assassin_bee",
            title = "Assassin Bee",
            location = "Kilika Island, Mushroom Rock Road, Thunder Plains, Via Infinito",
            detail = "Kilika Island: Ch. 3, 5. Mushroom Rock Road: Ch. 2, 3, 5. Thunder Plains: Ch. 3 to 5. Via Infinito: cloisters 24 to 26.",
            section = "Wasp"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_vespa",
            title = "Vespa",
            location = "Calm Lands, Mt. Gagazet, Floating Ruins, Via Infinito",
            detail = "Calm Lands, Mt. Gagazet, Floating Ruins: Ch. 3, 5. Via Infinito: cloisters 36 to 39.",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_death_dauber",
            title = "Death Dauber",
            location = "Kilika Island, Mushroom Rock Road, Bikanel Desert, Calm Lands, Via Infinito",
            detail = "Kilika Island: Ch. 1. Mushroom Rock Road, Calm Lands: Ch. 1, 2. Bikanel Desert: Ch. 5. Via Infinito: cloisters 4 to 6.",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_aculeate",
            title = "Aculeate",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 3, 5. Via Infinito: cloisters 30 to 32.",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_wasp_queen",
            title = "Wasp Queen",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 5. Via Infinito: cloisters 50 to 59.",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_ultima_weapon",
            title = "Ultima Weapon",
            location = "Calm Lands, Via Infinito",
            detail = "Calm Lands: Ch. 5. Via Infinito: cloisters 47 to 49.",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_paragon",
            title = "Paragon",
            location = "Via Infinito",
            detail = "Cloister 100. You only get one fight, so have the Weapon family ready first: beat 10 Ultima Weapons on cloisters 47 to 49 and run from Omega Weapon.",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_omega_weapon",
            title = "Omega Weapon",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 75 to 79.",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_earth_worm",
            title = "Earth Worm",
            location = "Farplane, Via Infinito",
            detail = "Farplane: Ch. 5. Via Infinito: cloisters 65 to 69.",
            section = "Worm"
        ),
        ReferenceItem(
            id = "oversoul_sand_worm",
            title = "Sand Worm",
            location = "Bikanel Desert, Via Infinito",
            detail = "Bikanel Desert: Ch. 2, 3, 5. Via Infinito: cloisters 24 to 26.",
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
