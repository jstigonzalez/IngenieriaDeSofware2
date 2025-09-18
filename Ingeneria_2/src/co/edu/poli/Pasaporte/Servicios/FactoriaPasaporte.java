package co.edu.poli.Pasaporte.Servicios;

import co.edu.poli.Pasaporte.model.Pasaporte;

public interface FactoriaPasaporte {
    Pasaporte createPasaporte(String id, String fechaExp, String titularId, String paisCodigo);
}
