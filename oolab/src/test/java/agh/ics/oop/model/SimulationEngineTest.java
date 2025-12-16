package agh.ics.oop;

import agh.ics.oop.model.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulationEngineTest {

    @Test
    void testRunSyncCompletes() {
        List<Simulation> simulations = prepareSimulations();
        SimulationEngine engine = new SimulationEngine(simulations);
        assertDoesNotThrow(engine::runSync);
    }

    @Test
    void testRunAsyncCompletes() {
        List<Simulation> simulations = prepareSimulations();
        SimulationEngine engine = new SimulationEngine(simulations);
        engine.runAsync();
        assertDoesNotThrow(engine::awaitSimulationsEnd);
    }

    @Test
    void testRunAsyncInThreadPoolCompletes() {
        List<Simulation> simulations = prepareSimulations();
        SimulationEngine engine = new SimulationEngine(simulations);
        engine.runAsyncInThreadPool();
        assertDoesNotThrow(engine::awaitSimulationsEnd);
    }

    private List<Simulation> prepareSimulations() {
        List<Simulation> simulations = new ArrayList<>();

        WorldMap map1 = new GrassField(5);
        map1.addObserver(new ConsoleMapDisplay());

        WorldMap map2 = new RectangularMap(5,5);
        map2.addObserver(new ConsoleMapDisplay());

        List<Vector2d> positions1 = List.of(new Vector2d(1,1));
        List<MoveDirection> moves1 = List.of(MoveDirection.FORWARD, MoveDirection.RIGHT);

        List<Vector2d> positions2 = List.of(new Vector2d(0,0));
        List<MoveDirection> moves2 = List.of(MoveDirection.FORWARD, MoveDirection.LEFT);

        simulations.add(new Simulation(positions1, moves1, map1));
        simulations.add(new Simulation(positions2, moves2, map2));

        return simulations;
    }
}
