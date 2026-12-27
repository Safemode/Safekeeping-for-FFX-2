package com.safemode.safekeepingforffx2.data.reference

/**
 * Reference list of the consumable items. Nothing to track, so it has no checkboxes.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object ItemList {

    const val CATEGORY_ID = "item_list"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Item List",
        trackProgress = false,
        items = part1() + part2()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "item_potion",
            title = "Potion",
            location = "",
            detail = "Restores 200 HP, one ally. Costs 50 gil. Every shop. Sells for 12 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_hi_potion",
            title = "Hi-Potion",
            location = "",
            detail = "Restores 1,000 HP, one ally. Costs 500 gil. Every shop from Ch. 3 onward, except Guadosalam. Before then, only O'aka on the Celsius. Sells for 125 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_x_potion",
            title = "X-Potion",
            location = "",
            detail = "Full HP, one ally. Sells for 250 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_mega_potion",
            title = "Mega-Potion",
            location = "",
            detail = "Restores 2,000 HP, whole party. Sells for 375 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_ether",
            title = "Ether",
            location = "",
            detail = "Restores 100 MP, one ally. Sells for 250 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_turbo_ether",
            title = "Turbo Ether",
            location = "",
            detail = "Restores 500 MP, one ally. Sells for 750 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_phoenix_down",
            title = "Phoenix Down",
            location = "",
            detail = "Revives one ally. Costs 100 gil. Every shop except Guadosalam. Sells for 25 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_mega_phoenix",
            title = "Mega Phoenix",
            location = "",
            detail = "Revives the whole party. Sells for 1,000 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_elixir",
            title = "Elixir",
            location = "",
            detail = "Full HP and MP, one ally. Sells for 1,250 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_megalixir",
            title = "Megalixir",
            location = "",
            detail = "Full HP and MP, whole party. Sells for 5,000 gil.",
            section = "Recovery Items"
        ),
        ReferenceItem(
            id = "item_antidote",
            title = "Antidote",
            location = "",
            detail = "Clears Poison. Costs 50 gil. Every shop. Sells for 12 gil.",
            section = "Support Items"
        ),
        ReferenceItem(
            id = "item_soft",
            title = "Soft",
            location = "",
            detail = "Clears Petrification. Costs 50 gil. Every shop. Sells for 12 gil.",
            section = "Support Items"
        ),
        ReferenceItem(
            id = "item_eye_drops",
            title = "Eye Drops",
            location = "",
            detail = "Clears Darkness. Costs 50 gil. Every shop. Sells for 12 gil.",
            section = "Support Items"
        ),
        ReferenceItem(
            id = "item_echo_screen",
            title = "Echo Screen",
            location = "",
            detail = "Clears Silence. Costs 50 gil. Every shop. Sells for 12 gil.",
            section = "Support Items"
        ),
        ReferenceItem(
            id = "item_holy_water",
            title = "Holy Water",
            location = "",
            detail = "Clears Curse, Itchy, and Pointless. Costs 300 gil. Every shop. Sells for 75 gil.",
            section = "Support Items"
        ),
        ReferenceItem(
            id = "item_remedy",
            title = "Remedy",
            location = "",
            detail = "Clears all status ailments. Sells for 375 gil.",
            section = "Support Items"
        ),
        ReferenceItem(
            id = "item_budget_grenade",
            title = "Budget Grenade",
            location = "",
            detail = "Damage, all fiends. Sells for 12 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_grenade",
            title = "Grenade",
            location = "",
            detail = "Damage, all fiends. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_s_bomb",
            title = "S-Bomb",
            location = "",
            detail = "Damage, all fiends. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_m_bomb",
            title = "M-Bomb",
            location = "",
            detail = "Damage, all fiends. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_l_bomb",
            title = "L-Bomb",
            location = "",
            detail = "Damage, all fiends. Sells for 100 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_sleep_grenade",
            title = "Sleep Grenade",
            location = "",
            detail = "Damage plus Sleep, all fiends. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_silence_grenade",
            title = "Silence Grenade",
            location = "",
            detail = "Damage plus Silence, all fiends. Sells for 37 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_dark_grenade",
            title = "Dark Grenade",
            location = "",
            detail = "Damage plus Darkness, all fiends. Sells for 37 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_petrify_grenade",
            title = "Petrify Grenade",
            location = "",
            detail = "Damage plus Petrification, all fiends. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_bomb_fragment",
            title = "Bomb Fragment",
            location = "",
            detail = "Fire damage, one fiend. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_bomb_core",
            title = "Bomb Core",
            location = "",
            detail = "Fire damage, one fiend. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_fire_gem",
            title = "Fire Gem",
            location = "",
            detail = "Fire damage, all fiends. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_antarctic_wind",
            title = "Antarctic Wind",
            location = "",
            detail = "Ice damage, one fiend. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_arctic_wind",
            title = "Arctic Wind",
            location = "",
            detail = "Ice damage, one fiend. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_ice_gem",
            title = "Ice Gem",
            location = "",
            detail = "Ice damage, all fiends. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_electro_marble",
            title = "Electro Marble",
            location = "",
            detail = "Lightning damage, one fiend. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_lightning_marble",
            title = "Lightning Marble",
            location = "",
            detail = "Lightning damage, one fiend. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_lightning_gem",
            title = "Lightning Gem",
            location = "",
            detail = "Lightning damage, all fiends. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_fish_scale",
            title = "Fish Scale",
            location = "",
            detail = "Water damage, one fiend. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_dragon_scale",
            title = "Dragon Scale",
            location = "",
            detail = "Water damage, one fiend. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_water_gem",
            title = "Water Gem",
            location = "",
            detail = "Water damage, all fiends. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_shadow_gem",
            title = "Shadow Gem",
            location = "",
            detail = "A quarter of HP off all fiends. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_shining_gem",
            title = "Shining Gem",
            location = "",
            detail = "Non-elemental damage, one fiend. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_blessed_gem",
            title = "Blessed Gem",
            location = "",
            detail = "Holy damage, one fiend. Sells for 125 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_supreme_gem",
            title = "Supreme Gem",
            location = "",
            detail = "Non-elemental damage, all fiends. Sells for 250 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_poison_fang",
            title = "Poison Fang",
            location = "",
            detail = "Damage plus Poison, one fiend. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_silver_hourglass",
            title = "Silver Hourglass",
            location = "",
            detail = "Delays one fiend. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_gold_hourglass",
            title = "Gold Hourglass",
            location = "",
            detail = "Delays all fiends. Sells for 37 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_candle_of_life",
            title = "Candle of Life",
            location = "",
            detail = "Doom, one fiend. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_farplane_shadow",
            title = "Farplane Shadow",
            location = "",
            detail = "Chance of instant KO, one fiend. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_dark_matter",
            title = "Dark Matter",
            location = "",
            detail = "Major damage, all fiends. Sells for 7,500 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_chocobo_feather",
            title = "Chocobo Feather",
            location = "",
            detail = "Haste, one ally. Sells for 40 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_chocobo_wing",
            title = "Chocobo Wing",
            location = "",
            detail = "Haste, whole party. Sells for 50 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_lunar_curtain",
            title = "Lunar Curtain",
            location = "",
            detail = "Shell, whole party. Sells for 45 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_light_curtain",
            title = "Light Curtain",
            location = "",
            detail = "Protect, whole party. Sells for 45 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_star_curtain",
            title = "Star Curtain",
            location = "",
            detail = "Reflect, whole party. Sells for 45 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_healing_spring",
            title = "Healing Spring",
            location = "",
            detail = "Regen, whole party. Sells for 150 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_mana_spring",
            title = "Mana Spring",
            location = "",
            detail = "Drains MP from one fiend. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_stamina_spring",
            title = "Stamina Spring",
            location = "",
            detail = "Drains HP from one fiend. Sells for 75 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_soul_spring",
            title = "Soul Spring",
            location = "",
            detail = "Drains HP and MP from one fiend. Sells for 100 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_dispel_tonic",
            title = "Dispel Tonic",
            location = "",
            detail = "Removes spell effects from one fiend. Sells for 70 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_stamina_tablet",
            title = "Stamina Tablet",
            location = "",
            detail = "Max HP x2, one ally. Sells for 200 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_mana_tablet",
            title = "Mana Tablet",
            location = "",
            detail = "Max MP x2, one ally. Sells for 300 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_stamina_tonic",
            title = "Stamina Tonic",
            location = "",
            detail = "Max HP x2, whole party. Sells for 400 gil.",
            section = "Attack Items"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "item_mana_tonic",
            title = "Mana Tonic",
            location = "",
            detail = "Max MP x2, whole party. Sells for 400 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_twin_stars",
            title = "Twin Stars",
            location = "",
            detail = "Free spells, one ally. Sells for 200 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_three_stars",
            title = "Three Stars",
            location = "",
            detail = "Free spells, whole party. Sells for 1,250 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_hero_drink",
            title = "Hero Drink",
            location = "",
            detail = "Immune to damage for a while, one ally. Sells for 25 gil.",
            section = "Attack Items"
        ),
        ReferenceItem(
            id = "item_gysahl_greens",
            title = "Gysahl Greens",
            location = "",
            detail = "The only greens that catch a chocobo. Use them once it is the last fiend standing. Sells for 25 gil.",
            section = "Greens"
        ),
        ReferenceItem(
            id = "item_sylkis_greens",
            title = "Sylkis Greens",
            location = "",
            detail = "Raises ranch chocobos from level 4 to 5. Sells for 25 gil.",
            section = "Greens"
        ),
        ReferenceItem(
            id = "item_mimett_greens",
            title = "Mimett Greens",
            location = "",
            detail = "Raises ranch chocobos from level 2 to 4. Sells for 25 gil.",
            section = "Greens"
        ),
        ReferenceItem(
            id = "item_pahsana_greens",
            title = "Pahsana Greens",
            location = "",
            detail = "Keeps a chocobo busy in battle, and raises ranch chocobos from level 1 to 2. Sells for 25 gil.",
            section = "Greens"
        )
    )
}
