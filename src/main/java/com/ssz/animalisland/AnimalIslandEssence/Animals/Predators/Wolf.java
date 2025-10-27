package com.ssz.animalisland.AnimalIslandEssence.Animals.Predators;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores.*;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EssenceSettings(
        avatar = "\uD83D\uDC3A",
        name = "Волк",
        weight = 50,
        maximumCountInCell = 30,
        movementSpeed = 3,
        needFoodToFullSatisfied = 8)
@EatingSettings(
        preys = {Horse.class, Deer.class, Rabbit.class, Mouse.class,
                Goat.class, Sheep.class, Boar.class, Buffalo.class, Duck.class},
        successRates = {10, 15, 60, 80, 60, 70, 15, 10, 40}
)
public class Wolf extends Predator {
}
