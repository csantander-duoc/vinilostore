package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.conexion.ConexionDB;
import cl.duoc.vinilostore.model.Velocidad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySqlVelocidadDAO implements VelocidadDAO {
    public List<Velocidad> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT * FROM velocidad";
        List<Velocidad> velocidades = new ArrayList<>();

        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String rpm = rs.getString("rpm");

                Velocidad nuevaVelocidad = new Velocidad(id, rpm);
                velocidades.add(nuevaVelocidad);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al obtener los géneros.", e);
        }
        return velocidades;

    }
}
