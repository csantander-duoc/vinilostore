package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.conexion.ConexionDB;
import cl.duoc.vinilostore.model.TipoProducto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySqlTipoProductoDAO implements TipoProductoDAO{
    public List<TipoProducto> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT * FROM tipo_producto";
        List<TipoProducto> tipoProductos = new ArrayList<>();

        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");

                TipoProducto nuevoTipoProducto = new TipoProducto(id, nombre);
                tipoProductos.add(nuevoTipoProducto);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al obtener los tipos de productos.", e);
        }
        return tipoProductos;
    }
}
