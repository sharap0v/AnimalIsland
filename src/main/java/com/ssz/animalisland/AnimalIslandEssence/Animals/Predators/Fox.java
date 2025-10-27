package com.ssz.animalisland.AnimalIslandEssence.Animals.Predators;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Caterpillar;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Duck;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Mouse;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.Rabbit;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83E\uDD8A",
        name = "Лиса",
        weight = 8,
        maximumCountInCell = 30,
        movementSpeed = 2,
        needFoodToFullSatisfied = 2)
@EatingSettings(
        preys = {Rabbit.class, Mouse.class, Duck.class, Caterpillar.class},
        successRates = {70, 90, 60, 40}
)
public class Fox extends Predator {














}
