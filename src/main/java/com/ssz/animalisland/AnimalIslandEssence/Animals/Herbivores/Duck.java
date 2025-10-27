package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;
import com.ssz.animalisland.AnimalIslandEssence.Plants.Plant;

@EssenceSettings(
        avatar = "\uD83E\uDD86",
        name = "Утка",
        weight = 1,
        maximumCountInCell = 200,
        movementSpeed = 4,
        needFoodToFullSatisfied = 0.15)
@EatingSettings(
        preys = {Caterpillar.class, Plant.class},
        successRates = {90, 100}
)
public class Duck extends Herbivores{
}
