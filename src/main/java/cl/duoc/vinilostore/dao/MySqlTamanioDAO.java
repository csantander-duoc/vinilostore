package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.conexion.ConexionDB;
import cl.duoc.vinilostore.model.Tamanio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySqlTamanioDAO implements TamanioDAO{
    public List<Tamanio> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT * FROM tamanio";
        List<Tamanio> tamanios = new ArrayList<>();

        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");

                Tamanio nuevoTamanio = new Tamanio(id, nombre);
                tamanios.add(nuevoTamanio);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al obtener los tamanios.", e);
        }
        return tamanios;

    }
}
