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
            location = "Calm Lands",
            detail = "",
            section = "Adamant"
        ),
        ReferenceItem(
            id = "oversoul_adamantortoise",
            title = "Adamantortoise",
            location = "Besaid Island",
            detail = "",
            section = "Adamant"
        ),
        ReferenceItem(
            id = "oversoul_boris",
            title = "Boris",
            location = "Mt. Gagazet",
            detail = "",
            section = "Arachnid"
        ),
        ReferenceItem(
            id = "oversoul_aranea",
            title = "Aranea",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Arachnid"
        ),
        ReferenceItem(
            id = "oversoul_ironside",
            title = "Ironside",
            location = "Kilika Island, Zanarkand Ruins",
            detail = "",
            section = "Armor"
        ),
        ReferenceItem(
            id = "oversoul_stalwart",
            title = "Stalwart",
            location = "Kilika Island, Thunder Plains",
            detail = "",
            section = "Armor"
        ),
        ReferenceItem(
            id = "oversoul_kukulcan",
            title = "Kukulcan",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_gucumatz",
            title = "Gucumatz",
            location = "Mushroom Rock Road, Thunder Plains, Bikanel Desert, Zanarkand Ruins",
            detail = "",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_chac",
            title = "Chac",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Basilisk"
        ),
        ReferenceItem(
            id = "oversoul_humbaba",
            title = "Humbaba",
            location = "Thunder Plains",
            detail = "",
            section = "Behemoth"
        ),
        ReferenceItem(
            id = "oversoul_behemoth",
            title = "Behemoth",
            location = "Zanarkand Ruins",
            detail = "",
            section = "Behemoth"
        ),
        ReferenceItem(
            id = "oversoul_peregrine",
            title = "Peregrine",
            location = "Mi'ihen Highroad, Calm Lands",
            detail = "",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_divebeak",
            title = "Divebeak",
            location = "Mi'ihen Highroad, Calm Lands",
            detail = "",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_aquila",
            title = "Aquila",
            location = "Bikanel Desert",
            detail = "",
            section = "Bird"
        ),
        ReferenceItem(
            id = "oversoul_takouba",
            title = "Takouba",
            location = "Moonflow, Mt. Gagazet",
            detail = "",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_king_takouba",
            title = "King Takouba",
            location = "Bikanel Desert",
            detail = "",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_barong",
            title = "Barong",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Blade"
        ),
        ReferenceItem(
            id = "oversoul_detonator",
            title = "Detonator",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_bomb",
            title = "Bomb",
            location = "Mt. Gagazet",
            detail = "",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_volcano",
            title = "Volcano",
            location = "Besaid Island",
            detail = "",
            section = "Bomb"
        ),
        ReferenceItem(
            id = "oversoul_jumbo_cactuar",
            title = "Jumbo Cactuar",
            location = "Bikanel Desert",
            detail = "",
            section = "Cactuar"
        ),
        ReferenceItem(
            id = "oversoul_cactuar",
            title = "Cactuar",
            location = "Bikanel Desert",
            detail = "",
            section = "Cactuar"
        ),
        ReferenceItem(
            id = "oversoul_tentacles",
            title = "Tentacles",
            location = "Macalania Woods",
            detail = "",
            section = "Cephalopod"
        ),
        ReferenceItem(
            id = "oversoul_rhyos",
            title = "Rhyos",
            location = "Thunder Plains, Macalania Woods, Mt. Gagazet",
            detail = "",
            section = "Chimera"
        ),
        ReferenceItem(
            id = "oversoul_protochimera",
            title = "Protochimera",
            location = "Kilika Island, Moonflow, Mt. Gagazet",
            detail = "",
            section = "Chimera"
        ),
        ReferenceItem(
            id = "oversoul_queen_coeurl",
            title = "Queen Coeurl",
            location = "Kilika Island, Luca",
            detail = "",
            section = "Coeurl"
        ),
        ReferenceItem(
            id = "oversoul_coeurl",
            title = "Coeurl",
            location = "Besaid Island, Calm Lands",
            detail = "",
            section = "Coeurl"
        ),
        ReferenceItem(
            id = "oversoul_ysls_zero",
            title = "YSLS-Zero",
            location = "Zanarkand Ruins",
            detail = "",
            section = "Defender"
        ),
        ReferenceItem(
            id = "oversoul_ysls_99",
            title = "YSLS-99",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Defender"
        ),
        ReferenceItem(
            id = "oversoul_dinictus",
            title = "Dinictus",
            location = "Macalania Woods",
            detail = "",
            section = "Dinofish"
        ),
        ReferenceItem(
            id = "oversoul_xiphactinus",
            title = "Xiphactinus",
            location = "Moonflow",
            detail = "",
            section = "Dinofish"
        ),
        ReferenceItem(
            id = "oversoul_zalamander",
            title = "Zalamander",
            location = "Thunder Plains",
            detail = "",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_flame_dragon",
            title = "Flame Dragon",
            location = "Besaid Island, Luca",
            detail = "",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_claret_dragon",
            title = "Claret Dragon",
            location = "Djose Temple",
            detail = "",
            section = "Dragon"
        ),
        ReferenceItem(
            id = "oversoul_spine_drake",
            title = "Spine Drake",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_greater_drake",
            title = "Greater Drake",
            location = "Djose Temple, Mt. Gagazet",
            detail = "",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_lesser_drake",
            title = "Lesser Drake",
            location = "Thunder Plains, Bikanel Desert",
            detail = "",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_bolt_drake",
            title = "Bolt Drake",
            location = "Thunder Plains, Bikanel Desert",
            detail = "",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_elder_drake",
            title = "Elder Drake",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Drake"
        ),
        ReferenceItem(
            id = "oversoul_chocobo_eater",
            title = "Chocobo Eater",
            location = "Mi'ihen Highroad",
            detail = "",
            section = "Eater"
        ),
        ReferenceItem(
            id = "oversoul_anything_eater",
            title = "Anything Eater",
            location = "Calm Lands",
            detail = "",
            section = "Eater"
        ),
        ReferenceItem(
            id = "oversoul_white_elemental",
            title = "White Elemental",
            location = "Zanarkand Ruins",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_gold_elemental",
            title = "Gold Elemental",
            location = "Djose Temple, Thunder Plains, Macalania Woods",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_dark_elemental",
            title = "Dark Elemental",
            location = "Besaid Island, Djose Temple",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_yellow_elemental",
            title = "Yellow Elemental",
            location = "Mt. Gagazet",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_red_elemental",
            title = "Red Elemental",
            location = "Kilika Island, Mushroom Rock Road, Thunder Plains, Macalania Woods",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_blue_elemental",
            title = "Blue Elemental",
            location = "Thunder Plains, Macalania Woods",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_black_elemental",
            title = "Black Elemental",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Elemental"
        ),
        ReferenceItem(
            id = "oversoul_fly_eye",
            title = "Fly Eye",
            location = "Mi'ihen Highroad, Bikanel Desert",
            detail = "",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_grim_gaze",
            title = "Grim Gaze",
            location = "Mt. Gagazet",
            detail = "",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_ahriman",
            title = "Ahriman",
            location = "Calm Lands, Mt. Gagazet",
            detail = "",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_vertigo",
            title = "Vertigo",
            location = "Macalania Woods, Bevelle or Via Infinito",
            detail = "",
            section = "Evil Eye"
        ),
        ReferenceItem(
            id = "oversoul_flan_azul",
            title = "Flan Azul",
            location = "Besaid Island, Moonflow",
            detail = "",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_palido",
            title = "Flan Palido",
            location = "Mi'ihen Highroad, Mt. Gagazet",
            detail = "",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_rojo",
            title = "Flan Rojo",
            location = "Besaid Island, Luca",
            detail = "",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_amarillo",
            title = "Flan Amarillo",
            location = "Bevelle or Via Infinito, Mt. Gagazet",
            detail = "",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_blanco",
            title = "Flan Blanco",
            location = "Moonflow, Macalania Woods, Bevelle or Via Infinito, Calm Lands",
            detail = "",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_flan_azabache",
            title = "Flan Azabache",
            location = "Calm Lands",
            detail = "",
            section = "Flan"
        ),
        ReferenceItem(
            id = "oversoul_mycotoxin",
            title = "Mycotoxin",
            location = "Mi'ihen Highroad, Zanarkand Ruins",
            detail = "",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_big_bully_cap",
            title = "Big Bully Cap",
            location = "Bikanel Desert",
            detail = "",
            section = "Fungus"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_bully_cap",
            title = "Bully Cap",
            location = "Mushroom Rock Road",
            detail = "",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_mushroom_cloud",
            title = "Mushroom Cloud",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Fungus"
        ),
        ReferenceItem(
            id = "oversoul_protean_gel",
            title = "Protean Gel",
            location = "Macalania Woods, Calm Lands",
            detail = "",
            section = "Gel"
        ),
        ReferenceItem(
            id = "oversoul_amorphous_gel",
            title = "Amorphous Gel",
            location = "Macalania Woods, Calm Lands",
            detail = "",
            section = "Gel"
        ),
        ReferenceItem(
            id = "oversoul_georapella",
            title = "Georapella",
            location = "Luca, Sphere Break",
            detail = "",
            section = "Geo"
        ),
        ReferenceItem(
            id = "oversoul_deep_haizhe",
            title = "Deep Haizhe",
            location = "Macalania Woods",
            detail = "",
            section = "Haizhe"
        ),
        ReferenceItem(
            id = "oversoul_haizhe",
            title = "Haizhe",
            location = "Macalania Woods",
            detail = "",
            section = "Haizhe"
        ),
        ReferenceItem(
            id = "oversoul_sallet",
            title = "Sallet",
            location = "Besaid Island, Djose Temple, Macalania Woods",
            detail = "",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_barbuta",
            title = "Barbuta",
            location = "Besaid Island, Mi'ihen Highroad, Moonflow, Thunder Plains, Macalania Woods",
            detail = "",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_bascinet",
            title = "Bascinet",
            location = "Mt. Gagazet",
            detail = "",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_bicocette",
            title = "Bicocette",
            location = "Thunder Plains, Mt. Gagazet",
            detail = "",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_armet",
            title = "Armet",
            location = "Thunder Plains",
            detail = "",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_heavy_sallet",
            title = "Heavy Sallet",
            location = "Bikanel Desert",
            detail = "",
            section = "Helm"
        ),
        ReferenceItem(
            id = "oversoul_shell_shocker",
            title = "Shell Shocker",
            location = "Moonflow",
            detail = "",
            section = "Hermit"
        ),
        ReferenceItem(
            id = "oversoul_concherer",
            title = "Concherer",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Hermit"
        ),
        ReferenceItem(
            id = "oversoul_iron_giant",
            title = "Iron Giant",
            location = "Besaid Island, Mi'ihen Highroad",
            detail = "",
            section = "Iron Giant"
        ),
        ReferenceItem(
            id = "oversoul_gemini",
            title = "Gemini",
            location = "Via Infinito",
            detail = "",
            section = "Iron Giant"
        ),
        ReferenceItem(
            id = "oversoul_coyote",
            title = "Coyote",
            location = "Besaid Island, Mushroom Rock Road",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_killer_hound",
            title = "Killer Hound",
            location = "Bikanel Desert",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_canis_major",
            title = "Canis Major",
            location = "Bikanel Desert",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_tindalos",
            title = "Tindalos",
            location = "Besaid Island, Djose Temple",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_wild_wolf",
            title = "Wild Wolf",
            location = "Mi'ihen Highroad, Calm Lands",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_white_fang",
            title = "White Fang",
            location = "Mt. Gagazet",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_lupus",
            title = "Lupus",
            location = "Mushroom Rock Road, Mt. Gagazet",
            detail = "",
            section = "Lupine"
        ),
        ReferenceItem(
            id = "oversoul_great_malboro",
            title = "Great Malboro",
            location = "Besaid Island",
            detail = "",
            section = "Malboro"
        ),
        ReferenceItem(
            id = "oversoul_malboro",
            title = "Malboro",
            location = "Besaid Island, Thunder Plains",
            detail = "",
            section = "Malboro"
        ),
        ReferenceItem(
            id = "oversoul_ochu",
            title = "Ochu",
            location = "Thunder Plains",
            detail = "",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_flailing_ochu",
            title = "Flailing Ochu",
            location = "Zanarkand Ruins",
            detail = "",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_drowsy_ochu",
            title = "Drowsy Ochu",
            location = "Mushroom Rock Road",
            detail = "",
            section = "Ochu"
        ),
        ReferenceItem(
            id = "oversoul_gigas",
            title = "Gigas",
            location = "Mt. Gagazet",
            detail = "",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_hrimthurs",
            title = "Hrimthurs",
            location = "Bikanel Desert",
            detail = "",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_gug",
            title = "Gug",
            location = "Djose Temple",
            detail = "",
            section = "Ogre"
        ),
        ReferenceItem(
            id = "oversoul_purpurea",
            title = "Purpurea",
            location = "Besaid Island, Mi'ihen Highroad",
            detail = "",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_leucophylla",
            title = "Leucophylla",
            location = "Calm Lands",
            detail = "",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_cephalotus",
            title = "Cephalotus",
            location = "Besaid Island, Mi'ihen Highroad",
            detail = "",
            section = "Plant"
        ),
        ReferenceItem(
            id = "oversoul_gecko",
            title = "Gecko",
            location = "Zanarkand Ruins",
            detail = "",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_agama",
            title = "Agama",
            location = "Djose Temple, Moonflow",
            detail = "",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_anole",
            title = "Anole",
            location = "Thunder Plains, Zanarkand Ruins",
            detail = "",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_lacerta",
            title = "Lacerta",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_skink",
            title = "Skink",
            location = "Djose Temple, Bevelle or Via Infinito",
            detail = "",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_archaeothyris",
            title = "Archaeothyris",
            location = "Mushroom Rock Road, Djose Temple, Moonflow",
            detail = "",
            section = "Reptile"
        ),
        ReferenceItem(
            id = "oversoul_shantak",
            title = "Shantak",
            location = "Mi'ihen Highroad",
            detail = "",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_rukh",
            title = "Rukh",
            location = "Djose Temple, Mt. Gagazet",
            detail = "",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_zu",
            title = "Zu",
            location = "Mi'ihen Highroad, Bikanel Desert",
            detail = "",
            section = "Roc"
        ),
        ReferenceItem(
            id = "oversoul_nashorn",
            title = "Nashorn",
            location = "Calm Lands, Zanarkand Ruins",
            detail = "",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_balivarha",
            title = "Balivarha",
            location = "Moonflow, Thunder Plains, Mt. Gagazet",
            detail = "",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_quadricorn",
            title = "Quadricorn",
            location = "Mi'ihen Highroad, Moonflow",
            detail = "",
            section = "Ruminant"
        ),
        ReferenceItem(
            id = "oversoul_azi_dahaka",
            title = "Azi Dahaka",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Sacred Beast"
        ),
        ReferenceItem(
            id = "oversoul_guardian_beast",
            title = "Guardian Beast",
            location = "Zanarkand Ruins",
            detail = "",
            section = "Sacred Beast"
        ),
        ReferenceItem(
            id = "oversoul_sahagin_prince",
            title = "Sahagin Prince",
            location = "Calm Lands",
            detail = "",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_sahagin",
            title = "Sahagin",
            location = "Besaid Island, Luca",
            detail = "",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_sahagin_chief",
            title = "Sahagin Chief",
            location = "Bikanel Desert",
            detail = "",
            section = "Sahagin"
        ),
        ReferenceItem(
            id = "oversoul_precepts_guard",
            title = "Precepts Guard",
            location = "Via Infinito",
            detail = "",
            section = "Spirit Beast"
        ),
        ReferenceItem(
            id = "oversoul_mega_tonberry",
            title = "Mega Tonberry",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Tonberry"
        ),
        ReferenceItem(
            id = "oversoul_tonberry",
            title = "Tonberry",
            location = "Mushroom Rock Road",
            detail = "",
            section = "Tonberry"
        ),
        ReferenceItem(
            id = "oversoul_hug_bug",
            title = "Hug Bug",
            location = "Mi'ihen Highroad",
            detail = "",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_creeper",
            title = "Creeper",
            location = "Mi'ihen Highroad",
            detail = "",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_hexapod",
            title = "Hexapod",
            location = "Mi'ihen Highroad",
            detail = "",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_king_vermin",
            title = "King VERMIN!",
            location = "Mi'ihen Highroad",
            detail = "",
            section = "Vermin"
        ),
        ReferenceItem(
            id = "oversoul_assassin_bee",
            title = "Assassin Bee",
            location = "Kilika Island, Djose Temple, Thunder Plains",
            detail = "",
            section = "Wasp"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "oversoul_vespa",
            title = "Vespa",
            location = "Calm Lands, Mt. Gagazet",
            detail = "",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_death_dauber",
            title = "Death Dauber",
            location = "Kilika Island, Djose Temple, Calm Lands",
            detail = "",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_aculeate",
            title = "Aculeate",
            location = "Bikanel Desert",
            detail = "",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_wasp_queen",
            title = "Wasp Queen",
            location = "Bikanel Desert",
            detail = "",
            section = "Wasp"
        ),
        ReferenceItem(
            id = "oversoul_ultima_weapon",
            title = "Ultima Weapon",
            location = "Via Infinito",
            detail = "",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_paragon",
            title = "Paragon",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_omega_weapon",
            title = "Omega Weapon",
            location = "Fiend Arena or the Via Infinito",
            detail = "",
            section = "Weapon"
        ),
        ReferenceItem(
            id = "oversoul_earth_worm",
            title = "Earth Worm",
            location = "Via Infinito",
            detail = "",
            section = "Worm"
        ),
        ReferenceItem(
            id = "oversoul_sand_worm",
            title = "Sand Worm",
            location = "Via Infinito",
            detail = "",
            section = "Worm"
        ),
        ReferenceItem(
            id = "oversoul_critical_bug",
            title = "Critical Bug",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Always oversouled or unique"
        ),
        ReferenceItem(
            id = "oversoul_insect_matriarch",
            title = "Insect Matriarch",
            location = "Bevelle or Via Infinito",
            detail = "",
            section = "Always oversouled or unique"
        )
    )
}
