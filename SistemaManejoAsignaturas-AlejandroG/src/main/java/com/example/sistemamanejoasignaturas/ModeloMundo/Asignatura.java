package com.example.sistemamanejoasignaturas.ModeloMundo;

import java.util.ArrayList;
import java.util.List;

public class Asignatura {
    private int codigo;
    private String nombre;
    private int creditos;
    private boolean requisitoIngles;
    private Departamento departamento;
    private List<Asignatura> prerRequisitos;
    private List<Asignatura> corRequisitos;

    /*
     *
     *   CONSTRUCTORES, GETTERS Y SETTERS
     *
     */

    public Asignatura(String nombre, int codigo, int creditos, boolean requisitoIngles, String departamento) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.requisitoIngles = requisitoIngles;
        this.departamento = new Departamento(departamento);     //TOCA REVISARLO, NO DEBERIA CREAR UN DEPTO
        this.prerRequisitos = new ArrayList<Asignatura>();
        this.corRequisitos = new ArrayList<Asignatura>();
    }

    public Asignatura() {
        this.codigo = 0;
        this.nombre = "";
        this.creditos = 0;
        this.requisitoIngles = false;
        this.departamento = new Departamento();
        this.prerRequisitos = new ArrayList<>();
        this.corRequisitos = new ArrayList<>();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public boolean isRequisitoIngles() {
        return requisitoIngles;
    }

    public void setRequisitoIngles(boolean requisitoIngles) {
        this.requisitoIngles = requisitoIngles;
    }

    public List<Asignatura> getPrerRequisitos() {
        return prerRequisitos;
    }

    public void setPrerRequisitos(List<Asignatura> prerRequisitos) {
        this.prerRequisitos = prerRequisitos;
    }

    public List<Asignatura> getCorRequisitos() {
        return corRequisitos;
    }

    public void setCorRequisitos(List<Asignatura> corRequisitos) {
        this.corRequisitos = corRequisitos;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
}
