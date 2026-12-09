        package org.example.rocvivaexamen.modelo;

        import org.example.rocvivaexamen.excepcion.DatosInvalidosException;

        import java.time.LocalDate;

        public class ClaseGrupal extends Clase{
                public static final double PRECIO_BASE = 8000;
                public static final int MAX_INSCRITOS = 12;
                private static final double RECARGO_AVANZADO = 0.10;

                private NivelClase nivel;
                private int inscritos;

                public ClaseGrupal(String codigo, String nombre, LocalDate fecha, int duracionMinutos,
                                   EstadoClase estado, Instructor instructor, NivelClase nivel, int inscritos){
                        super(codigo, nombre, fecha, duracionMinutos, estado, instructor);
                        setNivel(nivel);
                        setInscritos(inscritos);
                }

                public int getInscritos() {
                        return inscritos;
                }

                private void setInscritos(int inscritos) {
                        if (inscritos < 0 || inscritos > MAX_INSCRITOS) {
                                throw new DatosInvalidosException("Los inscritos deben estar entre 0 y " + MAX_INSCRITOS + ".");
                        }
                        this.inscritos = inscritos;
                }

                public NivelClase getNivel() {
                        return nivel;
                }

                private void setNivel(NivelClase nivel) {
                        if (nivel == null) {
                                throw new DatosInvalidosException("Debe indicar el nivel de la clase grupal.");
                        }
                        this.nivel = nivel;
                }

                @Override
                public String getTipo() {
                        return "Grupal";
                }

                @Override
                public double calcularPrecio() {
                        double total = PRECIO_BASE * inscritos;
                        if (nivel == NivelClase.AVANZADO) {
                                total += total * RECARGO_AVANZADO;
                        }
                        return total;
                }

                @Override
                public String getDetalle() {
                        return "";
                }

        }
