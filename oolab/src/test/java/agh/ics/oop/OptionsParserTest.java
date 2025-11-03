package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OptionsParserTest {

    @Test
    void CheckOptionsParser() {
        String[] array1 = {"f", "b", "g", "h", "r", "l"};
        MoveDirection[] expected = {MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.RIGHT, MoveDirection.LEFT};
        MoveDirection[] result = OptionsParser.parse(array1);
        assertArrayEquals(expected, result);

        assertArrayEquals(new MoveDirection[]{}, OptionsParser.parse(new String[]{}));

        String[] array2 = {"x", "y", "z"};
        assertArrayEquals(new MoveDirection[]{}, OptionsParser.parse(array2));


    }

}