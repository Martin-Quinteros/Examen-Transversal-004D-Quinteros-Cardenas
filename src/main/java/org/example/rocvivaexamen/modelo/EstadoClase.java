package org.example.rocvivaexamen.modelo;

public enum EstadoClase {
    PROGRAMADA("Programada"), CONFIRMADA("Confirmada"), EN_CURSO("En curso"),
    FINALIZADA("Finalizada"), CANCELADA("Cancelada");

    private final String etiqueta;

    EstadoClase(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public boolean esActivo() {
        return this != FINALIZADA && this != CANCELADA;
    }

    public EstadoClase siguiente() {
        switch (this) {
            case PROGRAMADA:
                return CONFIRMADA;
            case CONFIRMADA:
                return EN_CURSO;
            case EN_CURSO:
                return FINALIZADA;
            default:
                return null;
        }
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
