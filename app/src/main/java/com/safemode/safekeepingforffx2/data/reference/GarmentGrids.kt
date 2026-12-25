package com.safemode.safekeepingforffx2.data.reference

/**
 * All 64 garment grids: 60 from the original game and four from the Fiend Arena.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object GarmentGrids {

    const val CATEGORY_ID = "garment_grids"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Garment Grids",
        note = "Two grids only exist on the New Yevon path: Shining Mirror and Blood of the Beast. New Game Plus keeps your grids, so collect those on another run.",
        items = part1() + part2()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "grid_first_steps",
            title = "First Steps",
            location = "Luca",
            detail = "Yours after the first fight with Logos and Ormi.",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "grid_vanguard",
            title = "Vanguard",
            location = "Celsius",
            detail = "Ask Shinra for his Garment Grid tutorial. On equip: Strength and Magic +5. Gates: Strength +5 (x2), Magic +5 (x2).",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "grid_bum_rush",
            title = "Bum Rush",
            location = "Celsius",
            detail = "Collect all three syndicate uniforms in Chapter 2. On equip: Strength and Magic +10. Gates: Strength +10 (x2), Magic +10 (x2).",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "grid_undying_storm",
            title = "Undying Storm",
            location = "Mi'ihen Highroad",
            detail = "Destroy at least seven groups in Machina Mayhem. On equip: Strength and Magic +15. Gates: Strength +15 (x2), Magic +15 (x2).",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_MIIHEN
        ),
        ReferenceItem(
            id = "grid_flash_of_steel",
            title = "Flash of Steel",
            location = "Calm Lands",
            detail = "Prize counter, 200,000 credits. Needs Argent as your Publicity company at level 5 and the Calm Lands episode complete. On equip: Strength and Magic +20. Gates: Strength +20 (x2), Magic +20 (x2).",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "grid_protection_halo",
            title = "Protection Halo",
            location = "Besaid Cave",
            detail = "Beat Flame Dragon in the mission to find Wakka. On equip: Defense and Magic Defense +5. Gates: Defense +5 (x2), Magic Defense +5 (x2).",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "grid_hour_of_need",
            title = "Hour of Need",
            location = "Bikanel Desert - Oasis",
            detail = "Beat Logos and his goons for the desert uniform. On equip: Defense and Magic Defense +10. Gates: Defense +10 (x2), Magic Defense +10 (x2).",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "grid_unwavering_guard",
            title = "Unwavering Guard",
            location = "Djose Temple",
            detail = "Beat Ixion. On equip: Defense and Magic Defense +15. Gates: Defense +15 (x2), Magic Defense +15 (x2).",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "grid_valiant_lustre",
            title = "Valiant Lustre",
            location = "Thunder Plains",
            detail = "Beat Humbaba at the end of the tower mission. On equip: Defense and Magic Defense +20. Gates: Defense +20 (x2), Magic Defense +20 (x2).",
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "grid_highroad_winds",
            title = "Highroad Winds",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Finish Clean Sweep to open the ranch. On equip: First Strike. Gates: Slowproof, Stopproof, Use Haste, SOS Haste.",
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "grid_mounted_assault",
            title = "Mounted Assault",
            location = "Chocobo Ranch",
            detail = "Random reward when a dispatched chocobo comes back empty-handed without full Heart. Timid chocobos sent to the Calm Lands or Djose do this most. On equip: First Strike. Gates: Slowproof, Stopproof, Use Hastega, Auto-Haste.",
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "grid_heart_of_flame",
            title = "Heart of Flame",
            location = "Mushroom Rock Road",
            detail = "Finish Foggy Fiend Frenzy. On equip: Fire Eater, Use Fire. Gates: Firestrike, Use Fira, Use Firaga.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "grid_ice_queen",
            title = "Ice Queen",
            location = "Macalania Woods",
            detail = "Finish the chase after O'aka in Chapter 1, or in Chapter 2 if you left it. On equip: Ice Eater, Use Blizzard. Gates: Icestrike, Use Blizzara, Use Blizzaga.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "grid_thunder_spawn",
            title = "Thunder Spawn",
            location = "Luca - Dock 5",
            detail = "Chest at the far end of the dock in Chapter 1 or 2. It is there again in Chapter 5, but harder to see. On equip: Lightning Eater, Use Thunder. Gates: Lightning Strike, Use Thundara, Use Thundaga.",
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "grid_menace_of_the_deep",
            title = "Menace of the Deep",
            location = "Kilika Island",
            detail = "Give the right passwords during the Awesome Sphere heist and get to the temple without fighting a single guard. On equip: Water Eater, Use Water. Gates: Waterstrike, Use Watera, Use Waterga.",
            caution = Caution.Missable,
            storyStage = StoryStage.AWESOME_SPHERE
        ),
        ReferenceItem(
            id = "grid_downtrodder",
            title = "Downtrodder",
            location = "Bevelle Underground",
            detail = "In the labyrinth, turn right at the first crossing and jump the gap to a chest. On equip: Gravity Eater. Gates: Gravitystrike, Use Demi, Double HP.",
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "grid_sacred_beast",
            title = "Sacred Beast",
            location = "Mt. Gagazet",
            detail = "Get Gagazet's Episode Complete. In Chapter 3 you must advise Lian and Ayde on the Thunder Plains and beat Garik. On equip: Holy Eater. Gates: Holystrike, Use Holy.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "grid_tetra_master",
            title = "Tetra Master",
            location = "Cavern of the Stolen Fayth",
            detail = "Rescue all fifteen tourists and beat Yojimbo. On equip: Tetrastrike. Gates: Fire Eater, Ice Eater, Lightning Eater, Water Eater.",
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "grid_restless_sleep",
            title = "Restless Sleep",
            location = "Youth League Headquarters",
            detail = "After the mission, drop off the narrow path on the east side to reach a chest. Chapter 1 only. On equip: Use Sleep & Bio. Gates: Sleepproof, Sleeptouch, Poisonproof, Poisontouch.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "grid_still_of_night",
            title = "Still of Night",
            location = "Bikanel Desert",
            detail = "Bring Gippal's letter from Djose and finish your first dig. On equip: Use Silence & Blind. Gates: Silenceproof, Silencetouch, Darkproof, Darktouch.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "grid_mortal_coil",
            title = "Mortal Coil",
            location = "Besaid Island",
            detail = "Score 1,150 in Gunner's Gauntlet. On equip: Itchproof. Gates: Curseproof, Stoneproof, Stonetouch, Use Break.",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "grid_raging_giant",
            title = "Raging Giant",
            location = "Besaid Cave",
            detail = "Chest behind the second locked door. Needs the Besaid Key from the Calm Lands gorge and the second set of digits. On equip: Use Confuse. Gates: Confuseproof, Confusetouch, Berserkproof, Berserktouch.",
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "grid_bitter_farewell",
            title = "Bitter Farewell",
            location = "Macalania Woods",
            detail = "Find the spirit musicians, then talk to the Hypello at the south entrance. On equip: Use Death & Doom. Gates: Deathproof, Deathtouch, Doomproof, Doomtouch.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "grid_selene_guard",
            title = "Selene Guard",
            location = "Mi'ihen Highroad",
            detail = "Reach the end of the chocobo chase before the timer runs out and beat Chocobo Eater. On equip: SOS Shell, Use Shell. Gates: Auto-Shell.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "grid_helios_guard",
            title = "Helios Guard",
            location = "Moonflow",
            detail = "Get the wagon home with every piece of luggage still on it. On equip: SOS Protect, Use Protect. Gates: Auto-Protect.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "grid_shining_mirror",
            title = "Shining Mirror",
            location = "Mushroom Rock Road",
            detail = "Beat Elma in the mission to get into headquarters. New Yevon path only. On equip: Piercing Magic, Use Reflect. Gates: Auto-Reflect.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "grid_covetous",
            title = "Covetous",
            location = "Luca",
            detail = "Say yes to Shelinda's interview. Gates: Use Drain, Use Osmose.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_KILIKA
        ),
        ReferenceItem(
            id = "grid_disaster_in_bloom",
            title = "Disaster in Bloom",
            location = "Calm Lands",
            detail = "Prize counter, 200,000 credits. Needs Open Air as your Publicity company at level 5 and the Calm Lands episode complete. Gates: Sleeptouch, Silencetouch, Darktouch, Poisontouch, Stonetouch.",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "grid_scourgebane",
            title = "Scourgebane",
            location = "Bevelle",
            detail = "Talk to Maroda to get Bevelle's Episode Complete. Gates: Sleep and Poison proof, Silence and Darkness proof, Confusion and Berserk proof, Curse and Itchy proof.",
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "grid_healing_wind",
            title = "Healing Wind",
            location = "Luca",
            detail = "Finish the concert flashback mission. On equip: Use Cure. Gates: Use Cura, Use Curaga.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "grid_heart_reborn",
            title = "Heart Reborn",
            location = "Zanarkand Ruins",
            detail = "Work out the monkey clue in the dome, and when you're asked the meaning of life, answer by asking if it's Isaaru. On equip: Use Life & Cure. Gates: Use Cura, Use Curaga.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "grid_healing_light",
            title = "Healing Light",
            location = "Chateau Leblanc",
            detail = "Beat Leblanc, Logos and Ormi at the end of the Chateau mission. On equip: Use Cure. Gates: Use Cura, Use Life, Use Curaga, Use Full-Cure.",
            caution = Caution.Missable,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "grid_immortal_soul",
            title = "Immortal Soul",
            location = "Road to the Farplane",
            detail = "Beat Anima. On equip: Use Life & Cure. Gates: Use Cura, Use Curaga, Use Full-Life.",
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "grid_wishbringer",
            title = "Wishbringer",
            location = "Mt. Gagazet",
            detail = "Beat Garik in the Battle Blockade mission. On equip: HP Stroll, Use Regen. Gates: Use Curaga, Auto-Regen.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "grid_strength_of_one",
            title = "Strength of One",
            location = "Chocobo Ranch",
            detail = "Random reward when a dispatched chocobo comes back empty-handed without full Heart. On equip: Strength +10. Gates: Strength +15.",
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "grid_seething_cauldron",
            title = "Seething Cauldron",
            location = "Moonflow",
            detail = "Sell at least six of Tobli's ten tickets without losing money. On equip: Magic +10. Gates: Magic +15.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_MOONFLOW
        ),
        ReferenceItem(
            id = "grid_stonehewn",
            title = "Stonehewn",
            location = "Mt. Gagazet",
            detail = "Beat Ormi after the hot springs. On equip: Defense +10. Gates: Defense +15.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "grid_enigma_plate",
            title = "Enigma Plate",
            location = "Besaid Island",
            detail = "Score 500 in Gunner's Gauntlet. On equip: Magic Defense +10. Gates: Magic Defense +15.",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "grid_howling_wind",
            title = "Howling Wind",
            location = "Macalania Woods",
            detail = "Find all five musicians in Chapter 2. In Chapter 3 talk to all three at the second spring, then look at the small Amorphous Gel there. On equip: Agility +5. Gates: Agility +5.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "grid_ray_of_hope",
            title = "Ray of Hope",
            location = "Macalania Woods",
            detail = "Get the Macalania Woods Episode Complete. On equip: Luck +30. Gates: Luck +30.",
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "grid_pride_of_the_sword",
            title = "Pride of the Sword",
            location = "Lake Macalania",
            detail = "Defend the travel agency. On equip: Use Swordplay. Gates: Strength +15, Swordplay wait down.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "grid_samurais_honor",
            title = "Samurai's Honor",
            location = "Thunder Plains",
            detail = "Visit all ten lightning towers and calibrate at least five of them perfectly, then talk to the technician. On equip: Use Bushido. Gates: Strength +15, Bushido wait down.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "grid_blood_of_the_beast",
            title = "Blood of the Beast",
            location = "Bevelle Underground",
            detail = "Before you finish both Besaid and Kilika, go down to Bevelle Limbo and tell Pacce to go for it. New Yevon path only. On equip: Use Instinct. Gates: Strength +15, Instinct wait down.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            storyStage = StoryStage.CH3_DJOSE
        ),
        ReferenceItem(
            id = "grid_chaos_maelstrom",
            title = "Chaos Maelstrom",
            location = "Kilika Port",
            detail = "Catch all 13 squatter monkeys in Kilika Woods, then talk to the woman in blue in the southeast corner of the port. On equip: Use Arcana. Gates: Magic +15, Arcana wait down.",
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "grid_white_signet",
            title = "White Signet",
            location = "Luca",
            detail = "Beat the Pet Core Sphere player at Sphere Break and use a coin with an Item or Rare Item trait in a combo. On equip: Use White Magic. Gates: Magic +15, White Magic wait down.",
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "grid_black_tabard",
            title = "Black Tabard",
            location = "Moonflow",
            detail = "Catch Tobli in Chapter 4. On equip: Use Black Magic. Gates: Magic +15, Black Magic wait down.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH4_MOONFLOW
        ),
        ReferenceItem(
            id = "grid_mercurial_strike",
            title = "Mercurial Strike",
            location = "Bikanel Desert",
            detail = "Beat Angra Mainyu. Gates: Swordplay wait down, Bushido wait down, Instinct wait down.",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "grid_tricks_of_the_trade",
            title = "Tricks of the Trade",
            location = "Kilika Island",
            detail = "Get Kilika's Episode Complete. Gates: Black Magic wait down, White Magic wait down, Arcana wait down.",
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "grid_horn_of_plenty",
            title = "Horn of Plenty",
            location = "Bikanel Desert",
            detail = "Send a chocobo to Bikanel to open the Central Expanse, dig up the Desert Key and use it on the locked chest at the camp. On equip: Use Nab Gil. Gates: Gillionaire.",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "grid_treasure_hunt",
            title = "Treasure Hunt",
            location = "Luca",
            detail = "Beat Shinra at Sphere Break and use a coin with an Item or Rare Item trait in a combo. On equip: Use Mug. Gates: Double Items.",
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "grid_tempered_will",
            title = "Tempered Will",
            location = "Guadosalam",
            detail = "Meet Lian and Ayde in Chapter 2, advise them in Chapter 3 and beat Garik in Chapter 3. After Guadosalam's episode ends, talk to Tromell and search the locked house. Gates: Double HP, Double MP.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "grid_covenant_of_growth",
            title = "Covenant of Growth",
            location = "Cactuar Hollow",
            detail = "Beat Frailea, the last gatekeeper. Gates: Double AP, Double EXP.",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "grid_salvation_promised",
            title = "Salvation Promised",
            location = "Thunder Plains - New Cave",
            detail = "Chest reached by solving the wall puzzle after Machina Panzer. On equip: Use White Magic. Gates: Use Auto-Life.",
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "grid_conflagration",
            title = "Conflagration",
            location = "Mt. Gagazet",
            detail = "See Lian and Ayde through from Chapter 2, get Gagazet's Episode Complete, then talk to them at the statue. On equip: Use Black Magic. Gates: Use Flare.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "grid_supreme_light",
            title = "Supreme Light",
            location = "Den of Woe",
            detail = "Beat every boss inside. You need all ten Crimson Spheres to get in. On equip: Use White Magic. Gates: Use Auto-Life, Use Holy.",
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "grid_megiddo",
            title = "Megiddo",
            location = "Farplane Abyss",
            detail = "Reach the abyss by all five routes: Besaid, Kilika, Djose, Bevelle and the Calm Lands. On equip: Use Black Magic. Gates: Use Flare, Use Ultima.",
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "grid_unerring_path",
            title = "Unerring Path",
            location = "Macalania, Djose or Bikanel",
            detail = "Comes with the first special dressphere you receive.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "grid_font_of_power",
            title = "Font of Power",
            location = "Fiend Colony",
            detail = "Beat King VERMIN! On equip: Half MP Cost. Gates: Magic +15, One MP Cost.",
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "grid_higher_power",
            title = "Higher Power",
            location = "Ruin Depths",
            detail = "Reach the Amazing Chocobo at the end of the dungeon. On equip: Break HP Limit. Gates: Break Damage Limit.",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "grid_the_end",
            title = "The End",
            location = "Celsius",
            detail = "See every fiend and oversoul in Shinra's Bestiary. On equip: Break HP Limit. Gates: Break Damage Limit, Use Finale.",
            storyStage = StoryStage.CH5_ROAD
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "grid_intrepid",
            title = "Intrepid",
            location = "Celsius - Fiend Arena",
            detail = "Win the Standard Cup three times. On equip: No EXP. Gates: AP x 3.",
            section = "From the Fiend Arena",
            storyStage = StoryStage.LUCA_PROLOGUE,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "grid_abominable",
            title = "Abominable",
            location = "Celsius - Fiend Arena",
            detail = "Win the Grand Cup: Hard once. On equip: Itchyproof. Gates: Sleep and Poison proof, Petrification and Death proof, Confusion and Berserk proof, Silence and Darkness proof, Ribbon.",
            section = "From the Fiend Arena",
            storyStage = StoryStage.CH2_CELSIUS,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "grid_peerless",
            title = "Peerless",
            location = "Celsius - Fiend Arena",
            detail = "Win the Aeon Cup three times. Gates: Always crit., Magic boost, Break Damage Limit, Auto-Haste.",
            section = "From the Fiend Arena",
            storyStage = StoryStage.CH5_CELSIUS,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "grid_last_resort",
            title = "Last Resort",
            location = "Celsius - Creature Creator",
            detail = "Finish Almighty Shinra's tale and release him. Gates: MP Cost 0, Always crit., Magic Boost, Break Damage Limit, Hidden Hero Drink.",
            section = "From the Fiend Arena",
            storyStage = StoryStage.CH5_ROAD,
            requiresInternational = true
        )
    )
}
