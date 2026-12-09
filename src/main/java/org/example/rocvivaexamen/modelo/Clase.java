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
            if (nombre == null || nombre.isBlank()) {
                throw new DatosInvalidosException("El nombre de la clase no puede estar vacío.");
            }
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            if (nombre == null || nombre.isBlank()) {
                throw new DatosInvalidosException("El nombre de la clase no puede estar vacío.");
            }
            this.nombre = nombre;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        public void setFecha(LocalDate fecha) {
            if (fecha == null) {
                throw new DatosInvalidosException("La fecha de la clase es obligatoria.");
            }
            this.fecha = fecha;

        }

        public int getDuracionMinutos() {
            return duracionMinutos;
        }

        public void setDuracionMinutos(int duracionMinutos) {
            if (duracionMinutos < DURACION_MIN || duracionMinutos > DURACION_MAX) {
                throw new DatosInvalidosException("La duración debe estar entre " + DURACION_MIN
                        + " y " + DURACION_MAX + " minutos.");
            }
            this.duracionMinutos = duracionMinutos;
        }

        public EstadoClase getEstado() {
            return estado;
        }

        public void setEstado(EstadoClase estado) {
            if (estado == null) {
                throw new DatosInvalidosException("Debe indicar el estado de la clase.");
            }
            this.estado = estado;
        }

        public Instructor getInstructor() {
            return instructor;
        }

        public void setInstructor(Instructor instructor) {
            if (instructor == null) {
                throw new DatosInvalidosException("Debe asignar un instructor a la clase.");
            }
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