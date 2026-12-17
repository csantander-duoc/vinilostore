package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.model.Tamanio;

import java.util.List;

public interface TamanioDAO {
    List<Tamanio> obtenerTodos() throws PersistenciaException;
}
