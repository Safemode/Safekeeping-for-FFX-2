package com.safemode.safekeepingforffx2.data.reference

/**
 * Key items worth keeping track of: upgrades, manuals, keys and the spheres people leave you.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object KeyItems {

    const val CATEGORY_ID = "key_items"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Key Items",
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "key_item_twilight_rain",
            title = "Twilight Rain",
            location = "Besaid - Waterfall Way",
            detail = "Chest near the waterfall. Lets Floral Fallal learn Break Dmg. Limit.",
            section = "Special dressphere upgrades",
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "key_item_aurora_rain",
            title = "Aurora Rain",
            location = "Cavern of the Stolen Fayth",
            detail = "In the Chamber of the Fayth where you fought Yojimbo. Lets Floral Fallal learn Break HP Limit.",
            section = "Special dressphere upgrades",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "key_item_machina_booster",
            title = "Machina Booster",
            location = "Mushroom Rock Road",
            detail = "Chest beside the lift up to headquarters. Lets Machina Maw learn Break Dmg. Limit.",
            section = "Special dressphere upgrades",
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "key_item_machina_reactor",
            title = "Machina Reactor",
            location = "Ruin Depths",
            detail = "Chest in the dungeon behind the Chocobo Ranch. Lets Machina Maw learn Break HP Limit.",
            section = "Special dressphere upgrades",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "key_item_victor_primoris",
            title = "Victor Primoris",
            location = "Mi'ihen Highroad",
            detail = "Ride a chocobo to the ledge after the episode ends. The first jump gets Phoenix Downs, so leave, come back and jump again. Lets Full Throttle learn Break Dmg. Limit.",
            section = "Special dressphere upgrades",
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "key_item_corpus_invictus",
            title = "Corpus Invictus",
            location = "Thunder Plains - New Cave",
            detail = "Chest behind the numbered walls. Lets Full Throttle learn Break HP Limit.",
            section = "Special dressphere upgrades",
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "key_item_magical_dances_1",
            title = "Magical Dances, Vol. I",
            location = "Den of Woe",
            detail = "Beat every boss inside. Lets Songstress learn MP Mambo.",
            section = "Songstress books",
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "key_item_magical_dances_2",
            title = "Magical Dances, Vol. II",
            location = "Djose Temple",
            detail = "Beat Experiment with all three stats at level 5. Lets Songstress learn Magical Masque.",
            section = "Songstress books",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "key_item_repair_soul",
            title = "How to Repair with Soul",
            location = "Djose Temple",
            detail = "From the man sitting on the floor in the room left of the stairs. One manual buys one rematch with Experiment, so this one is enough for 100%.",
            section = "Repair manuals",
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "key_item_repair_recycling",
            title = "The Spirit of Recycling",
            location = "Djose Temple",
            detail = "From the man on the pedestal upstairs. The password he wants is MARNELA. One of the five rematch tickets for Experiment.",
            section = "Repair manuals",
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "key_item_repair_abcs",
            title = "The ABCs of Repair",
            location = "Ruin Depths",
            detail = "Chest in the dungeon behind the Chocobo Ranch.",
            section = "Repair manuals",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "key_item_repair_dummies",
            title = "Repairing for Dummies",
            location = "Djose Temple",
            detail = "Stand between the three monkeys outside the temple and press the button when all three jump at once.",
            section = "Repair manuals",
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "key_item_repair_everyman",
            title = "Everyman's Repair Manual",
            location = "Mi'ihen Highroad",
            detail = "Look at the machina along the road until one gives it to you.",
            section = "Repair manuals",
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "key_item_besaid_key",
            title = "Besaid Key",
            location = "Cavern of the Stolen Fayth",
            detail = "Found in the Calm Lands gorge cave. Opens the second door in Besaid Cave.",
            section = "Keys and passes",
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "key_item_desert_key",
            title = "Desert Key",
            location = "Bikanel Desert - Central Expanse",
            detail = "Dig here after sending any chocobo to Bikanel. Opens the locked chest at the camp.",
            section = "Keys and passes",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "key_item_calm_lands_discount",
            title = "Calm Lands Discount Pass",
            location = "Calm Lands",
            detail = "Ride the hovers ten times.",
            section = "Keys and passes",
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "key_item_calm_lands_free",
            title = "Calm Lands Free Pass",
            location = "Calm Lands",
            detail = "After the episode ends, talk to the people left of the Save Sphere.",
            section = "Keys and passes",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "key_item_besaid_sphere",
            title = "Besaid Sphere",
            location = "Besaid Cave",
            detail = "Found in the cave during the mission to find Wakka.",
            caution = Caution.Missable,
            section = "Story spheres",
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "key_item_logos_sphere",
            title = "Logos's Sphere",
            location = "Chateau Leblanc",
            detail = "Second room of the hidden passage.",
            caution = Caution.Missable,
            section = "Story spheres",
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "key_item_ormis_sphere",
            title = "Ormi's Sphere",
            location = "Chateau Leblanc",
            detail = "Second room of the hidden passage.",
            caution = Caution.Missable,
            section = "Story spheres",
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "key_item_gaol_sphere",
            title = "Gaol Sphere",
            location = "Chateau Leblanc",
            detail = "On the stand beside the bed in the same room.",
            caution = Caution.Missable,
            section = "Story spheres",
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "key_item_leblancs_sphere",
            title = "Leblanc's Sphere",
            location = "Celsius",
            detail = "Leblanc leaves it behind at the end of Chapter 4.",
            section = "Story spheres",
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "key_item_war_buddy_sphere",
            title = "War Buddy Sphere",
            location = "Besaid Beach",
            detail = "From Beclem before he sails.",
            caution = Caution.Missable,
            section = "Story spheres",
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "key_item_baralais_sphere",
            title = "Baralai's Sphere",
            location = "Guadosalam",
            detail = "Chest in the room Tromell unlocks.",
            section = "Story spheres",
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "key_item_noojs_sphere",
            title = "Nooj's Sphere",
            location = "Youth League Headquarters",
            detail = "From Lucil. Shinra lists it as Deathseeker.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = "Story spheres",
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "key_item_paines_sphere",
            title = "Paine's Sphere",
            location = "Farplane",
            detail = "Found in her sphere recorder.",
            section = "Story spheres",
            storyStage = StoryStage.CH5_ROAD
        )
    )
}
