package org.example.rocvivaexamen.modelo;

import java.time.LocalDate;

public abstract class Clase {
    public static final int DURACION_MIN = 30;
    public static final int DURACION_MAX = 180;
    private static final String PATRON_CODIGO = "CLA-\\d{3}";

    private String codigo;
    private String nombre;
    private LocalDate fecha;
    private int duracionMinutos;



}