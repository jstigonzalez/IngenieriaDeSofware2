package co.edu.poli.Pasaporte.Repositorio;

import co.edu.poli.Pasaporte.model.Pais;
import co.edu.poli.Pasaporte.model.Pasaporte;
import co.edu.poli.Pasaporte.model.Titular;

import java.sql.*;

public class Pasaporte_DAO implements Crud<Pasaporte> {

    @Override
    public void create_T(Pasaporte pasaporte) {
        String sql = "INSERT INTO pasaporte (id, fecha_expedicion, titular_id, pais_codigo, tipo) " +
                     "VALUES (?, ?, ?, ?, ?) " +
                     "ON CONFLICT (id) DO UPDATE SET " +
                     "fecha_expedicion = EXCLUDED.fecha_expedicion, " +
                     "titular_id = EXCLUDED.titular_id, " +
                     "pais_codigo = EXCLUDED.pais_codigo, " +
                     "tipo = EXCLUDED.tipo";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pasaporte.getId());
            stmt.setString(2, pasaporte.getFechaExpedicion());
            stmt.setString(3, pasaporte.getTitular().getId());
            stmt.setString(4, pasaporte.getPais().getCodigo());
            stmt.setString(5, pasaporte.getTipo()); // ahora incluimos tipo

            stmt.executeUpdate();
            System.out.println("✅ Pasaporte insertado/actualizado en Supabase");
        } catch (SQLException e) {
            System.err.println("❌ Error creando/actualizando pasaporte: " + e.getMessage());
        }
    }

    @Override
    public Pasaporte read_T(String id) {
        String sql = "SELECT * FROM pasaporte WHERE id = ?";
        Pasaporte pasaporte = null;

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String fechaExp = rs.getString("fecha_expedicion");
                String titularId = rs.getString("titular_id");
                String paisCodigo = rs.getString("pais_codigo");
                String tipo = rs.getString("tipo"); // leemos tipo

                Titular titular = new Titular(titularId, "Desconocido", "2000-01-01");
                Pais pais = new Pais(paisCodigo, "Desconocido", null);

                pasaporte = new Pasaporte(
                        rs.getString("id"),
                        fechaExp,
                        titular,
                        pais,
                        tipo // inicializamos tipo
                );

                System.out.println("✅ Pasaporte leído desde BD: " + pasaporte);
            } else {
                System.out.println("❌ No se encontró el pasaporte con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error leyendo pasaporte: " + e.getMessage());
        }

        return pasaporte;
    }

    @Override
    public void update_T(Pasaporte pasaporte) {
        String sql = "UPDATE pasaporte SET fecha_expedicion = ?, titular_id = ?, pais_codigo = ?, tipo = ? WHERE id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pasaporte.getFechaExpedicion());
            stmt.setString(2, pasaporte.getTitular().getId());
            stmt.setString(3, pasaporte.getPais().getCodigo());
            stmt.setString(4, pasaporte.getTipo()); // incluimos tipo
            stmt.setString(5, pasaporte.getId());

            stmt.executeUpdate();
            System.out.println("✅ Pasaporte actualizado en Supabase");
        } catch (SQLException e) {
            System.err.println("❌ Error actualizando pasaporte: " + e.getMessage());
        }
    }

    @Override
    public void delete_T(String id) {
        String sql = "DELETE FROM pasaporte WHERE id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            stmt.executeUpdate();
            System.out.println("✅ Pasaporte eliminado de Supabase");
        } catch (SQLException e) {
            System.err.println("❌ Error eliminando pasaporte: " + e.getMessage());
        }
    }
}
