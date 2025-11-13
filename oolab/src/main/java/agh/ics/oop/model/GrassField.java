package agh.ics.oop.model;

import agh.ics.oop.Vector2d;
import agh.ics.oop.model.util.MapVisualizer;

import java.lang.Math;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.Collection;
import java.util.ArrayList;

public class GrassField extends AbstractWorldMap{
    private final int grassPoints;
    private final Map<Vector2d, Grass> grasses = new HashMap<>();
    private final Random random = new Random();

    public GrassField (int grassPoints) {
        this.grassPoints = grassPoints;
        generateGrass(grassPoints);
    }

    private void generateGrass(int n) {
        int maxCordinate = (int) Math.sqrt(n * 10);
        while (grasses.size() < n) {
            int cord_x = random.nextInt(maxCordinate + 1);
            int cord_y = random.nextInt(maxCordinate + 1);
            Vector2d position = new Vector2d(cord_x, cord_y);
            if (!grasses.containsKey(position)) {
                grasses.put(position, new Grass(position));
            }
        }
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return super.isOccupied(position) || grasses.containsKey(position);
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        WorldElement element = super.objectAt(position);
        if (element != null) {
            return element;
        }
        return grasses.get(position);
    }

    @Override
    public String toString() {
        Vector2d lowerLeft = new Vector2d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        Vector2d upperRight = new Vector2d(Integer.MIN_VALUE, Integer.MIN_VALUE);

        for (Vector2d position: animals.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(position);
            upperRight = upperRight.upperRight(position);
        }

        for (Vector2d position: grasses.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(position);
            upperRight = upperRight.upperRight(position);
        }

        return visualizer.draw(lowerLeft, upperRight);
    }

    @Override
    public Collection<WorldElement> getElements() {
        Collection<WorldElement> elements = new ArrayList<>(animals.values());
        elements.addAll(grasses.values());
        return elements;
    }
}
