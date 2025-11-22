package com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos.ControladoresCrearAsignatura;

import com.example.sistemamanejoasignaturas.ModeloMundo.Asignatura;
import com.example.sistemamanejoasignaturas.ModeloMundo.InterfazUniversidad;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class ControladorAnadirPrerrequisito {
    private InterfazUniversidad universidad;
    private String carrera;
    private Asignatura prerrequisito;


    public void anadirPrerrequisitoE(){
        //debe añadir el prerrequisito encontrado a la asignatura que abrio la ventana "añadir prerrequisito"
    }


    public void setUniversidad(InterfazUniversidad universidad, String carrera){
        this.universidad = universidad;
        this.carrera = carrera;
    }

    public Asignatura buscarPrerrequisito() {
        int codigo = Integer.parseInt(tfPrerrequisitoABuscar.getText());
        this.prerrequisito = this.universidad.buscarAsignatura(codigo, carrera, 1);
        if(this.prerrequisito != null){
            return prerrequisito;
        }else{
            System.out.println("no se digito nada");        //manejo de excepciones
        }

        return null;
    }

    public void mostrarAsignaturaE(Asignatura prerrequisito){
        tfPrerrquisitoEncontrado.setText(prerrequisito.getNombre());
    }

    @FXML
    private Button btnBuscarPrerrequisito;

    @FXML
    private TextField tfPrerrequisitoCreado;

    @FXML
    private TextField tfPrerrequisitoABuscar;

    @FXML
    private Button btnAnadirPrerrequisitoC;

    @FXML
    private Button btnAnadirPrerrequisitoE;

    @FXML
    private Button btnCrearPrerrequisito;

    @FXML
    private TextField tfPrerrquisitoEncontrado;

    @FXML
    void onActionBuscarPrerrequisito(ActionEvent event) {
        this.mostrarAsignaturaE(this.buscarPrerrequisito());
    }

    @FXML
    void btnAnadirPrerrequisitoE(ActionEvent event) {

    }

    @FXML
    void onActionCrearPrerrequisito(ActionEvent event) {

    }

    @FXML
    void onActionAnadirPrerrequisitoC(ActionEvent event) {

    }
}
