package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;

public class LoginController {

    private SceneManager sceneManager;

    @FXML
    private MenuItem estudianteMenuItem;

    @FXML
    private MenuButton MenuSeleccion;

    @FXML
    private MenuItem profesorMenuItem;

    @FXML
    void onEstudianteSelected(ActionEvent event) {
        System.out.println("Estudiante seleccionado");
            if (sceneManager != null) {
                sceneManager.showEstudianteScene();
                System.out.println("Navegando a vista del estudiante");
            }

    }

    @FXML
    void onProfesorSelected(ActionEvent event) {
        System.out.println("Profesor seleccionado");
        if (sceneManager != null) {
            sceneManager.showProfesorScene();
            System.out.println("Navegando a vista del profesor");
        }

    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }
}


