package com.safemode.safekeepingforffx2.data.reference

/**
 * Every shop by town, with what it sells and for how much. Nothing to track, so it has no checkboxes.
 *
 * A shop has one entry for each stretch of the story it keeps the same stock. The eight items that
 * almost every shop carries are priced once, in the first entry. Accessories have to match the ones
 * in [Accessories], prices and chapters included, which `ShopsTest` checks.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Shops {

    const val CATEGORY_ID = "shops"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Shops",
        note = "Search for an item to see who sells it. Selling pays a quarter of the price. " +
            "Luca, Mushroom Rock Road, Djose, the Moonflow and Mt. Gagazet have no shop, and in Ch. 4 only the Celsius has one. " +
            "Credits for the Calm Lands prize counters cost 10 gil each.",
        trackProgress = false,
        items = part1() + part2()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "shop_standard",
            title = "Standard items",
            location = "Almost every shop",
            detail = "Potion: 50 gil\n" +
                "Hi-Potion: 500 gil\n" +
                "Phoenix Down: 100 gil\n" +
                "Antidote: 50 gil\n" +
                "Eye Drops: 50 gil\n" +
                "Echo Screen: 50 gil\n" +
                "Soft: 50 gil\n" +
                "Holy Water: 300 gil",
            section = "Standard items"
        ),
        ReferenceItem(
            id = "shop_celsius_barkeep",
            title = "Barkeep",
            location = "In the cabin, behind the bar",
            detail = "Standard items, with Hi-Potion from Ch. 3.\n" +
                "Twist Headband: 3,000 gil\n" +
                "White Cape: 3,000 gil\n" +
                "Silver Glasses: 3,000 gil\n" +
                "Star Pendant: 4,000 gil",
            section = "Celsius",
            tag = "Any time"
        ),
        ReferenceItem(
            id = "shop_celsius_oaka",
            title = "O'aka",
            location = "In the cabin, if you hid him on the airship",
            detail = "What you spend comes off his 100,000 gil debt. The second price is once it is cleared.\n" +
                "Potion: 49 gil, then 5\n" +
                "Hi-Potion: 490 gil, then 50\n" +
                "Phoenix Down: 98 gil, then 10\n" +
                "Antidote: 49 gil, then 5\n" +
                "Eye Drops: 49 gil, then 5\n" +
                "Echo Screen: 49 gil, then 5\n" +
                "Soft: 49 gil, then 5\n" +
                "Holy Water: 294 gil, then 30",
            section = "Celsius",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_besaid_early",
            title = "Besaid shop",
            location = "First tent on the left",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Watery Gleam: 3,000 gil\n" +
                "Blue Ring: 3,000 gil\n" +
                "Besaid Key: 900,000 gil. Leave it, you get one free in Ch. 3.",
            section = "Besaid Village",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_besaid_late",
            title = "Besaid shop",
            location = "First tent on the left",
            detail = "Standard items.\n" +
                "Watery Gleam: 3,000 gil\n" +
                "Blue Ring: 3,000 gil\n" +
                "NulTide Ring: 8,000 gil",
            section = "Besaid Village",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_kilika_port_early",
            title = "Kilika Port shop",
            location = "Near the southeast Save Sphere",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Twist Headband: 3,000 gil\n" +
                "White Cape: 3,000 gil\n" +
                "Silver Glasses: 3,000 gil\n" +
                "Star Pendant: 4,000 gil",
            section = "Kilika Island",
            tag = "Ch. 1"
        ),
        ReferenceItem(
            id = "shop_kilika_port_late",
            title = "Kilika Port shop",
            location = "Near the southeast Save Sphere",
            detail = "Standard items.\n" +
                "Twist Headband: 3,000 gil\n" +
                "White Cape: 3,000 gil\n" +
                "Silver Glasses: 3,000 gil\n" +
                "Star Pendant: 4,000 gil\n" +
                "Beaded Brooch: 10,000 gil\n" +
                "Glass Buckle: 10,000 gil",
            section = "Kilika Island",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_kilika_temple",
            title = "Kilika Temple shop",
            location = "The man running around outside the temple",
            detail = "Standard items.",
            section = "Kilika Island",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_miihen_early",
            title = "Mi'ihen travel agency",
            location = "Behind the counter",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Iron Bangle: 500 gil\n" +
                "Silver Bracer: 500 gil\n" +
                "Gauntlets: 2,500 gil\n" +
                "Tiara: 2,500 gil",
            section = "Mi'ihen Highroad",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_miihen_late",
            title = "Mi'ihen travel agency",
            location = "Behind the counter",
            detail = "Standard items.\n" +
                "Titanium Bangle: 3,000 gil\n" +
                "Gold Bracer: 4,000 gil\n" +
                "Muscle Belt: 4,000 gil\n" +
                "Circlet: 4,000 gil",
            section = "Mi'ihen Highroad",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_guadosalam_early",
            title = "Guadosalam shop",
            location = "Center of town, middle level",
            detail = "Standard items, but no Phoenix Down or Hi-Potion.\n" +
                "Pearl Necklace: 4,000 gil\n" +
                "Angel Earrings: 5,000 gil\n" +
                "Gold Anklet: 5,000 gil\n" +
                "Kinesis Badge: 10,000 gil\n" +
                "Mute Shock: 15,000 gil\n" +
                "Venom Shock: 15,000 gil",
            section = "Guadosalam",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_guadosalam_ch3",
            title = "Guadosalam shop",
            location = "Center of town, middle level",
            detail = "Standard items, but no Phoenix Down or Hi-Potion.\n" +
                "Gris-Gris Bag: 4,000 gil\n" +
                "Favorite Outfit: 4,000 gil\n" +
                "Regen Bangle: 3,000 gil\n" +
                "Wall Ring: 10,000 gil\n" +
                "Dream Shock: 15,000 gil\n" +
                "Venom Shock: 15,000 gil",
            section = "Guadosalam",
            tag = "Ch. 3"
        ),
        ReferenceItem(
            id = "shop_guadosalam_ch5",
            title = "Guadosalam shop",
            location = "Center of town, middle level",
            detail = "Standard items, but no Phoenix Down or Hi-Potion.\n" +
                "Pearl Necklace: 4,000 gil\n" +
                "Favorite Outfit: 4,000 gil\n" +
                "Angel Earrings: 5,000 gil\n" +
                "Gold Anklet: 5,000 gil\n" +
                "Mute Shock: 15,000 gil\n" +
                "Dream Shock: 15,000 gil\n" +
                "Blind Shock: 15,000 gil\n" +
                "Venom Shock: 15,000 gil",
            section = "Guadosalam",
            tag = "Ch. 5"
        ),
        ReferenceItem(
            id = "shop_thunder_early",
            title = "Thunder Plains travel agency",
            location = "Between the north and south plains",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Lightning Gleam: 3,000 gil\n" +
                "Yellow Ring: 3,000 gil",
            section = "Thunder Plains",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_thunder_late",
            title = "Thunder Plains travel agency",
            location = "Between the north and south plains",
            detail = "Standard items.\n" +
                "Lightning Gleam: 3,000 gil\n" +
                "Yellow Ring: 3,000 gil\n" +
                "NulShock Ring: 8,000 gil",
            section = "Thunder Plains",
            tag = "Ch. 3, 5"
        )
    )

    private fun part2(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "shop_macalania_early",
            title = "Macalania travel agency",
            location = "The Al Bhed behind the counter",
            detail = "Open once the search for O'aka is over.\n" +
                "Standard items, but no Hi-Potion.\n" +
                "Icy Gleam: 3,000 gil\n" +
                "White Ring: 3,000 gil",
            section = "Lake Macalania",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_macalania_late",
            title = "Macalania travel agency",
            location = "The Al Bhed behind the counter",
            detail = "Closes for good if O'aka and Wantz take over in Ch. 5.\n" +
                "Standard items.\n" +
                "Icy Gleam: 3,000 gil\n" +
                "White Ring: 3,000 gil\n" +
                "NulFrost Ring: 8,000 gil",
            section = "Lake Macalania",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_macalania_oaka",
            title = "O'aka",
            location = "Travel agency, after the episode",
            detail = "Needs his debt cleared in Ch. 2.\n" +
                "Faerie Earrings: 10,000 gil\n" +
                "Kinesis Badge: 10,000 gil\n" +
                "Safety Bit: 10,000 gil\n" +
                "Sword Lore: 50,000 gil\n" +
                "Bushido Lore: 50,000 gil\n" +
                "Arcane Lore: 50,000 gil\n" +
                "Nature's Lore: 50,000 gil\n" +
                "Black Lore: 50,000 gil\n" +
                "White Lore: 50,000 gil\n" +
                "Crimson Ring: 10,000 gil\n" +
                "Snow Ring: 10,000 gil\n" +
                "Ochre Ring: 10,000 gil\n" +
                "Cerulean Ring: 10,000 gil",
            section = "Lake Macalania",
            tag = "Ch. 5"
        ),
        ReferenceItem(
            id = "shop_macalania_wantz",
            title = "Wantz",
            location = "Travel agency, after the episode",
            detail = "Needs O'aka's debt cleared in Ch. 2.\n" +
                "Faerie Earrings: 10,000 gil\n" +
                "Kinesis Badge: 10,000 gil\n" +
                "Safety Bit: 10,000 gil\n" +
                "Beaded Brooch: 10,000 gil\n" +
                "Crimson Ring: 10,000 gil\n" +
                "Snow Ring: 10,000 gil\n" +
                "Ochre Ring: 10,000 gil\n" +
                "Cerulean Ring: 10,000 gil\n" +
                "Chaos Shock: 15,000 gil\n" +
                "Fury Shock: 15,000 gil\n" +
                "Lag Shock: 15,000 gil\n" +
                "System Shock: 15,000 gil",
            section = "Lake Macalania",
            tag = "Ch. 5"
        ),
        ReferenceItem(
            id = "shop_bikanel_early",
            title = "Bikanel shop",
            location = "Near the Save Sphere in the south",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Fiery Gleam: 3,000 gil\n" +
                "Red Ring: 3,000 gil",
            section = "Bikanel Desert",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_bikanel_late",
            title = "Bikanel shop",
            location = "Near the Save Sphere in the south",
            detail = "Standard items.\n" +
                "Fiery Gleam: 3,000 gil\n" +
                "Red Ring: 3,000 gil\n" +
                "NulBlaze Ring: 8,000 gil",
            section = "Bikanel Desert",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_bikanel_oasis",
            title = "Oasis Hypello",
            location = "At the Oasis, but not on every visit",
            detail = "Black Choker: 4,000 gil\n" +
                "Potpourri: 4,000 gil\n" +
                "Gris-Gris Bag: 4,000 gil\n" +
                "Pearl Necklace: 4,000 gil\n" +
                "Pretty Orb: 4,000 gil\n" +
                "Dragonfly Orb: 4,000 gil\n" +
                "Chaos Shock: 15,000 gil\n" +
                "Fury Shock: 15,000 gil\n" +
                "Lag Shock: 15,000 gil\n" +
                "System Shock: 15,000 gil",
            section = "Bikanel Desert",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_bevelle_barkeep",
            title = "Barkeep",
            location = "Bevelle Underground, by the Save Sphere before the Chamber of the Fayth",
            detail = "He sells items here while you are underground, but we couldn't confirm exactly which.",
            section = "Bevelle",
            tag = "Ch. 2"
        ),
        ReferenceItem(
            id = "shop_calm_early",
            title = "Calm Lands travel agency",
            location = "Central Calm Lands",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Iron Bangle: 500 gil\n" +
                "Silver Bracer: 500 gil\n" +
                "Wristband: 1,000 gil\n" +
                "Amulet: 1,000 gil",
            section = "Calm Lands",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_calm_late",
            title = "Calm Lands travel agency",
            location = "Central Calm Lands",
            detail = "Standard items.\n" +
                "Titanium Bangle: 3,000 gil\n" +
                "Gold Bracer: 4,000 gil\n" +
                "Power Wrist: 6,000 gil\n" +
                "Tarot Card: 6,000 gil",
            section = "Calm Lands",
            tag = "Ch. 3, 5"
        ),
        ReferenceItem(
            id = "shop_calm_open_air",
            title = "Open Air, Inc.",
            location = "Calm Lands attractions",
            detail = "Potion: 10 credits\n" +
                "Phoenix Down: 30 credits\n" +
                "Budget Grenade: 50 credits\n" +
                "Hi-Potion: 150 credits\n" +
                "Charm Bangle: 500 credits\n" +
                "Mythril Gloves: 750 credits\n" +
                "Pretty Orb: 1,000 credits (Publicity level 4)\n" +
                "Power Wrist: 1,500 credits\n" +
                "Titanium Bangle: 2,500 credits\n" +
                "Gold Bracer: 2,500 credits\n" +
                "Glass Buckle: 2,500 credits (Publicity level 2)\n" +
                "Dream Shock: 3,000 credits (Publicity level 5)\n" +
                "Hyper Wrist: 5,000 credits\n" +
                "Black Belt: 5,000 credits\n" +
                "Mortal Shock: 12,000 credits (Publicity level 4)\n" +
                "Tetra Gloves: 50,000 credits\n" +
                "Disaster in Bloom: 200,000 credits (Publicity level 5 and the Calm Lands episode)",
            section = "Calm Lands prize counters",
            tag = "Credits"
        ),
        ReferenceItem(
            id = "shop_calm_argent",
            title = "Argent, Inc.",
            location = "Calm Lands attractions",
            detail = "Potion: 10 credits\n" +
                "Phoenix Down: 30 credits\n" +
                "Budget Grenade: 50 credits\n" +
                "Hi-Potion: 150 credits\n" +
                "Ether: 500 credits\n" +
                "Defense Veil: 750 credits\n" +
                "Pearl Necklace: 1,000 credits (Publicity level 4)\n" +
                "Tarot Card: 1,500 credits\n" +
                "Pixie Dust: 5,000 credits\n" +
                "Hypno Crown: 5,000 credits\n" +
                "Soul of Thamasa: 12,000 credits (Publicity level 4)\n" +
                "Tetra Bracelet: 50,000 credits\n" +
                "Sword Tome: 80,000 credits (Publicity level 5)\n" +
                "Black Tome: 80,000 credits (Publicity level 5)\n" +
                "Bushido Tome: 100,000 credits\n" +
                "White Tome: 100,000 credits (Publicity level 5)\n" +
                "Flash of Steel: 200,000 credits (Publicity level 5 and the Calm Lands episode)",
            section = "Calm Lands prize counters",
            tag = "Credits"
        ),
        ReferenceItem(
            id = "shop_zanarkand_early",
            title = "Zanarkand shop",
            location = "The woman outside the Dome",
            detail = "Standard items, but no Hi-Potion.\n" +
                "Iron Bangle: 500 gil\n" +
                "Silver Bracer: 500 gil\n" +
                "Mythril Gloves: 1,000 gil\n" +
                "Defense Veil: 1,000 gil",
            section = "Zanarkand Ruins",
            tag = "Ch. 1, 2"
        ),
        ReferenceItem(
            id = "shop_zanarkand_late",
            title = "Zanarkand shop",
            location = "The woman outside the Dome",
            detail = "Standard items.\n" +
                "Titanium Bangle: 3,000 gil\n" +
                "Gold Bracer: 4,000 gil\n" +
                "Diamond Gloves: 6,000 gil\n" +
                "Mystery Veil: 6,000 gil",
            section = "Zanarkand Ruins",
            tag = "Ch. 3"
        ),
        ReferenceItem(
            id = "shop_farplane_leblanc",
            title = "Leblanc",
            location = "Farplane Abyss, before the portal to Vegnagun",
            detail = "Standard items.",
            section = "Farplane",
            tag = "Ch. 5"
        )
    )
}
