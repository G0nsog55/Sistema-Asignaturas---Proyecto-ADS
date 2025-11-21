package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.event.ActionEvent;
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

//package com;
//
//
//public class LoginEstudianteController {
//
//    @FXML
//    void btnVolver(ActionEvent event) {
//
//    }
//
//}
//

//public class LoginProfesorController {
//
//    private SceneManager sceneManager;
//
//    @FXML
//    private Button btnVolver;
//
//    @FXML
//    private Button btnDirector;
//
//    @FXML
//    private Button btnProfesor;
//
//    public void setSceneManager(SceneManager sceneManager) {
//        this.sceneManager = sceneManager;
//    }
//
//    @FXML
//    void OnVolver(ActionEvent event) {  // Cambiado a "OnVolver" con V mayúscula
//        if (sceneManager != null) {
//            sceneManager.showLoginScene();
//        }
//    }
//
//    @FXML
//    void OnDirector(ActionEvent event) {
//        System.out.println("Director seleccionado");
//        if (sceneManager != null) {
//            System.out.println("Navegando a vista de Director");
//        }
//    }
//
//    @FXML
//    void OnProfesor(ActionEvent event) {
//        System.out.println("Profesor normal seleccionado");
//        if (sceneManager != null) {
//            System.out.println("Navegando a vista de Profesor Normal");
//        }
//    }
//}
