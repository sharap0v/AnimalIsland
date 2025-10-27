package com.ssz.animalisland.AnimalIslandEssence.Animals.Herbivores;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Animal;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.Plants.Plant;

@EatingSettings(
        preys = {Plant.class},
        successRates = {100}
)
public abstract class Herbivores extends Animal {
}
