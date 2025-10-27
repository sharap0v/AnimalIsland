package com.ssz.animalisland.AnimalIslandEssence.Animals.Predators;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Duck;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Mouse;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Rabbit;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83E\uDD85",
        name = "Орел",
        weight = 6,
        maximumCountInCell = 20,
        movementSpeed = 3,
        needFoodToFullSatisfied = 1)
@EatingSettings(
        preys = {Fox.class, Rabbit.class, Mouse.class, Duck.class},
        successRates = {10, 90, 90, 80}
)
public class Eagle extends Predator {
}
