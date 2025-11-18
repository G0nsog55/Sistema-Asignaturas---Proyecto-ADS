package com.example.sistemamanejoasignaturasproyectoads.ModeloMundo;

import java.util.ArrayList;
import java.util.List;

public class Asignatura {
    private String codigo;
    private String nombre;
    private int creditos;
    private List<Asignatura> prerequisitos;    // Asignaturas que deben cursarse ANTES
    private List<Asignatura> correquisitos;    // Asignaturas que deben cursarse AL MISMO TIEMPO

    public Asignatura(String codigo, String nombre) {
        this(codigo, nombre, 0); // 0 créditos por defecto
    }

    public Asignatura(String codigo, String nombre, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.prerequisitos = new ArrayList<>();
        this.correquisitos = new ArrayList<>();
    }

    // Métodos para gestionar prerequisitos
    public void agregarPrerequisito(Asignatura prerequisito) {
        if (prerequisito != null && !this.prerequisitos.contains(prerequisito)) {
            this.prerequisitos.add(prerequisito);
        }
    }

    public void eliminarPrerequisito(Asignatura prerequisito) {
        this.prerequisitos.remove(prerequisito);
    }

    // Métodos para gestionar correquisitos
    public void agregarCorrequisito(Asignatura correquisito) {
        if (correquisito != null && !this.correquisitos.contains(correquisito)) {
            this.correquisitos.add(correquisito);
        }
    }

    public void eliminarCorrequisito(Asignatura correquisito) {
        this.correquisitos.remove(correquisito);
    }

    // Métodos de validación
    public boolean puedeCursar(List<Asignatura> asignaturasAprobadas, List<Asignatura> asignaturasInscritas) {
        // Verificar prerequisitos
        for (Asignatura prerequisito : prerequisitos) {
            if (!asignaturasAprobadas.contains(prerequisito)) {
                return false;
            }
        }

        // Verificar correquisitos
        for (Asignatura correquisito : correquisitos) {
            if (!asignaturasInscritas.contains(correquisito) && !asignaturasAprobadas.contains(correquisito)) {
                return false;
            }
        }

        return true;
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
        return codigo + " - " + nombre;
    }
}