package agh.ics.oop.presenter;

import agh.ics.oop.OptionsParser;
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
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.util.List;

public class SimulationPresenter implements MapChangeListener {

    @FXML
    private Label moveInfoLabel;

    @FXML
    private TextField moveListTextField;

    @FXML
    private Canvas mapCanvas;

    private SimulationEngine engine;
    private WorldMap worldMap;

    private static final double CELL_WIDTH = 50;
    private static final double CELL_HEIGHT = 50;


    public void setWorldMap(WorldMap map) {
        this.worldMap = map;
        map.addObserver(this);
    }

    @Override
    public void mapChanged(WorldMap map, String message) {
        Platform.runLater(() -> {
            moveInfoLabel.setText(message);
            drawMap();
        });
    }

    @FXML
    public void onSimulationStartClicked() {
        if (engine != null && !engine.isTerminated()) {
            moveInfoLabel.setText("Symulacja już trwa!");
            return;
        }

        String inputMoves = moveListTextField.getText();
        try {
            String[] movesArray = inputMoves.split(" ");
            List<MoveDirection> directions = OptionsParser.parse(movesArray);

            WorldMap newMap = new GrassField(10);
            setWorldMap(newMap);

            List<Vector2d> initialPositions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));

            Simulation simulation = new Simulation(initialPositions, directions, worldMap);
            engine = new SimulationEngine(List.of(simulation));
            engine.runAsyncInThreadPool();

            moveListTextField.clear();
            drawMap();

        } catch (IllegalArgumentException e) {
            moveInfoLabel.setText("Błąd danych: " + e.getMessage());
        } catch (Exception e) {
            moveInfoLabel.setText("Wystąpił błąd: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void drawMap() {
        Boundary bounds = worldMap.getCurrentBounds();
        Vector2d lowerLeft = bounds.lowerLeft();
        Vector2d upperRight = bounds.upperRight();

        int gridWidth = upperRight.getX() - lowerLeft.getX() + 2;
        int gridHeight = upperRight.getY() - lowerLeft.getY() + 2;

        mapCanvas.setWidth(gridWidth * CELL_WIDTH);
        mapCanvas.setHeight(gridHeight * CELL_HEIGHT);

        GraphicsContext gc = mapCanvas.getGraphicsContext2D();

        clearGrid(gc);
        drawGrid(gc, gridWidth, gridHeight);
        drawAxis(gc, lowerLeft, upperRight);
        drawElements(gc, lowerLeft, upperRight);
    }

    private void clearGrid(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, mapCanvas.getWidth(), mapCanvas.getHeight());
    }

    private void drawGrid(GraphicsContext gc, int width, int height) {
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2.0);

        for (int i = 0; i <= width; i++) {
            gc.strokeLine(i * CELL_WIDTH, 0, i * CELL_WIDTH, height * CELL_HEIGHT);
        }
        for (int j = 0; j <= height; j++) {
            gc.strokeLine(0, j * CELL_HEIGHT, width * CELL_WIDTH, j * CELL_HEIGHT);
        }
    }

    private void drawAxis(GraphicsContext gc, Vector2d lowerLeft, Vector2d upperRight) {
        gc.setFill(Color.BLACK);
        gc.setFont(new Font("Arial", 16));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);

        gc.fillText("y/x", CELL_WIDTH / 2, CELL_HEIGHT / 2);

        for (int i = 0; i <= upperRight.getX() - lowerLeft.getX(); i++) {
            int value = lowerLeft.getX() + i;
            double x = (i + 1) * CELL_WIDTH + (CELL_WIDTH / 2);
            double y = CELL_HEIGHT / 2;
            gc.fillText(String.valueOf(value), x, y);
        }

        for (int i = 0; i <= upperRight.getY() - lowerLeft.getY(); i++) {
            int value = upperRight.getY() - i;
            double x = CELL_WIDTH / 2;
            double y = (i + 1) * CELL_HEIGHT + (CELL_HEIGHT / 2);
            gc.fillText(String.valueOf(value), x, y);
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

            gc.setFill(Color.RED);

            if (element instanceof Grass) {
                gc.setFill(Color.RED);
            }

            gc.fillText(element.toString(), drawX + (CELL_WIDTH / 2), drawY + (CELL_HEIGHT / 2));
        }
    }
}