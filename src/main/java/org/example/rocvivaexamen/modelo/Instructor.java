package org.example.rocvivaexamen.modelo;

import java.util.List;

public class Instructor {
    public static final int MAX_CLASES_ACTIVAS = 4;
    public static final int EXPERIENCIA_MAX = 40;

    private String rut;
    private String nombre;
    private Especialidad especialidad;
    private int aniosExperiencia;
    private List<Clase> clases;

}
