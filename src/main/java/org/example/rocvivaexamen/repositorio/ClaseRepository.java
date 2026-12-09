package org.example.rocvivaexamen.repositorio;

import org.example.rocvivaexamen.dao.ClaseDAO;
import org.example.rocvivaexamen.dao.InstructorDAO;
import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.modelo.Clase;
import org.example.rocvivaexamen.modelo.Instructor;

import java.util.List;

public class ClaseRepository {
    private final ClaseDAO claseDAO;
    private final InstructorDAO instructorDAO;

    public ClaseRepository(ClaseDAO claseDAO, InstructorDAO instructorDAO) {
        this.claseDAO = claseDAO;
        this.instructorDAO = instructorDAO;
    }

    public List<Clase> listarClases() throws PersistenciaException {
        return claseDAO.listar();
    }

    public List<Instructor> listarInstructores() throws PersistenciaException {
        return instructorDAO.listar();
    }
}
