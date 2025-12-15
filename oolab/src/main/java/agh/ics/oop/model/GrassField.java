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
        super();
        this.grassPoints = grassPoints;
        generateGrass(grassPoints);
    }

    private void generateGrass(int n) {
        int maxCoordinate = (int) Math.sqrt(n * 10);
        RandomPositionGenerator generator = new RandomPositionGenerator(maxCoordinate, maxCoordinate, n);

        for (Vector2d position : generator) {
            grasses.put(position, new Grass(position));
        }
    }

    @Override
    public void move(Animal animal, MoveDirection direction) {
        super.move(animal, direction);

        Vector2d position = animal.getPosition();

        if (grasses.containsKey(position)) {
            grasses.remove(position);

            mapChanged("Zwierzak zjadł trawę na pozycji " + position);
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
    public Collection<WorldElement> getElements() {
        Collection<WorldElement> elements = new ArrayList<>(animals.values());
        elements.addAll(grasses.values());
        return elements;
    }

    @Override
    public Boundary getCurrentBounds() {
        Vector2d lowerLeft = new Vector2d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        Vector2d upperRight = new Vector2d(Integer.MIN_VALUE, Integer.MIN_VALUE);

        for (Vector2d pos : animals.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(pos);
            upperRight = upperRight.upperRight(pos);
        }
        for (Vector2d pos : grasses.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(pos);
            upperRight = upperRight.upperRight(pos);
        }
        return new Boundary(lowerLeft, upperRight);
    }

}
