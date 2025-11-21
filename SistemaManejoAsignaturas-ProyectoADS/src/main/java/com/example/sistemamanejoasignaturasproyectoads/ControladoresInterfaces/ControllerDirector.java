package com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;

import com.example.sistemamanejoasignaturasproyectoads.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ControllerDirector {

    private SceneManager sceneManager;

    @FXML
    private Button btconsultarAsignatura;

    @FXML
    private Button btcrearAsignatura;

    @FXML
    private Button btgenerarNomnia;

    @FXML
    private Button btcrearClase;

    @FXML
    private Button btconsultarClase;

    @FXML
    void OnActiongenerarNomina(ActionEvent event) {

    }

    @FXML
    void OnActioncrearClase(ActionEvent event) {

    }

    @FXML
    void OnActionconsultarAsignatura(ActionEvent event) {

    }

    @FXML
    void OnActioncrearAsignatura(ActionEvent event) {

    }

    @FXML
    void OnActionconsultarClase(ActionEvent event) {

    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

}
