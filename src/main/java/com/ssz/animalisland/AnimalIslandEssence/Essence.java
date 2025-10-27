package com.ssz.animalisland.AnimalIslandEssence;

import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

@Getter
@Setter
public abstract class Essence {
    private static long idCounter = 1;

    protected final long id;
    protected int x;
    protected int y;

    protected AtomicBoolean alive;
    protected final String avatar;
    protected final String name;
    protected final double weight;
    protected final int maximumCountInCell;
    protected final int movementSpeed;
    protected final double needFoodToFullSatisfied;

    public Essence() {
        synchronized (Essence.class) {
            this.id = idCounter++;
        }
        this.alive = new AtomicBoolean(true);

        EssenceSettings settings = this.getClass().getAnnotation(EssenceSettings.class);
        if (settings != null) {
            this.avatar = settings.avatar();
            this.name = settings.name();
            this.weight = settings.weight();
            this.maximumCountInCell = settings.maximumCountInCell();
            this.movementSpeed = settings.movementSpeed();
            this.needFoodToFullSatisfied = settings.needFoodToFullSatisfied();
        } else {
            throw new IllegalStateException("Нет аннотации EssenceSettings");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Essence essence = (Essence) o;
        return id == essence.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Essence{" +
                "id=" + id +
                ", x=" + x +
                ", y=" + y +
                ", alive=" + alive +
                ", avatar='" + avatar + '\'' +
                ", name='" + name + '\'' +
                ", weight=" + weight +
                ", maximumCountInCell=" + maximumCountInCell +
                ", movementSpeed=" + movementSpeed +
                ", needFoodToFullSatisfied=" + needFoodToFullSatisfied +
                '}';
    }
}
