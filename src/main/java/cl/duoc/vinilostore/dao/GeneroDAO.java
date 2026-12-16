package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.model.Genero;

import java.util.List;

public interface GeneroDAO {
    List<Genero> obtenerTodos() throws PersistenciaException;
}
