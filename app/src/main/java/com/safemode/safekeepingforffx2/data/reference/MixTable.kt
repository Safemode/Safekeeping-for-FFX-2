package com.safemode.safekeepingforffx2.data.reference

/** What a Mix can turn into, with the effect shown to the player. */
enum class MixResult(val label: String, val effect: String) {
    HI_POTION(
        "Hi-Potion",
        "Restores 1,000 HP, one ally."
    ),
    MEGA_POTION(
        "Mega-Potion",
        "Restores 2,000 HP, whole party."
    ),
    ULTRA_POTION(
        "Ultra Potion",
        "Fully restores HP, whole party."
    ),
    FINAL_ELIXIR(
        "Final Elixir",
        "Fully restores HP and MP and cures most ailments, whole party. Doesn't revive or remove Doom."
    ),
    ULTRA_CURE(
        "Ultra Cure",
        "Restores half of max HP and cures most ailments, whole party. Doesn't revive or remove Doom."
    ),
    REMEDY(
        "Remedy",
        "Cures most ailments. Doesn't revive or remove Doom."
    ),
    PANACEA(
        "Panacea",
        "Cures most ailments, whole party. Doesn't revive or remove Doom."
    ),
    MEGA_PHOENIX(
        "Mega Phoenix",
        "Revives everyone who is KO'd with a quarter of their HP."
    ),
    FINAL_PHOENIX(
        "Final Phoenix",
        "Revives everyone who is KO'd with full HP."
    ),
    FANTASY_PHOENIX(
        "Fantasy Phoenix",
        "Revives everyone who is KO'd and fully restores HP, whole party."
    ),
    MEGA_VITALITY(
        "Mega Vitality",
        "Doubles HP and max HP, whole party."
    ),
    MEGA_MANA(
        "Mega Mana",
        "Doubles MP and max MP, whole party."
    ),
    MEGA_COCKTAIL(
        "Mega Cocktail",
        "Doubles HP, MP and both maximums, whole party."
    ),
    CHOCOBO_WING(
        "Chocobo Wing",
        "Haste, whole party."
    ),
    WALL(
        "Wall",
        "Protect and Shell, whole party."
    ),
    HI_WALL(
        "Hi-Wall",
        "Protect, Shell and Reflect, whole party."
    ),
    FINAL_WALL(
        "Final Wall",
        "Protect, Shell, Reflect and Haste, whole party."
    ),
    HERO_DRINK(
        "Hero Drink",
        "Immune to damage for a while, one ally."
    ),
    MIRACLE_DRINK(
        "Miracle Drink",
        "Immune to damage for a while, whole party."
    ),
    SOUL_SPRING(
        "Soul Spring",
        "Drains a sixth of one enemy's max HP and MP."
    ),
    SOUL_SEA(
        "Soul Sea",
        "Drains a third of one enemy's max HP and MP."
    ),
    PINEAPPLE(
        "Pineapple",
        "About 150 damage, all enemies."
    ),
    POTATO_MASHER(
        "Potato Masher",
        "About 700 damage, all enemies."
    ),
    CLUSTER_BOMB(
        "Cluster Bomb",
        "About 1,500 damage, all enemies."
    ),
    SUNBURST(
        "Sunburst",
        "About 6,000 damage, all enemies."
    ),
    BLASTER_MINE(
        "Blaster Mine",
        "About 200 damage, all enemies. Can cause Confusion and Silence."
    ),
    HAZARDOUS_SHELL(
        "Hazardous Shell",
        "1,000 to 1,500 damage, all enemies. Can cause Confusion and Silence."
    ),
    ARCHANGEL(
        "Archangel",
        "Holy damage: 8 hits on one enemy, about 50 each."
    ),
    WHITE_HOLE(
        "White Hole",
        "Holy damage: 8 hits on one enemy, about 600 each."
    ),
    NEGA_BURST(
        "Nega Burst",
        "Gravity: halves the current HP of all enemies."
    ),
    BLACK_HOLE(
        "Black Hole",
        "Gravity: takes three quarters of the current HP of all enemies."
    ),
    TALLBOY(
        "Tallboy",
        "Gravity: halves the current HP of all enemies and lowers their Defense and Magic Defense by 3 levels."
    ),
    GRAND_SLAM(
        "Grand Slam",
        "Gravity: takes three quarters of the current HP of all enemies and lowers their Defense and Magic Defense by 5 levels."
    ),
    HEAT_BLASTER(
        "Heat Blaster",
        "Fire damage: 3 hits on random enemies, about 100 each."
    ),
    FIRESTORM(
        "Firestorm",
        "Fire damage: 3 hits on random enemies, about 200 each."
    ),
    BURNING_SOUL(
        "Burning Soul",
        "Fire damage: 4 hits on random enemies, about 400 each."
    ),
    BRIMSTONE(
        "Brimstone",
        "Fire damage: 3 hits on random enemies, about 150 each. Can cause Darkness."
    ),
    ABADDON_FLAME(
        "Abaddon Flame",
        "Fire damage: 3 hits on random enemies, about 300 each. Can cause Darkness."
    ),
    SNOW_FLURRY(
        "Snow Flurry",
        "Ice damage: 3 hits on random enemies, about 100 each."
    ),
    ICEFALL(
        "Icefall",
        "Ice damage: 3 hits on random enemies, about 200 each."
    ),
    WINTER_STORM(
        "Winter Storm",
        "Ice damage: 4 hits on random enemies, about 400 each."
    ),
    BLACK_ICE(
        "Black Ice",
        "Ice damage: 3 hits on random enemies, about 150 each. Can cause Sleep."
    ),
    KRYSTA(
        "Krysta",
        "Ice damage: 3 hits on random enemies, about 300 each. Can cause Sleep."
    ),
    THUNDERBOLT(
        "Thunderbolt",
        "Lightning damage: 3 hits on random enemies, about 100 each."
    ),
    ROLLING_THUNDER(
        "Rolling Thunder",
        "Lightning damage: 3 hits on random enemies, about 200 each."
    ),
    LIGHTNING_BOLT(
        "Lightning Bolt",
        "Lightning damage: 4 hits on random enemies, about 400 each."
    ),
    ELECTROSHOCK(
        "Electroshock",
        "Lightning damage: 3 hits on random enemies, about 150 each. Can cause Petrification."
    ),
    THUNDERBLAST(
        "Thunderblast",
        "Lightning damage: 3 hits on random enemies, about 300 each. Can cause Petrification."
    ),
    WATERFALL(
        "Waterfall",
        "Water damage: 3 hits on random enemies, about 100 each."
    ),
    FLASH_FLOOD(
        "Flash Flood",
        "Water damage: 3 hits on random enemies, about 200 each."
    ),
    TIDAL_WAVE(
        "Tidal Wave",
        "Water damage: 4 hits on random enemies, about 400 each."
    ),
    AQUA_TOXIN(
        "Aqua Toxin",
        "Water damage: 3 hits on random enemies, about 150 each. Can cause Silence."
    ),
    DARK_RAIN(
        "Dark Rain",
        "Water damage: 3 hits on random enemies, about 300 each. Can cause Silence."
    )
}

