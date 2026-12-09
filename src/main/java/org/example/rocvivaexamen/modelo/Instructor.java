package org.example.rocvivaexamen.modelo;

import java.util.ArrayList;
import java.util.List;

public class Instructor {
    public static final int MAX_CLASES_ACTIVAS = 4;
    public static final int EXPERIENCIA_MAX = 40;

    private String rut;
    private String nombre;
    private Especialidad especialidad;
    private int aniosExperiencia;
    private List<Clase> clases;

    public Instructor(String rut, String nombre, Especialidad especialidad, int aniosExperiencia) {
        setRut(rut);
        setNombre(nombre);
        setEspecialidad(especialidad);
        setAniosExperiencia(aniosExperiencia);
        this.clases = new ArrayList<>();
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    public List<Clase> getClases() {
        return clases;
    }

    public void setClases(List<Clase> clases) {
        this.clases = clases;
    }

    public void asignarClase(Clase existente) {
    }

    public void quitarClase(String codigo) {

    }
}
