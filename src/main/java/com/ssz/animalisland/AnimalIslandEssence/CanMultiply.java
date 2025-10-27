package com.ssz.animalisland.AnimalIslandEssence;


public interface CanMultiply<T extends Essence> {

    T getEssence();

    default boolean checkCanMultiply() {
        Essence essence = getEssence();
        return essence.getAlive().get();
    }

    default Essence multiply() {
        Essence essence = getEssence();
        if (checkCanMultiply()) {
            try {
                Class<? extends Essence> essenceClass = essence.getClass();
                Essence newEssence = essenceClass.getDeclaredConstructor().newInstance();
                newEssence.setX(essence.getX());
                newEssence.setY(essence.getY());
                return newEssence;
            } catch (Exception e) {
                throw new RuntimeException("Не удалось создать потомка для " + essence.getClass().getSimpleName(), e);
            }
        }
        return null;
    }
}
