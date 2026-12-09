package org.example.rocvivaexamen.controller;

import org.example.rocvivaexamen.modelo.Clase;
import org.example.rocvivaexamen.modelo.Instructor;
import org.example.rocvivaexamen.repositorio.ClaseRepository;

import java.util.List;

public class FormularioController {

    private static final String TIPO_GRUPAL = "Grupal";
    private static final String TIPO_PRIVADA = "Privada";

    public void inicializarDatos(ClaseRepository repository, List<Instructor> instructores, Clase clase) {
    }

    public boolean getResultado() {
        return false;
    }
}
