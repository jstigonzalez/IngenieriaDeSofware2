package co.edu.poli.Pasaporte.model;

public class Pasaporte_Diplomatico extends Pasaporte {

    private String motivoMision;

    public Pasaporte_Diplomatico(String id, String fechaExpedicion, Titular titular, Pais pais, String motivoMision) {
        super(id, fechaExpedicion, titular, pais, "MISION DIPLOMATICA");
        this.motivoMision = motivoMision;
    }

    public String getMotivoMision() { return motivoMision; }
    public void setMotivoMision(String motivoMision) { this.motivoMision = motivoMision; }

    @Override
    public void mostrarInfo() {
        System.out.println("Pasaporte Diplomático → " + toString() + " Motivo de misión: " + motivoMision);
    }
}