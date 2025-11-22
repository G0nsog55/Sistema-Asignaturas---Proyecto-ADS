package com.example.sistemamanejoasignaturas;

import com.example.sistemamanejoasignaturas.Controladores.ControladorAcademico;
import com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos.ControladorCrearAsignatura;
import com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos.ControladoresCrearAsignatura.ControladorAnadirPrerrequisito;
import com.example.sistemamanejoasignaturas.ModeloMundo.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Scanner;

public class Main extends Application {
    public static Scanner sc = new Scanner(System.in);

    @Override
    public void start(Stage stage) throws IOException {
/*
        FXMLLoader crearAsignaturaFXML = new FXMLLoader(Main.class.getResource("crear-asignatura.fxml"));
        Scene crearAsignaturaScene = new Scene(crearAsignaturaFXML.load(), 1130, 570); //(width, height)
        stage.setTitle("Crear Asignatura");
        stage.setScene(crearAsignaturaScene);

        ControladorAcademico controladorAcademico =  new ControladorAcademico();
        ControladorCrearAsignatura controller = crearAsignaturaFXML.getController();

        controladorAcademico.setControladorCrearAsignatura(controller);
        System.out.print("Digite el nombre de la universidad\n→ ");
        String nombreU = sc.next();
        controladorAcademico.setUniversidad(nombreU);
        System.out.print("\nDigite la carrera que creara la asignatura\n→ ");
        String carrera = sc.next();
        controladorAcademico.setUCrearAsignatura(carrera);
        controladorAcademico.setListenerCrearAsignatura();

        if(controladorAcademico.getUniversidad()!=null){
            stage.show();
        } else{
            System.out.println("La universidad no existe");
        }
*/

        /*
        *
        *       EL SIGUIENTE CODIGO ES PARA PROBAR LA INTERFAZ AÑADIR PRERREQUISITO
        *
        */


        FXMLLoader anadirPrerrequisitoFXML = new FXMLLoader(Main.class.getResource("anadir-prerrequisito.fxml"));
        Scene anadirPrerrequisitoScene = new Scene(anadirPrerrequisitoFXML.load(), 500, 330); //(width, height)
        stage.setTitle("Añadir Prerrequisito");
        stage.setScene(anadirPrerrequisitoScene);

        ControladorAcademico controladorAcademico =  new ControladorAcademico();
        ControladorAnadirPrerrequisito prController = anadirPrerrequisitoFXML.getController();

        System.out.print("Digite el nombre de la universidad\n→ ");
        String nombreU = sc.next();

        Asignatura calculoPrueba = new Asignatura("calculo", 1, 3, false, "Ciencias");

        InterfazUniversidad universidad = new Universidad(nombreU);
        universidad.crearFacultad(new Facultad("Ciencias"));
        universidad.buscarFacultad("Ciencias").crearCarrera(new Carrera("Matematicas"));
        universidad.buscarFacultad("Ciencias").buscarCarrera("Matematicas").crearAsignatura(calculoPrueba);

        controladorAcademico.setControladorAnadirPrerrequisito(prController,  universidad, "Matematicas");

        stage.show();

    }
}
