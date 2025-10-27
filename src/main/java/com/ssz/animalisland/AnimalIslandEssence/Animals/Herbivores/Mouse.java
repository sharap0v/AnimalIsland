package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC01",
        name = "Мышь",
        weight = 0.05,
        maximumCountInCell = 500,
        movementSpeed = 1,
        needFoodToFullSatisfied = 0.01)
public class Mouse extends Herbivores{
}
