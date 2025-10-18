package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;

public class OptionsParser {

    public static MoveDirection[] parse(String[] args) {

        int size = 0;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("f") || args[i].equals("b") || args[i].equals("r") || args[i].equals("l")) {
                size++;
            }
        }

        MoveDirection[] result = new MoveDirection[size];
        int index = 0;

        for (String arg: args) {
            switch (arg) {
                case "f" -> result[index++] = MoveDirection.FORWARD;
                case "b" -> result[index++] = MoveDirection.BACKWARD;
                case "r" -> result[index++] = MoveDirection.RIGHT;
                case "l" -> result[index++] = MoveDirection.LEFT;
                default -> {}

            }
        }
        return result;
    }

}
