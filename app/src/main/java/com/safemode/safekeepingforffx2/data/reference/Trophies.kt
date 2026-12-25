package com.safemode.safekeepingforffx2.data.reference

/**
 * The Final Fantasy X-2 trophies and achievements from the HD Remaster, including Last Mission's six.
 * Kept off the Home summary because they overlap the other lists.
 *
 * Ids are permanent. See [ReferenceItem.id].
 */
object Trophies {

    const val CATEGORY_ID = "trophies"

    val category = ChecklistCategory(
        id = CATEGORY_ID,
        label = "Trophies",
        note = "Only the HD Remaster has trophies.",
        showOnHome = false,
        completionItemId = "trophy_completion",
        requiresInternational = true,
        items = part1()
    )

    val items: List<ReferenceItem> get() = category.items

    private fun part1(): List<ReferenceItem> = listOf(
        ReferenceItem(
            id = "trophy_completion",
            title = "Completion",
            location = "Platinum",
            detail = "Earn every other trophy, including the six from Last Mission.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_dressed_for_the_occasion",
            title = "Dressed for the Occasion",
            location = "Battle",
            detail = "Have Yuna, Rikku and Paine each change dressphere in one battle.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_specialty",
            title = "Specialty",
            location = "Dressphere",
            detail = "Get any special dressphere. Full Throttle in Chapter 1 is usually first.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_good_listener",
            title = "Good Listener",
            location = "Story",
            detail = "Hear Maechen out in Chapter 1 (Youth League HQ, handshake included), Chapter 3 (Chateau Leblanc) and Chapter 5 (Zanarkand) without interrupting.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_tricky_trapper",
            title = "Tricky Trapper",
            location = "Side quest",
            detail = "Catch a chocobo for Clasko before the end of Chapter 3.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_zeroed_out",
            title = "Zeroed Out",
            location = "Story",
            detail = "Beat YSLS-Zero in Kilika at the end of Chapter 1.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_defeating_an_old_friend",
            title = "Defeating an Old Friend",
            location = "Story",
            detail = "Beat Bahamut under Bevelle at the end of Chapter 2.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_dousing_the_fire",
            title = "Dousing the Fire",
            location = "Story",
            detail = "Beat Zalamander in the Fiend Haunt in Chapter 4.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_sphere_breaker",
            title = "Sphere Breaker",
            location = "Side quest",
            detail = "Win ten games of Sphere Break.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_alchemist",
            title = "Alchemist",
            location = "Battle",
            detail = "Use Mix 30 times.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_learner",
            title = "Learner",
            location = "Battle",
            detail = "Learn five Blue Bullets with a Gun Mage.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_millionaire",
            title = "Millionaire",
            location = "Side quest",
            detail = "Pay off O'aka's 100,000 gil debt before Chapter 2 ends.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_teamwork",
            title = "Teamwork!",
            location = "Blitzball",
            detail = "Win one blitzball match in Chapter 5.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_excellent_negotiator",
            title = "Excellent Negotiator",
            location = "Battle",
            detail = "Use Bribe 30 times. Failed bribes count, so 1 gil each is enough.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_complete_ability",
            title = "Complete Ability",
            location = "Dressphere",
            detail = "Master every ability on one dressphere.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_gamblers_dream",
            title = "Gambler's Dream",
            location = "Battle",
            detail = "Roll the same number on every die with Two Dice or Four Dice.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_lifetime_support",
            title = "Lifetime Support",
            location = "Creature Creator",
            detail = "Raise one creature through its whole Fiend Tale, then release it to see the ending. Save first if you want to keep it.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_complete_episode",
            title = "Complete Episode",
            location = "Story",
            detail = "See Episode Complete for any Chapter 5 location.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_treasure_hunter",
            title = "Treasure Hunter",
            location = "Exploration",
            detail = "Open the chest with the Ribbon in the Bevelle Underground platform puzzle.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_the_gunner",
            title = "The Gunner",
            location = "Side quest",
            detail = "Reach LV. MAX in Gunner's Gauntlet, which takes 2,800 points.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_full_chain",
            title = "Full Chain",
            location = "Battle",
            detail = "Reach a 99-hit chain. Three Gunners with Trigger Happy Lv. 3 work well.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_overkill",
            title = "Overkill",
            location = "Battle",
            detail = "Deal 99,999 damage in one hit. Use Moogle Beam or Cactling Gun with the damage limit broken.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_chocobo_whisperer",
            title = "Chocobo Whisperer",
            location = "Side quest",
            detail = "Find the Amazing Chocobo at the end of the Ruin Depths.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_sphere_hunter",
            title = "Sphere Hunter",
            location = "Dressphere",
            detail = "Own every dressphere.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_dancing_queen",
            title = "Dancing Queen",
            location = "Side quest",
            detail = "Beat Experiment with all three stats at level 5 for Magical Dances, Vol. II.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_monster_master",
            title = "Monster Master",
            location = "Bestiary",
            detail = "Complete Shinra's Bestiary, oversouls included.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_founder",
            title = "Founder",
            location = "Superboss",
            detail = "Beat Trema at the bottom of the Via Infinito.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_machine_of_war",
            title = "Machine of War",
            location = "Story",
            detail = "Beat Vegnagun.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_sweet_perfection",
            title = "Sweet Perfection",
            location = "Story",
            detail = "Finish the game with 100% Story Completion.",
            tag = "Trophy"
        ),
        ReferenceItem(
            id = "trophy_just_starting",
            title = "Just Starting",
            location = "Last Mission",
            detail = "Reach floor 10 of Iutycyr Tower.",
            tag = "Last Mission"
        ),
        ReferenceItem(
            id = "trophy_still_a_ways",
            title = "Still a Ways",
            location = "Last Mission",
            detail = "Reach floor 20 of Iutycyr Tower and beat the boss.",
            tag = "Last Mission"
        ),
        ReferenceItem(
            id = "trophy_midway_through",
            title = "Midway Through",
            location = "Last Mission",
            detail = "Reach floor 40 of Iutycyr Tower and beat the boss.",
            tag = "Last Mission"
        ),
        ReferenceItem(
            id = "trophy_almost_there",
            title = "Almost There",
            location = "Last Mission",
            detail = "Reach floor 60 of Iutycyr Tower and beat the boss.",
            tag = "Last Mission"
        ),
        ReferenceItem(
            id = "trophy_tonberrys_treasure",
            title = "Tonberry's Treasure",
            location = "Last Mission",
            detail = "Open the treasure in the Tonberry area of Iutycyr Tower.",
            tag = "Last Mission"
        ),
        ReferenceItem(
            id = "trophy_giant_tower",
            title = "Giant Tower",
            location = "Last Mission",
            detail = "Reach floor 80 of Iutycyr Tower and beat the boss.",
            tag = "Last Mission"
        )
    )
}
