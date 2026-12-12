package org.example.rocvivaexamen.dao;

import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.modelo.Clase;

import java.util.List;

public class ClaseDAOSQL implements ClaseDAO{
    private static final String SELECT_BASE =
            "SELECT c.codigo, c.nombre, c.fecha, c.duracion_min, c.estado, "
                    + "i.rut, i.nombre AS nombre_instructor, i.especialidad, i.anios_experiencia, "
                    + "g.nivel, g.inscritos, p.cliente, p.lugar "
                    + "FROM clase c "
                    + "JOIN instructor i ON i.rut = c.rut_instructor "
                    + "LEFT JOIN clase_grupal g ON g.codigo = c.codigo "
                    + "LEFT JOIN clase_privada p ON p.codigo = c.codigo ";


    @Override
    public void insertar(Clase clase) throws PersistenciaException {

    }

    @Override
    public List<Clase> listar() throws PersistenciaException {
        return List.of();
    }

    @Override
    public Clase buscarPorCodigo(String codigo) throws PersistenciaException {
        return null;
    }

    @Override
    public List<Clase> listarPorInstructor(String rutInstructor) throws PersistenciaException {
        return List.of();
    }

    @Override
    public void actualizar(Clase clase) throws PersistenciaException {

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {

    }
}
