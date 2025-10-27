package com.ssz.animalisland.AnimalIslandEssence;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.util.List;


public class EssenceFactory {

    public static Essence createEssence(Class<? extends Essence> essenceClass) {
        try {
            Constructor<? extends Essence> constructor = essenceClass.getDeclaredConstructor();
            return constructor.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка создания сущности " + essenceClass.getSimpleName(), e);
        }
    }

}