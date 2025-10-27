package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC07",
        name = "Кролик",
        weight = 2,
        maximumCountInCell = 150,
        movementSpeed = 2,
        needFoodToFullSatisfied = 0.45)
public class Rabbit extends Herbivores{
}
