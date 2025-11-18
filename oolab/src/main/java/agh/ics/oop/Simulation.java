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
            if (map.place(animal)) {
                animals.add(animal);
            } else {
                System.out.println("Nie można umieścić zwierzęcia na pozycji " + position);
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
            System.out.println("\nRuch " + (i + 1) + ": " + move);
            System.out.println(map);
        }
    }
}
