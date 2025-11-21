package com.example.sistemamanejoasignaturasproyectoads.ModeloMundo;

import java.util.ArrayList;
import java.util.List;

public class Asignatura {
    private String codigo;
    private String nombre;
    private int creditos;
    ArrayList<Profesor>Profes = new ArrayList();

    //cada asignatura puede tener uno o muchos corequisitos o prerequistos
    private List<Asignatura> prerequisitos;
    private List<Asignatura> correquisitos;

    //constructor de asignaturab

    public Asignatura(String codigo, String nombre, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.prerequisitos = new ArrayList<>();
        this.correquisitos = new ArrayList<>();
    }


    // **Métodos para gestionar prerequisitos**

    public void agregarPrerequisito(Asignatura prerequisito) {
        if (prerequisito != null && !this.prerequisitos.contains(prerequisito)) {
            this.prerequisitos.add(prerequisito);
        }
    }

    public void eliminarPrerequisito(Asignatura prerequisito) {
        this.prerequisitos.remove(prerequisito);
    }

    // **Métodos para gestionar correquisitos**

    public void agregarCorrequisito(Asignatura correquisito) {
        if (correquisito != null && !this.correquisitos.contains(correquisito)) {
            this.correquisitos.add(correquisito);
        }
    }

    public void eliminarCorrequisito(Asignatura correquisito) {
        this.correquisitos.remove(correquisito);
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }
    public List<Asignatura> getPrerequisitos() { return new ArrayList<>(prerequisitos); }
    public List<Asignatura> getCorrequisitos() { return new ArrayList<>(correquisitos); }

    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public ArrayList<Profesor> getProfes() {
        return Profes;
    }
    public void setProfes(ArrayList<Profesor> profes) {
        this.Profes = profes;
    }
    public void setPrerequisitos(List<Asignatura> prerequisitos) {
        this.prerequisitos = prerequisitos;
    }

    public void setCorrequisitos(List<Asignatura> correquisitos) {
        this.correquisitos = correquisitos;
    }
    //investigar

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Asignatura that = (Asignatura) obj;
        return codigo.equals(that.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + creditos + " créditos)";
    }
    //metodos:
//public void agregarCorrequisitos(String Corequisito) {
//        boolean existe=Departamento.BuscarAsignaturas(Corequisito);
//        if(existe=="True"){
//            correquisitos.add(Corequisito);
//        }else{
//            System.println("No encontrada");
//        }
//}
//public void agregarCorrequisitos(String requisito) {
//        boolean existe=Departamento.BuscarAsignaturas(requisito);
//        if(existe=="True"){
//            prerequisitos.add(requisito);
//        }else{
//            System.println("No encontrada");
//        }
//}

}