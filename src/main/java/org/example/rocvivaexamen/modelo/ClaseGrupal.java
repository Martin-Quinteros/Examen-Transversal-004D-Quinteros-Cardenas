package org.example.rocvivaexamen.modelo;

import java.time.LocalDate;

public class ClaseGrupal extends Clase{
        public static final double PRECIO_BASE = 8000;
        public static final int MAX_INSCRITOS = 12;
        private static final double RECARGO_AVANZADO = 0.10;

        private NivelClase nivel;
        private int inscritos;

        public ClaseGrupal(String codigo, String nombre, LocalDate fecha, int duracionMinutos, EstadoClase estado, Instructor instructor) {
                super(codigo, nombre, fecha, duracionMinutos, estado, instructor);
        }

        @Override
        public String getTipo() {
                return "Grupal";
        }

        @Override
        public double calcularPrecio() {
                return 0;
        }

        @Override
        public String getDetalle() {
                return "";
        }

}
