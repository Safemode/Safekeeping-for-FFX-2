package com.safemode.safekeepingforffx2.data.reference

/**
 * The Gun Mage abilities learned by being hit with them.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object BlueBullets {

    const val CATEGORY_ID = "blue_bullets"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Blue Bullets",
        note = "A Gun Mage learns a Blue Bullet when she is hit by it and survives the battle. The line under each name lists the fiends that use it.",
        perCharacter = true,
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "blue_bullet_fire_breath",
            title = "Fire Breath",
            location = "Balivarha",
            detail = "Fire damage, all fiends. 28 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_seed_cannon",
            title = "Seed Cannon",
            location = "Cephalotus, Leucophylla",
            detail = "Damage, one fiend. 28 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_stone_breath",
            title = "Stone Breath",
            location = "Dolmen, Epitaph, Monolith, Tomb",
            detail = "Petrification, all fiends. 32 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_absorb",
            title = "Absorb",
            location = "Baralai, Black Elemental, Cindy, Flan Azabache, Haizhe, Jahi, Protochimera",
            detail = "Drains HP + MP, one fiend. 3 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_white_wind",
            title = "White Wind",
            location = "Bully Cap, Coeurl, Ms. Goon, Mycotoxin, Queen Coeurl",
            detail = "Heals the party. 16 MP. It only heals its own side, so confuse the fiend first."
        ),
        ReferenceItem(
            id = "blue_bullet_bad_breath",
            title = "Bad Breath",
            location = "Great Malboro, Malboro",
            detail = "Several ailments at once, all fiends. 64 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_mighty_guard",
            title = "Mighty Guard",
            location = "Garik, Haizhe",
            detail = "Shell + Protect, whole party. 32 MP. It only protects its own side, so confuse the fiend first."
        ),
        ReferenceItem(
            id = "blue_bullet_supernova",
            title = "Supernova",
            location = "Ultima Weapon",
            detail = "Damage, all fiends. 70 MP. Only the normal Ultima Weapon uses it, never the oversoul."
        ),
        ReferenceItem(
            id = "blue_bullet_cry_in_the_night",
            title = "Cry in the Night",
            location = "Mega Tonberry",
            detail = "Damage, all fiends. 80 MP. Only an oversouled Mega Tonberry low on HP uses it."
        ),
        ReferenceItem(
            id = "blue_bullet_drill_shot",
            title = "Drill Shot",
            location = "Baralai",
            detail = "Damage, one fiend. 32 MP. Two chances: Bevelle in Chapter 2 and the Den of Woe in Chapter 5. He uses it after ten actions that change his HP.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "blue_bullet_mortar",
            title = "Mortar",
            location = "Gippal",
            detail = "Damage, all fiends. 99 MP. One chance, in the Den of Woe in Chapter 5. He uses it more below 75% HP.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "blue_bullet_annihilator",
            title = "Annihilator",
            location = "Experiment",
            detail = "Damage, all fiends. 48 MP. Needs Special level 5. You have the first fight and five rematches."
        ),
        ReferenceItem(
            id = "blue_bullet_heavens_cataract",
            title = "Heaven's Cataract",
            location = "Chac, Gucumatz, Kukulcan",
            detail = "Damage, Defense and Magic Defense down, all fiends. 22 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_1000_needles",
            title = "1000 Needles",
            location = "Cactuar",
            detail = "Damage, one fiend. 24 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_storm_cannon",
            title = "Storm Cannon",
            location = "Ironside",
            detail = "Damage, all fiends. 38 MP."
        ),
        ReferenceItem(
            id = "blue_bullet_blaster",
            title = "Blaster",
            location = "Coeurl, Queen Coeurl",
            detail = "Damage, one fiend. 30 MP."
        )
    )
}
