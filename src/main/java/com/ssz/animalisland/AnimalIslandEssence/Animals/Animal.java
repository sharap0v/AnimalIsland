package com.ssz.animalisland.AnimalIslandEssence.Animals;

import com.ssz.animalisland.AnimalIslandArea;
import com.ssz.animalisland.AnimalIslandEssence.CanEat;
import com.ssz.animalisland.AnimalIslandEssence.CanMove;
import com.ssz.animalisland.AnimalIslandEssence.CanMultiply;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EatingSettings;
import com.ssz.animalisland.AnimalIslandEssence.Essence;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public abstract class Animal extends Essence implements CanMove, CanMultiply<Animal>, CanEat<Animal> {
    protected final Map<Class<? extends Essence>, Integer> eatingChances;
    protected double currentSatiety;

    public Animal() {
        this.currentSatiety = getNeedFoodToFullSatisfied();
        this.eatingChances = new HashMap<>();
        EatingSettings settings = this.getClass().getAnnotation(EatingSettings.class);
        if (settings != null) {
            Class<? extends Essence>[] preys = settings.preys();
            int[] successRates = settings.successRates();
            for (int i = 0; i < preys.length && i < successRates.length; i++) {
                eatingChances.put(preys[i], successRates[i]);
            }
        }
    }

    @Override
    public boolean checkCanMultiply() {
        Essence essence = getEssence();
        //жив
        return essence.getAlive().get()
                //сыт
                && getCurrentSatiety() == getNeedFoodToFullSatisfied()
                //есть животное такого же типа checkCanMultiply()
                && AnimalIslandArea.getInstance().hasSameTypeAnimalInGex(this, this.getX(), this.getY())
                //меньше максимального в клетке
                && this.maximumCountInCell < AnimalIslandArea.getInstance().getEssenceCountByTypeInGex(this.getClass(), this.getX(), this.getY());
    }

    @Override
    public Animal getEssence() {
        return this;
    }
}
