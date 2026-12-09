package org.example.rocvivaexamen.modelo;

import org.example.rocvivaexamen.excepcion.ReglaNegocioException;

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
        if (existente.getEstado().esActivo() && contarActivas() >= MAX_CLASES_ACTIVAS) {
            throw new ReglaNegocioException("El instructor " + nombre + " ya tiene "
                    + MAX_CLASES_ACTIVAS + " clases activas.");
        }
        clases.add(existente);
    }

    private int contarActivas() {
        int total = 0;
        for (Clase c : clases) {
            if (c.getEstado().esActivo()) {
                total++;
            }
        }
        return total;
    }

    public void quitarClase(String codigo) {
        clases.removeIf(c -> c.getCodigo().equals(codigo));
    }

    @Override
    public String toString() {
        return nombre;
    }
}
