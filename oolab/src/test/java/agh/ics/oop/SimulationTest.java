package agh.ics.oop;

import agh.ics.oop.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulationTest {
    // Jezeli chodzi o instrukcje "czy dane wejściowe podane jako tablica łańcuchów znaków są poprawnie interpretowane." to jest to
    // sprawdzane w OptionsParserTest

    @Test
    void animal_rotatesCorrectly() {
        Animal animal = new Animal(new Vector2d(2, 2));
        animal.move(MoveDirection.RIGHT);
        assertEquals(MapDirection.EAST, animal.getOrientation());

        animal.move(MoveDirection.RIGHT);
        assertEquals(MapDirection.SOUTH, animal.getOrientation());

        animal.move(MoveDirection.LEFT);
        assertEquals(MapDirection.EAST, animal.getOrientation());
    }

    @Test
    void animal_movesToCorrectPosition() {
        Animal animal = new Animal(new Vector2d(2, 2));
        animal.move(MoveDirection.FORWARD);
        assertEquals(new Vector2d(2, 3), animal.getPosition());

        animal.move(MoveDirection.RIGHT);
        animal.move(MoveDirection.FORWARD);
        assertEquals(new Vector2d(3, 3), animal.getPosition());
    }

    @Test
    void testAnimalDoesNotGoOutsideMap() {
        Animal northAnimal = new Animal(new Vector2d(2, 4));
        northAnimal.move(MoveDirection.FORWARD);
        assertEquals(new Vector2d(2, 4), northAnimal.getPosition());

        Animal southAnimal = new Animal(new Vector2d(2, 0));
        southAnimal.move(MoveDirection.BACKWARD);
        assertEquals(new Vector2d(2, 0), southAnimal.getPosition());

        Animal westAnimal = new Animal(new Vector2d(0, 2));
        westAnimal.move(MoveDirection.LEFT);
        westAnimal.move(MoveDirection.FORWARD);
        assertEquals(new Vector2d(0, 2), westAnimal.getPosition());

        Animal eastAnimal = new Animal(new Vector2d(4, 2));
        eastAnimal.move(MoveDirection.RIGHT);
        eastAnimal.move(MoveDirection.FORWARD);
        assertEquals(new Vector2d(4, 2), eastAnimal.getPosition());
    }

    @Test
    void simulation_runsCorrectlyForMultipleAnimals() {
        List<Vector2d> positions = List.of(
                new Vector2d(2, 2),
                new Vector2d(3, 4)
        );

        String[] movesInput = {"f", "b", "r", "l"};
        List<MoveDirection> moves = OptionsParser.parse(movesInput);

        Simulation simulation = new Simulation(positions, moves);
        simulation.run();

        Animal first = simulation.getAnimals().get(0);
        Animal second = simulation.getAnimals().get(1);

        assertEquals(new Vector2d(2, 3), first.getPosition());
        assertEquals(MapDirection.EAST, first.getOrientation());

        assertEquals(new Vector2d(3, 3), second.getPosition());
        assertEquals(MapDirection.WEST, second.getOrientation());
    }

    @Test
    void testEmptyDirections() {
        List<Vector2d> positions = List.of(new Vector2d(2, 2));

        String[] movesInput = {};
        List<MoveDirection> moves = OptionsParser.parse(movesInput);

        Simulation simulation = new Simulation(positions, moves);
        simulation.run();

        Animal animal = simulation.getAnimals().get(0);
        assertEquals(new Vector2d(2, 2), animal.getPosition());
    }

    @Test
    void testEmptyPositions() {
        String[] movesInput = {"f", "l"};
        List<MoveDirection> moves = OptionsParser.parse(movesInput);

        Simulation simulation = new Simulation(List.of(), moves);
        simulation.run();

        assertTrue(simulation.getAnimals().isEmpty());
    }

    @Test
    void testEmptyPositionsAndDirections() {
        String[] movesInput = {};
        List<MoveDirection> moves = OptionsParser.parse(movesInput);

        Simulation simulation = new Simulation(List.of(), moves);
        simulation.run();

        assertTrue(simulation.getAnimals().isEmpty());
    }
}
