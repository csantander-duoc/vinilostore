package cl.duoc.vinilostore.dao;

import cl.duoc.vinilostore.conexion.ConexionDB;
import cl.duoc.vinilostore.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySqlProductoDAO implements ProductoDAO{
    @Override
    public List<Producto> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT " +
                "    p.id, " +
                "    p.titulo, " +
                "    p.artista, " +
                "    tp.nombre AS tipo_producto_nombre, " +
                "    tp.id AS tipo_producto_id, " +
                "    p.precio, " +
                "    p.stock, " +
                "    p.anio, " +
                "    g.nombre AS genero_nombre, " +
                "    g.id AS genero_id, " +
                "    v.rpm AS velocidad_rpm, " +
                "    v.id AS velocidad_id, " +
                "    t.nombre AS tamanio_nombre, " +
                "    t.id AS tamanio_id " +
                "FROM producto p " +
                "INNER JOIN tipo_producto tp " +
                "    ON p.tipo_producto_id = tp.id " +
                "INNER JOIN genero g " +
                "    ON p.genero_id = g.id " +
                "INNER JOIN velocidad v " +
                "    ON p.velocidad_id = v.id " +
                "INNER JOIN tamanio t " +
                "    ON p.tamanio_id = t.id;";
        List<Producto> productos = new ArrayList<>();

        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int tipo_producto_id = rs.getInt("tipo_producto_id");
                String tipo_producto_nombre = rs.getString("tipo_producto_nombre");
                String artista = rs.getString("artista");
                String titulo = rs.getString("titulo");
                int precio = rs.getInt("precio");
                int stock = rs.getInt("stock");
                int anio = rs.getInt("anio");
                int genero_id = rs.getInt("genero_id");
                String genero_nombre = rs.getString("genero_nombre");

                Genero genero = new Genero(genero_id, genero_nombre);
                TipoProducto tipo_producto = new TipoProducto(tipo_producto_id,tipo_producto_nombre);


                if (tipo_producto.getId() == 1) {
                    int velocidad_id = rs.getInt("velocidad_id");
                    String velocidad_rpm = rs.getString("velocidad_rpm");
                    int tamanio_id = rs.getInt("tamanio_id");
                    String tamanio_nombre = rs.getString("tamanio_nombre");

                    Velocidad velocidad = new Velocidad(velocidad_id,velocidad_rpm);
                    Tamanio tamanio = new Tamanio(tamanio_id, tamanio_nombre);

                    Vinilo vinilo = new Vinilo(
                            id,
                            titulo,
                            artista,
                            precio,
                            stock,
                            anio,
                            genero,
                            velocidad,
                            tamanio,
                            tipo_producto
                    );

                    productos.add(vinilo);

                } else if (tipo_producto.getId() == 2) {
                    CD cd = new CD(
                            id,
                            titulo,
                            artista,
                            precio,
                            stock,
                            anio,
                            genero,
                            tipo_producto
                    );

                    productos.add(cd);
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al obtener los tratamientos.", e);
        }

        return productos;

    }

    @Override
    public void insertar(Producto producto) throws PersistenciaException {
        String sqlVinilo = "INSERT INTO producto " +
                "(titulo, artista, tipo_producto_id, precio, stock, anio,  " +
                "genero_id, velocidad_id, tamanio_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String sqlCD = "INSERT INTO producto " +
                "(titulo, artista, tipo_producto_id, precio, stock, anio, genero_id)   " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        if (producto.getTipoProducto().getId() == 1){
            Vinilo vinilo = (Vinilo) producto;

            try (Connection cn = ConexionDB.getConnection();
                 PreparedStatement ps = cn.prepareStatement(sqlVinilo)) {
                ps.setString(1, vinilo.getTitulo());
                ps.setString(2, vinilo.getArtista());
                ps.setInt(3, vinilo.getTipoProducto().getId());
                ps.setInt(4, vinilo.getPrecio());
                ps.setInt(5, vinilo.getStock());
                ps.setInt(6, vinilo.getAnio());
                ps.setInt(7,vinilo.getGenero().getId());
                ps.setInt(8, vinilo.getVelocidad().getId());
                ps.setInt(9,vinilo.getTamanio().getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException(
                        "Error al guardar el producto.", e);
            }
        } else {
            CD cd = (CD) producto;

            try (Connection cn = ConexionDB.getConnection();
                 PreparedStatement ps = cn.prepareStatement(sqlCD)) {
                ps.setString(1, cd.getTitulo());
                ps.setString(2, cd.getArtista());
                ps.setInt(3, cd.getTipoProducto().getId());
                ps.setInt(4, cd.getPrecio());
                ps.setInt(5, cd.getStock());
                ps.setInt(6, cd.getAnio());
                ps.setInt(7,cd.getGenero().getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException(
                        "Error al guardar el producto.", e);
            }
        }
    }

    @Override
    public void actualizar(Producto producto) throws PersistenciaException {

        String sqlVinilo = "UPDATE producto SET " +
                "titulo = ?, artista = ?, tipo_producto_id = ?, " +
                "precio = ?, stock = ?, anio = ?, genero_id = ?, velocidad_id = ?, tamanio_id = ? " +
                "WHERE id = ?";

        String sqlCD = "UPDATE producto SET " +
                "titulo = ?, artista = ?, tipo_producto_id = ?, " +
                "precio = ?, stock = ?, anio = ?, genero_id = ? " +
                "WHERE id = ?";

        if (producto instanceof Vinilo vinilo) {

            try (Connection cn = ConexionDB.getConnection();
                 PreparedStatement ps = cn.prepareStatement(sqlVinilo)) {

                ps.setString(1, vinilo.getTitulo());
                ps.setString(2, vinilo.getArtista());
                ps.setInt(3, vinilo.getTipoProducto().getId());
                ps.setInt(4, vinilo.getPrecio());
                ps.setInt(5, vinilo.getStock());
                ps.setInt(6, vinilo.getAnio());
                ps.setInt(7, vinilo.getGenero().getId());
                ps.setInt(8, vinilo.getVelocidad().getId());
                ps.setInt(9, vinilo.getTamanio().getId());
                ps.setInt(10, vinilo.getId());

                ps.executeUpdate();

            } catch (SQLException e) {
                throw new PersistenciaException(
                        "Error al actualizar el producto.", e);
            }

        } else if (producto instanceof CD cd) {

            try (Connection cn = ConexionDB.getConnection();
                 PreparedStatement ps = cn.prepareStatement(sqlCD)) {

                ps.setString(1, cd.getTitulo());
                ps.setString(2, cd.getArtista());
                ps.setInt(3, cd.getTipoProducto().getId());
                ps.setInt(4, cd.getPrecio());
                ps.setInt(5, cd.getStock());
                ps.setInt(6, cd.getAnio());
                ps.setInt(7, cd.getGenero().getId());
                ps.setInt(8,cd.getId());

                ps.executeUpdate();

            } catch (SQLException e) {
                throw new PersistenciaException(
                        "Error al actualizar el producto.", e);
            }

        } else {
            throw new PersistenciaException(
                    "Tipo de producto no reconocido.");
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        String sql = "DELETE FROM producto WHERE id = ?";

        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas == 0) {
                throw new PersistenciaException(
                        "No se encontró un producto con el ID: " + id);
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al eliminar el producto.", e);
        }
    }

}
