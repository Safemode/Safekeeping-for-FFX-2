package com.safemode.safekeepingforffx2.data.reference

/**
 * Every dressphere and where it comes from.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Dresspheres {

    const val CATEGORY_ID = "dresspheres"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Dresspheres",
        note = "If you miss the Mascot, winning the Youth League Tournament cup in the Fiend Arena gives it to you as well. That cup is only in the International and HD versions.",
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "dressphere_gunner",
            title = "Gunner",
            location = "Start of the game",
            detail = "You begin with it. Long-range guns. Trigger Happy lands a hit for every button press.",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "dressphere_thief",
            title = "Thief",
            location = "Start of the game",
            detail = "You begin with it. Steals items and gil, and attacks fast.",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "dressphere_warrior",
            title = "Warrior",
            location = "Start of the game",
            detail = "You begin with it. Sword fighter with elemental strikes and stat breaks.",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "dressphere_songstress",
            title = "Songstress",
            location = "Luca",
            detail = "Beat Logos and Ormi in the opening. Dances weaken fiends, songs strengthen the party.",
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "dressphere_festivalist",
            title = "Festivalist",
            location = "Celsius",
            detail = "Brother gives it to you after the Luca opening. Fireworks and festival tricks. Each girl has her own ability list.",
            storyStage = StoryStage.LUCA_PROLOGUE,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "dressphere_black_mage",
            title = "Black Mage",
            location = "Floating Ruins",
            detail = "Beat Boris at the top. Elemental attack magic.",
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "dressphere_white_mage",
            title = "White Mage",
            location = "Besaid Cave",
            detail = "Beat Flame Dragon in the mission to find Wakka. Healing, protection and revival.",
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "dressphere_gun_mage",
            title = "Gun Mage",
            location = "Moonflow",
            detail = "Finish Shave the Hypello? in Chapter 1. If you skip it, sell at least six tickets for Tobli in Chapter 2 instead. Blue Bullets learned from fiends, plus hunter skills.",
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "dressphere_psychic",
            title = "Psychic",
            location = "Celsius - Fiend Arena",
            detail = "Win the Standard Cup. You can do this as early as Chapter 1. Telekinesis, time stops and full immunities.",
            storyStage = StoryStage.CH2_CELSIUS,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "dressphere_alchemist",
            title = "Alchemist",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Finish Clean Sweep for Clasko. It's only lost if you never talk to Clasko in Chapter 1 or 2. Mixes and stockpiles items.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "dressphere_dark_knight",
            title = "Dark Knight",
            location = "Bevelle Underground",
            detail = "Solve the tower and plate puzzle near the bottom to reach the chest. You can return for it later. Trades HP for heavy damage to all fiends.",
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "dressphere_samurai",
            title = "Samurai",
            location = "Kilika Temple",
            detail = "Glowing sphere on the floor after the two Daevas. It moves to a chest there in Chapter 5 if you walk past it. Bushido stat boosts and critical hits.",
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "dressphere_berserker",
            title = "Berserker",
            location = "Lake Macalania",
            detail = "Defend the travel agency. The mission only exists in Chapter 3. Counterattacks and wild physical hits.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "dressphere_lady_luck",
            title = "Lady Luck",
            location = "Luca",
            detail = "Beat Shinra in the Sphere Break tournament. If you lose, there's a harder rematch in the stadium basement in Chapter 5. Reels, dice and Double EXP.",
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "dressphere_trainer",
            title = "Trainer",
            location = "Mt. Gagazet",
            detail = "Talk to Kimahri twice in Chapter 2 and pick the middle answer both times. He hands it over when you arrive in Chapter 3. Fights beside a pet. Each girl has her own ability list.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "dressphere_mascot",
            title = "Mascot",
            location = "Celsius",
            detail = "Get Episode Complete in all 15 Chapter 5 locations, and don't leave Zanarkand for last. Rin must not name himself in the Highroad case. In the International and HD versions, winning the Youth League Tournament once in the Fiend Arena gives it too. The strongest all-rounder. Each girl has her own ability list.",
            caution = Caution.Missable,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "dressphere_full_throttle",
            title = "Full Throttle",
            location = "Macalania Woods",
            detail = "Hear Tromell out at the spring in Chapter 1 or 2. Paine only. Paine's special dressphere: a winged blade with two fins.",
            caution = Caution.Missable,
            section = "Special dresspheres",
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "dressphere_floral_fallal",
            title = "Floral Fallal",
            location = "Djose Highroad",
            detail = "Win the first syndicate uniform in Chapter 2. Yuna only. Yuna's special dressphere: a giant flower with two pistils.",
            section = "Special dresspheres",
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "dressphere_machina_maw",
            title = "Machina Maw",
            location = "Bikanel Desert - Oasis",
            detail = "Comes in the scene before the Oasis fight. Rikku only. Rikku's special dressphere: a machine with two guns.",
            section = "Special dresspheres",
            storyStage = StoryStage.CH2_BIKANEL
        )
    )
}
