package agh.ics.oop.model;

import static org.junit.jupiter.api.Assertions.*;

import agh.ics.oop.model.GrassField;
import agh.ics.oop.Vector2d;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collection;

class GrassFieldTest {
    @Test
    void check_canMoveTo_WhenPlaceOccupied() throws IncorrectPositionException {
        GrassField map = new GrassField(10);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);
        assertFalse(map.canMoveTo(new Vector2d(1, 2)));
    }

    @Test
    void check_PlacingAnimalToMap() throws IncorrectPositionException {
        GrassField map = new GrassField(10);
        Animal animal = new Animal(new Vector2d(1, 2));
        assertTrue(map.place(animal));
        assertTrue(map.isOccupied(new  Vector2d(1, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(1, 2)));
    }

    @Test
    void check_AnimalMovesCorrectly() throws IncorrectPositionException {
        GrassField map = new GrassField(10);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);
        map.move(animal, MoveDirection.FORWARD);
        assertEquals(new Vector2d(1, 3), animal.getPosition());
        assertNull(map.objectAt(new Vector2d(1, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(1, 3)));
    }

    @Test
    void check_PlaceIsOccupiedAndIsCorrectObjectAt() throws IncorrectPositionException {
        GrassField map = new GrassField(10);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);
        assertTrue(map.isOccupied(new Vector2d(1, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(1, 2)));
        assertNull(map.objectAt(new Vector2d(1, 3)));
    }

    @Test
    void check_IsNumberAndPlaceOfGrassCorrectlyAndAnimalOverGrass() throws IncorrectPositionException {
        GrassField map = new GrassField(10);
        int counter = 0;
        Vector2d position = new Vector2d(0, 0);

        for (int i = 0; i < 11; i++) {
            for (int j = 0; j < 11; j++) {
                if (map.objectAt(new Vector2d(i, j)) instanceof Grass) {
                    counter++;
                    position = new Vector2d(i, j);
                }
            }
        }
        assertEquals(10, counter);
        assertTrue(map.isOccupied(position));
        assertNotNull(map.objectAt(position));
        assertTrue(map.objectAt(position) instanceof Grass);

        Animal animal = new Animal(position);
        assertTrue(map.place(animal));
        assertTrue(map.isOccupied(position));
        assertTrue(map.objectAt(position) instanceof Animal);
    }

    @Test
    void check_getElements() throws IncorrectPositionException {
        GrassField map = new GrassField(10);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);

        Collection<WorldElement> elements = map.getElements();
        assertTrue(elements.contains(animal));

        boolean hasAnimal = false;
        for (WorldElement element : elements) {
            if (element instanceof Animal && element.equals(animal)) {
                hasAnimal = true;
                break;
            }
        }
        assertTrue(hasAnimal);
    }

}