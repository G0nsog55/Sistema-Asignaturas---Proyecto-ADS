package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class LoginEstudianteController {

    private SceneManager sceneManager;

    @FXML
    private Button btnVolver;

    @FXML
    public void initialize() {
        // Configurar botón para volver al login
        if (btnVolver != null) {
            btnVolver.setOnAction(e -> volverAlLogin());
        }
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    private void volverAlLogin() {
        if (sceneManager != null) {
            sceneManager.showLoginScene();
        }
    }
}