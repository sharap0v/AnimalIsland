package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83E\uDD8C",
        name = "Олень",
        weight = 300,
        maximumCountInCell = 20,
        movementSpeed = 4,
        needFoodToFullSatisfied = 50)
public class Deer extends Herbivores{
}
