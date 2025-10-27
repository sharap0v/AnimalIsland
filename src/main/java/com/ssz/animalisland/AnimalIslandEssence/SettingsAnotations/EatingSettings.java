package com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations;

import com.ssz.animalisland.AnimalIslandEssence.Essence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface EatingSettings {
    Class<? extends Essence>[] preys() default {};
    int[] successRates() default {};
}
