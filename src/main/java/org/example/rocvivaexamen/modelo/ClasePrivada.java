    package org.example.rocvivaexamen.modelo;

    import org.example.rocvivaexamen.excepcion.DatosInvalidosException;

    import java.time.LocalDate;

    public class ClasePrivada extends Clase{
        public static final double TARIFA_HORA = 25000;
        public static final double TRASLADO_ROCA = 5000;

        public static final int CAPACIDAD = 2;

        private String cliente;
        private LugarClase lugar;

        public ClasePrivada(String codigo, String nombre, LocalDate fecha, int duracionMinutos,
                            EstadoClase estado, Instructor instructor, String cliente, LugarClase lugar){
            super(codigo, nombre, fecha, duracionMinutos, estado, instructor);
            setCliente(cliente);
            setLugar(lugar);
        }

        public LugarClase getLugar() {
            return lugar;
        }

        private void setLugar(LugarClase lugar) {
            if (lugar == null) {
                throw new DatosInvalidosException("Debe indicar el lugar de la clase privada.");
            }
            this.lugar = lugar;
        }

        private void setCliente(String cliente) {
            if (cliente == null || cliente.isBlank()) {
                throw new DatosInvalidosException("El nombre del cliente no puede estar vacío.");
            }
            this.cliente = cliente;
        }

        @Override
        public String getTipo() {
            return "Privada";
        }

        @Override
        public double calcularPrecio() {
            double total = TARIFA_HORA * (getDuracionMinutos() / 60.0);
            if (lugar == LugarClase.ROCA_EXTERIOR) {
                total += TRASLADO_ROCA;
            }
            return total;
        }


        @Override
        public String getDetalle() {
            return "Cliente" + cliente + " - " + lugar;
        }

        public String getCliente() {
            return cliente;
        }
    }
