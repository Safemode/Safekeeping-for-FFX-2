package com.safemode.safekeepingforffx2.data.reference

/**
 * Reference list of the passive abilities and where each one comes from.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object AutoAbilities {

    const val CATEGORY_ID = "auto_abilities"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Auto-Abilities",
        trackProgress = false,
        items = part1() + part2() + part3()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "auto_ability_accuracy_20",
            title = "Accuracy +20",
            location = "",
            detail = "Accuracy +20."
        ),
        ReferenceItem(
            id = "auto_ability_agility_5",
            title = "Agility +5",
            location = "Grid: Howling Wind",
            detail = "Agility +5."
        ),
        ReferenceItem(
            id = "auto_ability_ailment_def",
            title = "Ailment Def.",
            location = "",
            detail = "Immune to all status ailments."
        ),
        ReferenceItem(
            id = "auto_ability_auto_haste",
            title = "Auto-Haste",
            location = "Accessory: Speed Bracer. Grid: Mounted Assault, Peerless",
            detail = "Always under Haste."
        ),
        ReferenceItem(
            id = "auto_ability_auto_protect",
            title = "Auto-Protect",
            location = "Dressphere: Mascot. Accessory: Shining Bracer. Grid: Helios Guard",
            detail = "Always under Protect."
        ),
        ReferenceItem(
            id = "auto_ability_auto_reflect",
            title = "Auto-Reflect",
            location = "Accessory: Star Bracer. Grid: Shining Mirror",
            detail = "Always under Reflect."
        ),
        ReferenceItem(
            id = "auto_ability_auto_regen",
            title = "Auto-Regen",
            location = "Dressphere: Berserker. Accessory: Recovery Bracer. Grid: Wishbringer",
            detail = "Always under Regen."
        ),
        ReferenceItem(
            id = "auto_ability_auto_shell",
            title = "Auto-Shell",
            location = "Dressphere: Mascot. Accessory: Moon Bracer. Grid: Selene Guard",
            detail = "Always under Shell."
        ),
        ReferenceItem(
            id = "auto_ability_auto_wall",
            title = "Auto-Wall",
            location = "Accessory: Defense Bracer, Adamantite",
            detail = "Always under Shell + Protect."
        ),
        ReferenceItem(
            id = "auto_ability_berserkproof",
            title = "Berserkproof",
            location = "Accessory: Potpourri. Grid: Raging Giant",
            detail = "Immune to Berserk."
        ),
        ReferenceItem(
            id = "auto_ability_berserktouch",
            title = "Berserktouch",
            location = "Accessory: Fury Shock. Grid: Raging Giant",
            detail = "Attacks also carry Berserk."
        ),
        ReferenceItem(
            id = "auto_ability_black_magic_lv_2",
            title = "Black Magic Lv. 2",
            location = "Dressphere: Black Mage",
            detail = "Black Magic wait time -30%."
        ),
        ReferenceItem(
            id = "auto_ability_black_magic_lv_3",
            title = "Black Magic Lv. 3",
            location = "Dressphere: Black Mage",
            detail = "Black Magic wait time -50%."
        ),
        ReferenceItem(
            id = "auto_ability_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "Dressphere: Floral Fallal, Machina Maw, Full Throttle. Grid: Higher Power, The End, Peerless, Last Resort",
            detail = "Damage can go past 9,999."
        ),
        ReferenceItem(
            id = "auto_ability_break_hp_limit",
            title = "Break HP Limit",
            location = "Dressphere: Floral Fallal, Machina Maw, Full Throttle. Accessory: Enterprise. Grid: Higher Power, The End",
            detail = "Max HP can go past 9,999."
        ),
        ReferenceItem(
            id = "auto_ability_break_mp_limit",
            title = "Break MP Limit",
            location = "",
            detail = "Max MP can go past 999."
        ),
        ReferenceItem(
            id = "auto_ability_butterfingers",
            title = "Butterfingers",
            location = "",
            detail = "Fiends only drop their rare item."
        ),
        ReferenceItem(
            id = "auto_ability_chemist",
            title = "Chemist",
            location = "Dressphere: Alchemist",
            detail = "Recovery items work twice as well."
        ),
        ReferenceItem(
            id = "auto_ability_confuseproof",
            title = "Confuseproof",
            location = "Dressphere: Dark Knight. Accessory: Black Choker. Grid: Raging Giant",
            detail = "Immune to Confusion."
        ),
        ReferenceItem(
            id = "auto_ability_confusetouch",
            title = "Confusetouch",
            location = "Accessory: Chaos Shock. Grid: Raging Giant",
            detail = "Attacks also carry Confusion."
        ),
        ReferenceItem(
            id = "auto_ability_counterattack",
            title = "Counterattack",
            location = "Dressphere: Berserker",
            detail = "Hits back when struck physically."
        ),
        ReferenceItem(
            id = "auto_ability_critical",
            title = "Critical",
            location = "Dressphere: Lady Luck. Grid: Peerless, Last Resort",
            detail = "Every hit is critical."
        ),
        ReferenceItem(
            id = "auto_ability_curseproof",
            title = "Curseproof",
            location = "Dressphere: Dark Knight. Accessory: Gris-Gris Bag. Grid: Mortal Coil",
            detail = "Immune to Curse."
        ),
        ReferenceItem(
            id = "auto_ability_darkproof",
            title = "Darkproof",
            location = "Dressphere: Gunner. Accessory: Silver Glasses. Grid: Still of Night",
            detail = "Immune to Darkness."
        ),
        ReferenceItem(
            id = "auto_ability_darktouch",
            title = "Darktouch",
            location = "Accessory: Blind Shock. Grid: Still of Night, Disaster in Bloom",
            detail = "Attacks also carry Darkness."
        ),
        ReferenceItem(
            id = "auto_ability_deathproof",
            title = "Deathproof",
            location = "Dressphere: Dark Knight. Accessory: Angel Earrings. Grid: Bitter Farewell",
            detail = "Immune to Death."
        ),
        ReferenceItem(
            id = "auto_ability_deathtouch",
            title = "Deathtouch",
            location = "Accessory: Mortal Shock. Grid: Bitter Farewell",
            detail = "Attacks also carry Death."
        ),
        ReferenceItem(
            id = "auto_ability_defense_10",
            title = "Defense +10",
            location = "Grid: Hour of Need, Stonehewn",
            detail = "Defense +10."
        ),
        ReferenceItem(
            id = "auto_ability_defense_15",
            title = "Defense +15",
            location = "Grid: Unwavering Guard, Stonehewn",
            detail = "Defense +15."
        ),
        ReferenceItem(
            id = "auto_ability_defense_20",
            title = "Defense +20",
            location = "Grid: Valiant Lustre",
            detail = "Defense +20."
        ),
        ReferenceItem(
            id = "auto_ability_defense_5",
            title = "Defense +5",
            location = "Grid: Protection Halo",
            detail = "Defense +5."
        ),
        ReferenceItem(
            id = "auto_ability_doomproof",
            title = "Doomproof",
            location = "Grid: Bitter Farewell",
            detail = "Immune to Doom."
        ),
        ReferenceItem(
            id = "auto_ability_doomtouch",
            title = "Doomtouch",
            location = "Grid: Bitter Farewell",
            detail = "Attacks also carry Doom."
        ),
        ReferenceItem(
            id = "auto_ability_double_all",
            title = "Double All",
            location = "Accessory: Key to Success",
            detail = "EXP, AP, gil and items x2."
        ),
        ReferenceItem(
            id = "auto_ability_double_ap",
            title = "Double AP",
            location = "Grid: Covenant of Growth",
            detail = "AP x2."
        ),
        ReferenceItem(
            id = "auto_ability_double_exp",
            title = "Double EXP",
            location = "Dressphere: Lady Luck. Grid: Covenant of Growth",
            detail = "EXP x2."
        ),
        ReferenceItem(
            id = "auto_ability_double_hp",
            title = "Double HP",
            location = "Dressphere: Floral Fallal, Machina Maw, Full Throttle. Grid: Downtrodder, Tempered Will",
            detail = "Max HP x2."
        ),
        ReferenceItem(
            id = "auto_ability_double_items",
            title = "Double Items",
            location = "Dressphere: Lady Luck. Grid: Treasure Hunt",
            detail = "Items x2."
        ),
        ReferenceItem(
            id = "auto_ability_double_mp",
            title = "Double MP",
            location = "Grid: Tempered Will",
            detail = "Max MP x2."
        ),
        ReferenceItem(
            id = "auto_ability_dth_ptls_def",
            title = "Dth./Ptls. Def.",
            location = "",
            detail = "Immune to Death and Pointless."
        ),
        ReferenceItem(
            id = "auto_ability_elementalist",
            title = "Elementalist",
            location = "Dressphere: Alchemist",
            detail = "Elemental items work twice as well."
        ),
        ReferenceItem(
            id = "auto_ability_evade_and_counter",
            title = "Evade & Counter",
            location = "Dressphere: Berserker",
            detail = "Dodges physical hits and strikes back."
        ),
        ReferenceItem(
            id = "auto_ability_fiend_hunter_lv_2",
            title = "Fiend Hunter Lv. 2",
            location = "Dressphere: Gun Mage",
            detail = "Fiend Hunter wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_fire_eater",
            title = "Fire Eater",
            location = "Dressphere: Psychic. Accessory: Crimson Ring. Grid: Heart of Flame, Tetra Master",
            detail = "Fire damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_fire_ward",
            title = "Fire Ward",
            location = "Accessory: Red Ring",
            detail = "Half damage from fire."
        ),
        ReferenceItem(
            id = "auto_ability_fire_ice_eater",
            title = "Fire/Ice Eater",
            location = "Accessory: Sublimator",
            detail = "Fire and ice damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_fire_ice_strike",
            title = "Fire/Ice Strike",
            location = "Accessory: Freezerburn",
            detail = "Attacks also carry fire and ice elements."
        ),
        ReferenceItem(
            id = "auto_ability_fireproof",
            title = "Fireproof",
            location = "Accessory: NulBlaze Ring",
            detail = "No damage from fire."
        ),
        ReferenceItem(
            id = "auto_ability_firestrike",
            title = "Firestrike",
            location = "Accessory: Fiery Gleam. Grid: Heart of Flame",
            detail = "Attacks also carry fire element."
        ),
        ReferenceItem(
            id = "auto_ability_first_strike",
            title = "First Strike",
            location = "Dressphere: Thief. Accessory: Sprint Shoes. Grid: Highroad Winds, Mounted Assault",
            detail = "Acts first when a battle starts."
        ),
        ReferenceItem(
            id = "auto_ability_flurry_lv_2",
            title = "Flurry Lv. 2",
            location = "Dressphere: Trainer",
            detail = "Flurry wait time -30%."
        ),
        ReferenceItem(
            id = "auto_ability_flurry_lv_3",
            title = "Flurry Lv. 3",
            location = "Dressphere: Trainer",
            detail = "Flurry wait time -50%."
        ),
        ReferenceItem(
            id = "auto_ability_ghiki_lv_2",
            title = "Ghiki Lv. 2",
            location = "Dressphere: Trainer",
            detail = "Ghiki wait time -30%."
        ),
        ReferenceItem(
            id = "auto_ability_ghiki_lv_3",
            title = "Ghiki Lv. 3",
            location = "Dressphere: Trainer",
            detail = "Ghiki wait time -50%."
        ),
        ReferenceItem(
            id = "auto_ability_gillionaire",
            title = "Gillionaire",
            location = "Dressphere: Lady Luck. Grid: Horn of Plenty",
            detail = "Gil x2."
        ),
        ReferenceItem(
            id = "auto_ability_gravity_eater",
            title = "Gravity Eater",
            location = "Dressphere: Psychic. Grid: Downtrodder",
            detail = "Gravity damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_gravity_ward",
            title = "Gravity Ward",
            location = "",
            detail = "Half damage from gravity."
        ),
        ReferenceItem(
            id = "auto_ability_gravityproof",
            title = "Gravityproof",
            location = "Accessory: Black Ring",
            detail = "No damage from gravity."
        ),
        ReferenceItem(
            id = "auto_ability_gravitystrike",
            title = "Gravitystrike",
            location = "Grid: Downtrodder",
            detail = "Attacks also carry gravity element."
        ),
        ReferenceItem(
            id = "auto_ability_half_mp_cost",
            title = "Half MP Cost",
            location = "Dressphere: Trainer. Accessory: Gold Hairpin. Grid: Font of Power",
            detail = "Spells cost half."
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "auto_ability_health_preserver",
            title = "Health Preserver",
            location = "Accessory: Glass Buckle. Grid: Scourgebane, Abominable",
            detail = "Immune to Poison and Sleep."
        ),
        ReferenceItem(
            id = "auto_ability_holy_eater",
            title = "Holy Eater",
            location = "Grid: Sacred Beast",
            detail = "Holy damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_holystrike",
            title = "Holystrike",
            location = "Grid: Sacred Beast",
            detail = "Attacks also carry holy element."
        ),
        ReferenceItem(
            id = "auto_ability_hp_stroll",
            title = "HP Stroll",
            location = "Dressphere: Trainer. Accessory: Cat's Bell. Grid: Wishbringer",
            detail = "Regains HP while you walk."
        ),
        ReferenceItem(
            id = "auto_ability_hp_mp_stroll",
            title = "HP/MP Stroll",
            location = "Accessory: Heady Perfume",
            detail = "Regains HP and MP while you walk."
        ),
        ReferenceItem(
            id = "auto_ability_ice_eater",
            title = "Ice Eater",
            location = "Dressphere: Psychic. Accessory: Snow Ring. Grid: Ice Queen, Tetra Master",
            detail = "Ice damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_ice_ward",
            title = "Ice Ward",
            location = "Accessory: White Ring",
            detail = "Half damage from ice."
        ),
        ReferenceItem(
            id = "auto_ability_iceproof",
            title = "Iceproof",
            location = "Accessory: NulFrost Ring",
            detail = "No damage from ice."
        ),
        ReferenceItem(
            id = "auto_ability_icestrike",
            title = "Icestrike",
            location = "Accessory: Icy Gleam. Grid: Ice Queen",
            detail = "Attacks also carry ice element."
        ),
        ReferenceItem(
            id = "auto_ability_initiative",
            title = "Initiative",
            location = "Dressphere: Thief",
            detail = "Better odds of a preemptive strike."
        ),
        ReferenceItem(
            id = "auto_ability_itchproof",
            title = "Itchproof",
            location = "Dressphere: Berserker. Accessory: Favorite Outfit. Grid: Mortal Coil, Abominable",
            detail = "Immune to Itchy."
        ),
        ReferenceItem(
            id = "auto_ability_item_hunter",
            title = "Item Hunter",
            location = "Dressphere: Thief",
            detail = "Fiends drop items more often."
        ),
        ReferenceItem(
            id = "auto_ability_items_lv_2",
            title = "Items Lv. 2",
            location = "Dressphere: Alchemist",
            detail = "Items wait time -80%."
        ),
        ReferenceItem(
            id = "auto_ability_kijos_soul",
            title = "Kijo's Soul",
            location = "Accessory: Bloodlust",
            detail = "She only attacks, and never stops."
        ),
        ReferenceItem(
            id = "auto_ability_kogoro_lv_2",
            title = "Kogoro Lv. 2",
            location = "Dressphere: Trainer",
            detail = "Kogoro wait time -30%."
        ),
        ReferenceItem(
            id = "auto_ability_kogoro_lv_3",
            title = "Kogoro Lv. 3",
            location = "Dressphere: Trainer",
            detail = "Kogoro wait time -50%."
        ),
        ReferenceItem(
            id = "auto_ability_life_preserver",
            title = "Life Preserver",
            location = "Accessory: Safety Bit. Grid: Abominable",
            detail = "Immune to Petrification and Death."
        ),
        ReferenceItem(
            id = "auto_ability_lightning_eater",
            title = "Lightning Eater",
            location = "Dressphere: Psychic. Accessory: Ochre Ring. Grid: Thunder Spawn, Tetra Master",
            detail = "Lightning damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_lightning_ward",
            title = "Lightning Ward",
            location = "Accessory: Yellow Ring",
            detail = "Half damage from lightning."
        ),
        ReferenceItem(
            id = "auto_ability_lightningproof",
            title = "Lightningproof",
            location = "Accessory: NulShock Ring",
            detail = "No damage from lightning."
        ),
        ReferenceItem(
            id = "auto_ability_lightningstrike",
            title = "Lightningstrike",
            location = "Accessory: Lightning Gleam. Grid: Thunder Spawn",
            detail = "Attacks also carry lightning element."
        ),
        ReferenceItem(
            id = "auto_ability_ltg_water_eater",
            title = "Ltg./Water Eater",
            location = "Accessory: Short Circuit",
            detail = "Lightning and water damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_ltg_water_strike",
            title = "Ltg./Water Strike",
            location = "Accessory: Electrocutioner",
            detail = "Attacks also carry lightning and water elements."
        ),
        ReferenceItem(
            id = "auto_ability_luck_30",
            title = "Luck +30",
            location = "Grid: Ray of Hope",
            detail = "Luck +30."
        ),
        ReferenceItem(
            id = "auto_ability_magic_10",
            title = "Magic +10",
            location = "Grid: Bum Rush, Seething Cauldron",
            detail = "Magic +10."
        ),
        ReferenceItem(
            id = "auto_ability_magic_15",
            title = "Magic +15",
            location = "Grid: Undying Storm, Seething Cauldron, Chaos Maelstrom, White Signet, Black Tabard, Font of Power",
            detail = "Magic +15."
        ),
        ReferenceItem(
            id = "auto_ability_magic_20",
            title = "Magic +20",
            location = "Grid: Flash of Steel",
            detail = "Magic +20."
        ),
        ReferenceItem(
            id = "auto_ability_magic_5",
            title = "Magic +5",
            location = "Grid: Vanguard",
            detail = "Magic +5."
        ),
        ReferenceItem(
            id = "auto_ability_magic_booster",
            title = "Magic Booster",
            location = "Accessory: Soul of Thamasa. Grid: Peerless, Last Resort",
            detail = "Stronger spells at twice the MP cost."
        ),
        ReferenceItem(
            id = "auto_ability_magic_counter",
            title = "Magic Counter",
            location = "Dressphere: Berserker",
            detail = "Hits back when struck by magic."
        ),
        ReferenceItem(
            id = "auto_ability_magic_def_10",
            title = "Magic Def. +10",
            location = "Grid: Hour of Need, Enigma Plate",
            detail = "Magic Defense +10."
        ),
        ReferenceItem(
            id = "auto_ability_magic_def_15",
            title = "Magic Def. +15",
            location = "Grid: Unwavering Guard, Enigma Plate",
            detail = "Magic Defense +15."
        ),
        ReferenceItem(
            id = "auto_ability_magic_def_20",
            title = "Magic Def. +20",
            location = "Grid: Valiant Lustre",
            detail = "Magic Defense +20."
        ),
        ReferenceItem(
            id = "auto_ability_magic_def_5",
            title = "Magic Def. +5",
            location = "Grid: Protection Halo",
            detail = "Magic Defense +5."
        ),
        ReferenceItem(
            id = "auto_ability_majos_soul",
            title = "Majo's Soul",
            location = "Accessory: Wring",
            detail = "Black Magic with almost no wait."
        ),
        ReferenceItem(
            id = "auto_ability_more_encounters",
            title = "More Encounters",
            location = "Accessory: Lure Bracer",
            detail = "More random battles."
        ),
        ReferenceItem(
            id = "auto_ability_mp_stroll",
            title = "MP Stroll",
            location = "Dressphere: Trainer. Accessory: Wizard Bracelet",
            detail = "Regains MP while you walk."
        ),
        ReferenceItem(
            id = "auto_ability_nitro_black_magic",
            title = "Nitro Black Magic",
            location = "Accessory: Minerva's Plate",
            detail = "Black Magic wait time -40%, but no EXP or AP."
        ),
        ReferenceItem(
            id = "auto_ability_no_encounters",
            title = "No Encounters",
            location = "Accessory: Charm Bangle",
            detail = "No random battles."
        ),
        ReferenceItem(
            id = "auto_ability_omnistrike",
            title = "Omnistrike",
            location = "Accessory: Force of Nature",
            detail = "Every element added to attacks, and elemental damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_one_mp_cost",
            title = "One MP Cost",
            location = "Grid: Font of Power",
            detail = "Every spell costs 1 MP."
        ),
        ReferenceItem(
            id = "auto_ability_physicist",
            title = "Physicist",
            location = "Dressphere: Alchemist",
            detail = "Non-elemental items work twice as well."
        ),
        ReferenceItem(
            id = "auto_ability_piercing_magic",
            title = "Piercing Magic",
            location = "Dressphere: Festivalist. Grid: Shining Mirror",
            detail = "Spells go through Reflect."
        ),
        ReferenceItem(
            id = "auto_ability_pointlessproof",
            title = "Pointlessproof",
            location = "Dressphere: Festivalist. Accessory: Pearl Necklace",
            detail = "Immune to Pointless."
        ),
        ReferenceItem(
            id = "auto_ability_poison_sleep_atk",
            title = "Poison/Sleep Atk.",
            location = "",
            detail = "Attacks also carry Poison and Sleep."
        ),
        ReferenceItem(
            id = "auto_ability_poisonproof",
            title = "Poisonproof",
            location = "Dressphere: Dark Knight. Accessory: Star Pendant. Grid: Restless Sleep",
            detail = "Immune to Poison."
        ),
        ReferenceItem(
            id = "auto_ability_poisontouch",
            title = "Poisontouch",
            location = "Accessory: Venom Shock. Grid: Restless Sleep, Disaster in Bloom",
            detail = "Attacks also carry Poison."
        ),
        ReferenceItem(
            id = "auto_ability_ribbon",
            title = "Ribbon",
            location = "Dressphere: Mascot, Floral Fallal, Machina Maw, Full Throttle. Accessory: Ribbon. Grid: Abominable",
            detail = "Immune to all status ailments."
        ),
        ReferenceItem(
            id = "auto_ability_sanity_preserver",
            title = "Sanity Preserver",
            location = "Accessory: Faerie Earrings. Grid: Scourgebane, Abominable",
            detail = "Immune to Confusion and Berserk."
        ),
        ReferenceItem(
            id = "auto_ability_scan_lv_2",
            title = "Scan Lv. 2",
            location = "Dressphere: Gun Mage",
            detail = "Lets you rotate the model while scanning."
        ),
        ReferenceItem(
            id = "auto_ability_scan_lv_3",
            title = "Scan Lv. 3",
            location = "Dressphere: Gun Mage",
            detail = "Lets you scan your own party."
        ),
        ReferenceItem(
            id = "auto_ability_sense_preserver",
            title = "Sense Preserver",
            location = "Accessory: Beaded Brooch. Grid: Scourgebane, Abominable",
            detail = "Immune to Silence and Darkness."
        ),
        ReferenceItem(
            id = "auto_ability_silenceproof",
            title = "Silenceproof",
            location = "Dressphere: Festivalist. Accessory: White Cape. Grid: Still of Night",
            detail = "Immune to Silence."
        ),
        ReferenceItem(
            id = "auto_ability_silencetouch",
            title = "Silencetouch",
            location = "Accessory: Mute Shock. Grid: Still of Night, Disaster in Bloom",
            detail = "Attacks also carry Silence."
        ),
        ReferenceItem(
            id = "auto_ability_sleepproof",
            title = "Sleepproof",
            location = "Dressphere: Gunner. Accessory: Twist Headband. Grid: Restless Sleep",
            detail = "Immune to Sleep."
        ),
        ReferenceItem(
            id = "auto_ability_sleeptouch",
            title = "Sleeptouch",
            location = "Accessory: Dream Shock. Grid: Restless Sleep, Disaster in Bloom",
            detail = "Attacks also carry Sleep."
        ),
        ReferenceItem(
            id = "auto_ability_slowproof",
            title = "Slowproof",
            location = "Dressphere: Thief, Festivalist. Accessory: Pretty Orb. Grid: Highroad Winds, Mounted Assault",
            detail = "Immune to Slow."
        ),
        ReferenceItem(
            id = "auto_ability_slowtouch",
            title = "Slowtouch",
            location = "Accessory: Lag Shock",
            detail = "Attacks also carry Slow."
        ),
        ReferenceItem(
            id = "auto_ability_sos_critical",
            title = "SOS Critical",
            location = "Dressphere: Samurai",
            detail = "Every hit is critical at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_sos_haste",
            title = "SOS Haste",
            location = "Dressphere: Festivalist. Accessory: Haste Bangle. Grid: Highroad Winds",
            detail = "Haste at low HP."
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "auto_ability_sos_protect",
            title = "SOS Protect",
            location = "Dressphere: Warrior. Grid: Helios Guard",
            detail = "Protect at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_sos_reflect",
            title = "SOS Reflect",
            location = "",
            detail = "Reflect at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_sos_regen",
            title = "SOS Regen",
            location = "Dressphere: Festivalist. Accessory: Regen Bangle",
            detail = "Regen at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_sos_shell",
            title = "SOS Shell",
            location = "Grid: Selene Guard",
            detail = "Shell at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_sos_spellspring",
            title = "SOS Spellspring",
            location = "Dressphere: Lady Luck",
            detail = "Free spells at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_sos_wall",
            title = "SOS Wall",
            location = "Dressphere: Festivalist. Accessory: Wall Ring",
            detail = "Shell + Protect at low HP."
        ),
        ReferenceItem(
            id = "auto_ability_spellspring",
            title = "Spellspring",
            location = "Accessory: Ragnarok. Grid: Last Resort",
            detail = "Every spell is free."
        ),
        ReferenceItem(
            id = "auto_ability_stoneproof",
            title = "Stoneproof",
            location = "Dressphere: Dark Knight. Accessory: Gold Anklet. Grid: Mortal Coil",
            detail = "Immune to Petrification."
        ),
        ReferenceItem(
            id = "auto_ability_stonetouch",
            title = "Stonetouch",
            location = "Accessory: Stone Shock. Grid: Mortal Coil, Disaster in Bloom",
            detail = "Attacks also carry Petrification."
        ),
        ReferenceItem(
            id = "auto_ability_stopproof",
            title = "Stopproof",
            location = "Dressphere: Thief, Festivalist. Accessory: Dragonfly Orb. Grid: Highroad Winds, Mounted Assault",
            detail = "Immune to Stop."
        ),
        ReferenceItem(
            id = "auto_ability_stoptouch",
            title = "Stoptouch",
            location = "Accessory: System Shock",
            detail = "Attacks also carry Stop."
        ),
        ReferenceItem(
            id = "auto_ability_strength_10",
            title = "Strength +10",
            location = "Grid: Bum Rush, Strength of One",
            detail = "Strength +10."
        ),
        ReferenceItem(
            id = "auto_ability_strength_15",
            title = "Strength +15",
            location = "Grid: Undying Storm, Strength of One, Pride of the Sword, Samurai's Honor, Blood of the Beast",
            detail = "Strength +15."
        ),
        ReferenceItem(
            id = "auto_ability_strength_20",
            title = "Strength +20",
            location = "Grid: Flash of Steel",
            detail = "Strength +20."
        ),
        ReferenceItem(
            id = "auto_ability_strength_5",
            title = "Strength +5",
            location = "Grid: Vanguard",
            detail = "Strength +5."
        ),
        ReferenceItem(
            id = "auto_ability_super_ribbon",
            title = "Super Ribbon",
            location = "Accessory: Shmooth Shailing",
            detail = "Immune to status ailments and Death, but casts Slow."
        ),
        ReferenceItem(
            id = "auto_ability_tetra_absorb",
            title = "Tetra Absorb",
            location = "",
            detail = "Fire, ice and lightning damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_tetra_eater",
            title = "Tetra Eater",
            location = "Accessory: Tetra Bracelet",
            detail = "Fire, ice, lightning, and water damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_tetra_ward",
            title = "Tetra Ward",
            location = "Accessory: Tetra Band",
            detail = "Half damage from fire, ice, lightning, and water."
        ),
        ReferenceItem(
            id = "auto_ability_tetraproof",
            title = "Tetraproof",
            location = "Accessory: Tetra Guard",
            detail = "No damage from fire, ice, lightning, and water."
        ),
        ReferenceItem(
            id = "auto_ability_tetrastrike",
            title = "Tetrastrike",
            location = "Accessory: Tetra Gloves. Grid: Tetra Master",
            detail = "Fire, ice, lightning and water added to attacks."
        ),
        ReferenceItem(
            id = "auto_ability_time_preserver",
            title = "Time Preserver",
            location = "Accessory: Kinesis Badge",
            detail = "Immune to Slow and Stop."
        ),
        ReferenceItem(
            id = "auto_ability_trigger_happy_lv_2",
            title = "Trigger Happy Lv. 2",
            location = "Dressphere: Gunner",
            detail = "More time for Trigger Happy."
        ),
        ReferenceItem(
            id = "auto_ability_trigger_happy_lv_3",
            title = "Trigger Happy Lv. 3",
            location = "Dressphere: Gunner",
            detail = "Even more time for Trigger Happy."
        ),
        ReferenceItem(
            id = "auto_ability_triple_ap",
            title = "Triple AP",
            location = "Accessory: AP Egg. Grid: Intrepid",
            detail = "AP x3."
        ),
        ReferenceItem(
            id = "auto_ability_triple_hp",
            title = "Triple HP",
            location = "Dressphere: Floral Fallal, Machina Maw, Full Throttle",
            detail = "Max HP x3."
        ),
        ReferenceItem(
            id = "auto_ability_turbo_arcana",
            title = "Turbo Arcana",
            location = "Accessory: Arcane Tome. Grid: Chaos Maelstrom, Tricks of the Trade",
            detail = "Arcana wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_turbo_black_magic",
            title = "Turbo Black Magic",
            location = "Accessory: Black Tome. Grid: Black Tabard, Tricks of the Trade",
            detail = "Black Magic wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_turbo_bushido",
            title = "Turbo Bushido",
            location = "Accessory: Bushido Tome. Grid: Samurai's Honor, Mercurial Strike",
            detail = "Bushido wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_turbo_instinct",
            title = "Turbo Instinct",
            location = "Accessory: Nature's Tome. Grid: Blood of the Beast, Mercurial Strike",
            detail = "Instinct wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_turbo_swordplay",
            title = "Turbo Swordplay",
            location = "Accessory: Sword Tome. Grid: Pride of the Sword, Mercurial Strike",
            detail = "Swordplay wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_turbo_white_magic",
            title = "Turbo White Magic",
            location = "Accessory: White Tome. Grid: White Signet, Tricks of the Trade",
            detail = "White Magic wait time -40%."
        ),
        ReferenceItem(
            id = "auto_ability_water_eater",
            title = "Water Eater",
            location = "Dressphere: Psychic. Accessory: Cerulean Ring. Grid: Menace of the Deep, Tetra Master",
            detail = "Water damage heals you."
        ),
        ReferenceItem(
            id = "auto_ability_water_ward",
            title = "Water Ward",
            location = "Accessory: Blue Ring",
            detail = "Half damage from water."
        ),
        ReferenceItem(
            id = "auto_ability_waterproof",
            title = "Waterproof",
            location = "Accessory: NulTide Ring",
            detail = "No damage from water."
        ),
        ReferenceItem(
            id = "auto_ability_waterstrike",
            title = "Waterstrike",
            location = "Accessory: Watery Gleam. Grid: Menace of the Deep",
            detail = "Attacks also carry water element."
        ),
        ReferenceItem(
            id = "auto_ability_white_magic_lv_2",
            title = "White Magic Lv. 2",
            location = "Dressphere: White Mage",
            detail = "White Magic wait time -30%."
        ),
        ReferenceItem(
            id = "auto_ability_white_magic_lv_3",
            title = "White Magic Lv. 3",
            location = "Dressphere: White Mage",
            detail = "White Magic wait time -50%."
        )
    )
}
