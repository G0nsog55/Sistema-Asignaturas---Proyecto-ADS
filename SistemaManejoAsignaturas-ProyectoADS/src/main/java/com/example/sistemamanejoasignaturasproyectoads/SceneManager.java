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
    private Stage primaryStage;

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

    public void showDirectorScene() {
        loadScene("/com/example/sistemamanejoasignaturasproyectoads/DIRECTOR-LOGIN.fxml", "Panel de Director");
    }

    private void loadScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            // Pasar el SceneManager a cualquier controlador que lo necesite
            Object controller = loader.getController();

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

                if(controller instanceof ControllerDirector) {
                    System.out.println("director");
                    ((ControllerDirector) controller).setSceneManager(this);
                }
            }

            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle(title);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error cargando la escena: " + fxmlPath);
        }
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }
}