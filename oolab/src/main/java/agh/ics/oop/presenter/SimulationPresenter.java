package agh.ics.oop.presenter;

import agh.ics.oop.Simulation;
import agh.ics.oop.model.SimulationEngine;
import agh.ics.oop.Vector2d;
import agh.ics.oop.model.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.util.List;

public class SimulationPresenter implements MapChangeListener {

    @FXML
    private Label moveInfoLabel;

    @FXML
    private Canvas mapCanvas;

    private WorldMap worldMap;
    private Simulation simulation;

    // Stałe rozmiary
    private static final double CELL_WIDTH = 40;
    private static final double CELL_HEIGHT = 40;

    public void setWorldMap(WorldMap map) {
        this.worldMap = map;
        map.addObserver(this);
    }

    public void setSimulation(Simulation simulation) {
        this.simulation = simulation;
    }

    public void runSimulation() {
        if (simulation != null) {
            SimulationEngine engine = new SimulationEngine(List.of(simulation));
            engine.runAsyncInThreadPool();
        }
    }

    @Override
    public void mapChanged(WorldMap map, String message) {
        Platform.runLater(() -> {
            moveInfoLabel.setText(message);
            drawMap();
        });
    }

    public void drawMap() {
        if (worldMap == null) return;
        Boundary bounds = worldMap.getCurrentBounds();
        Vector2d lowerLeft = bounds.lowerLeft();
        Vector2d upperRight = bounds.upperRight();

        int gridWidth = upperRight.getX() - lowerLeft.getX() + 2;
        int gridHeight = upperRight.getY() - lowerLeft.getY() + 2;

        mapCanvas.setWidth(gridWidth * CELL_WIDTH);
        mapCanvas.setHeight(gridHeight * CELL_HEIGHT);

        GraphicsContext gc = mapCanvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, mapCanvas.getWidth(), mapCanvas.getHeight());

        drawGrid(gc, gridWidth, gridHeight);
        drawAxis(gc, lowerLeft, upperRight);
        drawElements(gc, lowerLeft, upperRight);
    }

    private void drawGrid(GraphicsContext gc, int width, int height) {
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2.0);
        for (int i = 0; i <= width; i++) gc.strokeLine(i * CELL_WIDTH, 0, i * CELL_WIDTH, height * CELL_HEIGHT);
        for (int j = 0; j <= height; j++) gc.strokeLine(0, j * CELL_HEIGHT, width * CELL_WIDTH, j * CELL_HEIGHT);
    }

    private void drawAxis(GraphicsContext gc, Vector2d lowerLeft, Vector2d upperRight) {
        gc.setFill(Color.BLACK);
        gc.setFont(new Font("Arial", 16));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.fillText("y/x", CELL_WIDTH / 2, CELL_HEIGHT / 2);

        for (int i = 0; i <= upperRight.getX() - lowerLeft.getX(); i++) {
            gc.fillText(String.valueOf(lowerLeft.getX() + i), (i + 1) * CELL_WIDTH + (CELL_WIDTH / 2), CELL_HEIGHT / 2);
        }
        for (int i = 0; i <= upperRight.getY() - lowerLeft.getY(); i++) {
            gc.fillText(String.valueOf(upperRight.getY() - i), CELL_WIDTH / 2, (i + 1) * CELL_HEIGHT + (CELL_HEIGHT / 2));
        }
    }

    private void drawElements(GraphicsContext gc, Vector2d lowerLeft, Vector2d upperRight) {
        gc.setFont(new Font("Arial", 25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);

        for (WorldElement element : worldMap.getElements()) {
            Vector2d position = element.getPosition();
            double drawX = (position.getX() - lowerLeft.getX() + 1) * CELL_WIDTH;
            double drawY = (upperRight.getY() - position.getY() + 1) * CELL_HEIGHT;

            if (element instanceof Grass) {
                gc.setFill(Color.GREEN);
            } else {
                gc.setFill(Color.RED);
            }

            gc.fillText(element.toString(), drawX + (CELL_WIDTH / 2), drawY + (CELL_HEIGHT / 2));
        }
    }
}