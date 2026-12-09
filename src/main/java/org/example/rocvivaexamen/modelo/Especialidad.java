package org.example.rocvivaexamen.modelo;

public enum Especialidad {
    ESCALADA_DEPORTIVA("Escalada deportiva"), BOULDER("Boulder"), ESCALADA_EN_ROCA("Escalada en roca");

    private final String etiqueta;
    Especialidad(String etiqueta) { this.etiqueta = etiqueta; }
    @Override public String toString() { return etiqueta; }
}
