package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class OptionsParserTest {

    @Test
    void CheckOptionsParser() {
        String[] array1 = {"f", "b", "g", "h", "r", "l", "f"};

        List <MoveDirection> expected = new ArrayList <>(
                List.of(MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.RIGHT, MoveDirection.LEFT, MoveDirection.FORWARD)
        );
        List <MoveDirection> result = OptionsParser.parse(array1);

        assertEquals(expected, result);
        assertEquals(List.of(), OptionsParser.parse(new String[]{}));

        String[] array2 = {"g", "h", "i"};
        assertEquals(List.of(),  OptionsParser.parse(array2));


    }

}