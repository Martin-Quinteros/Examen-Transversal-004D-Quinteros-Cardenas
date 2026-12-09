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
    private EstadoClase estado;
    private Instructor instructor;

    public Clase(String codigo, String nombre, LocalDate fecha, int duracionMinutos,
                 EstadoClase estado, Instructor instructor) {
        setCodigo(codigo);
        setNombre(nombre);
        setFecha(fecha);
        setDuracionMinutos(duracionMinutos);
        setEstado(estado);
        setInstructor(instructor);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public EstadoClase getEstado() {
        return estado;
    }

    public void setEstado(EstadoClase estado) {
        this.estado = estado;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public void cambiarEstado() {
    }

    public abstract String getTipo();

    public abstract double calcularPrecio();

    public abstract String getDetalle();
}