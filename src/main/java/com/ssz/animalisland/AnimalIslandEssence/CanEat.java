package com.ssz.animalisland.AnimalIslandEssence;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Animal;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
//покушать,
public interface CanEat<T extends Animal> {
    double getNeedFoodToFullSatisfied();

    double getCurrentSatiety();

    void setCurrentSatiety(double satiety);

    T getEssence();

    private boolean isHungry() {
        return !(getCurrentSatiety() < getNeedFoodToFullSatisfied());
    }

    private boolean canEatThisEssence(Map<Class<? extends Essence>, Integer> map, Class<? extends Essence> target) {
        return map.containsKey(target);
    }

    private void eat(double food) {
        setCurrentSatiety(Math.min(getCurrentSatiety() + food, getNeedFoodToFullSatisfied()));
    }

    private void attemptToEat(Essence target, int successChance) {
        if (ThreadLocalRandom.current().nextInt(100) < successChance) {
            double foodValue = target.getWeight();
            eat(foodValue);
            target.alive.set(false);
        }
    }

    default void huntingProcess(List<Essence> potentialTargets) {
        if (isHungry() || potentialTargets == null || potentialTargets.isEmpty()) {
            return;
        }

        Map<Class<? extends Essence>, Integer> eatingChances = getEssence().getEatingChances();

        // Сортировка по шансу поедания
        List<Essence> edibleTargets = potentialTargets.stream()
                .filter(target -> target.getAlive().get() && canEatThisEssence(eatingChances, target.getClass()))
                .sorted((t1, t2) -> {
                    int chance1 = eatingChances.get(t1.getClass());
                    int chance2 = eatingChances.get(t2.getClass());
                    return Integer.compare(chance2, chance1); // По убыванию
                })
                .toList();

        // Пытаемся есть каждого пока не насытимся
        for (Essence target : edibleTargets) {
            if (isHungry()) break;
            int chance = eatingChances.get(target.getClass());
            attemptToEat(target, chance);
        }
    }
}

