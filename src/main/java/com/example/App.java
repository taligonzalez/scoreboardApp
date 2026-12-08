package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("ScoreBoard"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    // static void setRoot(String fxml) throws IOException {
    //     scene.setRoot(loadFXML(fxml));
    // }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));

        // if (App.class.getResource("scoreboard.fxml") == null) {
        //     System.err.println("FXML file not found! Check the classpath and resource path.");
        // } else {
        //     System.out.println("FXML file found at: " + App.class.getResource("scoreboard.fxml"));
        //     System.out.println("IT WORKS!!!!");
        // }

        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}