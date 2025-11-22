package com.example.sistemamanejoasignaturas.ModeloMundo;

import java.util.ArrayList;
import java.util.List;

public class Facultad {
    private String nombre;
    private List<Carrera> carreras;
    private List<Departamento> departamentos;

    public void crearDepto(Departamento departamento) {
        if(this.buscarDepto(departamento.getNombre()) == null){
            departamentos.add(departamento);
        }else if(this.buscarDepto(departamento.getNombre()) != null){
            System.out.println("Departamento ya existente");  //manejo de excepciones
        }
    }

    public Departamento buscarDepto(String nombre){
        for(Departamento d:this.departamentos){
            if(d.getNombre().equals(nombre)){
                return d;
            }
        }

        return null;
    }

    public boolean estaDepto(String nombre){
        if(this.buscarDepto(nombre) != null){
            return true;
        }else{
            return false;
        }
    }

    public void crearCarrera(Carrera carrera) {
        if(this.buscarCarrera(carrera.getNombre()) == null){
            carreras.add(carrera);
        }else if(this.buscarCarrera(carrera.getNombre()) != null){
            System.out.println("Carrera ya existente");  //manejo de excepciones
        }
    }

    public Carrera buscarCarrera(String nombre){
        for(Carrera c:this.carreras){
            if(c.getNombre().equals(nombre)){
                return c;
            }
        }

        return null;
    }

    public boolean estaCarrera(String nombre){
        if(this.buscarCarrera(nombre) != null){
            return true;
        }else{
            return false;
        }
    }

    /*
    *
    *   CONSTRUCTORES, GETTERS Y SETTERS
    *
    */

    public Facultad(String nombre){
        this.nombre = nombre;
        this.carreras = new ArrayList<>();
        this.departamentos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Carrera> getCarreras() {
        return carreras;
    }

    public void setCarreras(List<Carrera> carreras) {
        this.carreras = carreras;
    }

    public List<Departamento> getDepartamentos() {
        return departamentos;
    }

    public void setDepartamentos(List<Departamento> departamentos) {
        this.departamentos = departamentos;
    }
}
