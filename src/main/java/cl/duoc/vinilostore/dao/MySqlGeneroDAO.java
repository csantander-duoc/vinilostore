package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.conexion.ConexionDB;
import cl.duoc.vinilostore.model.Genero;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySqlGeneroDAO implements GeneroDAO {
    public List<Genero> obtenerTodos() throws PersistenciaException {
            String sql = "SELECT * FROM genero";
            List<Genero> generos = new ArrayList<>();

            try (Connection cn = ConexionDB.getConnection();
                 PreparedStatement ps = cn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");

                    Genero nuevogenero = new Genero(id, nombre);
                    generos.add(nuevogenero);
                }
            } catch (SQLException e) {
                throw new PersistenciaException(
                        "Error al obtener los géneros.", e);
            }
            return generos;

    }
}
