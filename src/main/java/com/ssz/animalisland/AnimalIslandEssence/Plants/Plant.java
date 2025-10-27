package com.ssz.animalisland.AnimalIslandEssence.Plants;

import com.ssz.animalisland.AnimalIslandArea;
import com.ssz.animalisland.AnimalIslandEssence.CanMultiply;
import com.ssz.animalisland.AnimalIslandEssence.Essence;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

@EssenceSettings(
        avatar = "\uD83C\uDF3F",
        name = "Растение",
        weight = 1,
        maximumCountInCell = 200)
public class Plant extends Essence implements CanMultiply<Plant> {
    @Override
    public Plant getEssence() {
        return this;
    }

    @Override
    public boolean checkCanMultiply() {
        return CanMultiply.super.checkCanMultiply() && this.maximumCountInCell > AnimalIslandArea.getInstance().getEssenceCountByTypeInGex(this.getClass(), this.getX(), this.getY());
    }
}