/**
 * The kinds of item the Alchemist can mix. Each item has a strength inside its group, 1 being the
 * strongest: [items] lists them by it, and [alone] says what the group makes at each strength when no
 * rule in [MixTable] pairs it with the other item's group.
 */
enum class MixGroup(
    val items: Map<Int, List<String>>,
    internal val alone: Map<Int, MixResult>
) {
    HEALING(
        items = mapOf(
            1 to listOf("Megalixir"),
            2 to listOf("X-Potion", "Mega-Potion", "Turbo Ether", "Elixir", "Healing Spring"),
            3 to listOf(
                "Hi-Potion", "Ether", "Gysahl Greens",
                "Sylkis Greens", "Mimett Greens", "Pahsana Greens"
            ),
            4 to listOf("Potion")
        ),
        alone = mapOf(
            1 to MixResult.FINAL_ELIXIR,
            2 to MixResult.ULTRA_POTION,
            3 to MixResult.MEGA_POTION,
            4 to MixResult.HI_POTION
        )
    ),
    PHOENIX(
        items = mapOf(
            3 to listOf("Mega Phoenix"),
            4 to listOf("Phoenix Down")
        ),
        alone = mapOf(
            3 to MixResult.FINAL_PHOENIX,
            4 to MixResult.MEGA_PHOENIX
        )
    ),
    CURATIVE(
        items = mapOf(
            3 to listOf("Remedy"),
            4 to listOf("Antidote", "Soft", "Eye Drops", "Echo Screen")
        ),
        alone = mapOf(
            3 to MixResult.PANACEA,
            4 to MixResult.REMEDY
        )
    ),
    DAMAGE(
        items = mapOf(
            1 to listOf("Supreme Gem"),
            2 to listOf("L-Bomb", "Shining Gem"),
            3 to listOf("Grenade", "S-Bomb", "M-Bomb"),
            4 to listOf("Budget Grenade")
        ),
        alone = mapOf(
            1 to MixResult.SUNBURST,
            2 to MixResult.CLUSTER_BOMB,
            3 to MixResult.POTATO_MASHER,
            4 to MixResult.PINEAPPLE
        )
    ),
    STATUS(
        items = mapOf(
            2 to listOf("Gold Hourglass"),
            3 to listOf(
                "Sleep Grenade", "Silence Grenade", "Dark Grenade",
                "Petrify Grenade", "Silver Hourglass", "Farplane Shadow"
            ),
            4 to listOf("Poison Fang", "Candle of Life")
        ),
        alone = mapOf(
            2 to MixResult.HAZARDOUS_SHELL,
            3 to MixResult.BLASTER_MINE,
            4 to MixResult.BLASTER_MINE
        )
    ),
    FIRE(
        items = mapOf(
            2 to listOf("Fire Gem"),
            3 to listOf("Bomb Core"),
            4 to listOf("Bomb Fragment")
        ),
        alone = mapOf(
            2 to MixResult.BURNING_SOUL,
            3 to MixResult.FIRESTORM,
            4 to MixResult.HEAT_BLASTER
        )
    ),
    ICE(
        items = mapOf(
            2 to listOf("Ice Gem"),
            3 to listOf("Arctic Wind"),
            4 to listOf("Antarctic Wind")
        ),
        alone = mapOf(
            2 to MixResult.WINTER_STORM,
            3 to MixResult.ICEFALL,
            4 to MixResult.SNOW_FLURRY
        )
    ),
    LIGHTNING(
        items = mapOf(
            2 to listOf("Lightning Gem"),
            3 to listOf("Lightning Marble"),
            4 to listOf("Electro Marble")
        ),
        alone = mapOf(
            2 to MixResult.LIGHTNING_BOLT,
            3 to MixResult.ROLLING_THUNDER,
            4 to MixResult.THUNDERBOLT
        )
    ),
    WATER(
        items = mapOf(
            2 to listOf("Water Gem"),
            3 to listOf("Dragon Scale"),
            4 to listOf("Fish Scale")
        ),
        alone = mapOf(
            2 to MixResult.TIDAL_WAVE,
            3 to MixResult.FLASH_FLOOD,
            4 to MixResult.WATERFALL
        )
    ),
    GRAVITY(
        items = mapOf(
            2 to listOf("Twin Stars", "Three Stars"),
            3 to listOf("Shadow Gem")
        ),
        alone = mapOf(
            2 to MixResult.BLACK_HOLE,
            3 to MixResult.NEGA_BURST
        )
    ),
    HOLY(
        items = mapOf(
            2 to listOf("Blessed Gem"),
            4 to listOf("Holy Water")
        ),
        alone = mapOf(
            2 to MixResult.WHITE_HOLE,
            4 to MixResult.ARCHANGEL
        )
    ),
    STAMINA(
        items = mapOf(
            1 to listOf("Stamina Tonic"),
            2 to listOf("Stamina Tablet")
        ),
        alone = mapOf(
            1 to MixResult.MEGA_COCKTAIL,
            2 to MixResult.MEGA_VITALITY
        )
    ),
    MANA(
        items = mapOf(
            1 to listOf("Mana Tonic"),
            2 to listOf("Mana Tablet")
        ),
        alone = mapOf(
            1 to MixResult.MEGA_COCKTAIL,
            2 to MixResult.MEGA_MANA
        )
    ),
    HASTE(
        items = mapOf(
            1 to listOf("Chocobo Wing"),
            3 to listOf("Chocobo Feather")
        ),
        alone = mapOf(
            1 to MixResult.FINAL_WALL,
            3 to MixResult.CHOCOBO_WING
        )
    ),
    CURTAIN(
        items = mapOf(
            3 to listOf("Lunar Curtain", "Light Curtain")
        ),
        alone = mapOf(
            3 to MixResult.WALL
        )
    ),
    STAR_CURTAIN(
        items = mapOf(
            3 to listOf("Star Curtain")
        ),
        alone = mapOf(
            3 to MixResult.HI_WALL
        )
    ),
    SPRING(
        items = mapOf(
            3 to listOf("Soul Spring"),
            4 to listOf("Mana Spring", "Stamina Spring")
        ),
        alone = mapOf(
            3 to MixResult.SOUL_SPRING,
            4 to MixResult.SOUL_SPRING
        )
    ),
    HERO_DRINK(
        items = mapOf(
            4 to listOf("Hero Drink")
        ),
        alone = mapOf(
            4 to MixResult.HERO_DRINK
        )
    ),
    DISPEL(
        items = mapOf(
            2 to listOf("Dispel Tonic")
        ),
        alone = mapOf(
            2 to MixResult.ULTRA_CURE
        )
    ),
    DARK_MATTER(
        items = mapOf(
            1 to listOf("Dark Matter")
        ),
        alone = mapOf(
            1 to MixResult.MIRACLE_DRINK
        )
    )
}

