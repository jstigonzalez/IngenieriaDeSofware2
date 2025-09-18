package co.edu.poli.Pasaporte.model;

public class Pasaporte_Ordinario extends Pasaporte {

    private ElementoSeguridad elementoSeguridad; // nuevo atributo SOLO en memoria

    public Pasaporte_Ordinario(String id, String fechaExpedicion, Titular titular, Pais pais, String tipo) {
        super(id, fechaExpedicion, titular, pais, tipo);
    }

    public void setElementoSeguridad(ElementoSeguridad elementoSeguridad) {
        this.elementoSeguridad = elementoSeguridad;
    }

    public ElementoSeguridad getElementoSeguridad() {
        return elementoSeguridad;
    }

    @Override
    public String toString() {
        return super.toString() + 
               " | ElementoSeguridad=" + (elementoSeguridad != null ? elementoSeguridad.toString() : "N/A");
    }

	@Override
	public void mostrarInfo() {
		// TODO Auto-generated method stub
		
	}
}
