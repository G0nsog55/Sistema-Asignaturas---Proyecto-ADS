package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;

public class LoginController {

    private SceneManager sceneManager;

    @FXML
    private MenuButton roleMenuButton;

    @FXML
    private MenuItem estudianteMenuItem;

    @FXML
    private MenuItem profesorMenuItem;

    @FXML
    void OnActionLogin(ActionEvent event) {
        // Este método se puede eliminar si no lo necesitas
    }

    @FXML
    public void initialize() {
        // Configurar los eventos de los menú items
        if (estudianteMenuItem != null) {
            estudianteMenuItem.setOnAction(e -> handleEstudianteSelection());
        }
        if (profesorMenuItem != null) {
            profesorMenuItem.setOnAction(e -> handleProfesorSelection());
        }
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    private void handleEstudianteSelection() {
        roleMenuButton.setText("Estudiante");
        if (sceneManager != null) {
            sceneManager.showEstudianteScene();
        }
    }

    private void handleProfesorSelection() {
        roleMenuButton.setText("Profesor");
        if (sceneManager != null) {
            sceneManager.showProfesorScene();
        }
    }
}