/** One item the Alchemist can mix. Nothing about Mix is stored, so [id] only has to be unique. */
data class MixIngredient(val name: String, val group: MixGroup, val strength: Int) {
    val id: String get() = name
}

/**
 * Pairs that share an item and a result: [anchor] with any of [partners]. When [anchorFirst] is set the
 * anchor has to be picked first, because the other way round makes something else.
 */
data class MixCombination(
    val anchor: MixIngredient,
    val partners: List<MixIngredient>,
    val anchorFirst: Boolean
) {
    val id: String get() = "${anchor.id}/$anchorFirst"
}

/**
 * What the Alchemist's Mix makes, worked out from the game's rules rather than looked up in a list of
 * every pair. The stronger item decides, and between two equally strong items the one picked first does.
 * That is the only time the order matters.
 */
object MixTable {

    /** Every item that can be mixed, by name. */
    val ingredients: List<MixIngredient> = MixGroup.entries
        .flatMap { group ->
            group.items.flatMap { (strength, names) -> names.map { MixIngredient(it, group, strength) } }
        }
        .sortedBy { it.name }

    /** Every possible result, by name. */
    val results: List<MixResult> = MixResult.entries.sortedBy { it.label }

    private val elements =
        setOf(MixGroup.FIRE, MixGroup.ICE, MixGroup.LIGHTNING, MixGroup.WATER, MixGroup.GRAVITY)

