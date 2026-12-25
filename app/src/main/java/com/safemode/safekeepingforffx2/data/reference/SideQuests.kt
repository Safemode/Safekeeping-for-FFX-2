package com.safemode.safekeepingforffx2.data.reference

/**
 * Everything optional that has its own goal: minigames, dungeons, campaigns and endings.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object SideQuests {

    const val CATEGORY_ID = "side_quests"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Side Quests",
        collapsible = true,
        sectionNotes = mapOf(
            "Operation: Monkey!" to "Match the pairs in order. Pick up the monkey with hearts over its head and carry it to its partner. The wrong partner can steal gil."
        ),
        items = part1() + part2()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "side_publicity",
            title = "Publicity Campaign: over 400 points",
            location = "Calm Lands, then all of Spira",
            detail = "Sign up with Open Air or Argent by the hover, then promote them to people everywhere through Chapter 4. The Campaign Replies list has the best answer for each person, worth five points.",
            caution = Caution.Missable,
            section = "Campaigns",
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "side_marriage",
            title = "Marriage Campaign: 70 points",
            location = "Calm Lands, then all of Spira",
            detail = "Agree to help the man near the shop. Only women count, and the Campaign Replies list has their best answers. Pays a Speed Bracer in Chapter 5.",
            caution = Caution.Missable,
            section = "Campaigns",
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "side_camera_1",
            title = "Camera operator, Chapter 1",
            location = "Kilika Port - North",
            detail = "Talk to the camera operator and take a look. All three visits are needed for the Invincible.",
            caution = Caution.Missable,
            section = "Kilika camera operator",
            storyStage = StoryStage.CH1_KILIKA
        ),
        ReferenceItem(
            id = "side_camera_3",
            title = "Camera operator, Chapter 3",
            location = "Kilika Port - North",
            detail = "Take a second look.",
            caution = Caution.Missable,
            section = "Kilika camera operator",
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "side_camera_5",
            title = "Camera operator, Chapter 5",
            location = "Kilika Port - North",
            detail = "Accept the boat ride and open the chest by the dock for the Invincible.",
            section = "Kilika camera operator",
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "side_data_quest",
            title = "The data deal",
            location = "Guadosalam - Inn",
            detail = "Buy the data for 10,000 gil and work out who wants it. The buyer is random and pays 25,000 to 100,000 gil, so save first and reload for a better one.",
            caution = Caution.Missable,
            section = "Gil",
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "side_oaka_debt",
            title = "Clear O'aka's debt",
            location = "Celsius",
            detail = "Pay off 100,000 gil before Chapter 2 ends. Opens O'aka and Wantz's shop in Chapter 5.",
            caution = Caution.Missable,
            section = "Gil",
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "side_scalpers",
            title = "Sell all of Tobli's tickets",
            location = "Moonflow",
            detail = "Up to 12,500 gil if every ticket goes for its top price.",
            caution = Caution.Missable,
            section = "Gil",
            storyStage = StoryStage.CH2_MOONFLOW
        ),
        ReferenceItem(
            id = "side_operation_monkey",
            title = "Operation: Monkey!",
            location = "Zanarkand Ruins",
            detail = "Match all 12 pairs of monkeys in Chapter 2 or 3. Pays a Soul of Thamasa.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_birch_sequoia",
            title = "Birch and Sequoia",
            location = "Birch: The Beyond. Sequoia: Chamber of the Fayth",
            detail = "",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 1",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_spring_autumn",
            title = "Spring and Autumn",
            location = "Spring: Great Hall. Autumn: Cloister",
            detail = "Autumn is in the small area before the lift room.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 2",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_dusky_dawne",
            title = "Dusky and Dawne",
            location = "Dusky: Corridor. Dawne: The Beyond",
            detail = "",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 3",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_rosemary_thyme",
            title = "Rosemary and Thyme",
            location = "Rosemary: Great Hall. Thyme: Cloister",
            detail = "",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 4",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_terran_skye",
            title = "Terran and Skye",
            location = "Terran: Cloister. Skye: The Beyond",
            detail = "",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 5",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_minni_maxx",
            title = "Minni and Maxx",
            location = "Minni: Great Hall. Maxx: Cloister",
            detail = "Maxx is behind the computer display.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 6",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_summer_winter",
            title = "Summer and Winter",
            location = "Summer: Chamber of the Fayth. Winter: Corridor",
            detail = "Winter is by the chest.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 7",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_peke_valli",
            title = "Peke and Valli",
            location = "Peke: Cloister. Valli: Chamber of the Fayth",
            detail = "",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 8",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_canis_felina",
            title = "Canis and Felina",
            location = "Canis: Great Hall. Felina: Corridor",
            detail = "Felina is close to where Winter was.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 9",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_arroh_quivrr",
            title = "Arroh and Quivrr",
            location = "Arroh: Cloister. Quivrr: Corridor",
            detail = "Quivrr is on the top landing before the cloister.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 10",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_golde_sylva",
            title = "Golde and Sylva",
            location = "Golde: Chamber of the Fayth. Sylva: Corridor",
            detail = "Sylva is on the round landing before the cloister.",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 11",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_monkey_luna_sol",
            title = "Luna and Sol",
            location = "Luna: Corridor. Sol: Great Hall",
            detail = "",
            caution = Caution.Missable,
            section = "Operation: Monkey!",
            tag = "Pair 12",
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "side_squatter_monkeys",
            title = "Squatter monkeys: 13 of 13",
            location = "Kilika Woods",
            detail = "Catch all 13, then talk to the woman in blue at the port for the Chaos Maelstrom grid.",
            section = "Squatter monkeys",
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "side_gauntlet_500",
            title = "Gunner's Gauntlet: 500",
            location = "Besaid Island",
            detail = "Lv. 2. Enigma Plate garment grid.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_750",
            title = "Gunner's Gauntlet: 750",
            location = "Besaid Island",
            detail = "Lv. 3. Power Wrist.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_900",
            title = "Gunner's Gauntlet: 900",
            location = "Besaid Island",
            detail = "Lv. 4. Silver Bracer.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_1000",
            title = "Gunner's Gauntlet: 1,000",
            location = "Besaid Island",
            detail = "Lv. 5. Titanium Bangle.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_1150",
            title = "Gunner's Gauntlet: 1,150",
            location = "Besaid Island",
            detail = "Lv. 6. Mortal Coil garment grid.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_1300",
            title = "Gunner's Gauntlet: 1,300",
            location = "Besaid Island",
            detail = "Lv. 7. Beaded Brooch.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_1400",
            title = "Gunner's Gauntlet: 1,400",
            location = "Besaid Island",
            detail = "Lv. 8. Diamond Gloves.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_2000",
            title = "Gunner's Gauntlet: 2,000",
            location = "Besaid Island",
            detail = "Lv. 9. Faerie Earrings.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_gauntlet_2800",
            title = "Gunner's Gauntlet: 2,800",
            location = "Besaid Island",
            detail = "Lv. MAX. Adamantite and The Gunner trophy.",
            section = "Gunner's Gauntlet",
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "side_tower_1",
            title = "Tower 1: Rikku",
            location = "Thunder Plains South",
            detail = "Press the button shown before it vanishes. 30 commands, and the third miss ends the run. Each tower's best run also sets its Chapter 5 chest.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_2",
            title = "Tower 2: Paine",
            location = "Thunder Plains South",
            detail = "Press the button that flashes as it falls.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_3",
            title = "Tower 3: Yuna",
            location = "Thunder Plains South",
            detail = "Memorize the sequence and enter it back.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_4",
            title = "Tower 4: Rikku",
            location = "Thunder Plains South",
            detail = "The prompt can appear anywhere on screen. A perfect run gives a Champion Belt.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_5",
            title = "Tower 5: Paine",
            location = "Thunder Plains South",
            detail = "Falling buttons, faster. A perfect run gives a Regal Crown.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_6",
            title = "Tower 6: Yuna",
            location = "Thunder Plains North",
            detail = "Memory, sequences of up to four. A perfect run gives an Electrocutioner.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_7",
            title = "Tower 7: Rikku",
            location = "Thunder Plains North",
            detail = "Two-button prompts. A perfect run gives a Short Circuit.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_8",
            title = "Tower 8: Paine",
            location = "Thunder Plains North",
            detail = "Falling buttons at up to triple speed. A perfect run gives a Freezerburn.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_9",
            title = "Tower 9: Yuna",
            location = "Thunder Plains North",
            detail = "Memory, sequences of up to five. A perfect run gives a Sublimator.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_tower_10",
            title = "Tower 10: Yuna",
            location = "Thunder Plains North",
            detail = "Memory, but entered backwards. A perfect run gives a Ribbon.",
            caution = Caution.Missable,
            section = "Tower Calibration",
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "side_cactuar_lobivia",
            title = "Lobivia",
            location = "Bikanel Desert - Oasis",
            detail = "Standing out at the Oasis.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_toumeya",
            title = "Toumeya",
            location = "Besaid Island - Beach",
            detail = "Sunbathing on the beach.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_lobeira",
            title = "Lobeira",
            location = "Guadosalam - Chateau Leblanc",
            detail = "Inside a chest in a room off the hidden passage.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_areq_arroja",
            title = "Areq and Arroja",
            location = "Between the Calm Lands and Mt. Gagazet",
            detail = "Riding a chocobo in the snow. They count as two.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_islaya",
            title = "Islaya",
            location = "Thunder Plains",
            detail = "By the cactuar stone east of the shelter. Come in from Macalania Woods and leave south to land beside him.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_chiapa",
            title = "Chiapa",
            location = "Kilika Woods",
            detail = "Turn right after the bridge and climb the fallen tree over the water. Not there before Chapter 5.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_erio",
            title = "Erio",
            location = "Mt. Gagazet - Prominence",
            detail = "Walk down from the summit.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_bartschella",
            title = "Bartschella",
            location = "Kilika Port - Dona's house",
            detail = "At the foot of the stairs inside.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "side_cactuar_frailea",
            title = "Frailea",
            location = "Cactuar Hollow",
            detail = "At the end of the hollow, guarded by Jumbo Cactuar.",
            section = "Ten gatekeepers",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "side_ranch_open",
            title = "Open the Chocobo Ranch",
            location = "Calm Lands",
            detail = "Finish Clean Sweep. The fiend to touch is the one the others are facing. You must talk to Clasko in Chapter 1 or 2.",
            caution = Caution.Missable,
            section = "Chocobo Ranch",
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "side_ranch_first",
            title = "Catch your first chocobo",
            location = "Besaid, Kilika Woods, Thunder Plains or Calm Lands",
            detail = "Beat every other fiend first, then use Gysahl Greens on the chocobo. Do it before Chapter 3 ends for a Chapter 4 scene and a trophy.",
            caution = Caution.Missable,
            section = "Chocobo Ranch",
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "side_ranch_runners",
            title = "Four Level 5 runners",
            location = "Chocobo Ranch",
            detail = "Levels cost 10 Pahsana, then 10 and 30 Mimett, then 40 Sylkis. Level 5 needs Chapter 5.",
            section = "Chocobo Ranch",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "side_ranch_colony",
            title = "Open the Fiend Colony",
            location = "Chocobo Ranch",
            detail = "Send a Level 4 or 5 chocobo to the Mi'ihen Highroad.",
            section = "Chocobo Ranch",
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "side_ranch_expanse",
            title = "Open the Central Expanse",
            location = "Chocobo Ranch",
            detail = "Send any chocobo to Bikanel. It never comes back, so pick one you can spare.",
            section = "Chocobo Ranch",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "side_ranch_depths",
            title = "Open the Ruin Depths",
            location = "Chocobo Ranch",
            detail = "Have three chocobos return at every level from 1 to 5, and keep four Level 5 runners.",
            section = "Chocobo Ranch",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "side_dungeon_colony",
            title = "Clear the Fiend Colony",
            location = "Mi'ihen Highroad",
            detail = "Blast through the walls with S, M and L-Bombs and beat King VERMIN! He's also needed for the bestiary.",
            section = "Optional dungeons",
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "side_dungeon_new_cave",
            title = "Solve the New Cave",
            location = "Thunder Plains",
            detail = "Talk to the technician in the north. Wear a Charm Bangle so the battle and gil counts stay at zero, and write down every code. Wall order: 3, 10, 11, 5, 1, 8, 12, 13, 9, 6, 7, 14, 2, 15, 16, 4.",
            section = "Optional dungeons",
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "side_dungeon_ruin_depths",
            title = "Clear the Ruin Depths",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Beat Anything Eater, move the five walls and meet the Amazing Chocobo. Worth 0.2% story.",
            section = "Optional dungeons",
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "side_dungeon_besaid_cave",
            title = "Open Besaid Cave's second door",
            location = "Besaid Island",
            detail = "Use the Besaid Key and the Search Sphere to find four more digits. Raging Giant is behind the door.",
            section = "Optional dungeons",
            storyStage = StoryStage.CH3_CALM
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "side_via_20",
            title = "Cloister 20: Aranea",
            location = "Via Infinito",
            detail = "Guard against Poison and Stop. Crimson Sphere 8 is here.",
            section = "Via Infinito",
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "side_via_40",
            title = "Cloister 40: Black Elemental",
            location = "Via Infinito",
            detail = "Casts Ultima early. The chest afterwards holds five accessories.",
            section = "Via Infinito",
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "side_via_60",
            title = "Cloister 60: Concherer",
            location = "Via Infinito",
            detail = "A single hit of 10,000 or more breaks its shell and its defense. Worth 0.2% story.",
            section = "Via Infinito",
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "side_via_80",
            title = "Cloister 80: Chac",
            location = "Via Infinito",
            detail = "Beat it to unlock the warp to this floor.",
            section = "Via Infinito",
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "side_via_100_paragon",
            title = "Cloister 100: Paragon",
            location = "Via Infinito",
            detail = "The first of two fights in a row.",
            section = "Via Infinito",
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "side_via_100_trema",
            title = "Cloister 100: Trema",
            location = "Via Infinito",
            detail = "Gives the Iron Duke, the Founder trophy and 0.4% story.",
            section = "Via Infinito",
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "side_experiment_5",
            title = "Experiment at level 5",
            location = "Djose Temple",
            detail = "Each stat needs 38 points of its own assembly from the desert: A is worth 1, S is 3 and Z is 5. Beat it at level 1 first, then win the rematch.",
            section = "Djose and Luca",
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "side_blitzball_win",
            title = "Win a blitzball match",
            location = "Luca",
            detail = "One win is all the completion you need here.",
            section = "Djose and Luca",
            storyStage = StoryStage.CH5_LUCA
        ),
        ReferenceItem(
            id = "side_sphere_break_shinra",
            title = "Win the Sphere Break tournament",
            location = "Luca",
            detail = "Always play the same number of coins each turn. Three works well.",
            section = "Djose and Luca",
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "side_sphere_break_10",
            title = "Win ten Sphere Break games",
            location = "Luca",
            detail = "The man leaning on the wall in the locker room is an easy opponent.",
            section = "Djose and Luca",
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "side_ending_normal",
            title = "Ending: Normal",
            location = "Farplane",
            detail = "Finish the game.",
            section = "Endings",
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "side_ending_good",
            title = "Ending: Good",
            location = "Farplane",
            detail = "Whistle four times at the end of Chapter 3. After the final boss, press the button while Yuna walks through the flowers and tell the fayth yes.",
            section = "Endings",
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "side_ending_perfect",
            title = "Ending: Perfect",
            location = "Farplane",
            detail = "The Good ending's steps with 100% Story Completion.",
            section = "Endings",
            storyStage = StoryStage.HEART
        )
    )
}
