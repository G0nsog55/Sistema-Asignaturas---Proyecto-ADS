package com.example.sistemamanejoasignaturasproyectoads.ModeloMundo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private String nombreDepartamento;
    private List<Asignatura> asignaturas;

    public Departamento(String nombreDepartamento, String rutaArchivo) {
        this.nombreDepartamento = nombreDepartamento;
        this.asignaturas = new ArrayList<>();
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


}
