package com.safemode.safekeepingforffx2.data.reference

/**
 * A step-by-step route through the whole game, one group per stop in [StoryStage] order, that reaches 100%.
 * The other lists say what there is; this one says what to do next.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Walkthrough {

    const val CATEGORY_ID = "walkthrough"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Walkthrough",
        note = "Work down the list and tick each step as you go. It opens at the first stop you haven't finished. " +
            "Steps marked Missable can't be done later. The optional and treasure steps can be skipped without losing any Story Completion.",
        showOnHome = false,
        collapsible = true,
        isWalkthrough = true,
        items = part1() + part2() + part3() + part4() + part5() + part6() + part7()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_luca_prologue_concert",
            title = "Fight on stage",
            location = "Luca - Stadium",
            detail = "You start with Rikku and Paine. Plain attacks finish the two goons and the fake Yuna. Rikku can steal a Hi-Potion from her first.",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_dock_moogle",
            title = "Chase her to the docks",
            location = "Luca - Docks",
            detail = "Goons keep coming on Dock 1, so keep moving. On Dock 2, stop and touch the Moogle: it heals you, and a later scene in this chapter depends on it.",
            caution = Caution.Missable,
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_logos_ormi",
            title = "Beat Logos and Ormi",
            location = "Luca - Dock 3",
            detail = "Yuna joins in. Logos has 86 HP and Ormi 97. Steal Silver Glasses from Logos and an Iron Bangle from Ormi, then attack.",
            tag = "Boss",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_leblanc",
            title = "Beat Leblanc",
            location = "Luca - Dock 3",
            detail = "130 HP. Yuna is stuck as a Songstress, so have her use Darkness Dance the whole time while Rikku steals a Silver Bracer. You get the First Steps garment grid.",
            tag = "Boss",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_celsius_bridge",
            title = "Talk to everyone on the bridge",
            location = "Celsius - Bridge",
            detail = "Brother and Buddy hand over four Al Bhed Primers between them, and in the International and HD versions Brother adds the Festivalist dressphere. Talk to Rikku and Paine too, since their lines only count now.",
            caution = Caution.Missable,
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_shinra",
            title = "Visit Shinra",
            location = "Celsius - Bridge",
            detail = "Open Treasure Spheres and watch Journey's Start. His garment grid tutorial gives you the Vanguard grid. Your save should now read exactly 3%.",
            caution = Caution.Missable,
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_cabin",
            title = "Rest in the cabin",
            location = "Celsius - Cabin",
            detail = "Talk to Barkeep and rest. Do this once in every chapter from 1 to 4, because a Chapter 5 scene needs all four.",
            caution = Caution.Missable,
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_engine_room",
            title = "Empty the engine room chests",
            location = "Celsius - Engine Room",
            detail = "Four Phoenix Downs, an Ether, three Remedies and four Potions. The chests refill every chapter, so make it a habit.",
            tag = "Treasure",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_setup",
            title = "Set up your party",
            location = "Celsius",
            detail = "Put everyone's dresspheres on a grid and equip the accessories you stole. Good first abilities: Trigger Happy Lv. 2 for Yuna as a Gunner and First Strike for Rikku as a Thief. Paine does fine as a Warrior.",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_luca_prologue_leave",
            title = "Save, then talk to Buddy",
            location = "Celsius - Bridge",
            detail = "Mt. Gagazet is the only stop on the map. The mission there is timed and you get one try, so save first.",
            section = StoryStage.LUCA_PROLOGUE.label,
            storyStage = StoryStage.LUCA_PROLOGUE
        ),
        ReferenceItem(
            id = "walk_floating_ruins_upper_tier",
            title = "Learn to jump",
            location = "Upper Tier",
            detail = "Hold the button instead of tapping it, and Yuna jumps by herself. At the second gap, drop down on purpose for a Yellow Ring, then catch up. Save at the sphere: it should read exactly 4%.",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_lift",
            title = "Ride the lift down",
            location = "Base",
            detail = "At the bottom, go left for an Elixir, then climb the ledge on the right side.",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_syndicate",
            title = "Beat the syndicate",
            location = "Base",
            detail = "Leblanc has 120 HP, Logos 100 and Ormi 130. Steal a Tiara from Leblanc, a White Cape from Logos and Gauntlets from Ormi before you finish.",
            tag = "Boss",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_race_start",
            title = "Start the race",
            location = "Base",
            detail = "You must beat Leblanc to the top for 100%. The timer stops in battles and in menus. Grab the Mega Phoenix behind the pillar at the north end, climb the fallen pillar, then drop to the lower platform on its left and jump south.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_race_corridors",
            title = "Open the corridor",
            location = "Corridors",
            detail = "Beat the goons Logos leaves behind. Inside, press the switch at the end of each side passage to open the way north. The pit past it holds a White Ring, and the path to the east leads to a Red Ring outside.",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_race_top",
            title = "Get past Ormi to the top",
            location = "Upper Levels",
            detail = "After Ormi's fight, cross the fallen column and jump right when prompted. Go around the south side for a Star Pendant, come back to the front and jump the last gap to stop the clock.",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_boris",
            title = "Beat Boris",
            location = "Summit",
            detail = "480 HP. Save first and take the Muscle Belt from the chest on the way up. Sticky End hits everyone for about 50 and can stop them, so keep Potions ready. Equip the Star Pendant he drops.",
            tag = "Boss",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_comfort_brother",
            title = "Comfort Brother",
            location = "Celsius - Bridge",
            detail = "He's on the floor of the bridge. Talk to him before Shinra and choose to comfort him.",
            caution = Caution.Missable,
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_floating_ruins_black_mage",
            title = "Show Shinra the sphere",
            location = "Celsius - Bridge",
            detail = "You get the Black Mage dressphere, and the map opens up.",
            section = StoryStage.FLOATING_RUINS.label,
            storyStage = StoryStage.FLOATING_RUINS
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_lulu",
            title = "Visit Wakka and Lulu",
            location = "Besaid Village",
            detail = "Their hut is on the east side of the village. After the walk up the hill, talk to Lulu again, stay the night, then talk to her outside in the morning.",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_ciphers",
            title = "Find the four ciphers",
            location = "Besaid Island",
            detail = "Each is a purple square on the minimap, and the code is different in every game.\n1. The stone structure on the Promontory.\n2. On top of the ruin on the right in the next area.\n3. The ruins on the left of the beach path, where the child runs.\n4. The cliff at the far southwest end of the beach.",
            tag = "Mission",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_chests",
            title = "Pick up the island's chests",
            location = "Besaid Island",
            detail = "Drop off the back of the waterfall bridge for two Chocobo Wings. Behind the beach ruins are a Hi-Potion and 1,000 gil.",
            tag = "Treasure",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_cave",
            title = "Open Wakka's cave",
            location = "Besaid Cave",
            detail = "Enter the four digits in the order shown at the top of the screen. Talk to Wakka, take two Potions from the west side and heal at the Save Sphere. Take the Besaid Sphere here too. The other locked door has to wait until Chapter 3.",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_flame_dragon",
            title = "Beat Flame Dragon",
            location = "Besaid Cave",
            detail = "980 HP and weak to ice, so bring a Black Mage with Blizzard and put the Red Ring on someone. Flame Breath hits everyone for 150 to 200. Its normal attack always goes for whoever has the most HP.",
            tag = "Boss",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_rewards",
            title = "Finish Where's Wakka?",
            location = "Besaid Cave",
            detail = "The fight gives you the White Mage dressphere, and the mission adds the Protection Halo garment grid.",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_besaid_order",
            title = "How chapters work",
            location = "Celsius",
            detail = "Hotspots on the map move the story on. Finishing the last one ends the chapter and closes everything you skipped, so clear the other places first. This list is already in a safe order.",
            section = StoryStage.CH1_BESAID.label,
            storyStage = StoryStage.CH1_BESAID
        ),
        ReferenceItem(
            id = "walk_ch1_kilika_port_chests",
            title = "Search the south port",
            location = "Kilika Port",
            detail = "An Ether, a Mana Tablet, two Antidotes, two Eye Drops and a Phoenix Down. Two of them need a jump across the boats by the Save Sphere. Your save should read exactly 9% when you land.",
            tag = "Treasure",
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch1_kilika_monkey_quest",
            title = "Talk to the woman with the monkey",
            location = "Kilika Port",
            detail = "She's across the bridge with a child. This starts the Squatter Monkeys hunt for later, so speak to her before you go into the woods.",
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch1_kilika_dona",
            title = "Visit Dona",
            location = "Kilika Port - North",
            detail = "Walk up to her hut, then go in and talk to her.",
            caution = Caution.Missable,
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch1_kilika_north_chests",
            title = "Search the north port",
            location = "Kilika Port - North",
            detail = "A Light Curtain, two Holy Waters, a Star Curtain and a Lunar Curtain, plus 1,500 gil on the roof of Dona's hut.",
            tag = "Treasure",
            section = StoryStage.CH1_KILIKA.label,
            storyStage = StoryStage.CH1_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch1_luca_balloons",
            title = "Hand out balloons",
            location = "Luca - Square",
            detail = "Yuna is in the Moogle suit for this flashback. Get ten balloons from the worker by the stall southeast of the statue. Give one to everybody in the square except the running child and the patrolling guard. Two people stand behind the glass in the northwest corner.",
            tag = "Mission",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "walk_ch1_luca_healing_wind",
            title = "Watch the flashback out",
            location = "Luca",
            detail = "You get the Healing Wind garment grid. Rikku's scene only plays if she touched the Moogle on the docks.",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "walk_ch1_luca_rin",
            title = "Talk to Rin",
            location = "Luca",
            detail = "Do this before you go up to the Highroad.",
            caution = Caution.Missable,
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "walk_ch1_luca_thunder_spawn",
            title = "Fetch the Thunder Spawn grid",
            location = "Luca - Dock 5",
            detail = "The garment grid is in a chest at the far end of the dock.",
            tag = "Treasure",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "walk_ch1_luca_highroad",
            title = "Step onto the Highroad",
            location = "Mi'ihen Highroad",
            detail = "The scene that plays as you arrive is all you need here.",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "walk_ch1_luca_highroad_chests",
            title = "Clear the Highroad chests",
            location = "Mi'ihen Highroad",
            detail = "South end: two Phoenix Downs, 500 gil and a Circlet.\nOldroad South: two Antidotes.\nOldroad Central: an Iron Bangle, two Potions and two Holy Waters.\nTravel agency: two Eye Drops.\nNewroad: a Potion, two Phoenix Downs, two Budget Grenades, a Mana Spring, two Echo Screens and two Softs.",
            tag = "Treasure",
            section = StoryStage.CH1_LUCA.label,
            storyStage = StoryStage.CH1_LUCA
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_arrive",
            title = "Meet Yaibal and Clasko",
            location = "Mushroom Rock Road",
            detail = "Any answer to Yaibal works. Talk to Clasko nearby before you start, and grab 1,000 gil and a Hi-Potion from the alcove a little further along.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_fog",
            title = "Run the gauntlet",
            location = "Mushroom Rock Road",
            detail = "Accept Yaibal's request to start Foggy Fiend Frenzy. If the fog is too thick to see through, wait for it to lift. The mission gives you the Heart of Flame garment grid.",
            tag = "Mission",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_tonberry",
            title = "Leave Tonberries alone",
            location = "Mushroom Rock Road",
            detail = "They have 9,999 HP and hit very hard. Choose Escape whenever you meet one.",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_ravine",
            title = "Drop into the ravine",
            location = "Mushroom Rock Ravine",
            detail = "Take the lower path from the Ravine Path. There's a Turbo Ether, a Phoenix Down and a Hi-Potion, and a Save Sphere at the north end.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_den_door",
            title = "See the sealed cave",
            location = "Den of Woe entrance",
            detail = "Go through the tunnel north of the Save Sphere and stay for both scenes. You come away with Crimson Sphere 9.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_hq_chests",
            title = "Search the cliffs",
            location = "Youth League Headquarters",
            detail = "A Favorite Outfit is on the upper level. By headquarters, drop off the narrow path on the east side for the Restless Sleep garment grid, which is only there in this chapter.",
            caution = Caution.Missable,
            tag = "Treasure",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_lucil_maechen",
            title = "Talk to Lucil and Maechen",
            location = "Youth League Headquarters",
            detail = "Speak to Lucil twice. Then let Maechen tell his whole story without pressing anything, and shake his hand at the end. Cutting him off loses the rest of his scenes.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_crimson_report",
            title = "Watch Crimson Report 1",
            location = "Celsius - Bridge",
            detail = "It's in Shinra's Treasure Spheres menu. Talk to Buddy before you go back down.",
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_mushroom_clasko",
            title = "Bring Clasko aboard",
            location = "Mushroom Rock Road",
            detail = "He's by the Save Sphere. Tell him the more the merrier. Then find him on the airship, upstairs at the back of the cabin, and talk to him once.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MUSHROOM.label,
            storyStage = StoryStage.CH1_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch1_djose_queue",
            title = "Wait for the queue to clear",
            location = "Djose Temple",
            detail = "Take the Phoenix Down from the chest while you wait. Then tell the receptionist in the tent that you want to dig, and go into the temple.",
            section = StoryStage.CH1_DJOSE.label,
            storyStage = StoryStage.CH1_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch1_djose_temple",
            title = "Meet Gippal",
            location = "Djose Temple",
            detail = "After the scene, pick up the Al Bhed Primer from the floor of the Great Hall and an Echo Screen from the living quarters.",
            section = StoryStage.CH1_DJOSE.label,
            storyStage = StoryStage.CH1_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch1_djose_letter",
            title = "Get the letter for the desert",
            location = "Pilgrimage Road",
            detail = "Follow Gippal out and tell him you're sure. He gives you the Letter of Introduction. A chest with two Potions is a little further south.",
            section = StoryStage.CH1_DJOSE.label,
            storyStage = StoryStage.CH1_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch1_moonflow_tobli",
            title = "Talk to Tobli first",
            location = "Moonflow - South Bank",
            detail = "Fly in to the Moonflow. If you walk from Djose you can start the mission without meeting Tobli, and that costs you a scene for good.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch1_moonflow_hypello",
            title = "Escort the wagon",
            location = "Moonflow - South Bank Road",
            detail = "Save, then talk to Tobli's Hypello further down the road. Bandits come three times: one, then two from the front, then one from each end. Catch each one before it gets away with a box.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch1_moonflow_reward",
            title = "Collect your reward",
            location = "Moonflow - South Bank",
            detail = "Tobli gives you the Gun Mage dressphere. Losing no luggage adds a Circlet and the Helios Guard garment grid, and keeps his later scenes on track. Reload if a box is stolen.",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch1_moonflow_gun_mage",
            title = "Start on Gun Mage",
            location = "Moonflow",
            detail = "Learn Mech Destroyer first for the machina bosses ahead, then Shell Cracker, which ignores the armor on helm fiends.",
            section = StoryStage.CH1_MOONFLOW.label,
            storyStage = StoryStage.CH1_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch1_guadosalam_farplane",
            title = "Try the Farplane",
            location = "Guadosalam",
            detail = "Go to the top level and walk up to the entrance. It's closed, and that's the scene you want.",
            caution = Caution.Missable,
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch1_guadosalam_thunder",
            title = "Walk to the Thunder Plains",
            location = "Thunder Plains",
            detail = "Leave by the passage near the Save Sphere. The arrival scene is all you need.",
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch1_guadosalam_thunder_chests",
            title = "Search the plains",
            location = "Thunder Plains",
            detail = "South: three Echo Screens, two Potions and a Black Choker.\nNorth: a Phoenix Down, two Grenades and an Ether.",
            tag = "Treasure",
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch1_guadosalam_north_exit",
            title = "Head for the woods",
            location = "Thunder Plains - North",
            detail = "The north exit leads straight into Macalania Woods. No need to fly.",
            section = StoryStage.CH1_GUADOSALAM.label,
            storyStage = StoryStage.CH1_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_gel",
            title = "Watch out for Amorphous Gels",
            location = "Macalania Woods",
            detail = "They can drop someone to 1 HP and hit the whole party with magic. Escape from them for now. The sparkling path has almost no random battles.",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_donga",
            title = "Find Donga",
            location = "Macalania Woods - Spring 2",
            detail = "From the Save Sphere, go right twice to the clearing with four exits, then south to the spring.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_pukutak",
            title = "Find Pukutak",
            location = "Macalania Woods - Central",
            detail = "Go back to the Save Sphere and take the ordinary path north, not the sparkling one. She's along the trail.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_wood_chests",
            title = "Pick up the chests",
            location = "Macalania Woods",
            detail = "A White Ring in the central woods, a Turbo Ether on the sparkling path and a Hi-Potion at Lake Macalania.",
            tag = "Treasure",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_ch1_macalania_tromell",
            title = "Talk to Tromell four times",
            location = "Macalania Woods - North Spring",
            detail = "From the Lake Road, take the northeast path. Keep talking until he leaves. You get the Full Throttle dressphere for Paine and the Unerring Path garment grid, which makes changing into it easy.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_lake",
            title = "Meet the debt collectors",
            location = "Lake Macalania",
            detail = "Go north from the Lake Road to the travel agency. The scene gives you an Al Bhed Primer, then O'aka runs for it.",
            tag = "Mission",
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_oaka",
            title = "Catch O'aka",
            location = "Macalania Woods",
            detail = "Take the sparkling path southeast to skip most battles. One Amorphous Gel is forced, but you can escape. At the Save Sphere go east twice, then north, and he's hiding in the trees.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_hide_oaka",
            title = "Hide O'aka on the airship",
            location = "Macalania Woods",
            detail = "Talk to him again and let him come aboard. The mission gives you the Ice Queen garment grid.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_macalania_oaka_shop",
            title = "Visit O'aka's shop",
            location = "Celsius - Cabin",
            detail = "Talk to him once. Do your shopping here from now on, because it pays off his 100,000 gil debt, and you want that cleared before Chapter 3.",
            caution = Caution.Missable,
            section = StoryStage.CH1_MACALANIA.label,
            storyStage = StoryStage.CH1_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch1_bikanel_lost",
            title = "Follow Rikku",
            location = "Bikanel Desert",
            detail = "A few fights later the Al Bhed bring you to their camp, where you get an Al Bhed Primer.",
            section = StoryStage.CH1_BIKANEL.label,
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch1_bikanel_nhadala",
            title = "Give Nhadala the letter",
            location = "Bikanel Desert - Camp",
            detail = "Talk to the people around camp until she rides in, then hand it over.",
            section = StoryStage.CH1_BIKANEL.label,
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch1_bikanel_first_dig",
            title = "Do one dig only",
            location = "Western Expanse",
            detail = "Talk to the pilot. On a dig, the yellow marker is the item you came for, and you have to be back at the hover before time runs out. Take the Scrap Metal and leave. Any more digging now can power up a Chapter 5 boss that you want to fight weak first.",
            tag = "Mission",
            section = StoryStage.CH1_BIKANEL.label,
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch1_bikanel_still_night",
            title = "Report back",
            location = "Bikanel Desert - Camp",
            detail = "Nhadala gives you the Still of Night garment grid.",
            section = StoryStage.CH1_BIKANEL.label,
            storyStage = StoryStage.CH1_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch1_bevelle_baralai",
            title = "Meet Baralai",
            location = "Bevelle",
            detail = "Run up the Highbridge for the scene. Then go into New Yevon Headquarters, take the lift to the second level and talk to him again for a Tiara.",
            section = StoryStage.CH1_BEVELLE.label,
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch1_bevelle_publicity",
            title = "Sign up for Publicity",
            location = "Calm Lands",
            detail = "Two people stand by the hover near the entrance, one for Open Air and one for Argent. Pick either: only a few prizes differ. From now on you can press a button to pitch the company to people around Spira. The Campaign Replies list has the best answer for each of them.",
            section = StoryStage.CH1_BEVELLE.label,
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch1_bevelle_marriage",
            title = "Take on the Marriage Campaign",
            location = "Calm Lands - Travel Agency",
            detail = "A man in the middle of the plain wants a wife for his son. Say you'll help. Aim for more than 400 Publicity points and 70 Marriage points by Chapter 5. You don't need to go back over places you've already been.",
            section = StoryStage.CH1_BEVELLE.label,
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch1_bevelle_calm_chests",
            title = "Search the Calm Lands",
            location = "Calm Lands",
            detail = "Plain: two Chocobo Feathers, a Phoenix Down and an Ether.\nBridge: two Potions.\nGorge bottom: a Phoenix Down.",
            tag = "Treasure",
            section = StoryStage.CH1_BEVELLE.label,
            storyStage = StoryStage.CH1_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch1_gagazet_kimahri",
            title = "Meet the Ronso",
            location = "Mt. Gagazet",
            detail = "When Garik speaks to you, say you'll take care of Lian and Ayde. Then talk to Kimahri until he offers choices, and tell him he has to learn to deal with these things.",
            section = StoryStage.CH1_GAGAZET.label,
            storyStage = StoryStage.CH1_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch1_gagazet_ronso",
            title = "Win over the other Ronso",
            location = "Mt. Gagazet",
            detail = "Their respect opens scenes later on. Best answers:\nFind Lian and Ayde: \"Leave it to the Gullwings!\"\nLost lives in battle: \"I will never forget their sacrifice.\"\nGuado's dark schemes: \"I'm sure you're right.\"\nFriends and kin: \"I can imagine how you must feel\"\nNever forgive Seymour: \"I wouldn't forgive them either.\"",
            caution = Caution.Missable,
            section = StoryStage.CH1_GAGAZET.label,
            storyStage = StoryStage.CH1_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch1_gagazet_fayth_scar",
            title = "Teleport to the Fayth Scar",
            location = "Mt. Gagazet - Fayth Scar",
            detail = "One more Ronso stands here. Tell him you hope it's a change for the better, then go back to the Mountain Gate.",
            caution = Caution.Missable,
            section = StoryStage.CH1_GAGAZET.label,
            storyStage = StoryStage.CH1_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch1_gagazet_creatures",
            title = "Trap a few creatures",
            location = "Creature Creator",
            detail = "Finishing each chapter speeds up the tales of creatures you already have, so catching a few now saves time towards the Monster Master trophy. Skip this if you don't care for the Creature Creator.",
            tag = "Optional",
            section = StoryStage.CH1_GAGAZET.label,
            storyStage = StoryStage.CH1_GAGAZET,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "walk_ch1_zanarkand_isaaru",
            title = "Find Isaaru",
            location = "Zanarkand Ruins",
            detail = "He's up the hill. Either answer works. Then head into the dome, where fiends are plentiful but easy.",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch1_zanarkand_dome_chests",
            title = "Search the dome",
            location = "Zanarkand Dome",
            detail = "A Mega Phoenix and a Phoenix Down on the way to the cloister.",
            tag = "Treasure",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch1_zanarkand_cid",
            title = "Answer Cid",
            location = "Chamber of the Fayth",
            detail = "Take the lift in the middle of the cloister. Cid is on the left. Answer \"You bet I do!\": it gives you two chances at his next scene instead of one.",
            caution = Caution.Missable,
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch1_zanarkand_great_hall",
            title = "Get into the Great Hall",
            location = "Zanarkand Dome",
            detail = "Talk to the researcher beside Cid to open the way. Don't touch the monkeys, they steal gil. The chests hold a Hi-Potion, a Phoenix Down, an Elixir, three Remedies and an Ether.",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch1_zanarkand_password",
            title = "Answer the voice",
            location = "The Beyond",
            detail = "Rikku handles the password. When you're asked about the meaning of life, answer \"Is that you, Isaaru?\" to get the Heart Reborn garment grid.",
            caution = Caution.Missable,
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch1_zanarkand_guardian_beast",
            title = "Beat Guardian Beast",
            location = "Treasure Chamber",
            detail = "2,886 HP and weak to most elements, so Black Mages do well. Below about 960 HP it starts using Damocles Photon, which halves everyone's HP. Keep a White Mage praying. Steal a Defense Veil. Afterwards you go straight to the next stop.",
            tag = "Boss",
            section = StoryStage.CH1_ZANARKAND.label,
            storyStage = StoryStage.CH1_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_awesome_sphere_prepare",
            title = "Get ready for the heist",
            location = "Kilika Port",
            detail = "If you skipped the woman with the monkey earlier, talk to her now. The Squatter Monkeys are in the woods, and after this visit the woods stay shut until Chapter 3.",
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE
        ),
        ReferenceItem(
            id = "walk_awesome_sphere_megalixir",
            title = "Climb for a Megalixir",
            location = "Kilika Woods - East",
            detail = "Two trees lean over the water in the east. Jump at the second one and climb.",
            tag = "Treasure",
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE
        ),
        ReferenceItem(
            id = "walk_awesome_sphere_passwords",
            title = "Listen in on the guards",
            location = "Kilika Woods - North",
            detail = "When you hear voices, take a little peek, then ask for more. The rule: an odd number of guards means Carved Monkey, an even number means Craven Monkey.",
            tag = "Mission",
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE
        ),
        ReferenceItem(
            id = "walk_awesome_sphere_guards",
            title = "Bluff past the guards",
            location = "Kilika Woods",
            detail = "The answers never change:\n1. Craven Monkey\n2. Carved Monkey\n3. Craven Monkey\n4. Carved Monkey\n5. Carved Monkey, when two more walk up\nGetting them all right without a fight earns the Menace of the Deep garment grid.",
            caution = Caution.Missable,
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE
        ),
        ReferenceItem(
            id = "walk_awesome_sphere_ysls_zero",
            title = "Beat YSLS-Zero",
            location = "Kilika Temple",
            detail = "1,935 HP. A Gun Mage with Mech Destroyer tears it apart. Blast Punch halves someone's HP, so keep a healer going. A Warrior's Power Break takes the sting out of its punches. This ends Chapter 1.",
            tag = "Boss",
            section = StoryStage.AWESOME_SPHERE.label,
            storyStage = StoryStage.AWESOME_SPHERE
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_awesome_sphere",
            title = "See what's on the sphere",
            location = "Celsius - Bridge",
            detail = "Ask Shinra about the analysis and say you want to look. You get an Al Bhed Primer. Then talk to Brother.",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_party",
            title = "Throw the party",
            location = "Celsius - Cabin",
            detail = "Tell Barkeep you're singing tonight. Walk slowly into the three musicians to push them into the lift. If one gets stuck, talk to Barkeep to reset them.",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_rest",
            title = "Rest and restock",
            location = "Celsius",
            detail = "Rest in the cabin for Chapter 2, then empty the engine room: eight Potions, five Phoenix Downs, four Remedies and two Ethers.",
            caution = Caution.Missable,
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_psychic",
            title = "Win the Standard Cup",
            location = "Celsius - Fiend Arena",
            detail = "The first win gives you the Psychic dressphere, one of the strongest in the game. You can retry as often as you like.",
            tag = "Optional",
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            requiresInternational = true
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_choice",
            title = "Choose who gets the Awesome Sphere",
            location = "Celsius - Bridge",
            detail = "This can't be undone. Flying to Mushroom Rock gives it to the Youth League, the only side that can reach 100% in one playthrough. Flying to Bevelle gives it to New Yevon, which tops out at 99.4% but has two garment grids of its own. Set the switch at the top of this list to match.",
            caution = Caution.Missable,
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_league",
            title = "Visit the Youth League",
            location = "Youth League Headquarters",
            detail = "Nooj takes the sphere. Watch the scenes, then save.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch2_celsius_yevon",
            title = "Visit New Yevon",
            location = "Bevelle",
            detail = "Baralai takes the sphere. Watch the scenes, then save.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            section = StoryStage.CH2_CELSIUS.label,
            storyStage = StoryStage.CH2_CELSIUS,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "walk_ch2_besaid_aurochs",
            title = "Meet Beclem",
            location = "Besaid Island",
            detail = "Talk to one of the Aurochs crowding you when you land.",
            section = StoryStage.CH2_BESAID.label,
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "walk_ch2_besaid_gauntlet",
            title = "Beat Beclem's 500 points",
            location = "Besaid Island",
            detail = "Gunner's Gauntlet: score over 500 and reach the beach inside seven minutes. Not being hit matters more than speed, because a hit resets your chain. Grab chests before they fade, and save Death ammo for fiends with 7 HP or more. The prize is the Enigma Plate garment grid.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH2_BESAID.label,
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "walk_ch2_besaid_chests",
            title = "Pick up the island's chests",
            location = "Besaid Island",
            detail = "A Wall Ring on Waterfall Way, and two Hi-Potions and 1,500 gil at the beach. In the cave there are three Potions and two Ethers.",
            tag = "Treasure",
            section = StoryStage.CH2_BESAID.label,
            storyStage = StoryStage.CH2_BESAID
        ),
        ReferenceItem(
            id = "walk_ch2_kilika_dona",
            title = "Land in Kilika",
            location = "Kilika Port",
            detail = "Dona's scene plays by the Save Sphere, and the rest of the port is closed. Jump the boats to the northwest and northeast for a Turbo Ether and two Mana Tablets.",
            section = StoryStage.CH2_KILIKA.label,
            storyStage = StoryStage.CH2_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch2_kilika_shelinda",
            title = "Do Shelinda's interview",
            location = "Luca",
            detail = "Take two Light Curtains from the ledge at the foot of the stairs, then walk into the square. Say yes to the interview for the Covetous garment grid. Your answers don't matter.",
            caution = Caution.Missable,
            section = StoryStage.CH2_KILIKA.label,
            storyStage = StoryStage.CH2_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_north_first",
            title = "Clear the north road first",
            location = "Mi'ihen Highroad - Newroad",
            detail = "The road past the travel agency closes after the mission. It has three Phoenix Downs, two Grenades, an Ether, two Potions, three Softs and three Echo Screens. Three Eye Drops are behind the agency.",
            tag = "Treasure",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_calli",
            title = "Agree to help Calli",
            location = "Mi'ihen Highroad - Travel Agency",
            detail = "Save outside first, since you may want to reload. Go in for the scene, then find Calli on the hill outside.",
            caution = Caution.Missable,
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_follow_rikku",
            title = "Stick with Rikku",
            location = "Mi'ihen Highroad",
            detail = "Stay close to her all the way south. The feathers and chests aren't worth the detour.",
            tag = "Mission",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_rodeo",
            title = "Miss the chocobo on purpose",
            location = "Mi'ihen Highroad",
            detail = "You get eight tries. The first four are pure luck. After that it looks the way it will run, or straight at you.\nYou want it to escape over Rikku's head, so finish with 4 to 6 catches. At 7 you catch it, and at 5 misses it runs off. Both skip scenes, so reload if that happens.",
            caution = Caution.Missable,
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_ruins",
            title = "Chase it through the ruins",
            location = "Mi'ihen Highroad",
            detail = "Go to the first ruins, then to the second ones Rikku points at, then south until she falls off. Follow it once more, then talk to the Al Bhed woman by the entrance twice and accept her help.",
            caution = Caution.Missable,
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_save_calli",
            title = "Get to Calli in time",
            location = "Mi'ihen Highroad",
            detail = "You have 150 seconds and have to go the long way around. If the clock runs out you lose a scene and the prize, so reload.",
            caution = Caution.Missable,
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_chocobo_eater",
            title = "Beat Chocobo Eater",
            location = "Mi'ihen Highroad",
            detail = "2,350 HP and weak to fire. Its normal attack goes for whoever has the most HP. Silence stops most of its magic. Steal an X-Potion. Let the scene afterwards play out: it feeds the Chapter 4 mystery. You get the Selene Guard garment grid.",
            tag = "Boss",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_invite",
            title = "Invite Clasko and Calli aboard",
            location = "Mi'ihen Highroad",
            detail = "Fly back down and talk to them both. You need Clasko on the airship for the Calm Lands.",
            caution = Caution.Missable,
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_miihen_old_road",
            title = "Search the Oldroad",
            location = "Mi'ihen Highroad",
            detail = "South end: a Muscle Belt, 1,000 gil and three Phoenix Downs.\nOldroad South: three Antidotes.\nOldroad Central: three Potions, a Silver Bracer and three Holy Waters.",
            tag = "Treasure",
            section = StoryStage.CH2_MIIHEN.label,
            storyStage = StoryStage.CH2_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_road",
            title = "Go back to Mushroom Rock",
            location = "Mushroom Rock Road",
            detail = "Take 1,500 gil and a Mega-Potion from the alcove past the Save Sphere. League troops keep the fiends off you this time.",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_nooj",
            title = "Meet Nooj at the sealed cave",
            location = "Den of Woe entrance",
            detail = "Drop into the ravine again for two Turbo Ethers, a Phoenix Down and an Ether, then go to the north end. Nooj hands over Crimson Sphere 7.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_nooj_yevon",
            title = "Meet Nooj at the sealed cave",
            location = "Den of Woe entrance",
            detail = "Drop into the ravine again for two Turbo Ethers, a Phoenix Down and an Ether, then go to the north end.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_ochu",
            title = "Sneak past the Ochus",
            location = "Mushroom Rock Road",
            detail = "Walk, don't run, and they won't notice you. A Shining Bracer is on the upper level.",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_hq",
            title = "Talk to Elma and Lucil",
            location = "Youth League Headquarters",
            detail = "Ride up to headquarters. A Mythril Bangle is in the chest off to the right.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_hq_yevon",
            title = "Get past the Youth League",
            location = "Mushroom Rock Road",
            detail = "Elma stops you at the lift. Beat her for the Shining Mirror garment grid.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_crimson_7",
            title = "Watch Crimson Sphere 7",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_djose_chests",
            title = "Search Djose",
            location = "Djose Temple",
            detail = "Two Phoenix Downs outside, two Echo Screens inside the temple and three Potions on the Pilgrimage Road.",
            tag = "Treasure",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch2_mushroom_first_uniform",
            title = "Take the first uniform",
            location = "Djose Highroad",
            detail = "Walk along the Highroad after the scene with the goons. Watch the right side of the path for Floral Fallal, Yuna's special dressphere. Ormi and Logos then attack: steal an X-Potion from Ormi and a Mega-Potion from Logos.",
            tag = "Mission",
            section = StoryStage.CH2_MUSHROOM.label,
            storyStage = StoryStage.CH2_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch2_moonflow_tobli",
            title = "Help Tobli sell tickets",
            location = "Moonflow - South Bank",
            detail = "Save, then agree to help. You have ten tickets. All ten sell at these prices:",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH2_MOONFLOW.label,
            storyStage = StoryStage.CH2_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch2_moonflow_tickets_1500",
            title = "Sell at 1,500 gil",
            location = "Moonflow",
            detail = "Al Bhed woman near the start of the road.\nWoman in the red bandana near Tobli.\nWoman in yellow by the Save Sphere.\nMan on the stairs near the shoopuf.\nMan halfway along the trail to Guadosalam.",
            section = StoryStage.CH2_MOONFLOW.label,
            storyStage = StoryStage.CH2_MOONFLOW
        )
    )

    private fun part3(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_ch2_moonflow_tickets_2000",
            title = "Sell at 2,000 gil",
            location = "Moonflow",
            detail = "Man beside the child near the stairs.\nChild by the shoopuf on the other bank.\nWoman at the top of the ramp.\nWoman across from the bench.\nMan next to the older woman outside Guadosalam.",
            section = StoryStage.CH2_MOONFLOW.label,
            storyStage = StoryStage.CH2_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch2_moonflow_payout",
            title = "Collect from Tobli",
            location = "Moonflow - South Bank",
            detail = "You make 12,500 gil, plus a Muscle Belt and the Seething Cauldron garment grid. If you end up losing money the Moonflow loses its Chapter 5 episode, so reload.",
            caution = Caution.Missable,
            section = StoryStage.CH2_MOONFLOW.label,
            storyStage = StoryStage.CH2_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch2_guadosalam_chateau",
            title = "Get turned away",
            location = "Chateau Leblanc",
            detail = "Walk up to the Chateau door before you have all three uniforms.",
            caution = Caution.Missable,
            section = StoryStage.CH2_GUADOSALAM.label,
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch2_guadosalam_data",
            title = "Trade data for a big profit",
            location = "Guadosalam - Inn",
            detail = "Save first. Ask the man behind the inn counter for data and pay 10,000 gil. His hints tell you who will buy it, for between 25,000 and 100,000 gil. The best buyer is the man who sold it to you: \"the last person you'd expect\". Reload until you get him.",
            tag = "Optional",
            section = StoryStage.CH2_GUADOSALAM.label,
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch2_guadosalam_data_hints",
            title = "Who buys the data",
            location = "Guadosalam",
            detail = "100,000: the broker himself (\"the closest person you can find\").\n80,000: the shopkeeper (\"a place you wouldn't expect\").\n70,000: the woman on the upper level by Tobli Productions (\"often talks with the Hypello\").\n60,000: the man on the way to the Thunder Plains (\"by the entrance to town\").\nThe rest pay 25,000 to 50,000.",
            tag = "Optional",
            section = StoryStage.CH2_GUADOSALAM.label,
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch2_guadosalam_debt",
            title = "Clear O'aka's debt",
            location = "Celsius - Cabin",
            detail = "Everything you spend in his shop comes off the 100,000 gil. Buy 99 Phoenix Downs, sell them to Barkeep and repeat. Do it before the end of this chapter. His prices then drop to about a tenth for good, and you earn the Millionaire trophy.",
            caution = Caution.Missable,
            section = StoryStage.CH2_GUADOSALAM.label,
            storyStage = StoryStage.CH2_GUADOSALAM
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_cid",
            title = "Find Cid sulking",
            location = "Thunder Plains",
            detail = "A short walk east of the Save Sphere, marked on the minimap. He's only here if you told him \"You bet I do!\" in Zanarkand. Otherwise look for him in Chapter 3.",
            caution = Caution.Missable,
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_towers",
            title = "Calibrate the towers",
            location = "Thunder Plains",
            detail = "The Al Bhed man at the first tower explains the games. Try all ten and get at least five perfect, then talk to the technician in the travel agency for the Samurai's Honor garment grid. Better scores also improve the Chapter 5 chests here.",
            caution = Caution.Missable,
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_chests",
            title = "Search the plains",
            location = "Thunder Plains",
            detail = "South: four Echo Screens, three Potions and a Pearl Necklace.\nNorth: two Silence Grenades, two Ethers and two Phoenix Downs.",
            tag = "Treasure",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_hypello",
            title = "Talk to Tobli's Hypello",
            location = "Macalania Woods - South",
            detail = "He's waving on the ordinary path. He asks you to find the musicians.",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_troupe",
            title = "Bring the band back together",
            location = "Macalania Woods",
            detail = "Take the sparkling path to the north spring and talk to Bayra. Then follow it back towards the Save Sphere for Donga, and go to the southern spring for Pukutak. You get a Haste Bangle.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_bitter_farewell",
            title = "Go back to the Hypello",
            location = "Macalania Woods - South",
            detail = "He gives you the Bitter Farewell garment grid.",
            caution = Caution.Missable,
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_wood_chests",
            title = "Pick up the chests",
            location = "Macalania Woods",
            detail = "An Icy Gleam in the central woods, a Silver Bracer on the sparkling path and two Hi-Potions at Lake Macalania.",
            tag = "Treasure",
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_thunder_tromell",
            title = "Last chance for Full Throttle",
            location = "Macalania Woods - North Spring",
            detail = "If you missed Tromell in Chapter 1, talk to him here four times to get Paine's special dressphere.",
            caution = Caution.Missable,
            section = StoryStage.CH2_THUNDER.label,
            storyStage = StoryStage.CH2_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_no_digging",
            title = "Don't dig yet",
            location = "Bikanel Desert",
            detail = "Each machine part you dig up makes Experiment stronger, and you need to beat it once in Chapter 5 before it maxes out.",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_oasis",
            title = "Check the Oasis",
            location = "Bikanel Desert - Oasis",
            detail = "Talk to Nhadala. You get Machina Maw, Rikku's special dressphere, then fight Logos and two goons. That's the second uniform, plus the Hour of Need garment grid.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_clasko",
            title = "Follow Clasko",
            location = "Calm Lands",
            detail = "His scene plays when you land. Say yes to following him to the old Monster Arena. If he isn't aboard, he may still be waiting on the Mi'ihen Highroad.",
            caution = Caution.Missable,
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_clean_sweep",
            title = "Clean out the ruins",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Every fiend faces the one you should touch. The first is the Skink in the northeast corner. Check the upper floor too, up the dark path to the north. After five fights come three Blue Elementals.",
            tag = "Mission",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_alchemist",
            title = "Collect the rewards",
            location = "Calm Lands - Chocobo Ranch",
            detail = "You get the Alchemist dressphere and the Highroad Winds garment grid, and the Chocobo Ranch opens. An Alchemist who mixes a Potion with a Hi-Potion makes a Mega-Potion, a superb heal this early. Go back in and Clasko gives you greens for catching chocobos.",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_first_chocobo",
            title = "Catch a chocobo",
            location = "Calm Lands",
            detail = "Beat the other fiends first, then feed the chocobo Gysahl Greens. Have at least one before Chapter 3 ends, or you lose a Chapter 4 scene.",
            caution = Caution.Missable,
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_lian_ayde",
            title = "Meet Lian and Ayde",
            location = "Calm Lands",
            detail = "Two young Ronso near the middle of the plain. Their story runs into Chapter 5, so don't skip them.",
            caution = Caution.Missable,
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_bikanel_calm_chests",
            title = "Search the Calm Lands",
            location = "Calm Lands",
            detail = "Plain: two Ethers, two Chocobo Wings and two Phoenix Downs.\nBridge: two Phoenix Downs.\nGorge bottom: a Phoenix Down.",
            tag = "Treasure",
            section = StoryStage.CH2_BIKANEL.label,
            storyStage = StoryStage.CH2_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch2_gagazet_kimahri",
            title = "Advise Kimahri",
            location = "Mt. Gagazet",
            detail = "Talk to him twice. When he brings up the angry youth, say \"You have to figure this out on your own.\" This answer decides whether you get the Trainer dressphere in Chapter 3.",
            caution = Caution.Missable,
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch2_gagazet_ronso",
            title = "Win over the Ronso again",
            location = "Mt. Gagazet",
            detail = "Best answers:\nBurden on Elder's shoulders: \"He does seem very tired\"\nGarik avenge murdered Ronso: \"What if the Guado retaliate?\"\nAl Bhed, too, suffer: \"Maybe that Guado really are to blame.\"\nGuado must die: \"And what of the Guado?\"\nGarik will march: \"Please, try to think about it some more.\"\nElder is weakling: \"Then there won't be anyone left to fight.\"",
            caution = Caution.Missable,
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch2_gagazet_fayth_scar",
            title = "Teleport to the Fayth Scar",
            location = "Mt. Gagazet - Fayth Scar",
            detail = "For the Ronso who worries about sphere hunters, answer \"They should take better care of the mountain.\" Then teleport to the Mountain Trail and follow it up.",
            caution = Caution.Missable,
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch2_gagazet_climb",
            title = "Climb to the hot springs",
            location = "Mt. Gagazet",
            detail = "Chests on floating platforms drift off if you rush, so walk towards them slowly. One near the start holds an Elixir. Cross the cave on the floating pedestals. A Hi-Potion is down the north branch.",
            tag = "Mission",
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch2_gagazet_springs",
            title = "Take the third uniform",
            location = "Mt. Gagazet - Hot Springs",
            detail = "Past the cave, climb the wall above the Save Sphere. A platform to the left holds a White Cape. Climb the south wall and look through the gap to the southeast.",
            tag = "Mission",
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch2_gagazet_ormi",
            title = "Beat Ormi",
            location = "Mt. Gagazet",
            detail = "Two goons and a Viper Sniper come first, then Ormi alone. You get the Stonehewn garment grid, and the Bum Rush grid once you have all three uniforms.",
            caution = Caution.Missable,
            section = StoryStage.CH2_GAGAZET.label,
            storyStage = StoryStage.CH2_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch2_zanarkand_isaaru",
            title = "Talk to Isaaru",
            location = "Zanarkand Ruins",
            detail = "He's in the hallway of the dome, wondering what to do about the monkeys.",
            section = StoryStage.CH2_ZANARKAND.label,
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch2_zanarkand_monkeys",
            title = "Pair up the monkeys",
            location = "Zanarkand Ruins",
            detail = "Pick up the monkey with hearts over its head and carry it to its partner, in this order. The wrong partner can steal gil. You can do this in Chapter 2 or 3, and a Chapter 5 scene needs it. You get a Soul of Thamasa.\n1. Birch: the Beyond. Sequoia: the Chamber of the Fayth.\n2. Spring: the Great Hall. Autumn: the cloister.\n3. Dusky: the corridor. Dawne: the Beyond.\n4. Rosemary: the Great Hall. Thyme: the cloister.\n5. Terran: the cloister. Skye: the Beyond.\n6. Minni: the Great Hall. Maxx: the cloister.\n7. Summer: the Chamber of the Fayth. Winter: the corridor.\n8. Peke: the cloister. Valli: the Chamber of the Fayth.\n9. Canis: the Great Hall. Felina: the corridor.\n10. Arroh: the cloister. Quivrr: the corridor.\n11. Golde: the Chamber of the Fayth. Sylva: the corridor.\n12. Luna: the corridor. Sol: the Great Hall.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH2_ZANARKAND.label,
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch2_zanarkand_chests",
            title = "Search the dome",
            location = "Zanarkand Dome",
            detail = "Interior: a Dispel Tonic and two Phoenix Downs.\nCorridor: two Hi-Potions, two Grenades, two L-Bombs and a Remedy.\nCloister: a Lunar Curtain, a Mana Spring, 1,000 gil and a Light Curtain.\nGreat Hall: two Hi-Potions, two Phoenix Downs, two Elixirs, five Remedies and two Ethers.",
            tag = "Treasure",
            section = StoryStage.CH2_ZANARKAND.label,
            storyStage = StoryStage.CH2_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_chateau_ready",
            title = "Check before you go in",
            location = "Guadosalam",
            detail = "This starts the end of the chapter. Make sure O'aka's debt is cleared, you rested in the cabin and you met Lian and Ayde.",
            caution = Caution.Missable,
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_chateau_disguise",
            title = "Put on the uniforms",
            location = "Chateau Leblanc",
            detail = "Walk up to the door and choose to change. In the living room, talk to Ormi and Logos by the stairs.",
            tag = "Mission",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_chateau_massage",
            title = "Give Leblanc a massage",
            location = "Chateau Leblanc",
            detail = "You're looking for the pink heart. Green and yellow mean you're close, blue is wrong. Fail the first round on purpose by picking a blue spot, then win: the chest below becomes a unique Heady Perfume instead of a Gold Hairpin.",
            caution = Caution.Missable,
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_chateau_passage",
            title = "Find the hidden passage",
            location = "Chateau Leblanc",
            detail = "Back in the living room, check the wall at the far left. Beat Ormi's ambush, then take the accessory from the room past the Save Sphere.",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_chateau_crimson_10",
            title = "Find Crimson Sphere 10",
            location = "Chateau Leblanc",
            detail = "It's on the stand by the bed in the room at the end of the hall. Logos and Ormi attack once you've watched it.",
            caution = Caution.Missable,
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_chateau_overrides",
            title = "Open the last door",
            location = "Chateau Leblanc",
            detail = "Go up the ledge on the west side of the north hall. The pits beyond it hold overrides 2 and 3. Walk west until the spiked wall moves, then run back and drop to the lower level for override 1. The final switch is where the spikes started.",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_chateau_syndicate",
            title = "Beat the whole syndicate",
            location = "Chateau Leblanc",
            detail = "Leblanc, Logos and Ormi together, and still easy. Logos drops a Charm Bangle, which stops random battles. You get the Healing Light garment grid and the other half of the sphere.",
            tag = "Boss",
            section = StoryStage.CHATEAU.label,
            storyStage = StoryStage.CHATEAU
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_highbridge",
            title = "Storm the Highbridge",
            location = "Bevelle",
            detail = "Pick Bevelle on the map. Guards attack all the way up. A Gun Mage's Dismantler or Mech Destroyer makes quick work of the machina.",
            tag = "Mission",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_lift",
            title = "Reroute the lift",
            location = "New Yevon Headquarters",
            detail = "Stand on the platform in the east room to open a door on the other side. In the west room, climb up and drop in behind the wall, then use the pedestal nearest the camera. The main lift now goes down.",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_cloister",
            title = "Cross the cloister",
            location = "Bevelle Cloister",
            detail = "You can walk across this time. The exit is in the southeast.",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_cloister_chests",
            title = "Search the cloister",
            location = "Bevelle Cloister",
            detail = "Six Remedies, 3,000 gil, four Hi-Potions, eight Potions and four Phoenix Downs, most of them guarded by fiends. A Chocobo Feather is in the antechamber beyond, next to a shop and a Save Sphere.",
            tag = "Treasure",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_towers_on",
            title = "Light the six towers",
            location = "Bevelle Underground",
            detail = "Ride the chain down from the northeast of the platform and beat two YAC-13. Each tower you touch starts a fight with a YSLS-Zero. The last blue one brings a Precepts Guard and the last red one a Georapella.",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_towers_puzzle",
            title = "Solve the tower puzzle",
            location = "Bevelle Underground",
            detail = "Optional, for a Ribbon and the Treasure Hunter trophy. If you haven't touched the towers since the last fight, use them in this order:\nF, A, E moves platform 4\nD, E moves platform 5\nB, C, E moves platform 6\nExpect a fight at A and at C.",
            tag = "Optional",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_towers_theory",
            title = "If the puzzle goes wrong",
            location = "Bevelle Underground",
            detail = "F, D and B pick platforms 4, 5 and 6. A turns the picked one clockwise, C turns it counterclockwise and E flips it to the opposite side. You want platform 4 under tower D, 5 under E and 6 under F.",
            tag = "Optional",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_towers_chests",
            title = "Ride the chains for more",
            location = "Bevelle Underground",
            detail = "Behind tower B is 500 gil. Behind C and E are a Glass Buckle and a Pearl Necklace, each guarded by machina. Then go down to the third platform and carry on.",
            tag = "Treasure",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_labyrinth",
            title = "Enter the labyrinth",
            location = "Bevelle Underground",
            detail = "Four Ethers sit on the platforms above the start, and four Remedies are hidden on the left past the ramp. At the first fork go right and up the lift for the Downtrodder garment grid. Then go left and climb both lit pillars to raise a bridge.",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_gaol",
            title = "Climb the Gaol",
            location = "Bevelle Underground",
            detail = "Talk to Logos and Ormi, then use the switch near them to stop the machine with a piston level with you. From the top, keep turning it until you can reach a Bloodlust and a Wring. Five Phoenix Downs are on the far left of the floor.",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_dark_knight",
            title = "Fetch the Dark Knight dressphere",
            location = "Bevelle Underground - Labyrinth 2",
            detail = "The middle lift only works when one of the side lifts is upstairs, and which one decides where it takes you.\n1. Ride a side lift up and take the Hi-Potion.\n2. Drop back down over the south edge.\n3. Ride the middle lift and stand on the block.\n4. Do the same with the other side lift up.\n5. Upstairs, step on both raised switches and take the back lift.\n6. Cross the platforms on the left to the chest.",
            caution = Caution.Missable,
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_baralai",
            title = "Beat Baralai",
            location = "Bevelle Underground",
            detail = "3,380 HP. Save, and put the Ribbon on your healer. Steal a Charm Bangle first. Looming Glacier stops people and drains MP, so Dark Knights are better than mages here. After his HP has changed ten times, he uses Drill Shot on whoever made the tenth change, for 75% damage.",
            tag = "Boss",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_drill_shot",
            title = "Learn Drill Shot",
            location = "Bevelle Underground",
            detail = "Have a Gun Mage make that tenth change to learn the blue bullet. Healing him counts too. There's one more chance in the Den of Woe.",
            caution = Caution.Missable,
            tag = "Optional",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch2_bevelle_bahamut",
            title = "Beat Bahamut",
            location = "Bevelle Underground - Limbo",
            detail = "8,400 HP. Steal a Mute Shock. The pattern repeats: three normal attacks, Impulse twice, Countdown, then Mega Flare. Impulse can't kill, so use it as your warning and heal everyone to full before Mega Flare. This ends Chapter 2.",
            tag = "Boss",
            section = StoryStage.CH2_BEVELLE.label,
            storyStage = StoryStage.CH2_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_rest",
            title = "Rest and restock",
            location = "Celsius",
            detail = "Rest in the cabin for Chapter 3, then empty the engine room: four Hi-Potions, six Phoenix Downs, five Remedies and three Ethers.",
            caution = Caution.Missable,
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_plan",
            title = "What to do this chapter",
            location = "Celsius",
            detail = "Shinra is placing CommSpheres, and Chapter 4 only has them where you visited, so land everywhere at least once. Leave Djose's mission for last, because it ends the chapter.",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_watchers",
            title = "Kill Watchers first",
            location = "Celsius",
            detail = "Small flying machina called Watchers start joining battles. They record the abilities you use, and a boss later on locks those abilities out.",
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_gippal",
            title = "See Gippal first",
            location = "Djose Temple",
            detail = "Go before you finish both Besaid and Kilika. After that Djose becomes a hotspot and the scene is gone. Three Phoenix Downs are by the Save Sphere and three Hi-Potions on the Pilgrimage Road.",
            caution = Caution.Missable,
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_limbo",
            title = "Visit Bevelle twice",
            location = "Bevelle",
            detail = "Same deadline as Gippal. Walk up to New Yevon Headquarters for the first scene. You're sent back to the airship, so return and go all the way down to where you fought Bahamut for the second. Tell Pacce to go for it and you get the Blood of the Beast garment grid.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            section = StoryStage.CH3_DJOSE.label,
            storyStage = StoryStage.CH3_DJOSE,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "walk_ch3_besaid_village",
            title = "Go to the village",
            location = "Besaid Village",
            detail = "Talk to Lulu in the hut, then step outside for the scene in front of the temple. Go into the temple and talk to Beclem.",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID
        ),
        ReferenceItem(
            id = "walk_ch3_besaid_cloister",
            title = "Go down with Wakka",
            location = "Besaid Temple",
            detail = "The cloister holds two Mana Springs, a Favorite Outfit and a NulFrost Ring. Wakka is waiting outside the last chamber.",
            tag = "Mission",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID
        ),
        ReferenceItem(
            id = "walk_ch3_besaid_valefor",
            title = "Beat Valefor",
            location = "Besaid Temple",
            detail = "8,430 HP. It has no set pattern, and nearly everything it does is magic, so cast Shell. Magic Break helps too. Steal four Healing Springs.",
            tag = "Boss",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID
        )
    )

    private fun part4(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_ch3_besaid_chests",
            title = "Pick up the island's chests",
            location = "Besaid Island",
            detail = "Waterfall Way: a Moon Bracer.\nBeach: an X-Potion and 2,500 gil.\nCave: two Hi-Potions and three Ethers.",
            tag = "Treasure",
            section = StoryStage.CH3_BESAID.label,
            storyStage = StoryStage.CH3_BESAID
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_dona",
            title = "See Dona at home",
            location = "Kilika Port - North",
            detail = "Go into her hut for the scene. 2,000 gil is on the roof.",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_camera",
            title = "Look through the camera",
            location = "Kilika Port - North",
            detail = "Talk to the camera operator on the boat and say yes. You need this in Chapters 1, 3 and 5 for the Invincible accessory.",
            caution = Caution.Missable,
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_port_chests",
            title = "Search the port",
            location = "Kilika Port",
            detail = "South: an Ether, two Mana Tablets, three Antidotes, three Eye Drops and two Phoenix Downs.\nNorth: two Light Curtains, three Holy Waters, a Star Curtain and two Lunar Curtains.",
            tag = "Treasure",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_gate",
            title = "Slip through the gate",
            location = "Kilika Port - North",
            detail = "Switch the camera to the guard on the left and wait until he shouts for the gate to open. Switch to Dona, and run when the other guard is facing her. A Bushido Lore is in the chest across the bridge.",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_woods",
            title = "Find the hidden path",
            location = "Kilika Woods",
            detail = "Look at every blocked path first. Then go to the middle of the bottom left one for the treetop route.",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_squatter",
            title = "Catch the squatter monkeys",
            location = "Kilika Woods",
            detail = "There are 13. When you have them all, the woman in blue at the port gives you the Chaos Maelstrom garment grid.",
            tag = "Optional",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_temple",
            title = "Clear the temple",
            location = "Kilika Temple",
            detail = "Beat the soldiers on the steps, then save inside. The Daevas start by casting Haste on themselves, so hit them right away. Touch the flames on both sides of the second room to open the next one.",
            tag = "Mission",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_samurai",
            title = "Pick up the Samurai dressphere",
            location = "Kilika Temple",
            detail = "It's the orange glow by the gap in the floor, just past the two Daevas. If you walk by it, you can still get it in Chapter 5.",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_kilika_ifrit",
            title = "Beat Ifrit",
            location = "Kilika Temple",
            detail = "8,820 HP and weak to ice. Red Rings or the Heart of Flame garment grid blunt most of its attacks. Meteor Strike isn't fire and hits everyone for about 500. Steal a Fiery Gleam.",
            tag = "Boss",
            section = StoryStage.CH3_KILIKA.label,
            storyStage = StoryStage.CH3_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch3_luca_sphere_break",
            title = "Win the Sphere Break tournament",
            location = "Luca - Square",
            detail = "Win three games to reach the final. Save after the second one, because the third leads straight into the match with Shinra. Beat him for the Lady Luck dressphere.",
            section = StoryStage.CH3_LUCA.label,
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "walk_ch3_luca_sphere_break_grids",
            title = "Win two garment grids",
            location = "Luca - Square",
            detail = "Make a combo with a border coin marked Item or Rare Item. Doing it against Shinra wins Treasure Hunt, and against the woman with the dog it wins White Signet.",
            tag = "Optional",
            section = StoryStage.CH3_LUCA.label,
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "walk_ch3_luca_double_exp",
            title = "Start on Double EXP",
            location = "Luca",
            detail = "It's Lady Luck's best ability and pays off for the rest of the game. Have all three girls learn it.",
            section = StoryStage.CH3_LUCA.label,
            storyStage = StoryStage.CH3_LUCA
        ),
        ReferenceItem(
            id = "walk_ch3_miihen_prepare",
            title = "Save and stop random battles",
            location = "Luca",
            detail = "Put a Charm Bangle on someone. Land on the Highroad from the airship or walk in from Luca, not from Mushroom Rock, so the Chapter 4 mystery isn't affected.",
            section = StoryStage.CH3_MIIHEN.label,
            storyStage = StoryStage.CH3_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch3_miihen_machina",
            title = "Win Machina Mayhem",
            location = "Mi'ihen Highroad",
            detail = "Destroy at least 7 of the 13 groups before the Al Bhed do. They take one out every 40 seconds, and battles and menus stop the clock. Green squares on the minimap mark them.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH3_MIIHEN.label,
            storyStage = StoryStage.CH3_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch3_miihen_machina_hidden",
            title = "Find the awkward ones",
            location = "Mi'ihen Highroad",
            detail = "One is on the rock in the middle of the road just north of the agency. One is on top of a cliff on Newroad North, and Yuna jumps up when you get close. A little past it, drop off the right side to reach another.",
            section = StoryStage.CH3_MIIHEN.label,
            storyStage = StoryStage.CH3_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch3_miihen_reward",
            title = "Collect the reward",
            location = "Mi'ihen Highroad",
            detail = "You get 10,000 gil and the Undying Storm garment grid.",
            section = StoryStage.CH3_MIIHEN.label,
            storyStage = StoryStage.CH3_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch3_miihen_chests",
            title = "Search the Highroad",
            location = "Mi'ihen Highroad",
            detail = "South end: four Phoenix Downs, 2,000 gil and a Hypno Crown.\nOldroad South: two Hi-Potions.\nOldroad Central: four Holy Waters and six Hi-Potions.\nTravel agency: three Eye Drops.\nNewroad: four Softs, four Phoenix Downs, two S-Bombs, two Ethers, four Echo Screens and two Hi-Potions.",
            tag = "Treasure",
            section = StoryStage.CH3_MIIHEN.label,
            storyStage = StoryStage.CH3_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch3_various_mushroom",
            title = "Hear about Nooj",
            location = "Mushroom Rock Road",
            detail = "Land and walk towards headquarters until Lucil talks to you. There's 2,000 gil in the alcove past the Save Sphere.",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "walk_ch3_various_tobli",
            title = "Check on Tobli",
            location = "Moonflow - South Bank",
            detail = "Walk east from the Save Sphere and talk to him.",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "walk_ch3_various_leblanc",
            title = "Cheer up Leblanc",
            location = "Chateau Leblanc",
            detail = "Talk to Ormi and Logos, then to Leblanc upstairs, then to Ormi and Logos again.",
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "walk_ch3_various_spheres",
            title = "Watch the spheres in the hidden room",
            location = "Chateau Leblanc",
            detail = "Take the hidden passage to the second room. Watch Logos's and Ormi's spheres, then the Gaol Sphere on the stand by the bed.",
            caution = Caution.Missable,
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "walk_ch3_various_maechen",
            title = "Hear Maechen out",
            location = "Chateau Leblanc",
            detail = "He turns up while you watch the Gaol Sphere. Talk to him again, ask him to go on and let him finish. It's easy to walk past, and it counts towards the Good Listener trophy.",
            caution = Caution.Missable,
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "walk_ch3_various_crimson_4",
            title = "Take Crimson Sphere 4",
            location = "Chateau Leblanc",
            detail = "In the big room where you fought Leblanc, climb the crate on the left and follow the walkway to the chest. A Tetra Band is on the floor below. You need all ten Crimson Spheres for the Den of Woe.",
            caution = Caution.Missable,
            section = StoryStage.CH3_VARIOUS.label,
            storyStage = StoryStage.CH3_VARIOUS
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_lian_ayde",
            title = "Send Lian and Ayde home",
            location = "Thunder Plains",
            detail = "Find the two young Ronso and give them advice. It sets up scenes in Guadosalam and on Mt. Gagazet in Chapter 5.",
            caution = Caution.Missable,
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_cid",
            title = "Find Cid",
            location = "Thunder Plains",
            detail = "He's by the lake in the south, marked on the minimap. If you already talked to him here in Chapter 2, you can skip him. Otherwise this is your last chance for his scene.",
            caution = Caution.Missable,
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_chocobo",
            title = "Catch a chocobo if you haven't",
            location = "Thunder Plains",
            detail = "Chocobos turn up here, in Besaid, in Kilika Woods and in the Calm Lands. You need one before the chapter ends.",
            caution = Caution.Missable,
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_chests",
            title = "Search the plains",
            location = "Thunder Plains",
            detail = "South: five Echo Screens, two Hi-Potions and a Safety Bit.\nNorth: three Phoenix Downs, two Dark Grenades and three Ethers.",
            tag = "Treasure",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_agency",
            title = "Defend the travel agency",
            location = "Lake Macalania",
            detail = "Six battles in a row with no healing between them, so heal before the last fiend falls:\n1. Rhyos and Vertigo\n2. Three Barbutas\n3. Flan Blanco and Barbuta\nThen the same three again. You get the Berserker dressphere and the Pride of the Sword garment grid.",
            caution = Caution.Missable,
            tag = "Mission",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_oaka",
            title = "Step away from the agency",
            location = "Lake Macalania",
            detail = "Walk off a little way so O'aka runs out for his last scene.",
            caution = Caution.Missable,
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_howling_wind",
            title = "Get the Howling Wind grid",
            location = "Macalania Woods - Spring 2",
            detail = "If you found the musicians in Chapter 2, talk to all three at the southern spring, then look at the small Amorphous Gel there for the garment grid.",
            caution = Caution.Missable,
            tag = "Optional",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_wood_chests",
            title = "Pick up the chests",
            location = "Macalania Woods",
            detail = "A NulFrost Ring in the central woods, a Gold Bracer on the sparkling path and an X-Potion at Lake Macalania.",
            tag = "Treasure",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_thunder_crimson_4_watch",
            title = "Watch Crimson Sphere 4",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            section = StoryStage.CH3_THUNDER.label,
            storyStage = StoryStage.CH3_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch3_bikanel_benzo",
            title = "Take Benzo along",
            location = "Bikanel Desert - Camp",
            detail = "Talk to Nhadala, then ask the hover pilot for the Cactuar Nation. Still no digging.",
            section = StoryStage.CH3_BIKANEL.label,
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch3_bikanel_marnela",
            title = "Meet Marnela",
            location = "Cactuar Nation",
            detail = "Tell her it makes perfect sense to start The Cactuar Connection.",
            tag = "Mission",
            section = StoryStage.CH3_BIKANEL.label,
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch3_bikanel_cactuars",
            title = "Find the first six gatekeepers",
            location = "Around Spira",
            detail = "Four more only appear in Chapter 5.\nLobivia: at the Oasis.\nToumeya: on Besaid Beach.\nLobeira: in a chest in a room off the Chateau's hidden passage.\nAreq and Arroja: on a chocobo in the snow between the Calm Lands and Mt. Gagazet.\nIslaya: on the Thunder Plains, by the cactuar stone east of the shelter. Come in from Macalania Woods.",
            section = StoryStage.CH3_BIKANEL.label,
            storyStage = StoryStage.CH3_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch3_bevelle_descend",
            title = "Go back underground",
            location = "Bevelle Underground",
            detail = "Open once Besaid and Kilika are done, and gone when you start Djose. The tower puzzle stays solved. At the three lifts, raise one side lift, stand on both switches upstairs and take the back lift.",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_bevelle_chests",
            title = "Search on the way down",
            location = "Bevelle Underground",
            detail = "Cloister: four Remedies, an Oath Veil, 5,000 gil, five Hi-Potions, nine Potions and five Phoenix Downs.\nAntechamber: two Chocobo Feathers.\nLabyrinth: five Ethers and five Remedies.\nGaol: six Phoenix Downs.\nPast the lifts: a Remedy.",
            tag = "Treasure",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_bevelle_three_men",
            title = "Find the three men",
            location = "Bevelle Underground - Limbo",
            detail = "A long scene plays at the bottom. Before it, put a Gun Mage on someone's grid.",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_bevelle_malboro",
            title = "Beat the Malboro",
            location = "Bevelle Underground - Limbo",
            detail = "It drops in after the scene. A Gun Mage who gets hit by Bad Breath learns it.",
            tag = "Boss",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_bevelle_crimson_1",
            title = "Pick up Crimson Sphere 1",
            location = "Bevelle Underground - Limbo",
            detail = "It's on the floor after the fight and very easy to miss. Without it the Den of Woe stays shut for good.",
            caution = Caution.Missable,
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_bevelle_crimson_1_watch",
            title = "Watch Crimson Sphere 1",
            location = "Celsius - Bridge",
            detail = "Ask Shinra for the Treasure Spheres menu.",
            section = StoryStage.CH3_BEVELLE.label,
            storyStage = StoryStage.CH3_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch3_calm_gorge",
            title = "Go down to the gorge",
            location = "Calm Lands - Gorge Bottom",
            detail = "Pick the mission about fiends in the cave. Open the chest at the far end for two Mega Phoenixes, then talk to the group and agree to help.",
            tag = "Mission",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_tourists",
            title = "Rescue the tourists in one trip",
            location = "Cavern of the Stolen Fayth",
            detail = "Each one is fussy about the group, but this order works for all of them:\n1. Man in brown lying behind a rock in the first big room.\n2. Woman in purple in the alcove by the T junction.\n3. Man hidden in the cave off to the left.\n4. Woman in brown and gold, east of the four-way junction.\n5. Man running in circles, east of the entrance.\n6. Man with no shirt in the big room by the entrance.\n7. Two people lying near the chest to the northwest.\n8. Two children in the last cave by the teleporter.\n9. Woman with two children by the chest to the east.",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_cores",
            title = "Collect the energy cores",
            location = "Cavern of the Stolen Fayth",
            detail = "At the entrance they hand over six cores and the Besaid Key. The man outside has a seventh. Now the teleporter at the back can reach two hidden rooms, each with one more tourist. The one on the right gives you the eighth core.",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_cave_chests",
            title = "Open the cave's chests",
            location = "Cavern of the Stolen Fayth",
            detail = "A White Ring and a Blue Ring on the main paths, a Lightning Gleam in the right hidden room and a Wall Ring in the left one.",
            tag = "Treasure",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_yojimbo",
            title = "Beat Yojimbo",
            location = "Cavern of the Stolen Fayth",
            detail = "22,000 HP and immune to nearly everything. Zanmato drops everyone to 1 HP and 1 MP, so keep an Alchemist's Mega-Potion ready for the turn after it. Star Pendants stop the poison from Kozuka. Steal a Power Wrist. Rescuing everyone earns the Tetra Master garment grid.",
            tag = "Boss",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_fayth_chamber",
            title = "Go back for the chest",
            location = "Chamber of the Fayth",
            detail = "The game lifts you out before you can open it. Fly back down and teleport in for a Star Bracer.",
            tag = "Treasure",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_calm_chests",
            title = "Search the Calm Lands",
            location = "Calm Lands",
            detail = "Bridge: two Hi-Potions.\nPlain: three Ethers, a Mega Phoenix and Sprint Shoes.",
            tag = "Treasure",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_ranch",
            title = "Visit the ranch",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Pick up greens from Clasko, then follow Shinra to the upper floor and watch him place the CommSphere. Do the same outside the travel agency in the middle of the plain.",
            caution = Caution.Missable,
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_points",
            title = "Check your campaign points",
            location = "Calm Lands",
            detail = "You want more than 400 Publicity points before you land here in Chapter 5, which takes 81 best answers. If you're short, make another round of the towns now with the Campaign Replies list.",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_calm_search_sphere",
            title = "Use the Besaid Key",
            location = "Besaid Island",
            detail = "It opens a chest with the Search Sphere, which finds four hidden spheres on the island. They unlock the second door in Wakka's cave, and a Raging Giant garment grid.",
            tag = "Optional",
            section = StoryStage.CH3_CALM.label,
            storyStage = StoryStage.CH3_CALM
        ),
        ReferenceItem(
            id = "walk_ch3_gagazet_kimahri",
            title = "Get the Trainer dressphere",
            location = "Mt. Gagazet",
            detail = "Talk to Kimahri. He only hands it over if you gave the right answer in Chapter 2. The teleporters are off, so you have to climb.",
            caution = Caution.Missable,
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch3_gagazet_climb",
            title = "Climb the mountain",
            location = "Mt. Gagazet",
            detail = "Switch each teleporter back on as you pass it. When you reach the cliffs you scaled last time, run straight past. A good stretch for Double EXP. Have a Dark Knight learn Confuse on the way if you want Mighty Guard.",
            tag = "Mission",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch3_gagazet_garik",
            title = "Beat Garik",
            location = "Mt. Gagazet",
            detail = "6,880 HP. If you won over the Ronso he brings one helper, otherwise two and nastier attacks. Steal an Icy Gleam from him and a Mythril Bangle from the youth. You get the Wishbringer garment grid.",
            tag = "Boss",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch3_gagazet_mighty_guard",
            title = "Learn Mighty Guard",
            location = "Mt. Gagazet",
            detail = "Have a Dark Knight confuse Garik, then wait for him to cast it on your Gun Mage. It can take a while.",
            caution = Caution.Missable,
            tag = "Optional",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch3_gagazet_isaaru",
            title = "Talk to Isaaru again",
            location = "Zanarkand Dome",
            detail = "He's inside the dome. If the monkeys aren't paired up yet, this is your last chance.",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch3_gagazet_chests",
            title = "Search the dome",
            location = "Zanarkand Dome",
            detail = "Interior: two Dispel Tonics and three Phoenix Downs.\nCorridor: three Hi-Potions, two S-Bombs, a Stamina Spring and two Remedies.\nCloister: two Lunar Curtains, two Mana Springs, 2,000 gil and two Light Curtains.\nGreat Hall: three Hi-Potions, three Phoenix Downs, a Mythril Bangle, seven Remedies and three Ethers.",
            tag = "Treasure",
            section = StoryStage.CH3_GAGAZET.label,
            storyStage = StoryStage.CH3_GAGAZET
        ),
        ReferenceItem(
            id = "walk_ch3_djose_farplane_ready",
            title = "Check before you land",
            location = "Celsius",
            detail = "This ends the chapter. By now you should have:\nRested in the cabin.\nLooked through the camera in Kilika.\nCaught a chocobo.\nPaired up the monkeys.\nCrimson Spheres 1 and 4.\nVisited every location once.",
            caution = Caution.Missable,
            section = StoryStage.CH3_DJOSE_FARPLANE.label,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_farplane_temple",
            title = "Clear Djose Temple",
            location = "Djose Temple",
            detail = "Jump the gap in the back room for a Stamina Spring, then ride the lift up. A Wristband is in the next room. Push the pedestals into the wall until the stairs open. Which one does it is random.",
            tag = "Mission",
            section = StoryStage.CH3_DJOSE_FARPLANE.label,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        )
    )

    private fun part5(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_ch3_djose_farplane_ixion",
            title = "Beat Ixion",
            location = "Djose Temple",
            detail = "12,380 HP, weak to water and healed by lightning. After it recharges it uses Thor's Hammer for about 700, so top everyone up. Break abilities work. Steal the Sprint Shoes. You get the Unwavering Guard garment grid.",
            tag = "Boss",
            section = StoryStage.CH3_DJOSE_FARPLANE.label,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "walk_ch3_djose_farplane_whistles",
            title = "Whistle four times",
            location = "Farplane",
            detail = "Once Yuna says she's all alone, keep pressing the button until you have heard four whistles and she's carried off. This ends Chapter 3 and gives you Crimson Spheres 2 and 3.",
            caution = Caution.Missable,
            section = StoryStage.CH3_DJOSE_FARPLANE.label,
            storyStage = StoryStage.CH3_DJOSE_FARPLANE
        ),
        ReferenceItem(
            id = "walk_ch4_celsius_deck",
            title = "Follow Paine to the deck",
            location = "Celsius - Deck",
            detail = "Rikku stops you on the way for a quick talk. Once you've spoken to Paine, you're free to look around.",
            section = StoryStage.CH4_CELSIUS.label,
            storyStage = StoryStage.CH4_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch4_celsius_rest",
            title = "Rest and restock",
            location = "Celsius",
            detail = "Rest in the cabin for the fourth and last time. The engine room has six Remedies, eight Hi-Potions, seven Phoenix Downs and three Turbo Ethers.",
            caution = Caution.Missable,
            section = StoryStage.CH4_CELSIUS.label,
            storyStage = StoryStage.CH4_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch4_celsius_bridge",
            title = "Go back to the bridge",
            location = "Celsius - Bridge",
            detail = "You get an Al Bhed Primer, and Shinra tells you about the CommSpheres. Save in its own slot now, in case you miss a scene.",
            section = StoryStage.CH4_CELSIUS.label,
            storyStage = StoryStage.CH4_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch4_celsius_rules",
            title = "How the CommSpheres work",
            location = "Celsius - Bridge",
            detail = "Most of the world is closed, so you watch it through Shinra's CommSpheres instead. There are three waves. Open a place again and again to see its next scene, never leave a scene early, and look around when nothing seems to happen.",
            section = StoryStage.CH4_CELSIUS.label,
            storyStage = StoryStage.CH4_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch4_wave1_besaid",
            title = "Besaid: Wakka",
            location = "CommSphere",
            detail = "Turn to his hut and wait for him to come out.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1
        ),
        ReferenceItem(
            id = "walk_ch4_wave1_kilika",
            title = "Kilika Port: Dona",
            location = "CommSphere",
            detail = "She carries the sphere around the port. Watch the whole tour.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1
        ),
        ReferenceItem(
            id = "walk_ch4_wave1_mushroom",
            title = "Mushroom Rock: Yaibal",
            location = "CommSphere",
            detail = "Hear what he has to say about trouble in Bevelle.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch4_wave1_bevelle",
            title = "Bevelle: Maroda",
            location = "CommSphere",
            detail = "Turn towards the gate to find him.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1
        ),
        ReferenceItem(
            id = "walk_ch4_wave1_crimson",
            title = "Watch Crimson Spheres 2 and 3",
            location = "Celsius - Bridge",
            detail = "Both are in Shinra's Treasure Spheres menu.",
            section = StoryStage.CH4_WAVE1.label,
            storyStage = StoryStage.CH4_WAVE1
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_buddy",
            title = "Talk to Buddy",
            location = "Celsius - Bridge",
            detail = "The crew decides to put on a concert, and the second wave opens.",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_paine",
            title = "Talk to Paine",
            location = "Celsius - Bridge",
            detail = "Do it now. Her scene is gone once you meet Tobli at the Moonflow.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_besaid",
            title = "Besaid: Wakka and Beclem",
            location = "CommSphere",
            detail = "The order is children playing, a dog, Wakka, two rounds of blitzball practice, then Beclem telling off the team. Don't leave until Wakka walks away and Beclem has finished.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_kilika",
            title = "Kilika Temple: Barthello",
            location = "CommSphere",
            detail = "Zoom in on the entrance and wait until he breaks the sphere.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_luca",
            title = "Luca: Shelinda's interviews",
            location = "CommSphere",
            detail = "Watch all three. The last one, with the Al Bhed man, is the one that counts.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_djose",
            title = "Djose: the Al Bhed",
            location = "CommSphere",
            detail = "The first scene counts and comes with an Al Bhed Primer. Keep watching until the woman tells you a password, because she gives you another.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_guadosalam",
            title = "Guadosalam: Ormi",
            location = "CommSphere",
            detail = "Stay until he goes back inside.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_thunder",
            title = "Thunder Plains: the ChocoPorter",
            location = "CommSphere",
            detail = "Look right for the chocobo and wait for Shinra to explain his invention.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_macalania",
            title = "Macalania Woods: the musicians",
            location = "CommSphere",
            detail = "Wait for all three to fade away.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_agency",
            title = "Lake Macalania: O'aka",
            location = "CommSphere",
            detail = "Zoom in on the agency door and wait for him.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_bikanel",
            title = "Bikanel: Nhadala",
            location = "CommSphere",
            detail = "Turn left to find her.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_ranch",
            title = "Chocobo Ranch: Clasko",
            location = "CommSphere",
            detail = "Only counts if you caught a chocobo before the end of Chapter 3.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_gagazet",
            title = "Mt. Gagazet gate: Kimahri",
            location = "CommSphere",
            detail = "Stay until he walks over to the gate.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_kinderguardians",
            title = "Bevelle: the children",
            location = "CommSphere",
            detail = "Keep opening it until the children find the sphere and Shinra answers them.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_hot_springs",
            title = "Hot springs: all the visitors",
            location = "CommSphere",
            detail = "The longest one. Keep opening it until you have seen:\nTobli climbing out.\nBuddy's massage, by looking right.\nO'aka's sales pitch.\nIsaaru, Maroda and Pacce.\nLucil and Elma.\nMaechen and the monkey, by looking around.\nCid, Nhadala and Rin.\nDona swimming around the corner.\nWait for a long silence before you leave each one.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_rin_start",
            title = "Mi'ihen: help Rin",
            location = "CommSphere",
            detail = "Save first. Zoom in on the agency door and offer to help. You switch between cameras and call Rin over when you see something. These steps point to Rikku, which is worth a Ragnarok and keeps the Mascot dressphere possible.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_rin_1",
            title = "Rin's case, part 1",
            location = "CommSphere",
            detail = "Ruins (3): call him once the machina stops moving.\nNewroad (4): turn to the crowd and call him.",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_rin_2",
            title = "Rin's case, part 2",
            location = "CommSphere",
            detail = "Hover crash (5): call him when machina surround the wreck.\nShinra's sphere (7): call him. If he finds something, go straight to part 3.\nAgency, front (1): call him as a Chocobo Eater runs past.\nAgency, back (2): call him when a woman in green is looking at the computer.\nNewroad (4): look right and call him while a Chocobo Eater chases the hover.",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_wave2_rin_3",
            title = "Rin's case, part 3",
            location = "CommSphere",
            detail = "Agency, front (1): turn left to find Rin and call him.\nAgency, back (2): look up at the man on the roof and call.\nRin says he'll take it from there, and you're back on the airship. You hear the result in Chapter 5.",
            section = StoryStage.CH4_WAVE2.label,
            storyStage = StoryStage.CH4_WAVE2
        ),
        ReferenceItem(
            id = "walk_ch4_moonflow_finish_wave",
            title = "Finish wave 2 first",
            location = "Celsius - Bridge",
            detail = "These scenes go once you leave for the Moonflow. Then talk to Buddy to go there. Charm Bangles save a lot of time on this walk.",
            caution = Caution.Missable,
            section = StoryStage.CH4_MOONFLOW.label,
            storyStage = StoryStage.CH4_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch4_moonflow_chase",
            title = "Chase Tobli",
            location = "Moonflow - South Bank Road",
            detail = "Follow the road to the bench by the Save Sphere, back to where you landed, then to the Save Sphere again. The debt collectors drop out along the way.",
            tag = "Mission",
            section = StoryStage.CH4_MOONFLOW.label,
            storyStage = StoryStage.CH4_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch4_moonflow_publicity",
            title = "Catch up on Publicity",
            location = "Moonflow",
            detail = "This is the only place you can campaign in this chapter. If you're under 400 points, five people from the Campaign Replies list are along the way.",
            tag = "Optional",
            section = StoryStage.CH4_MOONFLOW.label,
            storyStage = StoryStage.CH4_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch4_moonflow_shoopuf",
            title = "Cross the river",
            location = "Moonflow - North Bank",
            detail = "Go left of the Save Sphere, then ask the Hypello for the shoopuf. Follow Tobli west to Guadosalam. You get the Black Tabard garment grid.",
            section = StoryStage.CH4_MOONFLOW.label,
            storyStage = StoryStage.CH4_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_rehearsal",
            title = "Rehearse with Rikku",
            location = "Celsius - Cabin",
            detail = "Press each button shown under Rikku as fast as you can. Timing doesn't matter. 150 points or more gets you a Shmooth Shailing.",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_beclem",
            title = "Besaid: Beclem is leaving",
            location = "CommSphere",
            detail = "The most important scene of the chapter. Zoom in on him and stay until he walks off. Without it, Besaid has no Episode Complete and you can't get the Mascot dressphere.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_lulu",
            title = "Besaid: Lulu and Wakka",
            location = "CommSphere",
            detail = "Turn right to their hut.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_dona",
            title = "Kilika Port: Dona",
            location = "CommSphere",
            detail = "Zoom in on her for the apology. Keep opening the sphere until she ties it to a balloon.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_barthello",
            title = "Kilika Temple: Barthello",
            location = "CommSphere",
            detail = "Zoom in on him and his balloons.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_mushroom",
            title = "Mushroom Rock: Lucil and Yaibal",
            location = "CommSphere",
            detail = "Lucil comes first. Come back until Yuna invites Yaibal to the concert.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_elma",
            title = "Moonflow: Elma",
            location = "CommSphere",
            detail = "Turn left. She's arguing about her chocobo.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_ormi",
            title = "Guadosalam: Ormi",
            location = "CommSphere",
            detail = "Let him finish talking about his past.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_oaka",
            title = "Lake Macalania: O'aka",
            location = "CommSphere",
            detail = "Stay until he runs back inside.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_isaaru",
            title = "Zanarkand: Isaaru",
            location = "CommSphere",
            detail = "Talk to him about the concert, then keep opening the sphere and look left until you find him lying on the ground.",
            caution = Caution.Missable,
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_wave3_check",
            title = "Check your progress",
            location = "Celsius",
            detail = "On the Youth League path your save should show 71%. If it's lower, open the other spheres again before you move on.",
            section = StoryStage.CH4_WAVE3.label,
            storyStage = StoryStage.CH4_WAVE3
        ),
        ReferenceItem(
            id = "walk_ch4_concert_land",
            title = "Land at the Thunder Plains",
            location = "Thunder Plains",
            detail = "Talk to Buddy to go. A Hypello tells you that fiends are attacking the crowd.",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_plains_chests",
            title = "Search the plains",
            location = "Thunder Plains",
            detail = "South: six Echo Screens, an X-Potion and a Glass Buckle.\nNorth: four Phoenix Downs, two Petrify Grenades and a Turbo Ether.",
            tag = "Treasure",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_haunt",
            title = "Clear the Fiend Haunt",
            location = "Thunder Plains - Fiend Haunt",
            detail = "The cave is on the east side of the southern plains. Start by going west. The boss is at the north end, and some paths only go one way.",
            tag = "Mission",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_haunt_chests",
            title = "Open the cave's chests",
            location = "Thunder Plains - Fiend Haunt",
            detail = "A Haste Bangle, a Black Ring, an Elixir, an X-Potion and two Phoenix Downs. You can still get them on your way out.",
            tag = "Treasure",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_zalamander",
            title = "Beat Zalamander",
            location = "Thunder Plains - Fiend Haunt",
            detail = "12,850 HP. Weak to ice but immune to spells, so use a Warrior's Ice Brand, an Icy Gleam or Arctic Winds. Two normal attacks, Flame Breath, two more, Tail Smash, and around again. Steal a Sublimator. You earn the Dousing the Fire trophy.",
            tag = "Boss",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_concert",
            title = "Start the show",
            location = "Celsius - Bridge",
            detail = "Talk to Buddy or Brother, then to Rikku by the CommSpheres. When you're ready, tell Tobli to go on with the show.",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_leblanc",
            title = "Go to the engine room first",
            location = "Celsius - Engine Room",
            detail = "Don't talk to Shinra yet, because that ends the chapter. Take the lift down and talk to Leblanc for Crimson Sphere 5. Without it the Den of Woe can't be opened. She also leaves Leblanc's Sphere behind.",
            caution = Caution.Missable,
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch4_concert_shinra",
            title = "Talk to Shinra",
            location = "Celsius - Bridge",
            detail = "The crew sets a course for the Farplane, and Chapter 4 ends.",
            section = StoryStage.CH4_CONCERT.label,
            storyStage = StoryStage.CH4_CONCERT
        ),
        ReferenceItem(
            id = "walk_ch5_celsius_crimson_5",
            title = "Watch Crimson Sphere 5",
            location = "Celsius - Bridge",
            detail = "After the opening scenes, ask Shinra for the Treasure Spheres menu.",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch5_celsius_bar",
            title = "Rest, then listen in",
            location = "Celsius - Cabin",
            detail = "Rest one more time. When Yuna wakes up, walk to the railing and listen to Brother and Barkeep. It only plays if you rested in all four chapters before this.",
            caution = Caution.Missable,
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch5_celsius_engine",
            title = "Hear how they found the airship",
            location = "Celsius - Engine Room",
            detail = "Walk right up to the engine on the back wall, then slowly back towards the stairs. Buddy tells the story in three parts.",
            caution = Caution.Missable,
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch5_celsius_restock",
            title = "Restock",
            location = "Celsius - Engine Room",
            detail = "Four X-Potions, eight Phoenix Downs, seven Remedies and four Turbo Ethers.",
            tag = "Treasure",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch5_celsius_plan",
            title = "How this chapter works",
            location = "Celsius",
            detail = "All 15 locations have a story to finish. Each should end in Episode Complete. If one says Episode Concluded, you missed something earlier and won't get the Mascot dressphere. Go to Zanarkand first, and never leave it for last.",
            section = StoryStage.CH5_CELSIUS.label,
            storyStage = StoryStage.CH5_CELSIUS
        ),
        ReferenceItem(
            id = "walk_ch5_zanarkand_arrive",
            title = "Land in Zanarkand",
            location = "Zanarkand Ruins",
            detail = "The episode finishes by itself if you paired up the monkeys. It leaves you on the ground instead of taking you back to the airship.",
            section = StoryStage.CH5_ZANARKAND.label,
            storyStage = StoryStage.CH5_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch5_zanarkand_maechen",
            title = "Say goodbye to Maechen",
            location = "Zanarkand Ruins",
            detail = "He's to the left. Talk to him before you use the Save Sphere, and say yes to hearing more. He's gone for good once you leave. If you heard him out in Chapters 1 and 3, you earn the Good Listener trophy.",
            caution = Caution.Missable,
            section = StoryStage.CH5_ZANARKAND.label,
            storyStage = StoryStage.CH5_ZANARKAND
        )
    )

    private fun part6(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_ch5_zanarkand_chests",
            title = "Search the dome",
            location = "Zanarkand Dome",
            detail = "Three Dispel Tonics and four Phoenix Downs. The way further in is closed.",
            tag = "Treasure",
            section = StoryStage.CH5_ZANARKAND.label,
            storyStage = StoryStage.CH5_ZANARKAND
        ),
        ReferenceItem(
            id = "walk_ch5_besaid_village",
            title = "Follow Wakka",
            location = "Besaid Village",
            detail = "Go with him to the temple. There's a Black Lore in a chest in the village.",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "walk_ch5_besaid_twilight_rain",
            title = "Take the Twilight Rain",
            location = "Besaid Island - Waterfall Way",
            detail = "It's in the chest you drop down to from the waterfall path, and it powers up Yuna's Floral Fallal.",
            tag = "Treasure",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "walk_ch5_besaid_beclem",
            title = "See Beclem off",
            location = "Besaid Island - Beach",
            detail = "Talk to him on the beach. He leaves you the War Buddy Sphere.",
            caution = Caution.Missable,
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "walk_ch5_besaid_promontory",
            title = "Find Wakka on the hill",
            location = "Besaid Island - Promontory",
            detail = "Go back along Waterfall Way and watch the sphere with him.",
            caution = Caution.Missable,
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "walk_ch5_besaid_naming",
            title = "Stay until nightfall",
            location = "Besaid Village",
            detail = "Walk into the village for the naming scene, and the episode is complete.",
            caution = Caution.Missable,
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "walk_ch5_besaid_chests",
            title = "Pick up the island's chests",
            location = "Besaid Island",
            detail = "Beach: two X-Potions and 3,500 gil.\nCave: a Mega-Potion and four Ethers.\nTemple cloister: three Mana Springs, two Mega Phoenixes and three Stamina Springs.",
            tag = "Treasure",
            section = StoryStage.CH5_BESAID.label,
            storyStage = StoryStage.CH5_BESAID
        ),
        ReferenceItem(
            id = "walk_ch5_kilika_gate",
            title = "Help Dona at the gate",
            location = "Kilika Port - North",
            detail = "Walk to the north end of the port for the scene, then carry on through the woods to the temple. Her scene with Barthello completes the episode, and you get the Tricks of the Trade garment grid.",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch5_kilika_camera",
            title = "Take the boat ride",
            location = "Kilika Port - North",
            detail = "Go back down and talk to the camera operator a third time. If you looked in Chapters 1 and 3, he gets you a ride to the new base, where the chest by the dock holds an Invincible. The child on the ramp gives you Sphere Break coins.",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch5_kilika_port_chests",
            title = "Search the port",
            location = "Kilika Port",
            detail = "South: an Ether, two Mana Tablets, two Remedies and three Phoenix Downs.\nNorth: three Light Curtains, a Dispel Tonic, three Star Curtains and three Lunar Curtains.\nRoof of Dona's hut: 3,000 gil.",
            tag = "Treasure",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch5_kilika_woods",
            title = "Climb for an Arcane Lore",
            location = "Kilika Woods",
            detail = "It's up the same leaning tree in the east as in Chapter 1.",
            tag = "Treasure",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch5_kilika_temple_chests",
            title = "Search the temple",
            location = "Kilika Temple",
            detail = "Grounds: an X-Potion, a Mega-Potion and an Ether.\nMonks' chambers: a Megalixir.\nNuns' chambers: a Wall Ring and a Regen Bangle.\nCloister: a Cat's Bell, a Wizard Bracelet, two Ethers and two Turbo Ethers.\nThe Samurai dressphere is in a chest here too if you missed it.",
            tag = "Treasure",
            section = StoryStage.CH5_KILIKA.label,
            storyStage = StoryStage.CH5_KILIKA
        ),
        ReferenceItem(
            id = "walk_ch5_luca_arrive",
            title = "Walk into town",
            location = "Luca - Square",
            detail = "Shelinda announces the blitzball season.",
            section = StoryStage.CH5_LUCA.label,
            storyStage = StoryStage.CH5_LUCA
        ),
        ReferenceItem(
            id = "walk_ch5_luca_moogle",
            title = "Follow the Moogle",
            location = "Luca",
            detail = "Climb the stairs towards the Highroad to the balcony, then follow it to the square, the bridge, the stadium and the docks. That completes the episode.",
            tag = "Mission",
            section = StoryStage.CH5_LUCA.label,
            storyStage = StoryStage.CH5_LUCA
        ),
        ReferenceItem(
            id = "walk_ch5_luca_blitzball",
            title = "Win a blitzball match",
            location = "Luca - Stadium",
            detail = "You manage the team, and the match plays itself. One win is enough for the Teamwork! trophy.",
            tag = "Optional",
            section = StoryStage.CH5_LUCA.label,
            storyStage = StoryStage.CH5_LUCA
        ),
        ReferenceItem(
            id = "walk_ch5_luca_lady_luck",
            title = "Last chance for Lady Luck",
            location = "Luca - Basement A",
            detail = "If you lost the Chapter 3 tournament, beat Shinra here for the dressphere.",
            tag = "Optional",
            section = StoryStage.CH5_LUCA.label,
            storyStage = StoryStage.CH5_LUCA
        ),
        ReferenceItem(
            id = "walk_ch5_miihen_rin",
            title = "Hear Rin's verdict",
            location = "Mi'ihen Highroad - Travel Agency",
            detail = "Meet him outside the agency. Any name but his own completes the episode, and naming Rikku gets you a Ragnarok.",
            section = StoryStage.CH5_MIIHEN.label,
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch5_miihen_victor_primoris",
            title = "Fetch the Victor Primoris",
            location = "Mi'ihen Highroad - Newroad",
            detail = "It powers up Paine's Full Throttle. Ride a chocobo to the ledge on the Newroad and keep pressing the button. The first jump goes up to five Phoenix Downs. Leave the area, come back and jump again in the same spot to drop down to it.",
            tag = "Treasure",
            section = StoryStage.CH5_MIIHEN.label,
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch5_miihen_colony",
            title = "Clear the Fiend Colony",
            location = "Mi'ihen Highroad",
            detail = "Opens once a Level 4 or 5 chocobo has been sent here from the ranch. Bring S, M and L-Bombs for the walls. King VERMIN! gives you the Font of Power garment grid.",
            tag = "Optional",
            section = StoryStage.CH5_MIIHEN.label,
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch5_miihen_chests",
            title = "Search the Highroad",
            location = "Mi'ihen Highroad",
            detail = "South end: five Phoenix Downs, a Black Belt and 3,000 gil.\nOldroad South: two Remedies.\nOldroad Central: three Hi-Potions, a Titanium Bangle and six Holy Waters.\nNewroad: two M-Bombs, five Softs, three Hi-Potions and five Echo Screens.",
            tag = "Treasure",
            section = StoryStage.CH5_MIIHEN.label,
            storyStage = StoryStage.CH5_MIIHEN
        ),
        ReferenceItem(
            id = "walk_ch5_moonflow_tobli",
            title = "Join Tobli on stage",
            location = "Moonflow - South Bank",
            detail = "Walk east, talk to him and agree to go on stage. Leave the show when you've seen enough, and the episode is complete.",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch5_moonflow_tromell",
            title = "Talk to Tromell",
            location = "Guadosalam",
            detail = "Walk up to the Chateau for the scene, then talk to him again to complete the episode.",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch5_moonflow_locked_room",
            title = "Open the locked room",
            location = "Guadosalam",
            detail = "Fly back down and step into the Chateau for a short scene. Then talk to Tromell by the locked door on the left.",
            caution = Caution.Missable,
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch5_moonflow_guado_woman",
            title = "Talk to the woman inside",
            location = "Guadosalam",
            detail = "She has a line about Lian and Ayde if you gave them advice in Chapter 3. You get the Tempered Will garment grid.",
            caution = Caution.Missable,
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch5_moonflow_baralai_sphere",
            title = "Take Baralai's Sphere",
            location = "Guadosalam",
            detail = "It's in one of the two chests in the room. The other holds a Tetra Bracelet. Watch the sphere on the airship: Shinra's menu calls it Yevon's Secret.",
            section = StoryStage.CH5_MOONFLOW.label,
            storyStage = StoryStage.CH5_MOONFLOW
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_towers",
            title = "Clear the towers",
            location = "Thunder Plains",
            detail = "Beat the Rhyos at each tower. They leave chests, and what's in them depends on how you calibrated that tower in Chapter 2.",
            tag = "Mission",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_chests",
            title = "Search the plains",
            location = "Thunder Plains",
            detail = "South: a Remedy, two X-Potions and an Ochre Ring.\nNorth: two Turbo Ethers and two Sleep Grenades.",
            tag = "Treasure",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_humbaba",
            title = "Beat Humbaba",
            location = "Thunder Plains",
            detail = "27,772 HP. NulShock Rings help against its lightning. Dispel its Mighty Guard, or use a Dark Knight's Darkness to go through it. Its last act is Meteor, so finish it with everyone healthy. You get the Valiant Lustre garment grid.",
            tag = "Boss",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_new_cave",
            title = "Go down the hole",
            location = "Thunder Plains - New Cave",
            detail = "Tell the Al Bhed man yes, then follow the arrow. The way goes south first and then back north. Take off anything that absorbs lightning before you get to Cid.",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_machina_panzer",
            title = "Beat Machina Panzer",
            location = "Thunder Plains - New Cave",
            detail = "30,500 HP, with three Watchers that lock the abilities they've recorded. Beat the Watchers with plain attacks, starting with Watcher-R so you can heal again. Sorcery Ray hits everyone for about 1,000 at half and a quarter HP, so cast Shell. Power Break works. Steal an Oath Veil.",
            tag = "Boss",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_new_cave_puzzle",
            title = "Solve the New Cave",
            location = "Thunder Plains - New Cave",
            detail = "Come back and talk to the technician in the north. The numbered walls hide the Salvation Promised garment grid, which makes later bosses much safer, and the Corpus Invictus for Full Throttle. The Side Quests list has the wall order.",
            tag = "Optional",
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_thunder_cid",
            title = "Talk to Cid on the airship",
            location = "Celsius",
            detail = "See him on the deck, then go to the bridge and talk to him and Brother.",
            caution = Caution.Missable,
            section = StoryStage.CH5_THUNDER.label,
            storyStage = StoryStage.CH5_THUNDER
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_north_spring",
            title = "Find the figure in the robe",
            location = "Macalania Woods - North Spring",
            detail = "On the left side of the spring. The sparkling path there has a Rune Bracer in its chest.",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_south_spring",
            title = "Go to the south spring",
            location = "Macalania Woods - Spring 2",
            detail = "Go back to the Save Sphere, right through two screens, then south. Step forward after the first scene to start the second. You get the Ray of Hope garment grid.",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_oaka",
            title = "Visit O'aka at the lake",
            location = "Lake Macalania",
            detail = "Fly back down and walk to the travel agency. The brothers only meet if you hid O'aka in Chapter 1 and cleared his debt in Chapter 2.",
            caution = Caution.Missable,
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_wood_chests",
            title = "Pick up the chests",
            location = "Macalania Woods",
            detail = "A Snow Ring in the central woods and an Elixir at Lake Macalania.",
            tag = "Treasure",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_garik",
            title = "See Garik leave",
            location = "Mt. Gagazet",
            detail = "Walk towards the mountain, then go back down and talk to Kimahri. Lian and Ayde come home here if you met them in both earlier chapters.",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_statue",
            title = "Follow them up the mountain",
            location = "Mt. Gagazet",
            detail = "Take the teleporter to the Mountain Trail or walk. The scenes on the trail and by the statue complete the episode, and you get the Sacred Beast garment grid.",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_macalania_lian_ayde",
            title = "Talk to Lian and Ayde",
            location = "Mt. Gagazet",
            detail = "Pick Mt. Gagazet again and climb the cliffs left of the Save Sphere to the statue. They give you the Conflagration garment grid.",
            tag = "Optional",
            section = StoryStage.CH5_MACALANIA.label,
            storyStage = StoryStage.CH5_MACALANIA
        ),
        ReferenceItem(
            id = "walk_ch5_calm_feud",
            title = "End the feud",
            location = "Calm Lands",
            detail = "Tobli steps in when you land, as long as you have more than 400 Publicity points. That completes the episode.",
            caution = Caution.Missable,
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_calm_marriage",
            title = "Finish the Marriage Campaign",
            location = "Calm Lands - Travel Agency",
            detail = "Open the chest on the hill behind the agency for 50,000 gil. When the father asks about it, tell him you saw it and he gives you a Sword Lore. Then talk to him again: 70 points gets you a Speed Bracer, less gets you an Elixir.",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_calm_aurora_rain",
            title = "Take the Aurora Rain",
            location = "Chamber of the Fayth",
            detail = "Go back to where you fought Yojimbo. This is the other upgrade for Floral Fallal.",
            tag = "Treasure",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_calm_chests",
            title = "Search the Calm Lands",
            location = "Calm Lands",
            detail = "Plain: a Turbo Ether, two Mega Phoenixes and a Cerulean Ring.\nBridge: an X-Potion.\nGorge bottom: two Mega Phoenixes.\nGorge cave: a NulFrost Ring, a NulTide Ring, an Electrocutioner and a Defense Bracer.",
            tag = "Treasure",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_calm_prizes",
            title = "Win at the attractions",
            location = "Calm Lands",
            detail = "The prize counter has one garment grid for 200,000 credits, if your company reached Publicity level 5: Disaster in Bloom with Open Air, Flash of Steel with Argent.",
            tag = "Optional",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_calm_chocobos",
            title = "Raise and send out chocobos",
            location = "Calm Lands - Chocobo Ranch",
            detail = "Send any one to Bikanel for the Central Expanse. It doesn't come back, so pick one you can spare. Send a Level 4 or 5 to the Mi'ihen Highroad for the Fiend Colony. For the Ruin Depths you need three returns at every level from 1 to 5, and four Level 5 runners at the ranch.",
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_calm_ruin_depths",
            title = "Rescue the Amazing Chocobo",
            location = "Calm Lands - Ruin Depths",
            detail = "Behind the ranch. Open the middle wall first, always from the south side. Anything Eater has 11,600 HP and starts killing with one hit from its sixth turn, so be quick. The chocobo is behind the fifth wall, and its scene is needed for 100%. Reaching it gets you the Higher Power garment grid. The chests hold a repair manual and the Machina Reactor for Machina Maw.",
            caution = Caution.Missable,
            section = StoryStage.CH5_CALM.label,
            storyStage = StoryStage.CH5_CALM
        ),
        ReferenceItem(
            id = "walk_ch5_djose_experiment",
            title = "Beat Experiment while it's weak",
            location = "Djose Temple",
            detail = "Take the chest outside, go in and accept the fight. It has 18,324 HP. You need one win before all three of its levels reach 5, or a line of Paine's is lost. If you only did the one dig in Chapter 1, this is easy.",
            caution = Caution.Missable,
            tag = "Boss",
            section = StoryStage.CH5_DJOSE.label,
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch5_djose_manual",
            title = "Get a repair manual",
            location = "Djose Temple",
            detail = "You need one for the rematch. Talk to the man sitting on the floor in the room left of the stairs. This finishes your business here until you've been digging in Bikanel.",
            section = StoryStage.CH5_DJOSE.label,
            storyStage = StoryStage.CH5_DJOSE
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_marnela",
            title = "Hear the bad news",
            location = "Cactuar Nation",
            detail = "Nhadala and Benzo meet you when you land. Marnela needs all ten gatekeepers to raise a barrier.",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_last_four",
            title = "Find the last gatekeepers",
            location = "Around Spira",
            detail = "Chiapa: Kilika Woods. Turn right after the bridge and climb the fallen tree.\nErio: Mt. Gagazet, down from the summit to the Prominence.\nBartschella: Dona's hut in Kilika, by the stairs.\nFrailea: at the end of Cactuar Hollow, at the north end of the Cactuar Nation.",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_hollow",
            title = "Clear Cactuar Hollow",
            location = "Cactuar Hollow",
            detail = "You have 60 seconds to run through the first tunnel before it fills with sand. If you run out of time you just start it again. Jumbo Cactuar has 22,222 HP and doesn't attack, so deal with the two Cactuars beside it. You get the Covenant of Growth garment grid. Leave the hollow for the scene.",
            tag = "Boss",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_angra_mainyu",
            title = "Beat Angra Mainyu",
            location = "Bikanel Desert",
            detail = "333,444 HP. The fight starts as soon as you pick Bikanel, so get ready on the airship. Two Dark Knights using Darkness hit the body and both arms, while a third heals in a Ribbon. Perdition's Flame can flatten everyone, so heal after every one. If you drain its MP it does little else but try to steal yours. Steal a Megalixir. You get the Mercurial Strike garment grid.",
            tag = "Boss",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_nation",
            title = "Go back to the Cactuar Nation",
            location = "Cactuar Nation",
            detail = "One more visit after the fight for a last scene.",
            caution = Caution.Missable,
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_dig",
            title = "Dig up machine parts",
            location = "Bikanel Desert - Central Expanse",
            detail = "Experiment needs 38 points in each of Attack, Defense and Special. A is worth 1 point, S is 3 and Z is 5. In the Central Expanse you ride a chocobo and don't get attacked.\nWest: mostly Attack.\nSouth: mostly Defense.\nEast, north and central: mostly Special.",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_desert_key",
            title = "Open the locked chest at the camp",
            location = "Bikanel Desert",
            detail = "Dig up the Desert Key in the Central Expanse and use it on the chest for the Horn of Plenty garment grid.",
            tag = "Optional",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bikanel_experiment_max",
            title = "Beat Experiment at level 5",
            location = "Djose Temple",
            detail = "Bring a Gun Mage to learn Annihilator, because there's no other chance. Lifeslicer kills outright, so keep Phoenix Downs ready or use the Salvation Promised garment grid for Auto-Life. This completes Djose and gives you Magical Dances, Vol. II.",
            caution = Caution.Missable,
            tag = "Boss",
            section = StoryStage.CH5_BIKANEL.label,
            storyStage = StoryStage.CH5_BIKANEL
        ),
        ReferenceItem(
            id = "walk_ch5_bevelle_maroda",
            title = "Meet Maroda",
            location = "Bevelle",
            detail = "Walk to the entrance. The episode completes and you get the Scourgebane garment grid.",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch5_bevelle_children",
            title = "Find the children",
            location = "New Yevon Headquarters",
            detail = "Fly back down and go through the door on the right. They've found the way into the Via Infinito. Save here.",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch5_bevelle_cloister_0",
            title = "Take Crimson Sphere 6",
            location = "Via Infinito",
            detail = "It's on the ground at the start. Watch it right away.",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch5_bevelle_via_rules",
            title = "How the Via Infinito works",
            location = "Via Infinito",
            detail = "Jump down the hole on each floor. Charm Bangles don't work. The teleporters heal you, take you out to save and bring you back to the same floor. You can walk around the Tonberries, although beating one sometimes opens a shortcut.",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE
        )
    )

    private fun part7(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "walk_ch5_bevelle_aranea",
            title = "Beat Aranea",
            location = "Via Infinito - Cloister 20",
            detail = "18,280 HP. Guard against Poison and Stop, and the rest is easy.",
            tag = "Boss",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch5_bevelle_crimson_8",
            title = "Take Crimson Sphere 8",
            location = "Via Infinito - Cloister 20",
            detail = "Turn around after the fight to find it. Watch it on the airship, then leave the lower floors for later.",
            section = StoryStage.CH5_BEVELLE.label,
            storyStage = StoryStage.CH5_BEVELLE
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_tournament",
            title = "Win the Youth League Tournament",
            location = "Mushroom Rock Road",
            detail = "Talk to Yaibal, then beat every challenger on the way up. Elma and Lucil come near the end.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            tag = "Mission",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_road_yevon",
            title = "Walk up the road",
            location = "Mushroom Rock Road",
            detail = "There's no tournament if you sided with New Yevon. Watch the scene when you land, then follow the road up to headquarters.",
            caution = Caution.PathOnly(StoryPath.NEW_YEVON),
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            path = StoryPath.NEW_YEVON
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_mascot",
            title = "Collect the Mascot dressphere",
            location = "Celsius - Bridge",
            detail = "With all 15 episodes complete, Buddy has a bonus for you: the strongest dressphere in the game. If nothing happens, another trip back to the airship from an event can still set it off.",
            caution = Caution.Missable,
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_booster",
            title = "Take the Machina Booster",
            location = "Mushroom Rock Road",
            detail = "Go back down. It's in the chest to the right of the lift and powers up Rikku's Machina Maw. 2,500 gil is in the alcove past the Save Sphere.",
            tag = "Treasure",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_hq",
            title = "Go inside headquarters",
            location = "Youth League Headquarters",
            detail = "Take the Crystal Bangle from the cliff on the right first. Inside, the door on the right leads to a balcony. Listen to Lucil and Yaibal for Nooj's Sphere.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_den",
            title = "Open the Den of Woe",
            location = "Den of Woe",
            detail = "Bring all ten Crimson Spheres to the north end of the ravine. Three Turbo Ethers and two Elixirs are on the way. If the door stays shut, check your key items to see which sphere is missing.",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_den_prepare",
            title = "Get ready for five fights",
            location = "Den of Woe",
            detail = "Yuna fights the first two alone, so give her a damage dressphere and a Thief on the same grid. All five bosses carry something worth stealing. Gun Mages can learn Drill Shot and Mortar here.",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_den_rikku_paine",
            title = "Beat Rikku and Paine",
            location = "Den of Woe",
            detail = "Rikku has 7,800 HP: steal a Bushido Lore. Paine has 9,200 HP and hits for about 600: steal a Sword Lore. Heal with X-Potions.",
            tag = "Boss",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_den_baralai",
            title = "Beat Baralai",
            location = "Den of Woe",
            detail = "12,220 HP. He fights as he did under Bevelle, so guard against Stop. After ten changes to his HP he uses Drill Shot on whoever made the last one. Steal a Nature's Lore.",
            tag = "Boss",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_den_gippal",
            title = "Beat Gippal",
            location = "Den of Woe",
            detail = "14,800 HP. Heal after every Bullseye, which takes over half of your HP. He only uses Mortar below a third of his HP. Steal a White Lore.",
            tag = "Boss",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_mushroom_den_nooj",
            title = "Beat Nooj",
            location = "Den of Woe",
            detail = "23,800 HP. Below 3,000 HP he uses Lightfall for 5,000 damage to everyone. Have Auto-Life ready from the Salvation Promised garment grid, keep a Dark Knight at full HP or finish him in one burst. Steal an Arcane Lore. You get the Supreme Light garment grid and Magical Dances, Vol. I.",
            tag = "Boss",
            section = StoryStage.CH5_MUSHROOM.label,
            storyStage = StoryStage.CH5_MUSHROOM
        ),
        ReferenceItem(
            id = "walk_ch5_road_deathseeker",
            title = "Watch Deathseeker",
            location = "Celsius - Bridge",
            detail = "Shinra's menu uses that name for Nooj's Sphere.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_ch5_road_jump",
            title = "Jump into the Farplane",
            location = "Celsius - Bridge",
            detail = "Talk to Brother and pick a hole. Bevelle and the Calm Lands gorge are the easy ways down. All five lead to the same bosses. Coming back later to do every route earns the Megiddo garment grid.",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_route_kilika",
            title = "Kilika route",
            location = "Road to the Farplane",
            detail = "Flames throw you back, so wait for them to die down before you cross.",
            tag = "Optional",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_route_besaid",
            title = "Besaid route",
            location = "Road to the Farplane",
            detail = "Some islands carry you back to an earlier spot. Riding them four times leads to two Mega-Potions.",
            tag = "Optional",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_route_djose",
            title = "Djose route",
            location = "Road to the Farplane",
            detail = "Push the left stone onto 3, the right one onto 1 and the middle one onto 2.",
            tag = "Optional",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_shiva",
            title = "Beat Shiva",
            location = "Road to the Farplane",
            detail = "14,800 HP, weak to fire and healed by ice. Heavenly Strike can stop people, so wear a Ribbon. Steal a Snow Ring.",
            tag = "Boss",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_magus",
            title = "Beat the Magus Sisters",
            location = "Road to the Farplane",
            detail = "Sandy has 10,330 HP, Mindy 9,788 and Cindy 12,240. Beat Cindy first, one sister at a time: Delta Attack and their full heal need all three. Sandy and Mindy dodge a lot, so use Darkness or a Lady Luck's dice. Steal a Potpourri, a Chaos Shock and a White Cape.",
            tag = "Boss",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_anima",
            title = "Beat Anima",
            location = "Road to the Farplane",
            detail = "36,000 HP. Pain silences, poisons and weakens its target, so have Remedies ready. Steal a Fury Shock. You get the Immortal Soul garment grid.",
            tag = "Boss",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_leblanc",
            title = "Talk to Leblanc",
            location = "Farplane Abyss",
            detail = "Don't take the portal yet. Use the Save Sphere to go back to the airship.",
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_last_talks",
            title = "Have the last talks",
            location = "Celsius",
            detail = "First ask Shinra about his Farplane data. Then go up to the deck twice, and the second time Buddy, Brother and Cid talk there. You get an Al Bhed Primer. Then see Cid in the cabin. Any answer works.",
            caution = Caution.Missable,
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_ch5_road_rikku",
            title = "Find Rikku on the deck",
            location = "Celsius - Deck",
            detail = "Needs a save that reads 95%. Open the map with Buddy, close it and come back to the bridge until Rikku isn't there. Then go up to the deck.",
            caution = Caution.Missable,
            section = StoryStage.CH5_ROAD.label,
            storyStage = StoryStage.CH5_ROAD
        ),
        ReferenceItem(
            id = "walk_end_game_check",
            title = "Check your percentage",
            location = "Celsius",
            detail = "Your save should read 95% now. The Via Infinito brings it to exactly 96.0%, and the ending adds the last 4%. If you're short, use the Story Completion list to find what you missed.",
            caution = Caution.PathOnly(StoryPath.YOUTH_LEAGUE),
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME,
            path = StoryPath.YOUTH_LEAGUE
        ),
        ReferenceItem(
            id = "walk_end_game_level_up",
            title = "Level up",
            location = "Around Spira",
            detail = "The bosses ahead are the hardest in the game. Double EXP, the Fiend Arena and the lower floors all help.",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_mascot_abilities",
            title = "Teach the Mascots Ribbon",
            location = "Celsius",
            detail = "It blocks every bad status without using an accessory slot. Each girl has to learn SOS Protect as a Warrior first.",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_black_elemental",
            title = "Beat Black Elemental",
            location = "Via Infinito - Cloister 40",
            detail = "9,999 HP, but physical attacks barely scratch it and it opens with Ultima. A Dark Knight's Charon can end it in one hit. The chest afterwards has five accessories, including Cat Nip.",
            tag = "Boss",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_concherer",
            title = "Beat Concherer",
            location = "Via Infinito - Cloister 60",
            detail = "343,280 HP. A single hit for 10,000 or more breaks its shell and drops its defense to nothing, so bring Break Damage Limit. Megaton Press always kills one person. The scene afterwards counts towards 100%.",
            tag = "Boss",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_chac",
            title = "Beat Chac",
            location = "Via Infinito - Cloister 80",
            detail = "437,850 HP. Its glare turns people to stone whatever you wear, and a stone character can be shattered. Three Gunners taking turns with Trigger Happy push its turn back so far that it hardly acts.",
            tag = "Boss",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_weapons",
            title = "Make Paragon Oversoul",
            location = "Via Infinito",
            detail = "Beat ten Ultima or Omega Weapons (floors 47 to 49 and 75 to 79), then escape from the next one that goes Oversoul. Paragon then hardly attacks until it's below 40% HP.",
            tag = "Optional",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_paragon",
            title = "Beat Paragon",
            location = "Via Infinito - Cloister 100",
            detail = "200,000 HP. It turns magic back on you, so stick to attacks. There's no break before Trema, so end the fight with everyone at full HP and with their buffs on.",
            tag = "Boss",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_trema",
            title = "Beat Trema",
            location = "Via Infinito - Cloister 100",
            detail = "999,999 HP and the hardest fight in the game. Expect Meteor at half and a quarter HP, and Ultima near the end. One person should do nothing but heal. Three Mascots or two Dark Knights and a healer work well. You get the Iron Duke and the Founder trophy.",
            tag = "Boss",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_end_game_trophies",
            title = "Finish anything else you want",
            location = "Around Spira",
            detail = "The Creature Creator, Shinra's bestiary, the Fiend Colony and Gunner's Gauntlet at 2,800 points are all optional. None of them count towards 100%.",
            tag = "Optional",
            section = StoryStage.END_GAME.label,
            storyStage = StoryStage.END_GAME
        ),
        ReferenceItem(
            id = "walk_heart_enter",
            title = "Go back down",
            location = "Farplane Abyss",
            detail = "Talk to Brother, save at the bottom and step into the orange portal. For the full ending your save should read exactly 96%.",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_piano_1",
            title = "Play the first piano",
            location = "Heart of the Farplane",
            detail = "Each piano opens a barrier. Step on the note pads first so the notes show on screen. Walking into a barrier starts a fight with an Azi Dahaka that you can't escape.\nSo Mi Re",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_piano_2",
            title = "Play the second piano",
            location = "Heart of the Farplane",
            detail = "Three pads this time. Wait for the electric walls to drop. A Megalixir is in the chest nearby.\nDo Ti La So",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_piano_3",
            title = "Play the third piano",
            location = "Heart of the Farplane",
            detail = "Two of the pads are on the platforms below, so hold the button to drop down. Three Turbo Ethers are to the right of the piano.\nFa Mi Fa So Do",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_gippal",
            title = "Meet Gippal",
            location = "Heart of the Farplane",
            detail = "He gives you Paine's Sphere and you watch it together.",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_pedestals",
            title = "Climb the floating pedestals",
            location = "Heart of the Farplane",
            detail = "Play the same tune by landing on seven pedestals in order. The big platforms move when you step on them.\n1. The first platform takes you there.\n2. Right to the large platform, then up the two small ones.\n3. Back down. Take the platform right of the Save Sphere, then the upper one on the left.\n4. Ride the first platform again, jump off to the left, go up one and then right.\n5. Ride up once more. Two Mega Phoenixes are on the way.\n6. Ride down, step off, step back on, then go left and down.\n7. Take the platform by the Save Sphere again, then the lower one on the left.",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_tail",
            title = "Beat the tail",
            location = "Vegnagun",
            detail = "34,200 HP. Its big attack hits everyone for 1,250 at the start and again near the end. Protect halves it. If this is hard, go back and level up.",
            tag = "Boss",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_leg",
            title = "Beat the leg",
            location = "Vegnagun",
            detail = "18,220 HP. Wear Ribbons against Berserk and stone. Ignore the three nodes and hit only the leg. Use a Dispel Tonic when they put buffs on it.",
            tag = "Boss",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_core",
            title = "Beat the core",
            location = "Vegnagun",
            detail = "33,040 HP. The two bulwarks have 3,000 HP each. Keep knocking them out and the core spends its turns reviving them instead of charging Memento Mori. Darkness hits all three.",
            tag = "Boss",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_head",
            title = "Beat the head",
            location = "Vegnagun",
            detail = "38,420 HP. Knock out both redoubts to expose it. It uses its strongest attack at 80%, 60%, 40% and 20% HP, so stay above 1,500. There's a hidden time limit, but it's generous. You earn the Machine of War trophy.",
            tag = "Boss",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_shuyin",
            title = "Beat Shuyin",
            location = "Farplane",
            detail = "23,850 HP. No tricks: heal when you need to and enjoy the show. Steal a Hero Drink.",
            tag = "Boss",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_flowers",
            title = "Press the button in the flowers",
            location = "Farplane",
            detail = "After the Chapter 5 Complete screen, press the button while Yuna walks through the field. When the fayth asks if you want to see him again, say yes. This leads to the Good ending, or the Perfect one at 100%.",
            caution = Caution.Missable,
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        ),
        ReferenceItem(
            id = "walk_heart_new_game_plus",
            title = "Start New Game Plus",
            location = "Celsius",
            detail = "Your dresspheres, garment grids and Story Completion carry over, so you can take the other side this time.",
            tag = "Optional",
            section = StoryStage.HEART.label,
            storyStage = StoryStage.HEART
        )
    )
}
