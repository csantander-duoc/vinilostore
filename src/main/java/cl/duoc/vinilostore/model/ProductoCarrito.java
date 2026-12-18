package cl.duoc.vinilostore.model;

public class ProductoCarrito {
    private final int id;
    private final int stockActual;
    private final int stock;
    private final String nombre;
    private final String artista;
    private final int precio;
    private int cantidad;

    public ProductoCarrito(int id, int stockActual, int stock, String nombre, String artista, int precio) {
        this.id = id;
        this.stockActual = stockActual;
        this.stock = stock;
        this.nombre = nombre;
        this.artista = artista;
        this.precio = precio;
        this.cantidad = 1;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }

    public int getStockActual() {
        return stockActual;
    }

    public int getStock() {
        return stock;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArtista() {
        return artista;
    }

    public int getPrecio() {
        return precio;
    }
}
