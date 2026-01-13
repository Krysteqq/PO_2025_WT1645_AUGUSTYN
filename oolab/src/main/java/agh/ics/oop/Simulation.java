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

    // Wewnątrz klasy public class Simulation

    public void run() {
        int n = animals.size();
        if (n == 0 || directions.isEmpty()) {
            return;
        }

        int i = 0; // Licznik ruchów i zwierząt

        // Zmieniamy pętlę for na nieskończoną pętlę while(true)
        while (true) {
            // Wybieranie ruchu i zwierzęcia cyklicznie
            MoveDirection move = directions.get(i % directions.size()); // Używamy modulo na directions.size()
            Animal animal = animals.get(i % n);

            map.move(animal, move);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                // Obsługa przerwania (np. gdybyśmy dodali przycisk STOP)
                Thread.currentThread().interrupt();
                System.out.println("Symulacja przerwana.");
                return;
            }

            i++; // Inkrementujemy licznik
        }
    }
}