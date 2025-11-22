package com.example.sistemamanejoasignaturas.ModeloMundo;

import java.util.ArrayList;
import java.util.List;

public class Carrera {
    private String nombre;
    private List<Asignatura> asignaturas;

    public void mostrarAsignaturas(){
        System.out.println("Asignaturas del departamento: \n");
        for(Asignatura a:this.asignaturas){
            System.out.println("Nombre: " + a.getNombre());
            System.out.println("Codigo: " + a.getCodigo());
            System.out.println("Departamento: " + a.getDepartamento().getNombre());
            System.out.println("Creditos: " + a.getCreditos());
            System.out.println("Requisito de ingles: " + a.isRequisitoIngles());
        }
    }

    public void mostrarAsignatura(Asignatura asignatura){
        System.out.println("Nombre de la asignatura: " +  asignatura.getNombre());
        System.out.println("Codigo: " +  asignatura.getCodigo());
        System.out.println("Departamento: " +  asignatura.getDepartamento().getNombre());
        System.out.println("Creditos: " +  asignatura.getCreditos());
        System.out.println("Requisito de ingles: " + asignatura.isRequisitoIngles());
    }

    public void crearAsignatura(Asignatura asignatura){
        if(this.buscarAsignatura(asignatura.getCodigo()) == null){
            asignaturas.add(asignatura);
        }else if(this.buscarAsignatura(asignatura.getCodigo()) != null){
            System.out.println("Asignatura existente");  //tiene que lanzar una excepcion.
        }
    }

    public Asignatura buscarAsignatura(int codigo){
        for(Asignatura a:this.asignaturas){
            if(a.getCodigo() == codigo){
                return a;
            }
        }

        return null;
    }

    public boolean estaAsignatura(int codigo){
        if(this.buscarAsignatura(codigo)!=null){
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

    public Carrera(String nombre) {
        this.nombre=nombre;
        this.asignaturas=new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(List<Asignatura> asignaturas) {
        this.asignaturas = asignaturas;
    }
}
