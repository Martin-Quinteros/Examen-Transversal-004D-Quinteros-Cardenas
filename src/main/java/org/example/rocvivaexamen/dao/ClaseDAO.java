package org.example.rocvivaexamen.dao;

import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.modelo.Clase;

import java.util.List;

public interface ClaseDAO {
    void insertar(Clase clase) throws PersistenciaException;

    List<Clase> listar() throws PersistenciaException;

    Clase buscarPorCodigo(String codigo) throws PersistenciaException;

    List<Clase> listarPorInstructor(String rutInstructor) throws PersistenciaException;

    void actualizar(Clase clase) throws PersistenciaException;

    void eliminar(String codigo) throws PersistenciaException;
}
