package com.safemode.safekeepingforffx2.data.reference

/**
 * Points in the story, declared in the order the app walks through them.
 *
 * Chapters are fixed by the game. Inside a chapter the player can visit places in almost any order, so
 * the order here is a route that reaches everything and never closes off a scene. Declaration order is
 * the whole contract - entries sort by it.
 *
 * A stage marks the earliest point an entry is available. Something marked with a Chapter 2 stage may
 * still be there in Chapter 5 unless it carries a [Caution].
 */
enum class StoryStage(val chapter: Int, val place: String) {
    LUCA_PROLOGUE(1, "Luca and the Celsius"),
    FLOATING_RUINS(1, "Floating Ruins"),
    CH1_BESAID(1, "Besaid Island"),
    CH1_KILIKA(1, "Kilika Island"),
    CH1_LUCA(1, "Luca and Mi'ihen Highroad"),
    CH1_MUSHROOM(1, "Mushroom Rock Road"),
    CH1_DJOSE(1, "Djose Temple"),
    CH1_MOONFLOW(1, "Moonflow"),
    CH1_GUADOSALAM(1, "Guadosalam and Thunder Plains"),
    CH1_MACALANIA(1, "Macalania Woods"),
    CH1_BIKANEL(1, "Bikanel Desert"),
    CH1_BEVELLE(1, "Bevelle and the Calm Lands"),
    CH1_GAGAZET(1, "Mt. Gagazet"),
    CH1_ZANARKAND(1, "Zanarkand Ruins"),
    AWESOME_SPHERE(1, "Kilika and the Awesome Sphere"),
    CH2_CELSIUS(2, "Celsius and the Awesome Sphere"),
    CH2_BESAID(2, "Besaid Island"),
    CH2_KILIKA(2, "Kilika Island and Luca"),
    CH2_MIIHEN(2, "Mi'ihen Highroad"),
    CH2_MUSHROOM(2, "Mushroom Rock Road and Djose"),
    CH2_MOONFLOW(2, "Moonflow"),
    CH2_GUADOSALAM(2, "Guadosalam"),
    CH2_THUNDER(2, "Thunder Plains and Macalania Woods"),
    CH2_BIKANEL(2, "Bikanel Desert and the Calm Lands"),
    CH2_GAGAZET(2, "Mt. Gagazet"),
    CH2_ZANARKAND(2, "Zanarkand Ruins"),
    CHATEAU(2, "Chateau Leblanc"),
    CH2_BEVELLE(2, "Bevelle Underground"),
    CH3_DJOSE(3, "Celsius and Djose Temple"),
    CH3_BESAID(3, "Besaid Island"),
    CH3_KILIKA(3, "Kilika Island"),
    CH3_LUCA(3, "Luca"),
    CH3_MIIHEN(3, "Mi'ihen Highroad"),
    CH3_VARIOUS(3, "Mushroom Rock, Moonflow and the Chateau"),
    CH3_THUNDER(3, "Thunder Plains and Lake Macalania"),
    CH3_BIKANEL(3, "Bikanel Desert and Cactuar Nation"),
    CH3_BEVELLE(3, "Bevelle Underground"),
    CH3_CALM(3, "Calm Lands"),
    CH3_GAGAZET(3, "Mt. Gagazet and Zanarkand Ruins"),
    CH3_DJOSE_FARPLANE(3, "Djose Temple and the Farplane"),
    CH4_CELSIUS(4, "Celsius"),
    CH4_WAVE1(4, "CommSpheres, wave 1"),
    CH4_WAVE2(4, "CommSpheres, wave 2"),
    CH4_MOONFLOW(4, "Moonflow"),
    CH4_WAVE3(4, "CommSpheres, wave 3"),
    CH4_CONCERT(4, "The Concert"),
    CH5_CELSIUS(5, "Celsius"),
    CH5_ZANARKAND(5, "Zanarkand Ruins"),
    CH5_BESAID(5, "Besaid Island"),
    CH5_KILIKA(5, "Kilika Island"),
    CH5_LUCA(5, "Luca"),
    CH5_MIIHEN(5, "Mi'ihen Highroad"),
    CH5_MOONFLOW(5, "Moonflow and Guadosalam"),
    CH5_THUNDER(5, "Thunder Plains"),
    CH5_MACALANIA(5, "Macalania Woods and Mt. Gagazet"),
    CH5_CALM(5, "Calm Lands"),
    CH5_DJOSE(5, "Djose Temple"),
    CH5_BIKANEL(5, "Bikanel Desert"),
    CH5_BEVELLE(5, "Bevelle"),
    CH5_MUSHROOM(5, "Mushroom Rock Road"),
    CH5_ROAD(5, "Road to the Farplane"),
    END_GAME(5, "Via Infinito"),
    HEART(5, "Heart of the Farplane");

    /** "Chapter 2 - Besaid Island", the wording every list uses for a stage. */
    val label: String get() = "Chapter $chapter - $place"
}
