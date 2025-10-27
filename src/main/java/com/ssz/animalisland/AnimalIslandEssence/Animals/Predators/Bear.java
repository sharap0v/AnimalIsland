package com.ssz.animalisland.AnimalIslandEssence.Animals.Predators;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.*;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83D\uDC3B",
        name = "Медведь",
        weight = 500,
        maximumCountInCell = 5,
        movementSpeed = 2,
        needFoodToFullSatisfied = 80)
@EatingSettings(
        preys = {Boa.class, Horse.class, Deer.class, Rabbit.class,
                Mouse.class, Goat.class, Sheep.class, Boar.class, Buffalo.class, Duck.class},
        successRates = {80, 40, 80, 80, 90, 70, 70, 50, 20, 10}
)
public class Bear extends Predator {
}
