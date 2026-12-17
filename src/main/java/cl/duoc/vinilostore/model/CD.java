package cl.duoc.vinilostore.model;

public class CD extends Producto {
    public CD(int id, String titulo, String nombre_artista, int precio_venta, int stock, int anio, Genero genero, TipoProducto tipoProducto) {
        super(id, titulo, nombre_artista, precio_venta, stock, anio, genero, tipoProducto);
    }

}
