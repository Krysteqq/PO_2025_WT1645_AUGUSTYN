package agh.ics.oop.model;

import agh.ics.oop.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimulationEngine {

    private final List<Simulation> simulations;
    private final List<Thread> threads = new ArrayList<>();

    private ExecutorService pool;

    public SimulationEngine(List<Simulation> simulations) {
        this.simulations = simulations;
    }

    public void runSync() {
        for (Simulation simulation : simulations) {
            simulation.run();
        }
    }

    public void runAsync() {
        threads.clear();

        for (Simulation simulation : simulations) {
            Thread t = new Thread(simulation::run);
            threads.add(t);
            t.start();
        }
    }

    public void awaitSimulationsEnd() {
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if (pool != null) {
            try {
                pool.shutdown();
                pool.awaitTermination(10, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isTerminated() {
        return pool != null && pool.isTerminated();
    }

    public void runAsyncInThreadPool() {
        pool = Executors.newFixedThreadPool(4);

        for (Simulation simulation : simulations) {
            pool.submit(simulation::run);
        }
    }
}
