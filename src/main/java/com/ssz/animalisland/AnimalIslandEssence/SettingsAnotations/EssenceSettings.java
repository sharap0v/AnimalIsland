package com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface EssenceSettings {
    String avatar() default "No Avatar";
    String name() default "No Name"; // название
    double weight() default 0.0;//Вес одного животного, кг
    int maximumCountInCell() default 1; // Максимальное количество животных этого вида на одной клетке
    int movementSpeed() default 1; //Скорость перемещения, не более чем, клеток за ход
    double needFoodToFullSatisfied() default 0.1; //Сколько килограммов пищи нужно животному для полного насыщения
}
