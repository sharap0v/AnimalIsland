package com.ssz.animalisland.AnimalIslandEssence;

import java.util.concurrent.ThreadLocalRandom;
//выбрать направление передвижения.
public interface CanMove {
    int getMovementSpeed();

    int getX();

    int getY();

    void setX(int x);

    void setY(int y);

    private int[] chooseDirection() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        boolean moveXorY = random.nextBoolean();
        boolean positiveOrNegativeDirection = random.nextBoolean();

        int X = 0;
        int Y = 0;

        if (moveXorY) {
            X = positiveOrNegativeDirection ? 1 : -1;
        } else {
            Y = positiveOrNegativeDirection ? 1 : -1;
        }

        return new int[]{X, Y};
    }

    private int moveCountNow() {
        int movementSpeed = getMovementSpeed();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return random.nextInt(movementSpeed + 1);
    }

    default int move() {
        int moveCountNow = moveCountNow();
        if (moveCountNow == 0) {
            return 0;
        }
        int[] direction = chooseDirection();
        setX(getX() + direction[0] * moveCountNow);
        setY(getY() + direction[1] * moveCountNow);
        return moveCountNow;
    }
}
