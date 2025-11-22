package com.example.sistemamanejoasignaturas.ModeloMundo;

import java.util.ArrayList;
import java.util.List;

public class Universidad implements InterfazUniversidad {
    private String nombre;
    private List<Facultad> facultades;

    @Override
    public void crearFacultad(Facultad facultad){
        if(this.buscarFacultad(facultad.getNombre()) == null){
            facultades.add(facultad);
        }else if(this.buscarFacultad(facultad.getNombre()) != null){
            System.out.println("Facultad existente");  //manejo de excepciones
        }
    }

    @Override
    public Facultad buscarFacultad(String nombre){
        for(Facultad f:this.facultades){
            if(f.getNombre().equals(nombre)){
                return f;
            }
        }

        return null;
    }

    public boolean estaFacultad(String nombre){
        if(this.buscarFacultad(nombre) != null){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void crearAsignatura(Asignatura asignatura, String carrera) {
        for(Facultad f:this.facultades){
            Carrera c = f.buscarCarrera(carrera);
            c.crearAsignatura(asignatura);
        }
    }

    //1 para carrera, 2 para departamento
    @Override
    public Asignatura buscarAsignatura(int codigoAsignatura, String carreraODepto, int opcion) {
        for(Facultad f:this.facultades){
            if(opcion == 1){
                Carrera c = f.buscarCarrera(carreraODepto);
                return c.buscarAsignatura(codigoAsignatura);
            }else if(opcion == 2){
                Departamento d = f.buscarDepto(carreraODepto);
                return d.buscarAsignatura(codigoAsignatura);
            }
        }

        return null;
    }

    /*
     *
     *   CONSTRUCTORES, GETTERS Y SETTERS
     *
     */

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.facultades = new ArrayList<Facultad>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Facultad> getFacultades() {
        return facultades;
    }

    public void setFacultades(List<Facultad> facultades) {
        this.facultades = facultades;
    }
}
