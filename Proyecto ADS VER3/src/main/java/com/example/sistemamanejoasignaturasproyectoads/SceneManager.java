package com.example.sistemamanejoasignaturasproyectoads;

import com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces.ControllerDirector;
import com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces.LoginController;
import com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces.LoginEstudianteController;
import com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces.LoginProfesorController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SceneManager {

    //se crea una variable de tipo Stage, para que sea la ventana principal de mi aplicacion
    // esta posteriormente ira cambiando
    // entendamoslo como la ventana que aparece
    private Stage primaryStage;


    //recibe la ventana principal cuando se inicia la app
    public SceneManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }


    //mostrar la pantalla de seleccionar el rol, osea login principal

    public void showLoginScene() {
        loadScene("/com/example/sistemamanejoasignaturasproyectoads/LOGIN.fxml", "Selección de Rol");
    }

    //mostrar el login del estudiante

    public void showEstudianteScene() {
        loadScene("/com/example/sistemamanejoasignaturasproyectoads/LOGIN_ESTUDIANTE.fxml", "Panel de Estudiante");
    }

    //mostrar la pantalla de seleccionar el rol del profesor:
    //profesor o director (ya sea de carrera o de departamento)

    public void showProfesorScene() {
        loadScene("/com/example/sistemamanejoasignaturasproyectoads/LOGIN_PROFESOR.fxml", "Panel de Profesor");
    }

    //mostrar la pantalla del director junto todas sus funciones

    public void showDirectorScene() {
        loadScene("/com/example/sistemamanejoasignaturasproyectoads/DIRECTOR-LOGIN.fxml", "Panel de Director");
    }

    private void loadScene(String fxmlPath, String title) {
        try {

            //se carga el archivo .FXML y crea los elementos visuales
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));

            //aca se cargan los elementos de la pantalla seleccionada
            Parent root = loader.load();

            // Pasar el SceneManager a cualquier controlador que lo necesite
            // este lee el archivo .FXML y obtiene el controlador que se utilizara
            Object controller = loader.getController();

            //se verifica que ese sea el controlador, que el controlador del archivo sea el mismo que el que se carga
            if (controller instanceof LoginController) {
                ((LoginController) controller).setSceneManager(this);
            }

            else if (controller instanceof LoginEstudianteController) {
                ((LoginEstudianteController) controller).setSceneManager(this);
                System.out.println("estudiante");
            }

            else if (controller instanceof LoginProfesorController) {
                ((LoginProfesorController) controller).setSceneManager(this);
                System.out.println("profesor");
            }

            else if(controller instanceof ControllerDirector) {
                System.out.println("director");
                ((ControllerDirector) controller).setSceneManager(this);
            }


            // esto es lo que hace que se carge la nueva escena con un cambio instantaneo
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle(title);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error cargando la escena: " + fxmlPath);
        }
    }
}