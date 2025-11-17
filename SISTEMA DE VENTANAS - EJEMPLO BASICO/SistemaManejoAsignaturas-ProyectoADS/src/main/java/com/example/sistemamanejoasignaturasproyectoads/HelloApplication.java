package com.example.sistemamanejoasignaturasproyectoads;

import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private SceneManager sceneManager;

    @Override
    public void start(Stage primaryStage) {
        sceneManager = new SceneManager(primaryStage);
        sceneManager.showLoginScene(); // Cambié el nombre a showLoginScene

        primaryStage.setTitle("Sistema Universitario");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}