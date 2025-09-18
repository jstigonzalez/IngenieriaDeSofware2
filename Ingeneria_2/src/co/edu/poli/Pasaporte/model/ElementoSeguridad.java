package co.edu.poli.Pasaporte.model;
	
	public class ElementoSeguridad {
	    private String id;
	    private String tipo;
	    private String descripcion;
	
	    // 🔒 Constructor privado
	    private ElementoSeguridad(Builder builder) {
	        this.id = builder.id;
	        this.tipo = builder.tipo;
	        this.descripcion = builder.descripcion;
	    }
	
	   
	    public static class Builder {
	        private String id;
	        private String tipo;
	        private String descripcion;
	
	        public Builder setId(String id) {
	            this.id = id;
	            return this;
	        }
	
	        public Builder setTipo(String tipo) {
	            this.tipo = tipo;
	            return this;
	        }
	
	        public Builder setDescripcion(String descripcion) {
	            this.descripcion = descripcion;
	            return this;
	        }
	
	        public ElementoSeguridad build() {
	            return new ElementoSeguridad(this);
	        }
	    }
	
	    // ✅ Getters
	    public String getId() { return id; }
	    public String getTipo() { return tipo; }
	    public String getDescripcion() { return descripcion; }
	
	    @Override
	    public String toString() {
	        return "ElementoSeguridad{" +
	                "id='" + id + '\'' +
	                ", tipo='" + tipo + '\'' +
	                ", descripcion='" + descripcion + '\'' +
	                '}';
	    }
	}