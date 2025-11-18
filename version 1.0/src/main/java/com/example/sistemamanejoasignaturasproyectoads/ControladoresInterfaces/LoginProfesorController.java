package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class LoginProfesorController {

    private SceneManager sceneManager;

    @FXML
    private Button btnVolver;

    @FXML
    public void initialize() {
        btnVolver.setOnAction(e -> volverAlLogin());
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    private void volverAlLogin() {
        sceneManager.showLoginScene();
    }
}