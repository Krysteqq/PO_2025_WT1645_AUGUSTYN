package agh.ics.oop;

import agh.ics.oop.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulationTest {

    @Test
    void animal_rotatesCorrectly() {
        Animal animal = new Animal(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);

        animal.move(MoveDirection.RIGHT, map);
        assertEquals(MapDirection.EAST, animal.getOrientation());

        animal.move(MoveDirection.RIGHT, map);
        assertEquals(MapDirection.SOUTH, animal.getOrientation());

        animal.move(MoveDirection.LEFT, map);
        assertEquals(MapDirection.EAST, animal.getOrientation());
    }

    @Test
    void animal_movesToCorrectPositionWithinMap() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);

        animal.move(MoveDirection.FORWARD, map);
        assertEquals(new Vector2d(2, 3), animal.getPosition());

        animal.move(MoveDirection.RIGHT, map);
        animal.move(MoveDirection.FORWARD, map);
        assertEquals(new Vector2d(3, 3), animal.getPosition());
    }

    @Test
    void animal_doesNotMoveOutsideMap() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);

        Animal northAnimal = new Animal(new Vector2d(2, 5));
        map.place(northAnimal);
        northAnimal.move(MoveDirection.FORWARD, map);
        assertEquals(new Vector2d(2, 5), northAnimal.getPosition());

        Animal southAnimal = new Animal(new Vector2d(2, 0));
        map.place(southAnimal);
        southAnimal.move(MoveDirection.BACKWARD, map);
        assertEquals(new Vector2d(2, 0), southAnimal.getPosition());
    }

    @Test
    void simulation_movesMultipleAnimalsCorrectly() {
        List<Vector2d> positions = List.of(
                new Vector2d(2, 2),
                new Vector2d(3, 4)
        );
        String[] movesInput = {"f", "b", "r", "l"};
        List<MoveDirection> moves = OptionsParser.parse(movesInput);

        RectangularMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();

        WorldElement firstElement = map.objectAt(new Vector2d(2, 3));
        assertNotNull(firstElement);
        assertTrue(firstElement instanceof Animal);
        Animal first = (Animal) firstElement;
        assertEquals(MapDirection.EAST, first.getOrientation());

        WorldElement secondElement = map.objectAt(new Vector2d(3, 3));
        assertNotNull(secondElement);
        assertTrue(secondElement instanceof Animal);
        Animal second = (Animal) secondElement;
        assertEquals(MapDirection.WEST, second.getOrientation());
    }

    @Test
    void simulation_withEmptyDirections() {
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        List<MoveDirection> moves = List.of();

        RectangularMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();

        WorldElement elem = map.objectAt(new Vector2d(2, 2));
        assertNotNull(elem);
        assertTrue(elem instanceof Animal);
        Animal animal = (Animal) elem;
        assertEquals(new Vector2d(2, 2), animal.getPosition());
    }

    @Test
    void simulation_withEmptyPositions() {
        List<MoveDirection> moves = List.of(MoveDirection.FORWARD, MoveDirection.LEFT);

        RectangularMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(List.of(), moves, map);
        simulation.run();

        for (int x = 0; x <= 5; x++) {
            for (int y = 0; y <= 5; y++) {
                assertNull(map.objectAt(new Vector2d(x, y)));
            }
        }
    }

    @Test
    void simulation_withEmptyPositionsAndDirections() {
        RectangularMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(List.of(), List.of(), map);
        simulation.run();

        for (int x = 0; x <= 5; x++) {
            for (int y = 0; y <= 5; y++) {
                assertNull(map.objectAt(new Vector2d(x, y)));
            }
        }
    }
}
