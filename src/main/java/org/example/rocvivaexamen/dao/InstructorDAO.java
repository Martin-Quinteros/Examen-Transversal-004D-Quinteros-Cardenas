package org.example.rocvivaexamen.dao;

import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.modelo.Instructor;

import java.util.List;

public interface InstructorDAO {
    List<Instructor> listar() throws PersistenciaException;

    Instructor buscarPorRut(String rut) throws PersistenciaException;
}