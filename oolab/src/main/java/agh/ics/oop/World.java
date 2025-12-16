package agh.ics.oop;

import agh.ics.oop.model.*;

import java.util.ArrayList;
import java.util.List;

public class World {

    public static void main(String[] args) {

        List<Simulation> simulations = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            WorldMap map = new GrassField(10);
            map.addObserver(new ConsoleMapDisplay());

            RandomPositionGenerator posGen = new RandomPositionGenerator(10, 10, 2);
            MoveDirectionsGenerator dirGen = new MoveDirectionsGenerator(20);

            List<Vector2d> positions = new ArrayList<>();
            posGen.forEach(positions::add);

            List<MoveDirection> directions = new ArrayList<>();
            dirGen.forEach(directions::add);

            simulations.add(new Simulation(positions, directions, map));
        }

        SimulationEngine engine = new SimulationEngine(simulations);

        engine.runAsyncInThreadPool();
        engine.awaitSimulationsEnd();

        System.out.println("System zakończył działanie");
    }
}
