package com.ssz.animalisland.AnimalIslandEssence.Animals.Predators;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Duck;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Mouse;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Rabbit;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC0D",
        name = "Удав",
        weight = 15,
        maximumCountInCell = 30,
        movementSpeed = 1,
        needFoodToFullSatisfied = 3)
@EatingSettings(
        preys = {Fox.class, Rabbit.class, Mouse.class, Duck.class},
        successRates = {15, 20, 40, 10}
)
public class Boa extends Predator{
}
