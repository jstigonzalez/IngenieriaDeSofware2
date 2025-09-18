package co.edu.poli.Pasaporte.Vista;

import co.edu.poli.Pasaporte.model.*;

public class Main {
    public static void main(String[] args) {
        // ✅ Builder: crear elemento de seguridad
        ElementoSeguridad holograma = new ElementoSeguridad.Builder()
                .setId("ES001")
                .setTipo("Holograma UV")
                .setDescripcion("Sello de seguridad visible con luz ultravioleta")
                .build();

        // ✅ Titular y Prototype
        Titular titular1 = new Titular("T001", "Jonathan Russi", "2000-01-01");
        Titular titularClonado = titular1.clone();

        // ✅ Pasaporte Ordinario con elemento de seguridad
        Pasaporte_Ordinario pasaporte = new Pasaporte_Ordinario("P001", "2025-09-17", titular1, new Pais("CO", "Colombia", null), "Ordinario");
        pasaporte.setElementoSeguridad(holograma);

        // 🔎 Mostrar en consola
        System.out.println("👉 Elemento creado con Builder: " + holograma);
        System.out.println("👉 Titular original: " + titular1);
        System.out.println("👉 Titular clonado: " + titularClonado);
        System.out.println("👉 Pasaporte Ordinario: " + pasaporte);
    }
}