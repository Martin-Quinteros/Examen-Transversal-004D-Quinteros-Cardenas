package org.example.rocvivaexamen.modelo;

import org.example.rocvivaexamen.excepcion.DatosInvalidosException;
import org.example.rocvivaexamen.excepcion.ReglaNegocioException;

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

    public void cambiarEstado(EstadoClase nuevo) {
        if (nuevo == null) {
            throw new DatosInvalidosException("Debe indicar el estado de la clase.");
        }
        if (nuevo == estado) {
            return;
        }
        boolean cancelacionValida = nuevo == EstadoClase.CANCELADA && estaActiva();
        boolean avanceValido = nuevo == estado.siguiente();
        if (!cancelacionValida && !avanceValido) {
            throw new ReglaNegocioException("No se puede cambiar el estado de " + estado + " a " + nuevo + ".");
        }
        estado = nuevo;
    }

    private boolean estaActiva() {
        return estado.esActivo();
    }

    public abstract String getTipo();

    public abstract double calcularPrecio();

    public abstract String getDetalle();
}