package agh.ics.oop.model;

import agh.ics.oop.Vector2d;

import java.util.Iterator;
import java.util.Random;

public class RandomPositionGenerator implements Iterable<Vector2d> {
    private final int width;
    private final int height;
    private final int count;

    public RandomPositionGenerator(int width, int height, int count) {
        this.width = width;
        this.height = height;
        this.count = count;
    }

    @Override
    public Iterator<Vector2d> iterator() {
        return new PositionIterator();
    }

    private class PositionIterator implements Iterator<Vector2d> {
        private final Random random = new Random();
        private final int total = (width + 1) * (height + 1);

        private final int[] pool = new int[total];
        private int generated = 0;

        PositionIterator() {
            for (int i = 0; i < total; i++) {
                pool[i] = i;
            }
        }

        @Override
        public boolean hasNext() {
            return generated < count;
        }

        @Override
        public Vector2d next() {
            if (!hasNext()) {
                return null;
            }

            int remaining = total - 1 - generated;
            int index = random.nextInt(remaining + 1);

            int value = pool[index];

            pool[index] = pool[remaining];
            pool[remaining] = value;

            generated++;

            int x = value % (width + 1);
            int y = value / (width + 1);

            return new Vector2d(x, y);
        }
    }
}
