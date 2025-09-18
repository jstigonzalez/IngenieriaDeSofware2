package co.edu.poli.Pasaporte.model;

public class Titular implements Cloneable {
    private String id;
    private String nombre;
    private String fecNac;

    public Titular(String id, String nombre, String fecNac) {
        this.id = id;
        this.nombre = nombre;
        this.fecNac = fecNac;
    }

    // ✅ Prototype: método clone
    @Override
    public Titular clone() {
        try {
            return (Titular) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar Titular", e);
        }
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFecNac() { return fecNac; }

    @Override
    public String toString() {
        return "Titular{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fecNac='" + fecNac + '\'' +
                '}';
    }
}