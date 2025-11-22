package com.example.sistemamanejoasignaturas.Controladores;

import com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos.ControladorCrearAsignatura;
import com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos.ControladoresCrearAsignatura.ControladorAnadirPrerrequisito;
import com.example.sistemamanejoasignaturas.Listeners.ListenerCrearAsignatura;
import com.example.sistemamanejoasignaturas.ModeloMundo.Asignatura;
import com.example.sistemamanejoasignaturas.ModeloMundo.InterfazUniversidad;
import com.example.sistemamanejoasignaturas.ModeloMundo.Universidad;

public class ControladorAcademico implements ListenerCrearAsignatura {
    private InterfazUniversidad universidad;
    private ControladorCrearAsignatura controladorCrearAsignatura;
    private Asignatura nuevaAsignatura;
    private ControladorAnadirPrerrequisito  controladorAnadirPrerrequisito;

    public void mostrarAsignatura(){
        System.out.println("Nombre de la Asignatura: " + this.nuevaAsignatura.getNombre());
        System.out.println("Codigo: " + this.nuevaAsignatura.getCodigo());
        System.out.println("Creditos: " +  this.nuevaAsignatura.getCreditos());
        System.out.println("Requisito ingles: " + this.nuevaAsignatura.isRequisitoIngles());
        System.out.println("Departamento: " + this.nuevaAsignatura.getDepartamento().getNombre());
    }

    @Override
    public void asignaturaCreada(Asignatura asignatura){
        this.nuevaAsignatura = asignatura;
        this.mostrarAsignatura();
    }

    /*
     *
     *   GETTERS Y SETTERS
     *
     */

    public Asignatura getNuevaAsignatura() {
        return nuevaAsignatura;
    }

    public void setListenerCrearAsignatura(){
        this.controladorCrearAsignatura.setlistener(this);
    }

    public InterfazUniversidad getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String nombreU) {
        this.universidad = new Universidad(nombreU);
    }

    public void setUniversidad(InterfazUniversidad universidad) {
        this.universidad = universidad;
    }

    public void setControladorCrearAsignatura(ControladorCrearAsignatura controladorCrearAsignatura) {
        this.controladorCrearAsignatura = controladorCrearAsignatura;
    }

    public void setControladorAnadirPrerrequisito(ControladorAnadirPrerrequisito controller, InterfazUniversidad universidad, String carrera) {
        this.controladorAnadirPrerrequisito = controller;
        this.setUniversidad(universidad);
        this.controladorAnadirPrerrequisito.setUniversidad(this.universidad, carrera);
    }

    public void setUCrearAsignatura(String carrera){
        this.controladorCrearAsignatura.setUniversidad(this.universidad, carrera);
    }
}
