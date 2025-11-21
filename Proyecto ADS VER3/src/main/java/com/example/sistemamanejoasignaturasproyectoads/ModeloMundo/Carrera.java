
package com.example.sistemamanejoasignaturasproyectoads.ModeloMundo;

import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Carrera {
    private String codigo;
    private String nombre;
    private int duracionSemestres;
    private List<Asignatura> asignaturas;
    // Para búsqueda rápida, ya que se asocia una key con una valor en este caso la clave es el codigo
    private Map<String, Asignatura> mapaAsignaturas;

    // Constructor básico
    public Carrera(String codigo, String nombre, int duracionSemestres) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.duracionSemestres = duracionSemestres;
        this.asignaturas = new ArrayList<>();
        this.mapaAsignaturas = new HashMap<>();
    }

    // Constructor desde archivo CSV
    public Carrera(String codigo, String nombre, int duracionSemestres, String rutaArchivoCSV) {
        this(codigo, nombre, duracionSemestres);
        cargarAsignaturasDesdeCSV(rutaArchivoCSV);
    }

    // Metodo para cargar asignaturas desde un CSV
    private void cargarAsignaturasDesdeCSV(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                // Saltar la línea de encabezado
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                // Formato CSV: codigo,nombre,creditos,prerequisitos,correquisitos
                String[] partes = linea.split(",");
                if (partes.length >= 3) {
                    String codigoAsignatura = partes[0].trim();
                    String nombreAsignatura = partes[1].trim();
                    int creditos = Integer.parseInt(partes[2].trim());

                    Asignatura asignatura = new Asignatura(codigoAsignatura, nombreAsignatura, creditos);
//                    agregarAsignatura(asignatura);

                    // Procesar prerequisitos si existen
                    if (partes.length >= 4 && !partes[3].trim().isEmpty()) {
                        String[] prerequisitos = partes[3].trim().split(";");
                        for (String codigoPre : prerequisitos) {
                            Asignatura prerequisito = mapaAsignaturas.get(codigoPre.trim());
                            if (prerequisito != null) {
                                asignatura.agregarPrerequisito(prerequisito);
                            }
                        }
                    }

                    // Procesar correquisitos si existen
                    if (partes.length >= 5 && !partes[4].trim().isEmpty()) {
                        String[] correquisitos = partes[4].trim().split(";");
                        for (String codigoCo : correquisitos) {
                            Asignatura correquisito = mapaAsignaturas.get(codigoCo.trim());
                            if (correquisito != null) {
                                asignatura.agregarCorrequisito(correquisito);
                            }
                        }
                    }
                }
            }

            System.out.println("✅ Cargadas " + asignaturas.size() + " asignaturas para la carrera " + nombre);

        } catch (IOException e) {
            System.err.println("❌ Error al cargar el archivo CSV: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("❌ Error en formato de números en el archivo CSV");
        }
    }

    // Métodos básicos de gestión
    public void agregarAsignatura(String nombre,int Codigo,String Profesor,Boolean ingles) {
//       String nombre;
      System.out.println("Nombre de la asignatura ");

    }

    public void eliminarAsignatura(String codigo) {
        Asignatura asignatura = mapaAsignaturas.remove(codigo);
        if (asignatura != null) {
            asignaturas.remove(asignatura);
            // También eliminar de las listas de requisitos de otras asignaturas
            for (Asignatura a : asignaturas) {
                a.eliminarPrerequisito(asignatura);
                a.eliminarCorrequisito(asignatura);
            }
        }
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getDuracionSemestres() { return duracionSemestres; }
    public List<Asignatura> getAsignaturas() { return new ArrayList<>(asignaturas); }
    public Asignatura getAsignatura(String codigo) { return mapaAsignaturas.get(codigo); }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + duracionSemestres + " semestres, " +
                asignaturas.size() + " asignaturas)";
    }
}

