package agh.ics.oop;

import agh.ics.oop.model.*;
import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private final List<MoveDirection> directions;
    private final List<Animal> animals = new ArrayList<>();
    private final WorldMap map;

    public Simulation(List<Vector2d> positions, List<MoveDirection> moves, WorldMap map) {
        this.directions = moves;
        this.map = map;

        for (Vector2d position : positions) {
            Animal animal = new Animal(position);
            try {
                map.place(animal);
                animals.add(animal);
            } catch (IncorrectPositionException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void run() {
        int n = animals.size();
        if (n == 0) {
            return;
        }

        for (int i = 0; i < directions.size(); i++) {
            MoveDirection move = directions.get(i);
            Animal animal = animals.get(i % n);
            map.move(animal, move);
        }
    }
}
