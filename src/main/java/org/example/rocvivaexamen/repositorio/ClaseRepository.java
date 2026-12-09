package org.example.rocvivaexamen.repositorio;

import org.example.rocvivaexamen.dao.ClaseDAO;
import org.example.rocvivaexamen.dao.InstructorDAO;
import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.excepcion.ReglaNegocioException;
import org.example.rocvivaexamen.modelo.Clase;
import org.example.rocvivaexamen.modelo.EstadoClase;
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

        public void agregar(Clase clase) throws PersistenciaException, ReglaNegocioException {
            if (claseDAO.buscarPorCodigo(clase.getCodigo()) != null) {
                throw new ReglaNegocioException("Ya existe una clase con el código " + clase.getCodigo() + ".");
            }
            validarCupoInstructor(clase);
            claseDAO.insertar(clase);
        }

        public void actualizar(Clase clase) throws ReglaNegocioException, PersistenciaException{
            if (claseDAO.buscarPorCodigo(clase.getCodigo()) == null) {
                throw new ReglaNegocioException("La clase " + clase.getCodigo() + " no existe.");
            }
            validarCupoInstructor(clase);
            claseDAO.actualizar(clase);
        }
        public void eliminar(String codigo) throws PersistenciaException {
            claseDAO.eliminar(codigo);
        }
        public void avanzarEstado(Clase clase) throws PersistenciaException, ReglaNegocioException {
            EstadoClase siguiente = clase.getEstado().siguiente();
            if (siguiente == null) {
                throw new ReglaNegocioException("La clase " + clase.getCodigo()
                        + " está " + clase.getEstado() + " y no puede avanzar de estado.");
            }
            clase.cambiarEstado(siguiente);
            actualizar(clase);
        }
        private void validarCupoInstructor(Clase clase) throws PersistenciaException, ReglaNegocioException {
            Instructor instructor = instructorDAO.buscarPorRut(clase.getInstructor().getRut());
            if (instructor == null) {
                throw new ReglaNegocioException("El instructor seleccionado no existe.");
            }
            for (Clase existente : claseDAO.listarPorInstructor(instructor.getRut())) {
                instructor.asignarClase(existente);
            }
            instructor.quitarClase(clase.getCodigo());
            instructor.asignarClase(clase);
        }
}
