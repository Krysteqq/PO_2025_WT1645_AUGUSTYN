package agh.ics.oop.model;

import agh.ics.oop.model.MoveDirection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Random;

public class MoveDirectionsGenerator implements Iterable<MoveDirection> {

    private final int count;

    public MoveDirectionsGenerator(int count) {
        this.count = count;
    }

    @Override
    public Iterator<MoveDirection> iterator() {
        return new DirectionsIterator();
    }

    private class DirectionsIterator implements Iterator<MoveDirection> {

        private final Random random = new Random();
        private int generated = 0;

        @Override
        public boolean hasNext() {
            return generated < count;
        }

        @Override
        public MoveDirection next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            generated++;

            int value = random.nextInt(4);

            return switch (value) {
                case 0 -> MoveDirection.FORWARD;
                case 1 -> MoveDirection.BACKWARD;
                case 2 -> MoveDirection.LEFT;
                default -> MoveDirection.RIGHT;
            };
        }
    }
}
