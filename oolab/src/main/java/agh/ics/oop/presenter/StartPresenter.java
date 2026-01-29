package agh.ics.oop.presenter;

import agh.ics.oop.OptionsParser;
import agh.ics.oop.Simulation;
import agh.ics.oop.Vector2d;
import agh.ics.oop.model.GrassField;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.WorldMap;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class StartPresenter {

    @FXML
    private TextField movesField;

    @FXML
    private Label errorLabel;

    @FXML
    public void onSimulationStartClicked() {
        String inputMoves = movesField.getText();

        try {
            String[] movesArray = inputMoves.split(" ");
            List<MoveDirection> directions = OptionsParser.parse(movesArray);

            WorldMap worldMap = new GrassField(10);

            List<Vector2d> initialPositions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));

            Simulation simulation = new Simulation(initialPositions, directions, worldMap);

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getClassLoader().getResource("simulation.fxml"));
            BorderPane viewRoot = loader.load();

            SimulationPresenter presenter = loader.getController();
            presenter.setWorldMap(worldMap);
            presenter.setSimulation(simulation);
            Stage stage = new Stage();
            configureStage(stage, viewRoot);
            stage.show();

            presenter.runSimulation();

            errorLabel.setText("");

        } catch (IllegalArgumentException e) {
            errorLabel.setText("Błędne ruchy: " + e.getMessage());
        } catch (IOException e) {
            errorLabel.setText("Błąd pliku FXML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void configureStage(Stage primaryStage, BorderPane viewRoot) {
        var scene = new Scene(viewRoot);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Symulacja - Okno " + primaryStage.hashCode());
        primaryStage.minWidthProperty().bind(viewRoot.minWidthProperty());
        primaryStage.minHeightProperty().bind(viewRoot.minHeightProperty());
    }
}