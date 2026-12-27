package com.safemode.safekeepingforffx2.data.reference

/**
 * Every accessory, what it does and every known way to get it.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Accessories {

    const val CATEGORY_ID = "accessories"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Accessories",
        note = "No trophy needs these. Track them if you want one of everything.",
        collapsible = true,
        items = part1() + part2() + part3()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "accessory_iron_bangle",
            title = "Iron Bangle",
            location = "Chest, Shop, Drop, Steal",
            detail = "Max HP +20%. Chest: Mi'ihen Highroad (Ch. 1). Shop: Mi'ihen Highroad (Ch. 1, 2), 500 gil; Calm Lands (Ch. 1, 2), 500 gil; Zanarkand Dome (Ch. 1, 2), 500 gil. Drop: Ormi (Djose). Steal: Ormi (Luca); Shell Shocker.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_titanium_bangle",
            title = "Titanium Bangle",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Max HP +40%. Chest: Mi'ihen Highroad (Ch. 5). Shop: Mi'ihen Highroad (Ch. 3, 5), 3,000 gil; Calm Lands (Ch. 3, 5), 3,000 gil; Zanarkand Dome (Ch. 3), 3,000 gil; Open Air, Inc., 2,500 credits. Drop: Shell Shocker. Steal: Shell Shocker (Fiend Arena). Prize: Level 4 chocobo to Kilika; Standard Cup (Fiend Arena); Gunner's Gauntlet.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_mythril_bangle",
            title = "Mythril Bangle",
            location = "Chest, Drop, Steal, Prize",
            detail = "Max HP +60%. Chest: Youth League Headquarters (Ch. 2); Zanarkand Dome (Ch. 3); Ruin Depths. Drop: Sand Worm; Earth Worm (Oversoul); Aranea; Vegnagun (leg). Steal: Shell Shocker (Oversoul); Ronso Youth. Prize: Blitzball; Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_crystal_bangle",
            title = "Crystal Bangle",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Max HP +100%. Chest: Youth League Headquarters (Ch. 5). Drop: Sand Worm (Oversoul); Ultima Weapon (Oversoul); Machina Panzer; Aranea (Oversoul). Bribe: Earth Worm (Oversoul); Balivarha (Oversoul). Prize: Blitzball; Aeon Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_silver_bracer",
            title = "Silver Bracer",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Max MP +40%. Chest: Macalania Woods (Ch. 2); Mi'ihen Highroad (Ch. 3). Shop: Mi'ihen Highroad (Ch. 1, 2), 500 gil; Calm Lands (Ch. 1, 2), 500 gil; Zanarkand Dome (Ch. 1, 2), 500 gil. Drop: Logos (Djose Highroad). Steal: Leblanc. Prize: Level 2 chocobo to Mi'ihen Highroad; Gunner's Gauntlet; Standard Cup (Fiend Arena); Tower Calibration (Thunder Plains).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_gold_bracer",
            title = "Gold Bracer",
            location = "Chest, Shop, Prize",
            detail = "Max MP +60%. Chest: Macalania Woods (Ch. 3). Shop: Mi'ihen Highroad (Ch. 3, 5), 4,000 gil; Calm Lands (Ch. 3, 5), 4,000 gil; Zanarkand Dome (Ch. 3), 4,000 gil; Open Air, Inc., 2,500 credits. Prize: Level 3 chocobo to Mi'ihen Highroad; Blitzball; Standard Cup: Hard (Fiend Arena); Tower Calibration (Thunder Plains).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_rune_bracer",
            title = "Rune Bracer",
            location = "Chest, Drop, Steal, Bribe, Prize",
            detail = "Max MP +100%. Chest: Macalania Woods (Ch. 5); Ruin Depths; Flan Azabache Fiend Tale. Drop: Ultima Weapon. Steal: Black Elemental. Bribe: Flan Blanco (Oversoul). Prize: Level 4 chocobo to Mi'ihen Highroad; Aeon Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_wristband",
            title = "Wristband",
            location = "Chest, Shop, Drop",
            detail = "Strength +10. Chest: Djose Temple (Ch. 3). Shop: Calm Lands (Ch. 1, 2), 1,000 gil. Drop: YSLS-Zero.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_power_wrist",
            title = "Power Wrist",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Strength +20. Chest: Djose Temple (Ch. 5). Shop: Calm Lands Agency (Ch. 3, 5), 6,000 gil; Open Air, Inc., 1,500 credits. Drop: Gug. Steal: Yojimbo. Prize: Tower Calibration (Thunder Plains); Gunner's Gauntlet; Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_hyper_wrist",
            title = "Hyper Wrist",
            location = "Chest, Shop, Drop, Prize",
            detail = "Strength +30. Chest: Djose Temple (Ch. 5); Thunder Plains - New Cave (Ch. 5). Shop: Open Air, Inc., 5,000 credits. Drop: YSLS-Zero (Oversoul); Gug (Oversoul). Prize: Tower Calibration (Thunder Plains); Blitzball; Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_power_gloves",
            title = "Power Gloves",
            location = "Drop, Steal, Bribe, Prize",
            detail = "Strength +40. Drop: Mega Tonberry; King VERMIN!; Anything Eater. Steal: YSLS-99 (Oversoul). Bribe: Gigas (Oversoul); Gug; Hrimthurs (Oversoul). Prize: Dig in the Bikanel Desert; Tower Calibration (Thunder Plains); Blitzball; Cactuar Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_kaiser_knuckles",
            title = "Kaiser Knuckles",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Strength +50. Chest: Guadosalam - Tobli Productions (Ch. 5, needs Episode Complete in Moonflow and Guadosalam); Gigas Fiend Tale. Drop: Gippal. Bribe: Gigas (Oversoul); Gug; Anything Eater (Oversoul). Prize: Aeon Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_mythril_gloves",
            title = "Mythril Gloves",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Defense +20. Shop: Zanarkand Dome (Ch. 1, 2), 1,000 gil; Open Air, Inc., 750 credits. Drop: Sand Worm; Shell Shocker (Fiend Arena). Steal: YSLS-99; YSLS-Zero; Shell Shocker. Bribe: Iron Giant (Oversoul). Prize: Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_diamond_gloves",
            title = "Diamond Gloves",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Defense +40. Chest: New Cave (Ch. 5). Shop: Zanarkand Dome (Ch. 3), 6,000 gil. Drop: YSLS-99 (Oversoul); Shell Shocker (Fiend Arena). Steal: YSLS-Zero (Oversoul); Stalwart (Oversoul). Bribe: YSLS-99 (Fiend Arena). Prize: Gunner's Gauntlet; Blitzball.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_crystal_gloves",
            title = "Crystal Gloves",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Defense +60. Chest: Bevelle Temple (Ch. 3). Drop: Shiva; Sandy; Adamantortoise (Oversoul); Concherer. Bribe: Adamantoise (Fiend Arena). Prize: Cactuar Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_amulet",
            title = "Amulet",
            location = "Shop, Drop, Steal",
            detail = "Magic +10. Shop: Calm Lands (Ch. 1, 2), 1,000 gil. Drop: Guardian Beast. Steal: League Mage.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_tarot_card",
            title = "Tarot Card",
            location = "Shop, Drop, Steal, Prize",
            detail = "Magic +20. Shop: Calm Lands (Ch. 3, 5), 6,000 gil; Argent, Inc., 1,500 credits. Drop: Guardian Beast (Fiend Arena). Steal: Vertigo (Oversoul). Prize: Tower Calibration (Thunder Plains); Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_talisman",
            title = "Talisman",
            location = "Chest, Drop, Steal, Bribe, Prize",
            detail = "Magic +30. Chest: Thunder Plains - New Cave (Ch. 5). Drop: Azi Dahaka; Guardian Beast (Fiend Arena). Steal: Azi Dahaka (Oversoul). Bribe: League Mage. Prize: Tower Calibration (Thunder Plains); Blitzball; Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_pixie_dust",
            title = "Pixie Dust",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Magic +40. Chest: Calm Lands - Ruin Depths. Shop: Argent, Inc., 5,000 credits. Drop: Guardian Beast (Oversoul); Cindy; Sandy; Chac. Steal: Grim Gaze (Oversoul). Prize: Tower Calibration (Thunder Plains); Blitzball; Cactuar Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_crystal_ball",
            title = "Crystal Ball",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Magic +50. Chest: Guadosalam - Tobli Productions (Ch. 5, needs Episode Concluded in Moonflow and Mt. Gagazet); Zu Fiend Tale. Drop: Baralai (Den of Woe); Chac (Oversoul). Bribe: Dark Elemental (Oversoul); Seymour (Fiend Arena). Prize: Aeon Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_defense_veil",
            title = "Defense Veil",
            location = "Shop, Drop, Steal, Prize",
            detail = "Magic Defense +20. Shop: Zanarkand Dome (Ch. 1, 2), 1,000 gil; Argent, Inc., 750 credits. Drop: Ormi (Chateau Leblanc; Ch. 2). Steal: YSLS-99; Guardian Beast; Guardian Beast (Fiend Arena). Prize: Standard Cup: Hard (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_mystery_veil",
            title = "Mystery Veil",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Magic Defense +40. Chest: New Cave (Ch. 5). Shop: Zanarkand Dome (Ch. 3), 6,000 gil. Drop: Dark Elemental (Oversoul). Steal: Adamantoise (Oversoul); Guardian Beast (Oversoul); Guardian Beast (Fiend Arena); Salamander (Fiend Arena). Bribe: YSLS-99 (Fiend Arena). Prize: Blitzball.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_oath_veil",
            title = "Oath Veil",
            location = "Chest, Steal, Bribe, Prize",
            detail = "Magic Defense +60. Chest: Bevelle Temple (Ch. 3); Bevelle Underground (Ch. 5). Steal: Machina Panzer; Adamantortoise (Oversoul). Bribe: Guardian Beast; Guardian Beast (Fiend Arena). Prize: Cactuar Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_gauntlets",
            title = "Gauntlets",
            location = "Shop, Steal",
            detail = "Strength +5, Defense +5. Shop: Mi'ihen Highroad (Ch. 1, 2), 2,500 gil. Steal: Stalwart; Ormi.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_muscle_belt",
            title = "Muscle Belt",
            location = "Chest, Shop, Drop, Steal",
            detail = "Strength +10, Defense +10. Chest: Mt. Gagazet (Ch. 1; beat Leblanc Syndicate in prologue mission); Mi'ihen Highroad (Ch. 2). Shop: Mi'ihen Highroad (Ch. 3, 5), 4,000 gil. Drop: Gigas; Yaibal. Steal: Adamantoise.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_black_belt",
            title = "Black Belt",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Strength +20, Defense +20. Chest: Mi'ihen Highroad (Ch. 5). Shop: Open Air, Inc., 5,000 credits. Drop: Adamantoise (Oversoul). Steal: Adamantortoise; Stalwart (Fiend Arena). Prize: Tower Calibration (Thunder Plains).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_champion_belt",
            title = "Champion Belt",
            location = "Drop, Bribe, Prize",
            detail = "Strength +40, Defense +40. Drop: King VERMIN! (Oversoul); Paine; Yaibal (Fiend Arena). Bribe: Gigas. Prize: Tower Calibration (Thunder Plains); Chocobo Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_tiara",
            title = "Tiara",
            location = "Shop, Steal, Gift",
            detail = "Magic +5, Magic Defense +5. Shop: Mi'ihen Highroad (Ch. 1, 2), 2,500 gil. Steal: Leblanc (Floating Ruins). Gift: Talk to Baralai again on the second level of New Yevon HQ in Bevelle (Ch. 1).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_circlet",
            title = "Circlet",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Magic +10, Magic Defense +10. Chest: Mi'ihen Highroad (Ch. 1). Shop: Mi'ihen Highroad (Ch. 3, 5), 4,000 gil. Drop: Behemoth; Lucil. Steal: Behemoth (Oversoul). Prize: Moonflow (Ch. 1), for losing none of the luggage.",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_hypno_crown",
            title = "Hypno Crown",
            location = "Chest, Shop, Steal, Bribe, Prize",
            detail = "Magic +20, Magic Defense +20. Chest: Mi'ihen Highroad (Ch. 3). Shop: Argent, Inc., 5,000 credits. Steal: Flan Blanco. Bribe: Flan Blanco; Behemoth. Prize: Tower Calibration (Thunder Plains).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_regal_crown",
            title = "Regal Crown",
            location = "Drop, Bribe, Prize",
            detail = "Magic +40, Magic Defense +40. Drop: Shiva. Bribe: Mushroom Cloud. Prize: Tower Calibration (Thunder Plains); Chocobo Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_rabites_foot",
            title = "Rabite's Foot",
            location = "Drop, Prize",
            detail = "Luck +100. Drop: Jumbo Cactuar. Prize: Chocobo Cup (Fiend Arena).",
            section = "Stat boosts"
        ),
        ReferenceItem(
            id = "accessory_fiery_gleam",
            title = "Fiery Gleam",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Fire added to attacks, Strength +8. Shop: Bikanel (not Ch. 4), 3,000 gil. Drop: Zu; Balivarha; Balivarha (Fiend Arena). Steal: Yevon's Finest; Ifrit; Ifrit (Fiend Arena). Bribe: Lesser Drake. Prize: Tower Calibration (Thunder Plains); Level 3 chocobo to Bikanel.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_red_ring",
            title = "Red Ring",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Fire damage halved, gives Fire, Magic +4. Chest: Floating Ruins. Shop: Bikanel (not Ch. 4), 3,000 gil. Drop: Flame Dragon; Balivarha (Fiend Arena). Steal: Flan Rojo (Oversoul). Bribe: Protochimera; Bomb (Oversoul). Prize: Tower Calibration (Thunder Plains); Level 2 chocobo to Bikanel.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_nulblaze_ring",
            title = "NulBlaze Ring",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Fire, gives Fira, Magic +6. Shop: Bikanel (Ch. 3, 5), 8,000 gil. Drop: Greater Drake; Protochimera (Oversoul). Steal: Volcano. Bribe: Nashorn (Oversoul); Balivarha; Balivarha (Fiend Arena); Greater Drake; Flame Dragon (Oversoul). Prize: Tower Calibration (Thunder Plains); Level 4 chocobo to Bikanel.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_crimson_ring",
            title = "Crimson Ring",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Fire damage heals, gives Firaga, Magic +10. Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode. Drop: Volcano (Oversoul); Zalamander; Salamander (Fiend Arena). Steal: Zu (Oversoul); Balivarha (Oversoul); Ifrit (Fiend Arena). Bribe: Flan Rojo (Oversoul); Nashorn (Oversoul); Balivarha; Balivarha (Fiend Arena); Lesser Drake (Oversoul); Volcano; Zalamander; Flame Dragon (Oversoul). Prize: Tower Calibration (Thunder Plains); Blitzball; Level 2 chocobo to Bikanel; Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_icy_gleam",
            title = "Icy Gleam",
            location = "Chest, Shop, Steal, Prize",
            detail = "Ice added to attacks, Strength +8. Chest: Macalania Woods (Ch. 2). Shop: Lake Macalania (Al Bhed shop, not Ch. 4), 3,000 gil. Steal: Garik Ronso. Prize: Tower Calibration (Thunder Plains); Level 3 chocobo to Mt. Gagazet.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_white_ring",
            title = "White Ring",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Ice damage halved, gives Blizzard, Magic +4. Chest: Floating Ruins (Ch. 1, opening mission); Macalania Woods (Ch. 1); Cavern of the Stolen Fayth (Ch. 3). Shop: Lake Macalania (Al Bhed shop, not Ch. 4), 3,000 gil. Drop: Protean Gel. Steal: Amorphous Gel. Prize: Tower Calibration (Thunder Plains); Level 2 chocobo to Mt. Gagazet.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_nulfrost_ring",
            title = "NulFrost Ring",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Ice, gives Blizzara, Magic +6. Chest: Besaid Temple (Ch. 3); Macalania Woods (Ch. 3); Cavern of the Stolen Fayth (Ch. 5). Shop: Lake Macalania (Al Bhed shop, Ch. 3, 5), 8,000 gil. Drop: Spine Drake; Spine Drake (Fiend Arena); Protean Gel. Steal: Spine Drake (Oversoul); Spine Drake (Fiend Arena); Protochimera (Oversoul). Bribe: Spine Drake. Prize: Tower Calibration (Thunder Plains); Level 4 chocobo to Mt. Gagazet.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_snow_ring",
            title = "Snow Ring",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Ice damage heals, gives Blizzaga, Magic +10. Chest: Macalania Woods (Ch. 5). Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode. Drop: Insect Matriarch (Fiend Arena). Steal: Shiva. Bribe: Spine Drake (Oversoul); Spine Drake (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Blitzball; Level 2 chocobo to Mt. Gagazet; Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_lightning_gleam",
            title = "Lightning Gleam",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Lightning added to attacks, Strength +8. Chest: Cavern of the Stolen Fayth (Ch. 3). Shop: Thunder Plains (not Ch. 4), 3,000 gil. Drop: Pairika. Steal: Rhyos; Ixion (Fiend Arena). Bribe: Bolt Drake; Pairika. Prize: Tower Calibration (Thunder Plains); Level 3 chocobo to Thunder Plains.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_yellow_ring",
            title = "Yellow Ring",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Lightning damage halved, gives Thunder, Magic +4. Chest: Floating Ruins (Ch. 1). Shop: Thunder Plains (not Ch. 4), 3,000 gil. Drop: Behemoth. Steal: Bolt Drake; Protochimera; Protochimera (Fiend Arena); Pairika. Bribe: Gold Elemental. Prize: Tower Calibration (Thunder Plains); Level 2 chocobo to Thunder Plains.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_nulshock_ring",
            title = "NulShock Ring",
            location = "Shop, Drop, Bribe, Prize",
            detail = "Immune to Lightning, gives Thundara, Magic +6. Shop: Thunder Plains (Ch. 3, 5), 8,000 gil. Drop: Bolt Drake; Humbaba; Protochimera (Oversoul); Protochimera (Fiend Arena); Ixion (Fiend Arena). Bribe: Flan Amarillo (Oversoul); Bolt Drake (Oversoul); Protochimera (Oversoul); Protochimera (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Level 4 chocobo to Thunder Plains.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_ochre_ring",
            title = "Ochre Ring",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Lightning damage heals, gives Thundaga, Magic +10. Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode. Drop: Humbaba (Oversoul). Steal: Ixion (Fiend Arena). Bribe: Bolt Drake (Oversoul); Behemoth (Oversoul). Prize: Tower Calibration (Thunder Plains); Level 2 chocobo to Thunder Plains; Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_watery_gleam",
            title = "Watery Gleam",
            location = "Shop, Drop, Steal, Prize",
            detail = "Water added to attacks, Strength +8. Shop: Besaid Village (not Ch. 4), 3,000 gil. Drop: Rhyos. Steal: Blue Elemental (Oversoul). Prize: Tower Calibration (Thunder Plains); Level 3 chocobo to Mushroom Rock Road.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_blue_ring",
            title = "Blue Ring",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Water damage halved, gives Water, Magic +4. Chest: Cavern of the Stolen Fayth (Ch. 3). Shop: Besaid Village (not Ch. 4), 3,000 gil. Drop: Haunt; Amorphous Gel. Steal: Tentacles; Tentacles (Fiend Arena); Protean Gel; Sahagin Chief. Bribe: Dinictus; Tentacles; Amorphous Gel. Prize: Tower Calibration (Thunder Plains); Level 2 chocobo to Mushroom Rock Road.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_nultide_ring",
            title = "NulTide Ring",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Water, gives Watera, Magic +6. Chest: Cavern of the Stolen Fayth (Ch. 5). Shop: Besaid Village (Ch. 3, 5), 8,000 gil. Drop: Rhyos (Oversoul); Mycotoxin; Georapella. Steal: Protochimera (Oversoul); Mycotoxin (Oversoul); Protean Gel; Sahagin Chief. Bribe: Tentacles (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Level 4 chocobo to Mushroom Rock Road.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_cerulean_ring",
            title = "Cerulean Ring",
            location = "Chest, Shop, Drop, Bribe, Prize",
            detail = "Water damage heals, gives Waterga, Magic +10. Chest: Northwest Calm Lands (Ch. 5). Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode. Drop: Amorphous Gel (Oversoul); Protean Gel (Oversoul); Critical Bug (Fiend Arena). Bribe: Xiphactinus (Oversoul); Dinictus; Tentacles; Tentacles (Fiend Arena); Amorphous Gel (Oversoul); Sahagin Chief. Prize: Tower Calibration (Thunder Plains); Level 2 chocobo to Mushroom Rock Road; Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_black_ring",
            title = "Black Ring",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Immune to Gravity, gives Demi, HP +10%, MP +10%. Chest: Fiend Haunt (Ch. 4). Drop: Stalwart (Oversoul); Shell Shocker; Lich. Bribe: Sand Worm; Stalwart (Oversoul); Stalwart (Fiend Arena); Shell Shocker; Shell Shocker (Fiend Arena). Prize: Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_freezerburn",
            title = "Freezerburn",
            location = "Chest, Drop, Steal, Prize",
            detail = "Fire and Ice added to attacks, Strength +10. Chest: Flan Rojo Fiend Tale. Drop: Insect Matriarch (Fiend Arena; Oversoul). Steal: Zalamander (Oversoul). Prize: Tower Calibration (Thunder Plains); Level 4 chocobo to Bikanel or Mt. Gagazet.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_sublimator",
            title = "Sublimator",
            location = "Chest, Drop, Steal, Bribe, Prize",
            detail = "Fire and Ice damage heals, Magic +10, Magic Defense +10. Chest: Lupus Fiend Tale. Drop: Claret Dragon (Oversoul); Zalamander (Oversoul); Insect Matriarch (Fiend Arena; Oversoul); Critical Bug (Fiend Arena; Oversoul). Steal: Zalamander. Bribe: Zu (Oversoul); Greater Drake (Oversoul); Claret Dragon; Salamander (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Rehearshal's Shtarting? mini-game (score 100-149 points; Ch. 4); Level 3 chocobo to Bikanel or Mt. Gagazet.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_electrocutioner",
            title = "Electrocutioner",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Lightning and Water added to attacks, Strength +10. Chest: Cavern of the Stolen Fayth (Ch. 5). Drop: Critical Bug (Fiend Arena; Oversoul). Bribe: Rhyos. Prize: Tower Calibration (Thunder Plains); Level 3 chocobo to Mushroom Rock Road or a Level 4 to Thunder Plains.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_short_circuit",
            title = "Short Circuit",
            location = "Steal, Bribe, Prize",
            detail = "Lightning and Water damage heals, Magic +10, Magic Defense +10. Steal: Dinictus (Oversoul); Protean Gel (Oversoul); Georapella (Oversoul). Bribe: Dinictus (Oversoul); Amorphous Gel (Oversoul); Protochimera (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Level 3 chocobo to Thunder Plains, or a Level 4 to Mushroom Rock Road.",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_tetra_gloves",
            title = "Tetra Gloves",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Fire, Ice, Lightning and Water added to attacks, Strength +12, Magic +12. Shop: Open Air, Inc., 50,000 credits. Drop: Black Elemental. Steal: Bahamut (Fiend Arena). Bribe: Rhyos (Oversoul); Insect Matriarch (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_tetra_band",
            title = "Tetra Band",
            location = "Chest, Drop, Steal, Bribe, Prize",
            detail = "Fire, Ice, Lightning and Water damage halved, but not Gravity or Holy, Defense +10, Magic Defense +10. Chest: Chateau Leblanc (Ch. 3, 5). Drop: Shell Shocker (Oversoul); Anima. Steal: Bahamut (Fiend Arena). Bribe: Protochimera (Oversoul); Zalamander (Oversoul). Prize: Tower Calibration (Thunder Plains).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_tetra_guard",
            title = "Tetra Guard",
            location = "Drop, Steal, Bribe, Prize",
            detail = "Immune to Fire, Ice, Lightning and Water, but not Gravity or Holy, Defense +15, Magic Defense +15. Drop: Black Elemental (Oversoul); Bahamut (Fiend Arena). Steal: Humbaba (Oversoul). Bribe: Shell Shocker (Oversoul). Prize: Tower Calibration (Thunder Plains); Grand Cup: Hard (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_tetra_bracelet",
            title = "Tetra Bracelet",
            location = "Chest, Shop, Bribe, Prize",
            detail = "Fire, Ice, Lightning and Water damage heals, but not Gravity or Holy, Defense +20, Magic Defense +20. Chest: Guadosalam - Locked House (Ch. 5, needs Episode Complete). Shop: Argent, Inc., 50,000 credits. Bribe: Zalamander (Oversoul); Critical Bug (Fiend Arena). Prize: Tower Calibration (Thunder Plains); Youth League Tournament (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_force_of_nature",
            title = "Force of Nature",
            location = "Chest, Prize",
            detail = "Every element added to attacks, elemental damage heals. Chest: New Cave (complete twice, after rescuing Cid). Prize: Farplane Cup (Fiend Arena).",
            section = "Elements"
        ),
        ReferenceItem(
            id = "accessory_mortal_shock",
            title = "Mortal Shock",
            location = "Chest, Shop, Drop, Steal, Prize",
            detail = "Death added to attacks, gives Death, Strength -6, Magic +5. Chest: Flak Python Fiend Tale. Shop: Open Air, Inc., 12,000 credits (Publicity level 4 or higher). Drop: Ifrit (Fiend Arena). Steal: Barong (Oversoul); Barong (Fiend Arena); Queen Coeurl (Oversoul). Prize: Level 5 chocobo to Mt. Gagazet.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_stone_shock",
            title = "Stone Shock",
            location = "Bribe, Prize",
            detail = "Petrify added to attacks, gives Break, Strength -5, Magic +4. Bribe: Kukulcan; Gucumatz. Prize: Level 5 chocobo to Bikanel.",
            section = "Status effects"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "accessory_dream_shock",
            title = "Dream Shock",
            location = "Shop, Drop, Prize",
            detail = "Sleep added to attacks, gives Sleep, Strength -5, Magic +3. Shop: Guadosalam (Ch. 3, 5), 15,000 gil; Open Air, Inc., 3,000 credits (Publicity level 5). Drop: Aeshma. Prize: Level 5 chocobo to Djose.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_mute_shock",
            title = "Mute Shock",
            location = "Chest, Shop, Steal, Prize",
            detail = "Silence added to attacks, gives Silence, Strength -5, Magic +3. Chest: Cactuar Hollow (Ch. 5). Shop: Guadosalam (Ch. 1, 2, 5), 15,000 gil. Steal: Ochu (Oversoul); Flailing Ochu (Oversoul); Bahamut. Prize: Level 5 chocobo to Mi'ihen Highroad.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_blind_shock",
            title = "Blind Shock",
            location = "Shop, Drop, Bribe, Prize",
            detail = "Darkness added to attacks, gives Blind, Strength -5, Magic +3. Shop: Guadosalam (Ch. 5), 15,000 gil. Drop: Ochu (Oversoul); Aka Manah. Bribe: Shantak (Oversoul); Zu. Prize: Level 5 chocobo to Mushroom Rock Road.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_venom_shock",
            title = "Venom Shock",
            location = "Shop, Drop, Prize",
            detail = "Poison added to attacks, gives Bio, Strength -5, Magic +3. Shop: Guadosalam (not Ch. 4), 15,000 gil. Drop: Taromaiti. Prize: Level 5 chocobo to Kilika.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_chaos_shock",
            title = "Chaos Shock",
            location = "Shop, Steal, Prize",
            detail = "Confusion added to attacks, gives Confuse, Strength -5, Magic +3. Shop: Lake Macalania (Wantz's shop, Ch. 5), 15,000 gil, after the episode; Bikanel Oasis (Ch. 3, 5), 15,000 gil. Steal: Mindy. Prize: Level 5 chocobo to Thunder Plains.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_fury_shock",
            title = "Fury Shock",
            location = "Shop, Steal, Prize",
            detail = "Berserk added to attacks, gives Berserk, Strength -5, Magic +3. Shop: Lake Macalania (Wantz's shop, Ch. 5), 15,000 gil, after the episode; Bikanel Oasis (Ch. 3, 5), 15,000 gil. Steal: Anima. Prize: Level 5 chocobo to Macalania.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_lag_shock",
            title = "Lag Shock",
            location = "Shop, Bribe, Prize",
            detail = "Slow added to attacks, Strength -5. Shop: Lake Macalania (Wantz's shop, Ch. 5), 15,000 gil, after the episode; Bikanel Oasis (Ch. 3, 5), 15,000 gil. Bribe: Aka Manah. Prize: Level 5 chocobo to Zanarkand.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_system_shock",
            title = "System Shock",
            location = "Shop, Bribe, Prize",
            detail = "Stop added to attacks, Strength -10. Shop: Lake Macalania (Wantz's shop, Ch. 5), 15,000 gil, after the episode; Bikanel Oasis (Ch. 3, 5), 15,000 gil. Bribe: Aeshma. Prize: Level 5 chocobo to Calm Lands.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_angel_earrings",
            title = "Angel Earrings",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Death, Defense +5, Magic Defense +5. Shop: Guadosalam (Ch. 1, 2, 5), 5,000 gil. Drop: Barong; Barong (Fiend Arena); Ifrit; Ifrit (Fiend Arena); Rukh. Steal: Rukh (Oversoul); King Takouba. Bribe: Barong; Barong (Fiend Arena); Coeurl (Oversoul); King Takouba. Prize: Level 5 chocobo to Mt. Gagazet.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_gold_anklet",
            title = "Gold Anklet",
            location = "Shop, Drop, Steal, Prize",
            detail = "Immune to Petrification, Defense +4, Magic Defense +4. Shop: Guadosalam (Ch. 1, 2, 5), 5,000 gil. Drop: Kukulcan; Gucumatz (Oversoul); Jahi. Steal: Gucumatz (x4); Deep Haizhe; Deep Haizhe (Fiend Arena). Prize: Level 5 chocobo to Bikanel.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_twist_headband",
            title = "Twist Headband",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Sleep, Defense +4, Magic Defense +4. Chest: Cactuar Hollow (Ch. 5). Shop: Celsius (any time), 3,000 gil; Kilika Port (Ch. 1, 3, 5), 3,000 gil. Drop: Haunt; Malboro (Oversoul); Ochu; Ormi. Steal: Ochu. Bribe: Assassin Bee (Oversoul). Prize: Level 5 chocobo to Djose.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_white_cape",
            title = "White Cape",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Silence, Defense +4, Magic Defense +4. Chest: Floating Ruins (Ch. 2). Shop: Celsius (any time), 3,000 gil; Kilika Port (Ch. 1, 3, 5), 3,000 gil. Drop: Tomb; Flailing Ochu (Oversoul). Steal: Assassin Bee (Oversoul); Flailing Ochu; Cindy; Logos. Bribe: Cephalotus. Prize: Level 5 chocobo to Mi'ihen Highroad.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_silver_glasses",
            title = "Silver Glasses",
            location = "Shop, Steal, Bribe, Prize",
            detail = "Immune to Darkness, Defense +4, Magic Defense +4. Shop: Celsius (any time), 3,000 gil; Kilika Port (Ch. 1, 3, 5), 3,000 gil. Steal: Logos. Bribe: Death Dauber; Vertigo; Vertigo (Fiend Arena); Grim Gaze; Shantak. Prize: Level 5 chocobo to Mushroom Rock Road.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_star_pendant",
            title = "Star Pendant",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Poison, Defense +4, Magic Defense +4. Chest: Floating Ruins (Ch. 1). Shop: Celsius (any time), 4,000 gil; Kilika Port (Ch. 1, 3, 5), 4,000 gil. Drop: Assassin Bee; Boris; Taromaiti. Steal: Aculeate (Oversoul); Vespa (Oversoul); King Takouba. Bribe: Archaeothyris; Aculeate; Haunt; Mycotoxin; Boris (Oversoul). Prize: Level 5 chocobo to Kilika.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_black_choker",
            title = "Black Choker",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Confusion, Defense +4, Magic Defense +4. Shop: Bikanel Oasis (Ch. 3, 5), 4,000 gil. Drop: Fly Eye; Ormi. Steal: Shantak; Tomb; Big Bully Cap. Bribe: Ochu. Prize: Level 5 chocobo to Thunder Plains.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_potpourri",
            title = "Potpourri",
            location = "Shop, Steal, Bribe, Prize",
            detail = "Immune to Berserk, Defense +4, Magic Defense +4. Shop: Bikanel Oasis (Ch. 3, 5), 4,000 gil. Steal: Gigas; Sandy; Big Bully Cap. Bribe: Big Bully Cap. Prize: Level 5 chocobo to Macalania.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_gris_gris_bag",
            title = "Gris-Gris Bag",
            location = "Shop, Drop, Bribe",
            detail = "Immune to Curse, Defense +4, Magic Defense +4. Shop: Guadosalam (Ch. 3), 4,000 gil; Bikanel Oasis (Ch. 3, 5), 4,000 gil. Drop: Bahamut; Dolmen. Bribe: Dolmen.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_favorite_outfit",
            title = "Favorite Outfit",
            location = "Chest, Shop, Drop",
            detail = "Immune to Itchy, Evasion +10, Luck +10. Chest: Mushroom Rock Road (Ch. 1); Besaid Temple (Ch. 3). Shop: Guadosalam (Ch. 3, 5), 4,000 gil. Drop: Logos (fought at Chateau Leblanc).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_pearl_necklace",
            title = "Pearl Necklace",
            location = "Chest, Shop, Drop",
            detail = "Immune to Pointless, Defense +4, Magic Defense +4. Chest: Thunder Plains - South (Ch. 2); Bevelle Underground (Ch. 2). Shop: Guadosalam (Ch. 1, 2, 5), 4,000 gil; Bikanel Oasis (Ch. 3, 5), 4,000 gil; Argent, Inc., 1,000 credits (Publicity level 4 or higher). Drop: Baralai (Bevelle Underground; Ch. 2).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_pretty_orb",
            title = "Pretty Orb",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Slow, Defense +4, Magic Defense +4. Shop: Bikanel Oasis (Ch. 3, 5), 4,000 gil; Open Air, Inc., 1,000 credits (Publicity level 4 or higher). Drop: Anole; Haizhe (Oversoul); Aka Manah. Steal: Haizhe; Haizhe (Fiend Arena). Bribe: Boris; Haizhe; Haizhe (Fiend Arena). Prize: Level 5 chocobo to Zanarkand.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_dragonfly_orb",
            title = "Dragonfly Orb",
            location = "Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Stop, Defense +4, Magic Defense +4. Shop: Bikanel Oasis (Ch. 3, 5), 4,000 gil. Drop: Deep Haizhe (Oversoul); Aeshma. Steal: Deep Haizhe; Deep Haizhe (Fiend Arena). Bribe: Deep Haizhe; Deep Haizhe (Fiend Arena). Prize: Level 5 chocobo to Calm Lands.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_beaded_brooch",
            title = "Beaded Brooch",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Silence and Darkness, Defense +8, Magic Defense +8. Chest: White Elemental Fiend Tale; Cactuar Hollow (Ch. 5). Shop: Lake Macalania (Wantz's shop, Ch. 5), 10,000 gil, after the episode; Kilika Port (Ch. 3, 5), 10,000 gil. Drop: Great Malboro (Oversoul); Ormi (Mt. Gagazet). Steal: Drowsy Ochu (Oversoul). Bribe: Malboro (Oversoul); Flailing Ochu. Prize: Gunner's Gauntlet.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_glass_buckle",
            title = "Glass Buckle",
            location = "Chest, Shop, Steal, Bribe",
            detail = "Immune to Poison and Sleep, Defense +8, Magic Defense +8. Chest: Mushroom Rock Road; Thunder Plains (Ch. 4); Bully Cap or Purpurea Fiend Tale. Shop: Kilika Port (Ch. 3, 5), 10,000 gil; Open Air, Inc., 2,500 credits (Publicity level 2 or higher). Steal: King Takouba (Oversoul). Bribe: King Takouba (Oversoul).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_faerie_earrings",
            title = "Faerie Earrings",
            location = "Chest, Shop, Drop, Steal, Bribe, Prize",
            detail = "Immune to Confusion and Berserk, Defense +8, Magic Defense +8. Chest: Viper Sniper Fiend Tale; Cactuar Hollow (Ch. 5). Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode. Drop: Cindy; Mindy. Steal: Omega Weapon (Oversoul). Bribe: Vespa (Oversoul); Tomb; Ochu (Oversoul); Flailing Ochu (Oversoul); Epitaph. Prize: Gunner's Gauntlet.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_kinesis_badge",
            title = "Kinesis Badge",
            location = "Shop, Steal, Bribe, Prize",
            detail = "Immune to Slow and Stop, Defense +8, Magic Defense +8. Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode; Guadosalam (Ch. 1, 2), 10,000 gil. Steal: Boris (Oversoul); Aranea. Bribe: Haizhe (Oversoul); Deep Haizhe (Oversoul); Deep Haizhe (Fiend Arena). Prize: Level 4 chocobo to Zanarkand.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_safety_bit",
            title = "Safety Bit",
            location = "Chest, Shop, Drop, Bribe, Prize",
            detail = "Immune to Petrification and Death, Defense +12, Magic Defense +12. Chest: Haunt Fiend Tale; Thunder Plains - South (Ch. 3). Shop: Lake Macalania (O'aka and Wantz's shop, Ch. 5), 10,000 gil, after the episode. Drop: Ultima Weapon; Omega Weapon. Bribe: Takouba (Oversoul); Daeva; Monolith. Prize: Rehearshal's Shtarting? mini-game (score 50-99 points; Ch. 4).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_wall_ring",
            title = "Wall Ring",
            location = "Chest, Shop, Drop, Steal, Bribe",
            detail = "Protect and Shell at low HP. Chest: Besaid Waterfall Way (Ch. 2); Cavern of the Stolen Fayth (Ch. 3). Shop: Guadosalam (Ch. 3), 10,000 gil. Drop: Barbuta (Oversoul); Gemini; Chocobo Eater; Chocobo Eater (Fiend Arena); Elma; Lucil (Fiend Arena); Valefor (Fiend Arena). Steal: Bicocette (Oversoul); Gemini; Garik Ronso (Fiend Arena); Chocobo Eater (Fiend Arena); Valefor (Fiend Arena). Bribe: Bascinet; Gemini; Chocobo Eater (Fiend Arena).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_regen_bangle",
            title = "Regen Bangle",
            location = "Chest, Shop, Drop, Prize",
            detail = "Regen at low HP. Chest: Kilika Temple (Ch. 5). Shop: Guadosalam (Ch. 3), 3,000 gil. Drop: Precepts Guard. Prize: Level 4 chocobo to Moonflow.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_haste_bangle",
            title = "Haste Bangle",
            location = "Chest, Bribe",
            detail = "Haste at low HP. Chest: Fiend Haunt (Ch. 4). Bribe: Canis Major (Oversoul); Lupus (Oversoul); Archaeothyris (Oversoul); Chocobo (Fiend Arena).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_moon_bracer",
            title = "Moon Bracer",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Always under Shell. Chest: Besaid (Ch. 3); Via Infinito - Cloister 40 (defeat Black Elemental). Drop: Valefor; Valefor (Fiend Arena). Bribe: Bascinet (Oversoul). Prize: Blitzball.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_shining_bracer",
            title = "Shining Bracer",
            location = "Chest, Drop, Steal, Bribe",
            detail = "Always under Protect. Chest: Mushroom Rock Road (Ch. 2); Via Infinito - Cloister 40 (defeat Black Elemental); Archaeothyris Fiend Tale. Drop: Garik Ronso; Garik Ronso (Fiend Arena). Steal: Chocobo Eater (Oversoul). Bribe: Armet (Oversoul); Gemini (Oversoul); Heavy Sallet; Barbuta (Fiend Arena).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_star_bracer",
            title = "Star Bracer",
            location = "Chest, Bribe",
            detail = "Always under Reflect. Chest: Calm Lands (Ch. 3). Bribe: Barbuta (Oversoul).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_defense_bracer",
            title = "Defense Bracer",
            location = "Chest, Steal, Bribe, Prize",
            detail = "Always under Protect and Shell. Chest: Calm Lands (Ch. 5); Mega Tonberry Fiend Tale. Steal: Valefor (Fiend Arena). Bribe: Adamantoise (Oversoul); Ultima Weapon; Adamantortoise (Oversoul); Heavy Sallet (Oversoul); Chocobo Eater (Fiend Arena). Prize: Youth League Tournament (Fiend Arena).",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_recovery_bracer",
            title = "Recovery Bracer",
            location = "Chest, Drop, Steal, Prize",
            detail = "Always under Regen. Chest: Via Infinito - Cloister 40 (defeat Black Elemental). Drop: Yojimbo. Steal: Precepts Guard (Oversoul). Prize: Level 5 chocobo to Moonflow.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_speed_bracer",
            title = "Speed Bracer",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Always under Haste, gives Hastega. Chest: Via Infinito - Cloister 40 (defeat Black Elemental). Drop: Lacerta (Oversoul). Bribe: Chocobo (strong type; Fiend Arena). Prize: Youth League Tournament (Fiend Arena); Blitzball; Complete the Marriage Campaign in the Publicity and Marriage Campaigns.",
            section = "Status effects"
        ),
        ReferenceItem(
            id = "accessory_sword_lore",
            title = "Sword Lore",
            location = "Shop, Drop, Steal, Bribe, Gift",
            detail = "Use Warrior abilities she has learned on any dressphere, Strength +12. Shop: Lake Macalania (O'aka's shop, Ch. 5), 50,000 gil, after the episode. Drop: Tidus (Fiend Arena). Steal: Paine (Den of Woe). Bribe: Tonberry (Oversoul); Mega Tonberry. Gift: Calm Lands (Ch. 5): take the 50,000 gil chest behind the agency, then admit it to the Marriage Campaign man.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_bushido_lore",
            title = "Bushido Lore",
            location = "Chest, Shop, Drop, Steal, Bribe",
            detail = "Use Samurai abilities she has learned on any dressphere, Strength +12. Chest: Kilika Woods (Ch. 3). Shop: Lake Macalania (O'aka's shop, Ch. 5), 50,000 gil, after the episode. Drop: Auron (Fiend Arena). Steal: Rikku (Den of Woe). Bribe: Lacerta; Sand Worm (Oversoul).",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_natures_lore",
            title = "Nature's Lore",
            location = "Chest, Shop, Drop, Steal, Bribe",
            detail = "Use Berserker abilities she has learned on any dressphere, Strength +12. Chest: Thunder Plains - New Cave. Shop: Lake Macalania (O'aka's shop, Ch. 5), 50,000 gil, after the episode. Drop: Kimahri (Fiend Arena). Steal: Baralai (Den of Woe). Bribe: Humbaba.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_arcane_lore",
            title = "Arcane Lore",
            location = "Chest, Shop, Drop, Steal, Bribe",
            detail = "Use Dark Knight abilities she has learned on any dressphere, Magic +12. Chest: Kilika Woods (Ch. 5). Shop: Lake Macalania (O'aka's shop, Ch. 5), 50,000 gil, after the episode. Drop: Seymour (Fiend Arena). Steal: Nooj (Den of Woe). Bribe: Black Elemental.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_black_lore",
            title = "Black Lore",
            location = "Chest, Shop, Drop, Bribe",
            detail = "Use Black Mage abilities she has learned on any dressphere, Magic +12. Chest: Besaid village (Ch. 5), buried behind the hut nearest the temple on the left. Shop: Lake Macalania (O'aka's shop, Ch. 5), 50,000 gil, after the episode. Drop: Rikku (Den of Woe); Lulu (Fiend Arena). Bribe: Protean Gel; Aranea; Dolmen; Aeshma; Adamantortoise.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_white_lore",
            title = "White Lore",
            location = "Chest, Shop, Drop, Steal, Bribe",
            detail = "Use White Mage abilities she has learned on any dressphere, Magic +12. Chest: Bevelle Underground (Ch. 5). Shop: Lake Macalania (O'aka's shop, Ch. 5), 50,000 gil, after the episode. Drop: Baralai (Fiend Arena). Steal: Gippal (Den of Woe). Bribe: Great Malboro; Anything Eater; Adamantortoise; Concherer.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_sword_tome",
            title = "Sword Tome",
            location = "Chest, Shop, Drop, Bribe",
            detail = "Warrior wait time -40%, HP +10%, Agility +5. Chest: Fiend Colony (opened by a Level 4 or 5 chocobo). Shop: Argent, Inc., 80,000 credits (requires publicity level 5). Drop: Lucil (Fiend Arena). Bribe: Gug (Oversoul); Aranea.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_bushido_tome",
            title = "Bushido Tome",
            location = "Chest, Shop, Drop, Bribe",
            detail = "Samurai wait time -40%, HP +10%, Agility +5. Chest: Fiend Colony (opened by a Level 4 or 5 chocobo). Shop: Argent, Inc., 100,000 credits. Drop: Gippal (Fiend Arena). Bribe: Concherer.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_natures_tome",
            title = "Nature's Tome",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Berserker wait time -40%, HP +10%, Agility +5. Chest: Fiend Colony (opened by a Level 4 or 5 chocobo). Drop: Garik Ronso (Fiend Arena). Bribe: Mushroom Cloud. Prize: Dig in the Bikanel Desert.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_arcane_tome",
            title = "Arcane Tome",
            location = "Chest, Drop, Bribe",
            detail = "Dark Knight wait time -40%, MP +10%, Agility +5. Chest: Fiend Colony (opened by a Level 4 or 5 chocobo). Drop: Nooj (Fiend Arena). Bribe: Elder Drake.",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_black_tome",
            title = "Black Tome",
            location = "Chest, Shop, Drop, Bribe",
            detail = "Black Mage wait time -40%, gives Osmose, MP +10%, Agility +5. Chest: Fiend Colony (opened by a Level 4 or 5 chocobo). Shop: Argent, Inc., 80,000 credits (requires publicity level 5). Drop: Yaibal (Fiend Arena). Bribe: Claret Dragon (Oversoul); Critical Bug (Fiend Arena).",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_white_tome",
            title = "White Tome",
            location = "Chest, Shop, Drop, Bribe",
            detail = "White Mage wait time -40%, gives Osmose, MP +10%, Agility +5. Chest: Fiend Colony (opened by a Level 4 or 5 chocobo). Shop: Argent, Inc., 100,000 credits (requires publicity level 5). Drop: Buddy (Fiend Arena). Bribe: Great Malboro (Oversoul); Insect Matriarch (Fiend Arena).",
            section = "Abilities"
        ),
        ReferenceItem(
            id = "accessory_sprint_shoes",
            title = "Sprint Shoes",
            location = "Chest, Drop, Steal, Prize",
            detail = "First turn in battle, gives Haste, Agility +10. Chest: Calm Lands (west). Drop: Tindalos (Oversoul); Lacerta. Steal: Ixion; Cactuar (Fiend Arena). Prize: Blitzball.",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_ap_egg",
            title = "AP Egg",
            location = "Chest, Prize",
            detail = "AP x3, Luck +15. Chest: Ruin Depths. Prize: Blitzball; Fiend World Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_cats_bell",
            title = "Cat's Bell",
            location = "Chest, Gift",
            detail = "Regains HP while walking, HP +15%. Chest: Kilika Temple (Ch. 5); Ruin Depths. Gift: Talk to Pacce in Bevelle (Ch. 2, must side with New Yevon).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_wizard_bracelet",
            title = "Wizard Bracelet",
            location = "Chest",
            detail = "Regains MP while walking, MP +20%. Chest: Kilika Temple (Ch. 5); Ruin Depths.",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_charm_bangle",
            title = "Charm Bangle",
            location = "Shop, Drop, Steal, Prize",
            detail = "No random battles in most places, Luck +10. Shop: Open Air, Inc., 500 credits. Drop: Logos (Guadosalam; Ch. 2). Steal: Baralai (Bevelle Underground; Ch. 2). Prize: Blitzball.",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_lure_bracer",
            title = "Lure Bracer",
            location = "Drop",
            detail = "More random battles, Strength +15. Drop: Logos (Bikanel Oasis; Ch. 2).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_gold_hairpin",
            title = "Gold Hairpin",
            location = "Chest, Bribe, Prize, Gift",
            detail = "Half MP cost in battle, Magic +20. Chest: Chateau Leblanc (complete Duty Calls mini-game on the first attempt). Bribe: Blue Elemental (Oversoul); Great Haunt. Prize: Blitzball; Fiend World Cup (Fiend Arena). Gift: Talk to the friendly Tonberry in the Via Infinito.",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_soul_of_thamasa",
            title = "Soul of Thamasa",
            location = "Chest, Shop, Drop, Bribe, Prize",
            detail = "Spells 150% as strong, double MP cost, Magic +15. Chest: Zanarkand Dome (Ch. 2, 3); Complete the Operation: Monkey! side quest. Shop: Argent, Inc., 12,000 credits (Publicity level 4 or higher). Drop: Ixion; Ixion (Fiend Arena). Bribe: Detonator (Oversoul); Volcano; Seymour (Fiend Arena). Prize: Fiend World Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_ribbon",
            title = "Ribbon",
            location = "Chest, Drop, Bribe, Prize",
            detail = "Immune to every ailment. Chest: Bevelle Underground (platform puzzle). Drop: Angra Mainyu; Bahamut (Fiend Arena). Bribe: Flailing Ochu (Oversoul); Ultima Weapon; Omega Weapon. Prize: Tower Calibration (Thunder Plains).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_heady_perfume",
            title = "Heady Perfume",
            location = "Chest",
            detail = "Regains HP and MP while walking, MP +20%, Magic +5, Defense +10, Magic Defense +10, Agility +2, Luck +10. Chest: Chateau Leblanc (Duty Calls, on the second try).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_shmooth_shailing",
            title = "Shmooth Shailing",
            location = "Prize",
            detail = "Immune to every ailment, always under Slow, Defense +30, Magic Defense +30. Prize: Rehearshal's Shtarting? mini-game (score 150+ points; Ch. 4); Youth League Tournament (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_bloodlust",
            title = "Bloodlust",
            location = "Chest",
            detail = "Always under Poison and Berserk, HP -40%, MP -40%, Strength +60, Magic -50, Magic Defense -50. Chest: Bevelle Underground - Gaol (Ch. 2, 3, 5).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_wring",
            title = "Wring",
            location = "Chest",
            detail = "Always under Poison and Haste, Black Magic wait time -50%, no magic but Black Magic, AP bonuses stop working, HP -40%, Magic +80, Defense -20. Chest: Bevelle Underground - Gaol (Ch. 2, 3, 5).",
            section = "Special"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "accessory_key_to_success",
            title = "Key to Success",
            location = "Chest, Prize",
            detail = "AP, EXP, gil and items x2, items work twice as well, HP +100%, MP +100%, Luck +100. Chest: Guadosalam, Tobli's locked house, with the Moonflow episode complete and Garik never beaten in Ch. 3. Prize: Farplane Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_minervas_plate",
            title = "Minerva's Plate",
            location = "Chest, Prize",
            detail = "Use Black Magic she has learned on any dressphere, Black Magic wait time -40%, no AP or EXP, MP +100%, Strength -80, Magic +100. Chest: Macalania Woods (Ch. 2), from Tobli's Hypello, if you did the Ch. 1 Moonflow mission without talking to Tobli first. Prize: Chocobo Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_adamantite",
            title = "Adamantite",
            location = "Chest, Prize",
            detail = "Always under Protect and Shell, HP +100%, Defense +120, Magic Defense +120, Agility -30. Chest: Machina Panzer Fiend Tale. Prize: Gunner's Gauntlet (score 2800+ points; one-time only); Fiend World Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_cat_nip",
            title = "Cat Nip",
            location = "Chest",
            detail = "At critical HP every hit does 9,999 and healing items restore 9,999, always under Berserk and Slow (International and HD versions only). Chest: Celsius (Ch. 2), for pushing Tobli and the band into the lift after skipping the Ch. 1 Moonflow mission (Japanese version only); Via Infinito - Cloister 40 (defeat Black Elemental).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_iron_duke",
            title = "Iron Duke",
            location = "Chest, Drop, Prize",
            detail = "HP +100%, MP +100%, Strength +100, Magic +100, Defense +100, Magic Defense +100, Agility +10, Accuracy +100, Evasion +100, Luck +50. Chest: Via Infinito - Cloister 100 (beat Trema). Drop: Major Numerus (Unum, Duo, Tria, and Quattour heads; Fiend Arena). Prize: Farplane Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_ragnarok",
            title = "Ragnarok",
            location = "Chest, Drop, Prize",
            detail = "Every spell is free in battle. Chest: Mi'ihen Highroad Mystery (blame Rikku). Drop: Almighty Shinra (Fiend Arena). Prize: Beat the Farplane Core Sphere player at Sphere Break in Luca; Farplane Cup (Fiend Arena).",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_enterprise",
            title = "Enterprise",
            location = "Chest, Drop, Prize",
            detail = "Max HP can pass 9,999. Chest: Celsius (Ch. 2), for pushing Tobli and the band into the lift after skipping the Ch. 1 Moonflow mission. Drop: Major Numerus (Unum and Tria heads; Fiend Arena). Prize: Beat the Cursed Core Sphere player at Sphere Break in Luca, once you release Varan.",
            section = "Special"
        ),
        ReferenceItem(
            id = "accessory_invincible",
            title = "Invincible",
            location = "Chest, Drop, Prize",
            detail = "Damage can pass 9,999. Chest: Kilika - Island Base (after all three camera operator visits). Drop: Major Numerus (Duo and Quattour heads; Fiend Arena). Prize: Beat the Underground Core Sphere player at Sphere Break in Luca.",
            section = "Special"
        )
    )
}
