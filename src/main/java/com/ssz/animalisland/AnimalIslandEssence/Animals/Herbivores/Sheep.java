package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC11",
        name = "Овца",
        weight = 70,
        maximumCountInCell = 140,
        movementSpeed = 3,
        needFoodToFullSatisfied = 15)
public class Sheep extends Herbivores{
}