    /** Groups that make a mine when the item mixed in is a status item. */
    private val support = setOf(
        MixGroup.STAMINA, MixGroup.MANA, MixGroup.HASTE, MixGroup.CURTAIN, MixGroup.STAR_CURTAIN,
        MixGroup.SPRING, MixGroup.HERO_DRINK
    )

    /** Pairs of elements that cancel out into a plain explosion. */
    private val opposites = setOf(
        setOf(MixGroup.FIRE, MixGroup.ICE),
        setOf(MixGroup.LIGHTNING, MixGroup.WATER)
    )

    /** What [first] and [second] make when picked in that order. */
    fun resultFor(first: MixIngredient, second: MixIngredient): MixResult =
        if (second.strength < first.strength) outcome(second, first) else outcome(first, second)

    /** The result once it is settled that [deciding] is the item that counts. */
    private fun outcome(deciding: MixIngredient, other: MixIngredient): MixResult {
        val group = deciding.group
        val pair = setOf(group, other.group)
        val strong = deciding.strength <= 2
        return when {
            group == MixGroup.HEALING && other.group == MixGroup.PHOENIX -> when (deciding.strength) {
                1 -> MixResult.FANTASY_PHOENIX
                4 -> MixResult.MEGA_PHOENIX
                else -> MixResult.FINAL_PHOENIX
            }

            group in elements && other.group == MixGroup.HOLY ->
                if (strong) MixResult.WHITE_HOLE else MixResult.ARCHANGEL

            MixGroup.STATUS in pair && pair.any { it in elements } ->
                ailment(pair.first { it in elements }, strong)

            pair in opposites -> MixGroup.DAMAGE.alone.getValue(deciding.strength)

            group in support && other.group == MixGroup.STATUS ->
                if (strong) MixResult.HAZARDOUS_SHELL else MixResult.BLASTER_MINE

            pair == setOf(MixGroup.STAMINA, MixGroup.MANA) -> MixResult.SOUL_SEA

            else -> group.alone.getValue(deciding.strength)
        }
    }

