package cl.duoc.vinilostore.model;

public class Velocidad {
    private int id;
    private String rpm;

    public Velocidad(int id, String rpm) {
        this.id = id;
        this.rpm = rpm;
    }

    public int getId() {
        return id;
    }

    public String getRpm() {
        return rpm;
    }

    public void setRpm(String rpm) {
        this.rpm = rpm;
    }

    @Override
    public String toString() {
        return rpm;
    }
}
