package agh.ics.oop.model;

import static org.junit.jupiter.api.Assertions.*;

import agh.ics.oop.model.RectangularMap;
import agh.ics.oop.Vector2d;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collection;

class RectangularMapTest {

    @Test
    void check_canMoveTo_OutsideBoundaries() {
        RectangularMap map = new RectangularMap(5, 5);
        assertFalse(map.canMoveTo(new Vector2d(-3, 0)));
        assertFalse(map.canMoveTo(new Vector2d(0, -5)));
        assertFalse(map.canMoveTo(new Vector2d(2, 6)));
        assertFalse(map.canMoveTo(new Vector2d(6, 2)));
    }

    @Test
    void check_canMoveTo_WhenPlaceOccupied() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);
        assertFalse(map.canMoveTo(new Vector2d(1, 2)));
    }

    @Test
    void check_PlacingAnimalToMap() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 2));
        assertTrue(map.place(animal));
        assertTrue(map.isOccupied(new  Vector2d(1, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(1, 2)));
    }

    @Test
    void placeThrowsExceptionOnInvalidPosition() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(10, 10));

        assertThrows(IncorrectPositionException.class, () -> map.place(animal));
    }


    @Test
    void check_AnimalMovesCorrectly() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);

        map.move(animal, MoveDirection.FORWARD);
        assertEquals(new Vector2d(1, 3), animal.getPosition());
        assertNull(map.objectAt(new Vector2d(1, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(1, 3)));
    }

    @Test
    void check_PlaceIsOccupiedAndIsCorrectObjectAt() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);
        assertTrue(map.isOccupied(new Vector2d(1, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(1, 2)));
        assertNull(map.objectAt(new Vector2d(1, 3)));
    }

    @Test
    void check_getElements_RectangularMap() throws IncorrectPositionException {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 2));
        map.place(animal);

        Collection<WorldElement> elements = map.getElements();
        assertEquals(1, elements.size());
        assertTrue(elements.contains(animal));
    }

}
