package cl.duoc.vinilostore.model;

public class Producto {

    private int id;
    private String titulo;
    private String nombre_artista;
    private int precio_venta;
    private int stock;
    private int anio;
    private Genero genero;


    public Producto(int id, String titulo, String nombre_artista, int precio_venta, int stock, int anio, Genero genero) {
        this.id = id;
        this.titulo = titulo;
        this.nombre_artista = nombre_artista;
        this.precio_venta = precio_venta;
        this.stock = stock;
        this.anio = anio;
        this.genero = genero;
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

    public String getNombre_artista() {
        return nombre_artista;
    }

    public void setNombre_artista(String nombre_artista) {
        this.nombre_artista = nombre_artista;
    }

    public int getPrecio_venta() {
        return precio_venta;
    }

    public void setPrecio_venta(int precio_venta) {
        this.precio_venta = precio_venta;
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
}
