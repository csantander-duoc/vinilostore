package cl.duoc.vinilostore.model;

public class Vinilo extends Producto{
    private Velocidad velocidad;
    private Tamanio tamanio;

    public Vinilo(int id, String titulo, String nombre_artista, int precio_venta, int stock, int anio, Genero genero, Velocidad velocidad, Tamanio tamanio) {
        super(id, titulo, nombre_artista, precio_venta, stock, anio, genero);
        this.velocidad = velocidad;
        this.tamanio = tamanio;
    }

    public Velocidad getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(Velocidad velocidad) {
        this.velocidad = velocidad;
    }

    public Tamanio getTamanio() {
        return tamanio;
    }

    public void setTamanio(Tamanio tamanio) {
        this.tamanio = tamanio;
    }
}
