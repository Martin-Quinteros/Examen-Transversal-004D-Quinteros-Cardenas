package org.example.rocvivaexamen.modelo;

public enum NivelClase {
    PRINCIPIANTE("Principiante"), INTERMEDIO("Intermedio"), AVANZADO("Avanzado");

    private final String etiqueta;

    NivelClase(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
