package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC03",
        name = "Буйвол",
        weight = 700,
        maximumCountInCell = 10,
        movementSpeed = 3,
        needFoodToFullSatisfied = 100)
public class Buffalo extends Herbivores{
}
