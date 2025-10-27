package com.ssz.animalisland;

import com.ssz.animalisland.AnimalIslandEssence.Essence;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Getter
@Setter
public class AnimalIslandArea {
    private static AnimalIslandArea INSTANCE;
    private final int width; //x
    private final int height;//y
    private Gex[][] grid;
    private final Object lock = new Object();

    private AnimalIslandArea(int width, int height) {
        this.width = width;
        this.height = height;
        grid = new Gex[width][height];
        initializeGrid();
    }

    public static synchronized AnimalIslandArea getInstance(int width, int height) {
        if (INSTANCE == null) {
            INSTANCE = new AnimalIslandArea(width, height);
        }
        return INSTANCE;
    }

    public static AnimalIslandArea getInstance() {
        if (INSTANCE == null) {
            throw new IllegalStateException("AnimalIslandArea не инициализирован. Сначала вызовите getInstance(width, height)");
        }
        return INSTANCE;
    }

    private void initializeGrid() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Gex();
            }
        }
    }

    public void addEssenceToRandomGex(Essence essence) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int x = random.nextInt(width);
        int y = random.nextInt(height);
        essence.setX(x);
        essence.setY(y);
        addEssenceToGex(essence);
    }

    public void addEssenceToGex(Essence essence) {
        synchronized (lock) {
            grid[essence.getX()][essence.getY()].add(essence);
        }
    }

    public void deleteEssenceInGex(int oldX, int oldY, Essence essence) {
        synchronized (lock) {
            grid[oldX][oldY].remove(essence);
        }
    }

    public void deleteEssenceInGex(Essence essence) {
        synchronized (lock) {
            grid[essence.getX()][essence.getY()].remove(essence);
        }
    }

    public void moveEssence(Essence essence, int oldX, int oldY) {
        synchronized (lock) {
            checkEssenceCoordinate(essence);
            deleteEssenceInGex(oldX, oldY, essence);
            addEssenceToGex(essence);
        }
    }

    private void checkEssenceCoordinate(Essence essence) {
        if (essence.getX() < 0) {
            essence.setX(width + essence.getX());
        }
        if (essence.getX() >= width) {
            essence.setX(essence.getX() - width);
        }
        if (essence.getY() < 0) {
            essence.setY(height + essence.getY());
        }
        if (essence.getY() >= height) {
            essence.setY(essence.getY() - height);
        }
    }

    public Gex getAnimalIslandGex(int x, int y) {
        return grid[x][y];
    }

    public List<Essence> getEssencesInGex(int x, int y) {
        return getAnimalIslandGex(x, y).getEssences();
    }

    public boolean isValidCoordinate(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    //сколько всего сущностей на планете
    public int getTotalEssenceCount() {
        int count = 0;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                count += grid[x][y].getEssences().size();
            }
        }
        return count;
    }

    //получаем все сущности
    public List<Essence> getAllEssence() {
        synchronized (lock) {
            List<Essence> allEssences = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    allEssences.addAll(grid[x][y].getEssences());
                }
            }
            return allEssences;
        }
    }

    public <T extends Essence> boolean hasSameTypeAnimalInGex(T clazz, int x, int y) {
        if (!isValidCoordinate(x, y)) return false;

        Gex gex = getAnimalIslandGex(x, y);
        return gex.getEssences().stream()
                .anyMatch(a ->
                        a != clazz && // Не он сам
                                a.getClass() == clazz.getClass() && // Тот же класс
                                a.getAlive().get()
                );
    }

    public <T extends Essence> int getEssenceCountByTypeInGex(Class<T> essenceClass, int x, int y) {
        if (!isValidCoordinate(x, y)) return 0;
        Gex gex = getAnimalIslandGex(x, y);
        return (int) gex.getEssences().stream()
                .filter(essenceClass::isInstance) // Фильтруем по типу
                .count();
    }
}
