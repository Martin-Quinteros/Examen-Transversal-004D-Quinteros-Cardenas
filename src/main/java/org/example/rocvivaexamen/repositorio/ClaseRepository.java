package org.example.rocvivaexamen.repositorio;

import org.example.rocvivaexamen.dao.ClaseDAO;
import org.example.rocvivaexamen.dao.InstructorDAO;

import java.util.List;

public class ClaseRepository {
    private final ClaseDAO claseDAO;
    private final InstructorDAO instructorDAO;

    public ClaseRepository(ClaseDAO claseDAO, InstructorDAO instructorDAO) {
        this.claseDAO = claseDAO;
        this.instructorDAO = instructorDAO;
    }
}
