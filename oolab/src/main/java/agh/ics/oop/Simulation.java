package agh.ics.oop;

import agh.ics.oop.model.*;
import agh.ics.oop.Vector2d;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private final List<MoveDirection> directions;
    private final List <Animal> animals = new ArrayList<>();

    public List<Animal> getAnimals() {
        return animals;
    }

    public Simulation(List<Vector2d> positions, List<MoveDirection> moves) {
        this.directions = moves;
        for (Vector2d position: positions) {
            animals.add(new Animal(position));
        }
    }

    public void run() {
        int n = animals.size();
        if (n == 0) return;

        for (int i = 0; i < directions.size(); i++) {
            MoveDirection move = directions.get(i);
            Animal animal = animals.get(i % n);
            animal.move(move);
            System.out.println("Zwierzę " + (i % n) + ": " + animal.toString());
        }
    }
}
