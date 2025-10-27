package com.ssz.animalisland.AnimalIslandEssence;

import com.ssz.animalisland.AnimalIslandArea;
import com.ssz.animalisland.AnimalIslandEssence.Animals.Animal;

public class EssenceLifeThread implements Runnable {
    Essence essence;
    AnimalIslandArea area;

    public EssenceLifeThread(Essence essence, AnimalIslandArea area) {
        this.essence = essence;
        this.area = area;
    }

    @Override
    public void run() {
        int hunger = 1;
        if (essence != null) {
            //размножение
            if (essence instanceof CanMultiply<?>) {
                Essence multiply = ((CanMultiply<?>) essence).multiply();
                if (multiply != null) {
                    area.addEssenceToGex(multiply);
                }
            }
            //движение
            if (essence instanceof CanMove) {
                int oldX = essence.getX();
                int oldY = essence.getY();
                hunger = hunger + ((CanMove) essence).move();
                area.moveEssence(essence, oldX, oldY);
            }

            if (essence instanceof Animal animal) {
                animal.setCurrentSatiety(animal.getCurrentSatiety() - animal.getNeedFoodToFullSatisfied() / 100 * hunger * 10);
                animal.huntingProcess(AnimalIslandArea.getInstance().getEssencesInGex(animal.getX(), animal.getY()));
                if(animal.getCurrentSatiety()<=0){
                    animal.getAlive().set(false);
                    area.deleteEssenceInGex(animal);
                }
            }
        }
    }
}
