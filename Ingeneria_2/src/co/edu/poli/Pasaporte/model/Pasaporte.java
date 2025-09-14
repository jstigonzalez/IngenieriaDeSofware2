package co.edu.poli.Pasaporte.model;

import java.util.Objects;

public class Pasaporte {

    private String id;
    private String fechaExpedicion; // ahora es String
    private Titular titular;
    private Pais pais;
    private String tipo; // nuevo atributo

    // Constructor
    public Pasaporte(String id, String fechaExpedicion, Titular titular, Pais pais, String tipo) {
        this.id = id;
        this.fechaExpedicion = fechaExpedicion;
        this.titular = titular;
        this.pais = pais;
        this.tipo = tipo; // asignamos tipo
    }

    // Getters y setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFechaExpedicion() {
        return fechaExpedicion;
    }

    public void setFechaExpedicion(String fechaExpedicion) {
        this.fechaExpedicion = fechaExpedicion;
    }

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Pasaporte [id=" + id +
               ", fechaExpedicion=" + (fechaExpedicion != null ? fechaExpedicion : "null") +
               ", titular=" + (titular != null ? titular.getId() : "null") +
               ", pais=" + (pais != null ? pais.getCodigo() : "null") +
               ", tipo=" + (tipo != null ? tipo : "null") +
               "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pasaporte)) return false;
        Pasaporte that = (Pasaporte) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
