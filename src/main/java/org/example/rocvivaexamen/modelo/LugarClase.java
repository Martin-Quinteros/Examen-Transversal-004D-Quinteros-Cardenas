package org.example.rocvivaexamen.modelo;

public enum LugarClase {
    MURO_INTERIOR("Muro interior"), ROCA_EXTERIOR("Roca exterior");

    private final String etiqueta;

    LugarClase(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}

