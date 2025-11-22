package com.example.sistemamanejoasignaturas.ModeloMundo;

import java.util.List;

public interface InterfazUniversidad {
    public void crearAsignatura(Asignatura asignatura, String carrera);
    public Asignatura buscarAsignatura(int codigoAsignatura, String carreraODepto, int opcion);
    public void crearFacultad(Facultad facultad);
    public Facultad buscarFacultad(String nombre);
    public List<Facultad> getFacultades();
}
