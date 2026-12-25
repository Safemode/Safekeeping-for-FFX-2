package com.safemode.safekeepingforffx2.data.reference

/**
 * What each Gullwing can learn from every dressphere, with its AP cost. Abilities known from the start
 * are left out, since there is nothing to earn.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object DressphereAbilities {

    const val CATEGORY_ID = "dressphere_abilities"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Dressphere Abilities",
        note = "Pick a character at the top: each one learns abilities on her own. Abilities a dressphere starts with aren't listed. " +
            "An ability only gains AP while it is the one selected in the dressphere's menu.",
        perCharacter = true,
        collapsible = true,
        items = part1() + part2() + part3() + part4() + part5() + part6() + part7()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_gunner_potshot",
            title = "Potshot",
            location = "20 AP",
            detail = "Damage, one fiend. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_cheap_shot",
            title = "Cheap Shot",
            location = "30 AP, after Potshot",
            detail = "Damage that ignores Defense. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_enchanted_ammo",
            title = "Enchanted Ammo",
            location = "30 AP",
            detail = "Magic damage, one fiend. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_target_mp",
            title = "Target MP",
            location = "30 AP, after Enchanted Ammo",
            detail = "Hits a fiend's MP. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_quarter_pounder",
            title = "Quarter Pounder",
            location = "40 AP, after Target MP",
            detail = "Takes a quarter of one fiend's HP. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_on_the_level",
            title = "On the Level",
            location = "40 AP, after Target MP",
            detail = "Damage based on her level. 12 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_burst_shot",
            title = "Burst Shot",
            location = "60 AP",
            detail = "Critical damage, one fiend. 12 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_table_turner",
            title = "Table-turner",
            location = "60 AP, after Potshot",
            detail = "Hits harder against high Defense. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_scattershot",
            title = "Scattershot",
            location = "80 AP, after Burst Shot",
            detail = "Damage, all fiends. 8 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_scatterburst",
            title = "Scatterburst",
            location = "120 AP, after Scattershot",
            detail = "Critical damage, all fiends. 36 MP.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_darkproof",
            title = "Darkproof",
            location = "30 AP",
            detail = "Immune to Darkness.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_sleepproof",
            title = "Sleepproof",
            location = "30 AP, after Darkproof",
            detail = "Immune to Sleep.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_trigger_happy_lv_2",
            title = "Trigger Happy Lv. 2",
            location = "80 AP",
            detail = "More time for Trigger Happy.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_gunner_trigger_happy_lv_3",
            title = "Trigger Happy Lv. 3",
            location = "150 AP, after Trigger Happy Lv. 2",
            detail = "Even more time for Trigger Happy.",
            section = "Gunner"
        ),
        ReferenceItem(
            id = "ability_thief_pilfer_gil",
            title = "Pilfer Gil",
            location = "30 AP",
            detail = "Takes gil, one fiend. 2 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_borrowed_time",
            title = "Borrowed Time",
            location = "100 AP",
            detail = "Stop, one fiend. 16 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_pilfer_hp",
            title = "Pilfer HP",
            location = "60 AP, after Pilfer Gil",
            detail = "Takes HP, one fiend. 10 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_pilfer_mp",
            title = "Pilfer MP",
            location = "60 AP, after Pilfer HP",
            detail = "Takes MP, one fiend.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_sticky_fingers",
            title = "Sticky Fingers",
            location = "120 AP, after Pilfer Gil",
            detail = "Steal that never fails. 20 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_master_thief",
            title = "Master Thief",
            location = "140 AP, after Sticky Fingers",
            detail = "Steals the rare item. 20 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_soul_swipe",
            title = "Soul Swipe",
            location = "160 AP, after Pilfer Gil",
            detail = "Berserk, one fiend. 12 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_steal_will",
            title = "Steal Will",
            location = "160 AP, after Soul Swipe",
            detail = "Makes one fiend run away. 18 MP.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_flee",
            title = "Flee",
            location = "10 AP",
            detail = "Gets the party out of battle.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_item_hunter",
            title = "Item Hunter",
            location = "60 AP",
            detail = "Fiends drop items more often.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_first_strike",
            title = "First Strike",
            location = "40 AP",
            detail = "Acts first when a battle starts.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_initiative",
            title = "Initiative",
            location = "60 AP, after First Strike",
            detail = "Better odds of a preemptive strike.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_slowproof",
            title = "Slowproof",
            location = "20 AP, after Item Hunter",
            detail = "Immune to Slow.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_thief_stopproof",
            title = "Stopproof",
            location = "40 AP, after Slowproof",
            detail = "Immune to Stop.",
            section = "Thief"
        ),
        ReferenceItem(
            id = "ability_warrior_sentinel",
            title = "Sentinel",
            location = "20 AP",
            detail = "Takes less physical damage until her next turn.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_flametongue",
            title = "Flametongue",
            location = "20 AP",
            detail = "Fire damage, one fiend. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_ice_brand",
            title = "Ice Brand",
            location = "20 AP",
            detail = "Ice damage, one fiend. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_thunder_blade",
            title = "Thunder Blade",
            location = "20 AP",
            detail = "Lightning damage, one fiend. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_liquid_steel",
            title = "Liquid Steel",
            location = "20 AP",
            detail = "Water damage, one fiend. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_demi_sword",
            title = "Demi Sword",
            location = "60 AP, after Flametongue, Ice Brand, Thunder Blade, and Liquid Steel",
            detail = "Gravity damage, one fiend. 6 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_excalibur",
            title = "Excalibur",
            location = "120 AP, after Demi Sword",
            detail = "Holy damage, one fiend. 24 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_armor_break",
            title = "Armor Break",
            location = "30 AP",
            detail = "Damage, Defense down. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_magic_break",
            title = "Magic Break",
            location = "30 AP",
            detail = "Damage, Magic down. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_mental_break",
            title = "Mental Break",
            location = "30 AP, after Magic Break",
            detail = "Damage, Magic Defense down. 4 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_delay_attack",
            title = "Delay Attack",
            location = "100 AP, after Armor Break",
            detail = "Damage and a short delay. 10 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_delay_buster",
            title = "Delay Buster",
            location = "120 AP, after Delay Attack",
            detail = "Damage and a long delay. 16 MP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_assault",
            title = "Assault",
            location = "100 AP, after Sentinel",
            detail = "Berserk, Haste, Shell and Protect, whole party.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_warrior_sos_protect",
            title = "SOS Protect",
            location = "20 AP, after Sentinel",
            detail = "Protect at low HP.",
            section = "Warrior"
        ),
        ReferenceItem(
            id = "ability_songstress_samba_of_silence",
            title = "Samba of Silence",
            location = "20 AP",
            detail = "Silence on all fiends for as long as she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_mp_mambo",
            title = "MP Mambo",
            location = "20 AP, needs Magical Dances, Vol. I",
            detail = "Free spells for the party while she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_magical_masque",
            title = "Magical Masque",
            location = "20 AP, needs Magical Dances, Vol. II",
            detail = "Party is immune to magic while she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_sleepy_shuffle",
            title = "Sleepy Shuffle",
            location = "80 AP",
            detail = "Sleep on all fiends for as long as she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_carnival_cancan",
            title = "Carnival Cancan",
            location = "80 AP, after Sleepy Shuffle",
            detail = "Party max HP x2 while she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_slow_dance",
            title = "Slow Dance",
            location = "60 AP",
            detail = "Slow on all fiends for as long as she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_brake_dance",
            title = "Brake-dance",
            location = "120 AP, after Slow Dance",
            detail = "Stop on all fiends for as long as she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_jitterbug",
            title = "Jitterbug",
            location = "120 AP, after Slow Dance",
            detail = "Haste for the party while she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_dirty_dancing",
            title = "Dirty Dancing",
            location = "160 AP, after Carnival Cancan",
            detail = "Every party hit is critical while she dances.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_battle_cry",
            title = "Battle Cry",
            location = "10 AP",
            detail = "Party Strength up. 4 MP.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_cantus_firmus",
            title = "Cantus Firmus",
            location = "10 AP, after Battle Cry",
            detail = "Party Defense up. 4 MP.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_esoteric_melody",
            title = "Esoteric Melody",
            location = "10 AP",
            detail = "Party Magic up. 4 MP.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_disenchant",
            title = "Disenchant",
            location = "10 AP, after Esoteric Melody",
            detail = "Party Magic Defense up. 4 MP.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_perfect_pitch",
            title = "Perfect Pitch",
            location = "10 AP",
            detail = "Party Accuracy up. 4 MP.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_songstress_matadors_song",
            title = "Matador's Song",
            location = "10 AP, after Perfect Pitch",
            detail = "Party Evasion up. 4 MP.",
            section = "Songstress"
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_twinkler",
            title = "Twinkler",
            location = "30 AP",
            detail = "Heals her HP and ailments. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_spinner",
            title = "Spinner",
            location = "30 AP",
            detail = "Damage plus Confusion, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_popper",
            title = "Popper",
            location = "30 AP, after Spinner",
            detail = "Damage, one fiend. 8 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_festivalist_yuna_fountain",
            title = "Fountain",
            location = "40 AP, after Popper",
            detail = "Damage, all fiends. 12 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_ice_sandals",
            title = "Ice Sandals",
            location = "30 AP",
            detail = "Ice damage. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_ltng_sandals",
            title = "Ltng. Sandals",
            location = "30 AP",
            detail = "Lightning damage. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_water_sandals",
            title = "Water Sandals",
            location = "30 AP",
            detail = "Water damage. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_flare_sandals",
            title = "Flare Sandals",
            location = "60 AP, after Fire Sandals, Ice Sandals, Ltng. Sandals, and Water Sandals",
            detail = "Flare, a random ailment, or both. 12 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_ultima_sandals",
            title = "Ultima Sandals",
            location = "100 AP, after Flare Sandals",
            detail = "Ultima, a random ailment, or both. 24 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_piercing_magic",
            title = "Piercing Magic",
            location = "30 AP, after Silenceproof",
            detail = "Spells go through Reflect.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_silenceproof",
            title = "Silenceproof",
            location = "30 AP",
            detail = "Immune to Silence.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_pointlessproof",
            title = "Pointlessproof",
            location = "20 AP",
            detail = "Immune to Pointless.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_sos_regen",
            title = "SOS Regen",
            location = "30 AP, after Pointlessproof",
            detail = "Regen at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_yuna_sos_wall",
            title = "SOS Wall",
            location = "100 AP, after SOS Regen",
            detail = "Shell + Protect at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_twinkler",
            title = "Twinkler",
            location = "30 AP",
            detail = "Heals her HP and ailments. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_spinner",
            title = "Spinner",
            location = "30 AP",
            detail = "Damage plus Confusion, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_popper",
            title = "Popper",
            location = "30 AP, after Spinner",
            detail = "Damage, one fiend. 8 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_fountain",
            title = "Fountain",
            location = "40 AP, after Popper",
            detail = "Damage, all fiends. 12 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_ice_fish",
            title = "Ice Fish",
            location = "30 AP",
            detail = "Ice damage, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_ltng_fish",
            title = "Ltng. Fish",
            location = "30 AP",
            detail = "Lightning damage, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_water_fish",
            title = "Water Fish",
            location = "30 AP",
            detail = "Water damage, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_gravity_fish",
            title = "Gravity Fish",
            location = "60 AP, after Fire Fish, Ice Fish, Ltng. Fish, and Water Fish",
            detail = "Gravity damage, one fiend. 12 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_holy_fish",
            title = "Holy Fish",
            location = "100 AP, after Gravity Fish",
            detail = "Holy damage, one fiend. 20 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_slowproof",
            title = "Slowproof",
            location = "20 AP",
            detail = "Immune to Slow.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_stopproof",
            title = "Stopproof",
            location = "40 AP, after Slowproof",
            detail = "Immune to Stop.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_pointlessproof",
            title = "Pointlessproof",
            location = "20 AP",
            detail = "Immune to Pointless.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_sos_regen",
            title = "SOS Regen",
            location = "30 AP, after Pointlessproof",
            detail = "Regen at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_rikku_sos_wall",
            title = "SOS Wall",
            location = "100 AP, after SOS Regen",
            detail = "Shell + Protect at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_twinkler",
            title = "Twinkler",
            location = "30 AP",
            detail = "Heals her HP and ailments. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_spinner",
            title = "Spinner",
            location = "30 AP",
            detail = "Damage plus Confusion, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_popper",
            title = "Popper",
            location = "30 AP, after Spinner",
            detail = "Damage, one fiend. 8 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_fountain",
            title = "Fountain",
            location = "40 AP, after Popper",
            detail = "Damage, all fiends. 12 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_silence_mask",
            title = "Silence Mask",
            location = "30 AP",
            detail = "Damage plus Silence, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_sleep_mask",
            title = "Sleep Mask",
            location = "30 AP",
            detail = "Damage plus Sleep, one fiend. 8 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_poison_mask",
            title = "Poison Mask",
            location = "30 AP",
            detail = "Damage plus Poison, one fiend. 6 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_stop_mask",
            title = "Stop Mask",
            location = "60 AP, after Blind Mask, Silence Mask, Sleep Mask, and Poison Mask",
            detail = "Damage plus Stop, one fiend. 14 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_petro_mask",
            title = "Petro Mask",
            location = "80 AP, after Stop Mask",
            detail = "Damage plus Petrification, one fiend. 26 MP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_slowproof",
            title = "Slowproof",
            location = "20 AP",
            detail = "Immune to Slow.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_stopproof",
            title = "Stopproof",
            location = "40 AP, after Slowproof",
            detail = "Immune to Stop.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_sos_haste",
            title = "SOS Haste",
            location = "50 AP, after Stopproof",
            detail = "Haste at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_sos_regen",
            title = "SOS Regen",
            location = "30 AP",
            detail = "Regen at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_festivalist_paine_sos_wall",
            title = "SOS Wall",
            location = "100 AP, after SOS Regen",
            detail = "Shell + Protect at low HP.",
            section = "Festivalist",
            requiresInternational = true,
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_black_mage_fira",
            title = "Fira",
            location = "40 AP, after Fire",
            detail = "Fire damage, one or all fiends. 12 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_blizzara",
            title = "Blizzara",
            location = "40 AP, after Blizzard",
            detail = "Ice damage, one or all fiends. 12 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_thundara",
            title = "Thundara",
            location = "40 AP, after Thunder",
            detail = "Lightning damage, one or all fiends. 12 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_watera",
            title = "Watera",
            location = "40 AP, after Water",
            detail = "Water damage, one or all fiends. 12 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_firaga",
            title = "Firaga",
            location = "100 AP, after Fira",
            detail = "Fire damage, one or all fiends. 24 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_blizzaga",
            title = "Blizzaga",
            location = "100 AP, after Blizzara",
            detail = "Ice damage, one or all fiends. 24 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_thundaga",
            title = "Thundaga",
            location = "100 AP, after Thundara",
            detail = "Lightning damage, one or all fiends. 24 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_waterga",
            title = "Waterga",
            location = "100 AP, after Watera",
            detail = "Water damage, one or all fiends. 24 MP.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_focus",
            title = "Focus",
            location = "10 AP",
            detail = "Own Magic up.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_mp_absorb",
            title = "MP Absorb",
            location = "10 AP, after Focus",
            detail = "Drains MP, one fiend.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_black_magic_lv_2",
            title = "Black Magic Lv. 2",
            location = "40 AP, after MP Absorb",
            detail = "Black Magic wait time -30%.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_black_mage_black_magic_lv_3",
            title = "Black Magic Lv. 3",
            location = "60 AP, after Black Magic Lv. 2",
            detail = "Black Magic wait time -50%.",
            section = "Black Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_vigor",
            title = "Vigor",
            location = "20 AP, after Pray",
            detail = "Heals her own HP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_cura",
            title = "Cura",
            location = "40 AP",
            detail = "Medium heal, one or all allies. 10 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_curaga",
            title = "Curaga",
            location = "80 AP, after Cura",
            detail = "Big heal, one or all allies. 20 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_regen",
            title = "Regen",
            location = "80 AP, after Curaga",
            detail = "Heals over time, one ally. 40 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_esuna",
            title = "Esuna",
            location = "20 AP",
            detail = "Clears ailments, one ally. 10 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_dispel",
            title = "Dispel",
            location = "30 AP, after Esuna",
            detail = "Removes spell effects from one fiend. 12 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_life",
            title = "Life",
            location = "30 AP",
            detail = "Revives one ally. 18 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_full_life",
            title = "Full-Life",
            location = "160 AP, after Life",
            detail = "Revives one ally with full HP. 60 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_shell",
            title = "Shell",
            location = "30 AP",
            detail = "Party takes less magic damage. 10 MP.",
            section = "White Mage"
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_white_mage_protect",
            title = "Protect",
            location = "30 AP, after Shell",
            detail = "Party takes less physical damage. 12 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_reflect",
            title = "Reflect",
            location = "30 AP, after Protect",
            detail = "Bounces spells back for the party. 14 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_full_cure",
            title = "Full-Cure",
            location = "80 AP, after Regen",
            detail = "Full HP and no ailments, one ally. 99 MP.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_white_magic_lv_2",
            title = "White Magic Lv. 2",
            location = "40 AP, after Vigor",
            detail = "White Magic wait time -30%.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_white_mage_white_magic_lv_3",
            title = "White Magic Lv. 3",
            location = "60 AP, after White Magic Lv. 2",
            detail = "White Magic wait time -50%.",
            section = "White Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_shell_cracker",
            title = "Shell Cracker",
            location = "20 AP",
            detail = "4x damage to Helms. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_anti_aircraft",
            title = "Anti-Aircraft",
            location = "20 AP",
            detail = "4x damage to Birds and Wasps. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_silver_bullet",
            title = "Silver Bullet",
            location = "20 AP",
            detail = "4x damage to Lupines. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_flan_eater",
            title = "Flan Eater",
            location = "20 AP",
            detail = "4x damage to Flans. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_elementillery",
            title = "Elementillery",
            location = "20 AP, after Flan Eater",
            detail = "4x damage to Elementals. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_killasaurus",
            title = "Killasaurus",
            location = "20 AP",
            detail = "4x damage to Reptiles. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_drake_slayer",
            title = "Drake Slayer",
            location = "20 AP, after Killasaurus",
            detail = "4x damage to Drakes. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_dismantler",
            title = "Dismantler",
            location = "20 AP",
            detail = "4x damage to Machina. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_mech_destroyer",
            title = "Mech Destroyer",
            location = "20 AP, after Dismantler",
            detail = "4x damage to Mechs. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_demon_muzzle",
            title = "Demon Muzzle",
            location = "20 AP, after Anti-Aircraft",
            detail = "4x damage to Imps and Evil Eyes. 3 MP.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_fiend_hunter_lv_2",
            title = "Fiend Hunter Lv. 2",
            location = "30 AP",
            detail = "Fiend Hunter wait time -40%.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_scan_lv_2",
            title = "Scan Lv. 2",
            location = "20 AP, after Scan",
            detail = "Lets you rotate the model while scanning.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_gun_mage_scan_lv_3",
            title = "Scan Lv. 3",
            location = "100 AP, after Scan Lv. 2",
            detail = "Lets you scan your own party.",
            section = "Gun Mage"
        ),
        ReferenceItem(
            id = "ability_psychic_maser_eye",
            title = "Maser Eye",
            location = "30 AP",
            detail = "Damage, one fiend. 18 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_telekinesis",
            title = "Telekinesis",
            location = "30 AP, after Maser Eye",
            detail = "Chance of instant KO, one fiend. 12 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_brainstorm",
            title = "Brainstorm",
            location = "30 AP, after Telekinesis",
            detail = "Silence and Confusion, all fiends. 18 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_express",
            title = "Express",
            location = "40 AP",
            detail = "Haste for her, plus Accuracy and Evasion up. 20 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_teleport",
            title = "Teleport",
            location = "30 AP, after Express",
            detail = "Jumps behind the target.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_time_trip",
            title = "Time Trip",
            location = "100 AP, after Teleport",
            detail = "Freezes everyone else for a moment. 20 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_magic_guard",
            title = "Magic Guard",
            location = "80 AP, after Gravity Eater",
            detail = "Immune to magic for a while. 28 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_physics_guard",
            title = "Physics Guard",
            location = "80 AP, after Magic Guard",
            detail = "Immune to physical hits for a while. 28 MP.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_excellence",
            title = "Excellence",
            location = "120 AP, after Physics Guard",
            detail = "Immune to everything for a while.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_fire_eater",
            title = "Fire Eater",
            location = "40 AP",
            detail = "Fire damage heals you.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_ice_eater",
            title = "Ice Eater",
            location = "40 AP",
            detail = "Ice damage heals you.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_lightning_eater",
            title = "Lightning Eater",
            location = "40 AP",
            detail = "Lightning damage heals you.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_water_eater",
            title = "Water Eater",
            location = "40 AP",
            detail = "Water damage heals you.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_psychic_gravity_eater",
            title = "Gravity Eater",
            location = "60 AP, after Fire Eater, Ice Eater, Lightning Eater, and Water Eater",
            detail = "Gravity damage heals you.",
            section = "Psychic",
            requiresInternational = true
        ),
        ReferenceItem(
            id = "ability_alchemist_potion",
            title = "Potion",
            location = "10 AP",
            detail = "Makes a Potion for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_hi_potion",
            title = "Hi-Potion",
            location = "40 AP, after Potion",
            detail = "Makes a Hi-Potion for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_mega_potion",
            title = "Mega-Potion",
            location = "120 AP, after Hi-Potion",
            detail = "Makes a Mega-Potion for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_x_potion",
            title = "X-Potion",
            location = "160 AP, after Mega-Potion",
            detail = "Makes an X-Potion for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_remedy",
            title = "Remedy",
            location = "20 AP",
            detail = "Makes a Remedy for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_dispel_tonic",
            title = "Dispel Tonic",
            location = "20 AP, after Remedy",
            detail = "Makes a Dispel Tonic for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_phoenix_down",
            title = "Phoenix Down",
            location = "30 AP",
            detail = "Makes a Phoenix Down for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_mega_phoenix",
            title = "Mega Phoenix",
            location = "200 AP, after Phoenix Down",
            detail = "Makes a Mega Phoenix for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_ether",
            title = "Ether",
            location = "400 AP, after Dispel Tonic",
            detail = "Makes an Ether for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_elixir",
            title = "Elixir",
            location = "999 AP, after Ether",
            detail = "Makes an Elixir for free.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_items_lv_2",
            title = "Items Lv. 2",
            location = "30 AP",
            detail = "Items wait time -80%.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_chemist",
            title = "Chemist",
            location = "40 AP",
            detail = "Recovery items work twice as well.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_elementalist",
            title = "Elementalist",
            location = "80 AP",
            detail = "Elemental items work twice as well.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_alchemist_physicist",
            title = "Physicist",
            location = "100 AP, after Chemist and Elementalist",
            detail = "Non-elemental items work twice as well.",
            section = "Alchemist"
        ),
        ReferenceItem(
            id = "ability_dark_knight_drain",
            title = "Drain",
            location = "20 AP",
            detail = "Drains HP, one fiend. 8 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_demi",
            title = "Demi",
            location = "20 AP",
            detail = "A quarter of HP off all fiends. 10 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_confuse",
            title = "Confuse",
            location = "30 AP, after Demi",
            detail = "Confusion, one fiend. 12 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_break",
            title = "Break",
            location = "40 AP, after Confuse",
            detail = "Petrification, one fiend. 20 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_bio",
            title = "Bio",
            location = "30 AP",
            detail = "Poison, all fiends. 16 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_doom",
            title = "Doom",
            location = "20 AP, after Bio",
            detail = "KO after a countdown, one fiend. 18 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_death",
            title = "Death",
            location = "50 AP, after Doom",
            detail = "Chance of instant KO, one fiend. 24 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_black_sky",
            title = "Black Sky",
            location = "100 AP, after Death",
            detail = "Damage, all fiends. 80 MP.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_charon",
            title = "Charon",
            location = "20 AP",
            detail = "KOs her for massive damage to one fiend.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_poisonproof",
            title = "Poisonproof",
            location = "30 AP",
            detail = "Immune to Poison.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_stoneproof",
            title = "Stoneproof",
            location = "30 AP, after Poisonproof",
            detail = "Immune to Petrification.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_confuseproof",
            title = "Confuseproof",
            location = "30 AP, after Stoneproof",
            detail = "Immune to Confusion.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_curseproof",
            title = "Curseproof",
            location = "30 AP",
            detail = "Immune to Curse.",
            section = "Dark Knight"
        ),
        ReferenceItem(
            id = "ability_dark_knight_deathproof",
            title = "Deathproof",
            location = "40 AP, after Curseproof",
            detail = "Immune to Death.",
            section = "Dark Knight"
        )
    )

    private fun part4(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_samurai_spare_change",
            title = "Spare Change",
            location = "20 AP",
            detail = "Throws gil for damage.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_magicide",
            title = "Magicide",
            location = "30 AP",
            detail = "Hits a fiend's MP. 4 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_dismissal",
            title = "Dismissal",
            location = "30 AP, after Magicide",
            detail = "Cancels what one fiend was about to do. 10 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_fingersnap",
            title = "Fingersnap",
            location = "40 AP, after Dismissal",
            detail = "Clears a fiend's stat changes. 10 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_sparkler",
            title = "Sparkler",
            location = "40 AP",
            detail = "Damage, one fiend. 12 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_fireworks",
            title = "Fireworks",
            location = "60 AP, after Sparkler",
            detail = "Damage, all fiends. 18 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_momentum",
            title = "Momentum",
            location = "60 AP, after Sparkler",
            detail = "Hits harder for every fiend she has beaten. 10 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_shin_zantetsu",
            title = "Shin-Zantetsu",
            location = "100 AP, after Momentum",
            detail = "Chance of instant KO, all fiends. 32 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_nonpareil",
            title = "Nonpareil",
            location = "20 AP",
            detail = "Own Strength and Accuracy up. 10 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_no_fear",
            title = "No Fear",
            location = "30 AP, after Nonpareil",
            detail = "Shell + Protect, self. 12 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_clean_slate",
            title = "Clean Slate",
            location = "40 AP, after No Fear",
            detail = "Heals her HP and ailments. 16 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_hayate",
            title = "Hayate",
            location = "60 AP, after Clean Slate",
            detail = "Haste for her and Evasion up. 20 MP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_zantetsu",
            title = "Zantetsu",
            location = "140 AP, after Shin-Zantetsu",
            detail = "Chance of instant KO, one fiend.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_samurai_sos_critical",
            title = "SOS Critical",
            location = "80 AP, after Fireworks",
            detail = "Every hit is critical at low HP.",
            section = "Samurai"
        ),
        ReferenceItem(
            id = "ability_berserker_cripple",
            title = "Cripple",
            location = "20 AP",
            detail = "Cuts one fiend's HP in half. 6 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_mad_rush",
            title = "Mad Rush",
            location = "30 AP, after Cripple",
            detail = "Huge damage that often misses. 6 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_crackdown",
            title = "Crackdown",
            location = "30 AP",
            detail = "Damage, and strips Shell, Protect and Reflect. 6 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_eject",
            title = "Eject",
            location = "40 AP, after Mad Rush",
            detail = "Chance of instant KO, one fiend. 8 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_unhinge",
            title = "Unhinge",
            location = "40 AP, after Crackdown",
            detail = "Damage, Accuracy and Evasion down. 8 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_intimidate",
            title = "Intimidate",
            location = "50 AP, after Unhinge",
            detail = "Damage plus Slow, one fiend. 8 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_envenom",
            title = "Envenom",
            location = "30 AP",
            detail = "Damage plus Poison, one fiend. 10 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_hurt",
            title = "Hurt",
            location = "60 AP, after Envenom",
            detail = "Hits harder the more HP she has. 10 MP.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_howl",
            title = "Howl",
            location = "80 AP, after Mad Rush",
            detail = "Own max HP x2.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_itchproof",
            title = "Itchproof",
            location = "20 AP, after Cripple",
            detail = "Immune to Itchy.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_counterattack",
            title = "Counterattack",
            location = "180 AP",
            detail = "Hits back when struck physically.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_magic_counter",
            title = "Magic Counter",
            location = "300 AP, after Counterattack",
            detail = "Hits back when struck by magic.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_evade_and_counter",
            title = "Evade & Counter",
            location = "400 AP, after Magic Counter",
            detail = "Dodges physical hits and strikes back.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_berserker_auto_regen",
            title = "Auto-Regen",
            location = "80 AP, after Hurt",
            detail = "Always under Regen.",
            section = "Berserker"
        ),
        ReferenceItem(
            id = "ability_lady_luck_bribe",
            title = "Bribe",
            location = "40 AP",
            detail = "Pay a fiend to leave and drop items.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_two_dice",
            title = "Two Dice",
            location = "20 AP",
            detail = "Rolls two dice for damage, one fiend. 4 MP.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_four_dice",
            title = "Four Dice",
            location = "100 AP, after Two Dice",
            detail = "Rolls four dice for damage, all fiends. 8 MP.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_magic_reels",
            title = "Magic Reels",
            location = "70 AP, after Attack Reels",
            detail = "Slots with spells.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_item_reels",
            title = "Item Reels",
            location = "80 AP, after Magic Reels",
            detail = "Slots with item effects.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_random_reels",
            title = "Random Reels",
            location = "120 AP, after Item Reels",
            detail = "Slots with a mix of effects.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_luck",
            title = "Luck",
            location = "30 AP",
            detail = "Own Luck up. 8 MP.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_felicity",
            title = "Felicity",
            location = "40 AP, after Luck",
            detail = "Party Luck up. 8 MP.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_tantalize",
            title = "Tantalize",
            location = "60 AP",
            detail = "Confusion, all fiends.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_critical",
            title = "Critical",
            location = "160 AP, after Felicity",
            detail = "Every hit is critical.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_double_exp",
            title = "Double EXP",
            location = "80 AP",
            detail = "EXP x2.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_sos_spellspring",
            title = "SOS Spellspring",
            location = "30 AP, after Four Dice",
            detail = "Free spells at low HP.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_gillionaire",
            title = "Gillionaire",
            location = "100 AP, after Double EXP",
            detail = "Gil x2.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_lady_luck_double_items",
            title = "Double Items",
            location = "100 AP, after Gillionaire",
            detail = "Items x2.",
            section = "Lady Luck"
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_freeze",
            title = "Kogoro Freeze",
            location = "40 AP",
            detail = "Ice damage with a chance of Stop. 4 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_shock",
            title = "Kogoro Shock",
            location = "40 AP",
            detail = "Lightning damage with a chance of Berserk. 4 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_deluge",
            title = "Kogoro Deluge",
            location = "40 AP",
            detail = "Water damage with a chance of Sleep. 4 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_strike",
            title = "Kogoro Strike",
            location = "80 AP",
            detail = "Chance of instant KO, one fiend. 5 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_doom_kogoro",
            title = "Doom Kogoro",
            location = "80 AP, after Kogoro Strike",
            detail = "Damage plus Doom, one fiend. 6 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_cure",
            title = "Kogoro Cure",
            location = "30 AP",
            detail = "Heals HP, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_remedy",
            title = "Kogoro Remedy",
            location = "40 AP, after Kogoro Cure",
            detail = "Clears ailments, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_pound",
            title = "Pound!",
            location = "100 AP, after Doom Kogoro",
            detail = "A whole pack attacks one fiend. 24 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_half_mp_cost",
            title = "Half MP Cost",
            location = "200 AP, after MP Stroll",
            detail = "Spells cost half.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_hp_stroll",
            title = "HP Stroll",
            location = "20 AP",
            detail = "Regains HP while you walk.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_mp_stroll",
            title = "MP Stroll",
            location = "20 AP, after HP Stroll",
            detail = "Regains MP while you walk.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_lv_2",
            title = "Kogoro Lv. 2",
            location = "80 AP",
            detail = "Kogoro wait time -30%.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_yuna_kogoro_lv_3",
            title = "Kogoro Lv. 3",
            location = "100 AP, after Kogoro Lv. 2",
            detail = "Kogoro wait time -50%.",
            section = "Trainer",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_ghiki_gag",
            title = "Ghiki Gag",
            location = "80 AP, after Ghiki Gouge",
            detail = "Damage plus Silence, one fiend. 8 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_pesky_ghiki",
            title = "Pesky Ghiki",
            location = "100 AP, after Mugger Ghiki",
            detail = "Damage plus Berserk, one fiend. 8 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_bully_ghiki",
            title = "Bully Ghiki",
            location = "100 AP, after Pesky Ghiki",
            detail = "Damage and a delay. 8 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_ghiki_meds",
            title = "Ghiki Meds",
            location = "40 AP, after Ghiki Pep",
            detail = "Clears ailments, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_ghiki_pep",
            title = "Ghiki Pep",
            location = "30 AP, after Ghiki Cheer",
            detail = "Heals HP, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        )
    )

    private fun part5(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_trainer_rikku_swarm_swarm",
            title = "Swarm, Swarm!",
            location = "100 AP, after Bully Ghiki",
            detail = "A whole troop attacks one fiend. 24 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_half_mp_cost",
            title = "Half MP Cost",
            location = "200 AP, after MP Stroll",
            detail = "Spells cost half.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_hp_stroll",
            title = "HP Stroll",
            location = "20 AP",
            detail = "Regains HP while you walk.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_mp_stroll",
            title = "MP Stroll",
            location = "20 AP, after HP Stroll",
            detail = "Regains MP while you walk.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_ghiki_lv_2",
            title = "Ghiki Lv. 2",
            location = "80 AP",
            detail = "Ghiki wait time -30%.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_rikku_ghiki_lv_3",
            title = "Ghiki Lv. 3",
            location = "100 AP, after Ghiki Lv. 2",
            detail = "Ghiki wait time -50%.",
            section = "Trainer",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_poison_flurry",
            title = "Poison Flurry",
            location = "40 AP",
            detail = "Damage plus Poison, one fiend. 4 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_stone_flurry",
            title = "Stone Flurry",
            location = "60 AP, after Poison Flurry",
            detail = "Damage plus Petrification, one fiend. 16 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_death_flurry",
            title = "Death Flurry",
            location = "60 AP, after Stone Flurry",
            detail = "Chance of instant KO, one fiend. 20 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_flurry_guard",
            title = "Flurry Guard",
            location = "60 AP, after Flurry Speed",
            detail = "Heals HP and casts Protect, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_flurry_speed",
            title = "Flurry Speed",
            location = "60 AP",
            detail = "Heals HP and casts Haste, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_flurry_shield",
            title = "Flurry Shield",
            location = "60 AP, after Flurry Speed",
            detail = "Heals HP and casts Shell, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_recovery_flurry",
            title = "Recovery Flurry",
            location = "40 AP, after HP Flurry",
            detail = "Clears ailments, one ally. 10 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_maulwings",
            title = "Maulwings!",
            location = "100 AP, after Death Flurry",
            detail = "A whole flock attacks one fiend. 24 MP.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_half_mp_cost",
            title = "Half MP Cost",
            location = "200 AP, after MP Stroll",
            detail = "Spells cost half.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_hp_stroll",
            title = "HP Stroll",
            location = "20 AP",
            detail = "Regains HP while you walk.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_mp_stroll",
            title = "MP Stroll",
            location = "20 AP, after HP Stroll",
            detail = "Regains MP while you walk.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_flurry_lv_2",
            title = "Flurry Lv. 2",
            location = "80 AP",
            detail = "Flurry wait time -30%.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_trainer_paine_flurry_lv_3",
            title = "Flurry Lv. 3",
            location = "100 AP, after Flurry Lv. 2",
            detail = "Flurry wait time -50%.",
            section = "Trainer",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_moogle_jolt",
            title = "Moogle Jolt",
            location = "40 AP",
            detail = "Restores MP, one ally.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_moogle_cureja",
            title = "Moogle Cureja",
            location = "40 AP",
            detail = "Heals HP and ailments, whole party. 15 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_moogle_regenja",
            title = "Moogle Regenja",
            location = "40 AP",
            detail = "Haste + Regen, whole party. 24 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_moogle_wallja",
            title = "Moogle Wallja",
            location = "40 AP",
            detail = "Shell + Protect, whole party. 24 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_moogle_lifeja",
            title = "Moogle Lifeja",
            location = "40 AP",
            detail = "Revives everyone with full HP and MP. 60 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_moogle_beam",
            title = "Moogle Beam",
            location = "80 AP, after SOS Protect",
            detail = "Damage, one fiend. 99 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_ribbon",
            title = "Ribbon",
            location = "999 AP, after SOS Protect",
            detail = "Immune to all status ailments.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_auto_shell",
            title = "Auto-Shell",
            location = "80 AP",
            detail = "Always under Shell.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_auto_protect",
            title = "Auto-Protect",
            location = "80 AP, after Auto-Shell",
            detail = "Always under Protect.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_swordplay",
            title = "Swordplay",
            location = "80 AP",
            detail = "Use the Warrior skills she has learned.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_yuna_arcana",
            title = "Arcana",
            location = "80 AP",
            detail = "Use the Dark Knight skills she has learned.",
            section = "Mascot",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_power_eraser",
            title = "Power Eraser",
            location = "40 AP",
            detail = "All fiends' Strength down. 12 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_armor_eraser",
            title = "Armor Eraser",
            location = "40 AP",
            detail = "All fiends' Defense down. 12 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_magic_eraser",
            title = "Magic Eraser",
            location = "40 AP",
            detail = "All fiends' Magic down. 12 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_mental_eraser",
            title = "Mental Eraser",
            location = "40 AP",
            detail = "All fiends' Magic Defense down. 12 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_speed_eraser",
            title = "Speed Eraser",
            location = "40 AP",
            detail = "All fiends' Evasion down. 12 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_pupu_platter",
            title = "PuPu Platter",
            location = "80 AP, after SOS Protect",
            detail = "Chance of instant KO, all fiends. 48 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_ribbon",
            title = "Ribbon",
            location = "999 AP, after SOS Protect",
            detail = "Immune to all status ailments.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_auto_shell",
            title = "Auto-Shell",
            location = "80 AP",
            detail = "Always under Shell.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_auto_protect",
            title = "Auto-Protect",
            location = "80 AP, after Auto-Shell",
            detail = "Always under Protect.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_instinct",
            title = "Instinct",
            location = "80 AP",
            detail = "Use the Berserker skills she has learned.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_rikku_white_magic",
            title = "White Magic",
            location = "80 AP",
            detail = "Use the White Mage spells she has learned.",
            section = "Mascot",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_mascot_paine_cactling_gun",
            title = "Cactling Gun",
            location = "80 AP, after SOS Protect",
            detail = "Heavy damage, one fiend. 99 MP.",
            section = "Mascot",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_mascot_paine_ribbon",
            title = "Ribbon",
            location = "999 AP, after SOS Protect",
            detail = "Immune to all status ailments.",
            section = "Mascot",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_mascot_paine_auto_shell",
            title = "Auto-Shell",
            location = "80 AP",
            detail = "Always under Shell.",
            section = "Mascot",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_mascot_paine_auto_protect",
            title = "Auto-Protect",
            location = "80 AP, after Auto-Shell",
            detail = "Always under Protect.",
            section = "Mascot",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_mascot_paine_bushido",
            title = "Bushido",
            location = "80 AP",
            detail = "Use the Samurai skills she has learned.",
            section = "Mascot",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_mascot_paine_black_magic",
            title = "Black Magic",
            location = "80 AP",
            detail = "Use the Black Mage spells she has learned.",
            section = "Mascot",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_fright",
            title = "Fright",
            location = "20 AP, after Assoil",
            detail = "Damage, Confusion and a delay, one fiend.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_wisenen",
            title = "Wisenen",
            location = "10 AP",
            detail = "Takes three quarters of one fiend's HP.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_fiers",
            title = "Fiers",
            location = "20 AP, after Wisenen",
            detail = "Critical damage, one fiend.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_deeth",
            title = "Deeth",
            location = "20 AP, after Fiers",
            detail = "Chance of instant KO, one fiend.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_assoil",
            title = "Assoil",
            location = "20 AP",
            detail = "Holy damage, one fiend.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sword_dance",
            title = "Sword Dance",
            location = "30 AP, after Fright",
            detail = "Damage, all fiends.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Corpus Invictus",
            detail = "Max HP can go past 9,999.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Victor Primoris",
            detail = "Damage can go past 9,999.",
            section = "Full Throttle",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_rock_wing",
            title = "Rock Wing",
            location = "10 AP",
            detail = "Damage plus Petrification, one fiend. 12 MP.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_violent_wing",
            title = "Violent Wing",
            location = "10 AP",
            detail = "Damage plus Berserk, one fiend. 12 MP.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_still_wing",
            title = "Still Wing",
            location = "10 AP",
            detail = "Damage plus Stop, one fiend. 12 MP.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        )
    )

    private fun part6(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_crazy_wing",
            title = "Crazy Wing",
            location = "10 AP, after Violent Wing",
            detail = "Damage plus Confusion, one fiend. 12 MP.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_reboot",
            title = "Reboot",
            location = "10 AP, after Mettle",
            detail = "Revives one ally.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Corpus Invictus",
            detail = "Max HP can go past 9,999.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_dextral_wing_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Victor Primoris",
            detail = "Damage can go past 9,999.",
            section = "Full Throttle - Dextral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_cloudy_feather",
            title = "Cloudy Feather",
            location = "10 AP",
            detail = "All fiends' Magic down. 16 MP.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_pointed_feather",
            title = "Pointed Feather",
            location = "10 AP, after Cloudy Feather",
            detail = "All fiends' Magic Defense down. 16 MP.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_pumice_feather",
            title = "Pumice Feather",
            location = "10 AP",
            detail = "Haste, whole party. 38 MP.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_maats_feather",
            title = "Ma'at's Feather",
            location = "10 AP",
            detail = "Shows a fiend's details.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_reboot",
            title = "Reboot",
            location = "10 AP, after Mettle",
            detail = "Revives one ally.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Corpus Invictus",
            detail = "Max HP can go past 9,999.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_full_throttle_sinistral_wing_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Victor Primoris",
            detail = "Damage can go past 9,999.",
            section = "Full Throttle - Sinistral Wing",
            characters = setOf(Gullwing.PAINE)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_libra",
            title = "Libra",
            location = "4 AP",
            detail = "Shows a fiend's details.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_barrier",
            title = "Barrier",
            location = "20 AP",
            detail = "Blocks magic completely while guarding. 36 MP.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_shield",
            title = "Shield",
            location = "20 AP, after Barrier",
            detail = "Blocks physical hits completely while guarding. 36 MP.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_flare_whirl",
            title = "Flare Whirl",
            location = "24 AP",
            detail = "Several non-elemental hits, all fiends. 64 MP.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_great_whirl",
            title = "Great Whirl",
            location = "30 AP, after Flare Whirl",
            detail = "Heavy damage, all fiends.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_all_life",
            title = "All-Life",
            location = "8 AP",
            detail = "Revives everyone. 70 MP.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Aurora Rain",
            detail = "Max HP can go past 9,999.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Twilight Rain",
            detail = "Damage can go past 9,999.",
            section = "Floral Fallal",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_white_honey",
            title = "White Honey",
            location = "10 AP",
            detail = "Regen for the party.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_floral_rush",
            title = "Floral Rush",
            location = "20 AP, after White Honey",
            detail = "Haste, whole party.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_fallal_bomb",
            title = "Fallal Bomb",
            location = "10 AP",
            detail = "Damage and Defense down, all fiends.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_floral_magisol",
            title = "Floral Magisol",
            location = "10 AP, after Fallal Bomb",
            detail = "Damage and Magic down, all fiends.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_fallal_magisol",
            title = "Fallal Magisol",
            location = "10 AP, after Floral Magisol",
            detail = "Damage and Magic Defense down, all fiends.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_right_stigma",
            title = "Right Stigma",
            location = "20 AP, after Fallal Magisol",
            detail = "Damage, one fiend.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Aurora Rain",
            detail = "Max HP can go past 9,999.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_right_pistil_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Twilight Rain",
            detail = "Damage can go past 9,999.",
            section = "Floral Fallal - Right Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_poison_leaves",
            title = "Poison Leaves",
            location = "10 AP",
            detail = "Damage plus Poison, all fiends.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_death_petals",
            title = "Death Petals",
            location = "10 AP, after Poison Leaves",
            detail = "Chance of instant KO, one fiend.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_congealed_honey",
            title = "Congealed Honey",
            location = "20 AP",
            detail = "Damage plus Stop, all fiends.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_panic_floralysis",
            title = "Panic Floralysis",
            location = "10 AP, after Congealed Honey",
            detail = "Damage plus Confusion, all fiends.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_ash_floralysis",
            title = "Ash Floralysis",
            location = "10 AP, after Panic Floralysis",
            detail = "Damage plus Petrification, all fiends.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_left_stigma",
            title = "Left Stigma",
            location = "20 AP, after Silent White",
            detail = "Damage, one fiend.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Aurora Rain",
            detail = "Max HP can go past 9,999.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_floral_fallal_left_pistil_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Twilight Rain",
            detail = "Damage can go past 9,999.",
            section = "Floral Fallal - Left Pistil",
            characters = setOf(Gullwing.YUNA)
        ),
        ReferenceItem(
            id = "ability_machina_maw_revival",
            title = "Revival",
            location = "10 AP",
            detail = "Revives one ally.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_berserk_missile",
            title = "Berserk Missile",
            location = "10 AP",
            detail = "Damage plus Berserk, one fiend. 12 MP.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_stop_missile",
            title = "Stop Missile",
            location = "10 AP, after Berserk Missile",
            detail = "Damage plus Stop, one fiend. 12 MP.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_confuse_missile",
            title = "Confuse Missile",
            location = "10 AP, after Stop Missile",
            detail = "Damage plus Confusion, one fiend. 12 MP.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_shockwave",
            title = "Shockwave",
            location = "20 AP",
            detail = "Damage, all fiends. 36 MP.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_shockstorm",
            title = "Shockstorm",
            location = "20 AP, after Shockwave",
            detail = "Damage and a delay, all fiends. 36 MP.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_vajra",
            title = "Vajra",
            location = "30 AP, after Shockstorm",
            detail = "Damage, all fiends.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Machina Reactor",
            detail = "Max HP can go past 9,999.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Machina Booster",
            detail = "Damage can go past 9,999.",
            section = "Machina Maw",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_sleep_shell",
            title = "Sleep Shell",
            location = "10 AP",
            detail = "Damage plus Sleep, one fiend. 12 MP.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_slow_shell",
            title = "Slow Shell",
            location = "10 AP, after Sleep Shell",
            detail = "Damage plus Slow, one fiend. 12 MP.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_anti_power_shell",
            title = "Anti-Power Shell",
            location = "10 AP, after Slow Shell",
            detail = "Damage, Strength down, one fiend. 12 MP.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_anti_armor_shell",
            title = "Anti-Armor Shell",
            location = "10 AP, after Anti-Power Shell",
            detail = "Damage, Defense down, one fiend. 12 MP.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        )
    )

    private fun part7(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_scan",
            title = "Scan",
            location = "10 AP",
            detail = "Shows a fiend's details.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_shellter",
            title = "Shellter",
            location = "20 AP",
            detail = "Shell, whole party. 10 MP.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_protector",
            title = "Protector",
            location = "20 AP, after Shellter",
            detail = "Protect, whole party. 10 MP.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Machina Reactor",
            detail = "Max HP can go past 9,999.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_smasher_r_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Machina Booster",
            detail = "Damage can go past 9,999.",
            section = "Machina Maw - Smasher-R",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_blind_shell",
            title = "Blind Shell",
            location = "10 AP, after Howitzer",
            detail = "Damage plus Darkness, one fiend. 12 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_silence_shell",
            title = "Silence Shell",
            location = "10 AP, after Blind Shell",
            detail = "Damage plus Silence, one fiend. 12 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_anti_magic_shell",
            title = "Anti-Magic Shell",
            location = "10 AP, after Silence Shell",
            detail = "Damage, Magic down, one fiend. 12 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_anti_mental_shell",
            title = "Anti-Mental Shell",
            location = "10 AP, after Anti-Magic Shell",
            detail = "Damage, Magic Defense down, one fiend. 12 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_booster",
            title = "Booster",
            location = "20 AP",
            detail = "Haste, whole party. 30 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_offense",
            title = "Offense",
            location = "20 AP",
            detail = "Strength up, one ally. 10 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_defense",
            title = "Defense",
            location = "20 AP, after Offense",
            detail = "Defense up, one ally. 10 MP.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_double_hp",
            title = "Double HP",
            location = "20 AP",
            detail = "Max HP x2.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_triple_hp",
            title = "Triple HP",
            location = "30 AP, after Double HP",
            detail = "Max HP x3.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_break_hp_limit",
            title = "Break HP Limit",
            location = "20 AP, needs Machina Reactor",
            detail = "Max HP can go past 9,999.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        ),
        ReferenceItem(
            id = "ability_machina_maw_crusher_l_break_dmg_limit",
            title = "Break Dmg. Limit",
            location = "20 AP, needs Machina Booster",
            detail = "Damage can go past 9,999.",
            section = "Machina Maw - Crusher-L",
            characters = setOf(Gullwing.RIKKU)
        )
    )
}
