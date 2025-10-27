package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;


import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC0E",
        name = "Лошадь",
        weight = 400,
        maximumCountInCell = 20,
        movementSpeed = 4,
        needFoodToFullSatisfied = 60)
public class Horse extends Herbivores {
}
