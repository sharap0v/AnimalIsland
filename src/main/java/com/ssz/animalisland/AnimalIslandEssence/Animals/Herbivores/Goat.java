package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC10",
        name = "Коза",
        weight = 60,
        maximumCountInCell = 140,
        movementSpeed = 3,
        needFoodToFullSatisfied = 10)
public class Goat extends Herbivores{
}
