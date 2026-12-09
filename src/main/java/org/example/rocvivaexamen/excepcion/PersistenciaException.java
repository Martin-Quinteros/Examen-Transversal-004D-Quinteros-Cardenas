package org.example.rocvivaexamen.excepcion;

public class PersistenciaException extends Exception {
    public PersistenciaException(String mensaje) {
        super(mensaje, causa);
    }
}

