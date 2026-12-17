package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.model.TipoProducto;

import java.util.List;

public interface TipoProductoDAO {
    List<TipoProducto> obtenerTodos() throws PersistenciaException;
}
