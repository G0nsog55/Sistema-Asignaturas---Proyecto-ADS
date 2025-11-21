package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class LoginProfesorController {

    private SceneManager sceneManager;

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    @FXML
    void OnVolver(ActionEvent event) {  // Cambiado a "OnVolver" con V mayúscula
        if (sceneManager != null) {
            sceneManager.showLoginScene();
        }
    }

    @FXML
    void OnDirector(ActionEvent event) {
        System.out.println("Director seleccionado");
        if (sceneManager != null) {
            sceneManager.showDirectorScene();
            System.out.println("Navegando a vista de Director");
        }
    }

    @FXML
    void OnProfesor(ActionEvent event) {
        System.out.println("Profesor normal seleccionado");
        if (sceneManager != null) {
            System.out.println("Navegando a vista de Profesor Normal");
        }
    }
}