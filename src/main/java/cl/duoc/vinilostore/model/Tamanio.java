package cl.duoc.vinilostore.model;

public class Tamanio {
    private int id;
    private int nombre;

    public Tamanio(int id, int nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public int getNombre() {
        return nombre;
    }

    public void setNombre(int nombre) {
        this.nombre = nombre;
    }
}
