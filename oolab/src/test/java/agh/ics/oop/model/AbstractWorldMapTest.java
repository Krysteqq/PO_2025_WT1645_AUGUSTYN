package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import agh.ics.oop.Vector2d;

import static org.junit.jupiter.api.Assertions.*;

class AbstractWorldMapTest {

    @Test
    void check_AddingObserverCorrectly() {
        GrassField map = new GrassField(0);
        map.addObserver(new ConsoleMapDisplay());
        assertEquals(1, map.sizeObservers());
    }

    @Test
    void check_RemovingObserverCorrectly() {
        GrassField map = new GrassField(0);
        List<MapChangeListener> observers = List.of(new ConsoleMapDisplay());
        map.removeObserver(new ConsoleMapDisplay());
        assertEquals(0, map.sizeObservers());
    }

}