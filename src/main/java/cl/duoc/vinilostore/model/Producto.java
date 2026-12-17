package cl.duoc.vinilostore.model;

public class Producto {

    private final int id;
    private String titulo;
    private String artista;
    private int precio;
    private int stock;
    private int anio;
    private Genero genero;
    private TipoProducto tipoProducto;


    public Producto(int id, String titulo, String artista, int precio, int stock, int anio, Genero genero, TipoProducto tipoProducto) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.precio = precio;
        this.stock = stock;
        this.anio = anio;
        this.genero = genero;
        this.tipoProducto = tipoProducto;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String nombre_artista) {
        this.artista = nombre_artista;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio_venta) {
        this.precio = precio_venta;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public TipoProducto getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(TipoProducto tipoProducto) {
        this.tipoProducto = tipoProducto;
    }
}
