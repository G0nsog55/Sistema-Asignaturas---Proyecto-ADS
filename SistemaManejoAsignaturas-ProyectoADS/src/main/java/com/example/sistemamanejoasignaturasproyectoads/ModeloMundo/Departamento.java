package com.example.sistemamanejoasignaturasproyectoads.ModeloMundo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private String nombreDepartamento;
    private List<Asignatura> asignaturas;
    private List<Profesor> profes;
//Getters y Setters
public String getNombreDepartamento() {
    return nombreDepartamento;
}

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public List<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(List<Asignatura> asignaturas) {
        this.asignaturas = asignaturas;
    }

    public List<Profesor> getProfes() {
        return profes;
    }

    public void setProfes(List<Profesor> profes) {
        this.profes = profes;
    }
//Constructor
    public Departamento(String nombreDepartamento, String rutaArchivo) {
        this.nombreDepartamento = nombreDepartamento;
        this.asignaturas = new ArrayList<>();
        this.profes = new ArrayList<>();
        cargarAsignaturasDesdeArchivo(rutaArchivo);
    }

    private void cargarAsignaturasDesdeArchivo(String rutaArchivo) {
//        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
//            String linea;
//            while ((linea = br.readLine()) != null) {
//                // Asumiendo formato: CODIGO,NOMBRE_ASIGNATURA
//                String[] partes = linea.split(",");
//                if (partes.length == 2) {
//                    String codigo = partes[0].trim();
//                    String nombre = partes[1].trim();
//                    int creditos = Integer.parseInt(partes[2].trim());
//
//                    Asignatura asignatura = new Asignatura(codigo, nombre, creditos, Departamento);
//                    this.asignaturas.add(asignatura);
//                }
//            }
//        } catch (IOException e) {
//            System.err.println("Error al cargar asignaturas desde archivo: " + e.getMessage());
//            // Puedes inicializar con una lista vacía o lanzar una excepción
//        }
    }
//Metodos:
    public boolean BuscarProfesor(String nombre) {
    int encontrado=0;
    for (Profesor Profesor : profes) {
        if(Profesor.equals(nombre)){
            encontrado=1;
        }else{
            //Aqui iria una exception
            encontrado=0;
        }
    }
    if(encontrado==0){
        System.err.println("profesor no encontrada");
        return true;
    }
    return false;
    }
//    public static boolean BuscarAsignaturas(String nombre) {
//    int encontrado=0;
//        for (Asignatura asiganturas : asignaturas) {
//            if(asignaturas.equals(nombre)){
//                encontrado=1;
//            }else{
//                //Aqui iria una exception
//                encontrado=0;
//            }
//        }
//        if(encontrado==0){
//            System.err.println("PAsinga no encontrado");
//            return true;
//        }
//        return false;
//
//    }



}
