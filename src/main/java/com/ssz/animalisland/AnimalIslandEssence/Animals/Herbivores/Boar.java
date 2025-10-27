package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;
import com.ssz.animalisland.AnimalIslandEssence.Plants.Plant;

@EssenceSettings(
        avatar = "\uD83D\uDC17",
        name = "Кабан",
        weight = 400,
        maximumCountInCell = 50,
        movementSpeed = 2,
        needFoodToFullSatisfied = 50)
@EatingSettings(
        preys = {Mouse.class, Caterpillar.class, Plant.class},
        successRates = {50, 90, 100}
)
public class Boar extends Herbivores{
}
