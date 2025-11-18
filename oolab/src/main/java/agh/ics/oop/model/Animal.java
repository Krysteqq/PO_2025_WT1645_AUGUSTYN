package agh.ics.oop.model;

import agh.ics.oop.MapDirection;
import agh.ics.oop.Vector2d;

public class Animal {
    private MapDirection orientation;
    private Vector2d position;

    public Animal() {
        this.orientation = MapDirection.NORTH;
        this.position = new Vector2d(2, 2);
    }
    public Animal(Vector2d position) {
        this.orientation = MapDirection.NORTH;
        this.position = position;
    }

    public MapDirection getOrientation() {
        return orientation;
    }

    public Vector2d getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return ("Position: " + position + ", Orientation: " + orientation);
    }

    public boolean isAt(Vector2d position) {
        return this.position != null && this.position.equals(position);
    }

    public void move(MoveDirection moveDirection) {
        switch (moveDirection) {
            case RIGHT -> this.orientation = this.orientation.next();
            case LEFT -> this.orientation = this.orientation.previous();
            case FORWARD -> {
                Vector2d new_position = this.position.add(this.orientation.toUnitVector());
                if (new_position.getX() >= 0 && new_position.getX() <= 4 && new_position.getY() >= 0 && new_position.getY() <= 4) {
                    this.position = new_position;
                }
            }
            case BACKWARD -> {
                Vector2d new_position = this.position.subtract(this.orientation.toUnitVector());
                if (new_position.getX() >= 0 && new_position.getX() <= 4 && new_position.getY() >= 0 && new_position.getY() <= 4) {
                    this.position = new_position;
                }
            }
        }
    }

}