    /** An element mixed with a status item: the element's damage plus an ailment. */
    private fun ailment(element: MixGroup, strong: Boolean): MixResult = when (element) {
        MixGroup.FIRE -> if (strong) MixResult.ABADDON_FLAME else MixResult.BRIMSTONE
        MixGroup.ICE -> if (strong) MixResult.KRYSTA else MixResult.BLACK_ICE
        MixGroup.LIGHTNING -> if (strong) MixResult.THUNDERBLAST else MixResult.ELECTROSHOCK
        MixGroup.WATER -> if (strong) MixResult.DARK_RAIN else MixResult.AQUA_TOXIN
        else -> if (strong) MixResult.GRAND_SLAM else MixResult.TALLBOY
    }

    /**
     * Every pair that makes [result], grouped so a shared item is named once. Each pair appears exactly
     * once: under either of its items when both orders work, and under the one to pick first when only
     * one does.
     */
    fun combinationsFor(result: MixResult): List<MixCombination> {
        val either = mutableSetOf<Set<MixIngredient>>()
        val ordered = LinkedHashMap<MixIngredient, MutableList<MixIngredient>>()
        for (first in ingredients) for (second in ingredients) {
            if (resultFor(first, second) != result) continue
            if (resultFor(second, first) == result) {
                either += setOf(first, second)
            } else {
                ordered.getOrPut(first) { mutableListOf() } += second
            }
        }
        val combinations = consolidate(either) +
            ordered.map { (first, partners) -> MixCombination(first, partners, anchorFirst = true) }
        return combinations.sortedWith(
            compareBy<MixCombination> { it.anchorFirst }
                .thenByDescending { it.partners.size }
                .thenBy { it.anchor.name }
        )
    }

    /**
     * Greedy cover: repeatedly takes the item in the most pairs not yet listed and lists it with all of
     * its partners, which keeps the output short enough to read. An item mixed with itself is a set of
     * one.
     */
    private fun consolidate(pairs: Set<Set<MixIngredient>>): List<MixCombination> {
        val remaining = pairs.toMutableSet()
        val combinations = mutableListOf<MixCombination>()
        while (remaining.isNotEmpty()) {
            val counts = remaining.flatten().groupingBy { it }.eachCount()
            val anchor = counts.keys.minWith(
                compareByDescending<MixIngredient> { counts.getValue(it) }.thenBy { it.name }
            )
            val covered = remaining.filter { anchor in it }
            remaining -= covered.toSet()
            val partners = covered.map { pair -> pair.firstOrNull { it != anchor } ?: anchor }
            combinations += MixCombination(anchor, partners.sortedBy { it.name }, anchorFirst = false)
        }
        return combinations
    }
}
