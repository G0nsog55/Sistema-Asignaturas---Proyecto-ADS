package com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos;

import com.example.sistemamanejoasignaturas.Listeners.ListenerCrearAsignatura;
import com.example.sistemamanejoasignaturas.ModeloMundo.Asignatura;
import com.example.sistemamanejoasignaturas.ModeloMundo.InterfazUniversidad;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ControladorCrearAsignatura {
    private InterfazUniversidad universidad;
    private Asignatura asignatura;
    private String carrera;
    private ListenerCrearAsignatura listener;

    public void setlistener(ListenerCrearAsignatura listener) {
        this.listener = listener;
    }

    public void setUniversidad(InterfazUniversidad universidad, String carrera){
        this.universidad = universidad;
        this.carrera = carrera;
    }

    public void crearAsignatura(){
        int codigo = Integer.parseInt(tfCodigoAsignatura.getText());
        int creditos = Integer.parseInt(tfCreditos.getText());
        String requisitoIngles = cbRequisitoIngles.getValue();
        boolean ingles = false;
        if(requisitoIngles.equalsIgnoreCase("Si")){
            ingles = true;
        }

        this.asignatura = new Asignatura(tfNombreAsignatura.getText(), codigo, creditos, ingles, tfDepartamento.getText());

        this.universidad.crearAsignatura(asignatura, this.carrera);
    }

    public void llenarOpcionesIngles(){
        ObservableList<String> opciones = FXCollections.observableArrayList("Si", "No");
        cbRequisitoIngles.setItems(opciones);
    }

    @FXML
    private TextField tfNombreAsignatura;

    @FXML
    private TextField tfCodigoAsignatura;

    @FXML
    private TextField tfNombreProfesor;

    @FXML
    private TableColumn<?, ?> colPrerrequisitos;

    @FXML
    private Button btnAnadirProfe;

    @FXML
    private TableView<?> tableClases;

    @FXML
    private TableColumn<?, ?> colCodigoProfe;

    @FXML
    private TableColumn<?, ?> colCupoMax;

    @FXML
    private Button btnAnadirClase;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private Button btnAnadirCorrequisito;

    @FXML
    private TableColumn<?, ?> colCodigoClase;

    @FXML
    private TableColumn<?, ?> colDias;

    @FXML
    private Button btnAnadirPrerrequisito;

    @FXML
    private Button btnCancelar;

    @FXML
    private TableColumn<?, ?> colSemestre;

    @FXML
    private TableView<?> tableRequisitos;

    @FXML
    private TextField tfCreditos;

    @FXML
    private ComboBox<String> cbRequisitoIngles;

    @FXML
    private TableColumn<?, ?> colNombreProfe;

    @FXML
    private Button btnLimpiar;

    @FXML
    private TextField tfDepartamento;

    @FXML
    private Button btnCrearAsignatura;

    @FXML
    private TableColumn<?, ?> colSalon;

    @FXML
    private TableView<?> tableProfesores;

    @FXML
    private TableColumn<?, ?> colHorario;

    @FXML
    void listarOpcionesIngles(Event event) {
        llenarOpcionesIngles();
    }

    @FXML
    void onActionAnadirPrerrequisito(ActionEvent event) {

    }

    @FXML
    void onActionAnadirCorrequisito(ActionEvent event) {

    }

    @FXML
    void onActionAnadirProfe(ActionEvent event) {

    }

    @FXML
    void onActionAnadirClase(ActionEvent event) {

    }

    @FXML
    void onActionCancelar(ActionEvent event) {

    }

    @FXML
    void onActionLimpiar(ActionEvent event) {

    }

    @FXML
    void onActionCrearAsignatura(ActionEvent event) {
        crearAsignatura();

        if(listener != null){
            listener.asignaturaCreada(this.asignatura);
        }
    }

}
