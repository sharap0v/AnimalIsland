package com.ssz.animalisland;

import com.ssz.animalisland.AnimalIslandEssence.Essence;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
@Getter
public class Gex {
    List<Essence> essences = new ArrayList<>();

    public void add(Essence essence) {
        essences.add(essence);
    }

    public void remove(Essence essence) {
        essences.remove(essence);
    }
}
