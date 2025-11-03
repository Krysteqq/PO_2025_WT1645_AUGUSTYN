package agh.ics.oop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector2dTest {

    @Test
    void CheckToString() {
        Vector2d v = new Vector2d(1, 2);
        assertEquals("(1,2)", v.toString());
    }

    @Test
    void CheckPrecedes() {
        Vector2d v1 = new Vector2d(1, 2);
        Vector2d v2 = new Vector2d(3, 4);
        assertTrue(v1.precedes(v2));
        assertFalse(v2.precedes(v1));
    }

    @Test
    void CheckFollows() {
        Vector2d v1 = new Vector2d(1, 2);
        Vector2d v2 = new Vector2d(3, 4);
        assertTrue(v2.follows(v1));
        assertFalse(v1.follows(v2));
    }

    @Test
    void CheckAdd() {
        Vector2d v1 = new Vector2d(1, 2);
        Vector2d v2 = new Vector2d(3, 4);
        assertEquals(new Vector2d(4, 6), v1.add(v2));
    }

    @Test
    void CheckSubtract() {
        Vector2d v1 = new Vector2d(1, 2);
        Vector2d v2 = new Vector2d(3, 4);
        assertEquals(new Vector2d(-2, -2), v1.subtract(v2));
    }

    @Test
    void CheckUpperRight() {
        Vector2d v1 = new Vector2d(3, 7);
        Vector2d v2 = new Vector2d(2, 9);
        assertEquals(new Vector2d(3, 9), v1.upperRight(v2));
    }

    @Test
    void CheckLowerLeft() {
        Vector2d v1 = new Vector2d(3, 7);
        Vector2d v2 = new Vector2d(4, 10);
        assertEquals(new Vector2d(3, 7), v1.lowerLeft(v2));
    }

    @Test
    void CheckOpposite() {
        Vector2d v1 = new Vector2d(3, 7);
        assertEquals(new Vector2d(-3, -7), v1.opposite());
    }

    @Test
    void CheckEquals() {
        Vector2d v1 = new Vector2d(1, 2);
        Vector2d v2 = new Vector2d(3, 4);
        Vector2d v3 = new Vector2d(1, 2);
        assertTrue(v1.equals(v1));
        assertFalse(v1.equals(v2));
        assertTrue(v1.equals(v3));
        assertFalse(v1.equals(null));
        assertFalse(v1.equals("string"));
    }
}