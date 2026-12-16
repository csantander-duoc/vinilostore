package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.model.Velocidad;

import java.util.List;

public interface VelocidadDAO {
    List<Velocidad> obtenerTodos() throws PersistenciaException;
}
