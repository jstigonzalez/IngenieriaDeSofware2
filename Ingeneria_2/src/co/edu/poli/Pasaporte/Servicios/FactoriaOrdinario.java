package co.edu.poli.Pasaporte.Servicios;

import co.edu.poli.Pasaporte.model.*;

public class FactoriaOrdinario implements FactoriaPasaporte {

    @Override
    public Pasaporte createPasaporte(String id, String fechaExp, String titularId, String paisCodigo) {
        Titular titular = new Titular(titularId, "Desconocido", "2000-01-01");
        Pais pais = new Pais(paisCodigo, "Desconocido", null);
        return new Pasaporte_Ordinario(titularId, fechaExp, titular, pais, paisCodigo);
    }
}