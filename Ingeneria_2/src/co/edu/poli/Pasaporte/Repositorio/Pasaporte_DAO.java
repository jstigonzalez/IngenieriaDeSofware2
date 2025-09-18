package co.edu.poli.Pasaporte.Repositorio;

import co.edu.poli.Pasaporte.Servicios.ConexionDB;
import co.edu.poli.Pasaporte.Servicios.FactoriaPasaporte;
import co.edu.poli.Pasaporte.Servicios.FactoriaOrdinario;
import co.edu.poli.Pasaporte.Servicios.Factoria_MisionDiplomatica;
import co.edu.poli.Pasaporte.model.Pais;
import co.edu.poli.Pasaporte.model.Pasaporte;
import co.edu.poli.Pasaporte.model.Titular;
import co.edu.poli.Pasaporte.model.Pasaporte_Ordinario;
import co.edu.poli.Pasaporte.model.Pasaporte_Diplomatico;

import java.sql.*;

public class Pasaporte_DAO implements Crud<Pasaporte> {

    private void mostrarTipo(Pasaporte pasaporte) {
        if (pasaporte != null) {
            if (pasaporte instanceof Pasaporte_Ordinario) {
                System.out.println("✅ Tipo de pasaporte: Ordinario");
            } else if (pasaporte instanceof Pasaporte_Diplomatico) {
                System.out.println("✅ Tipo de pasaporte: Misión Diplomática");
            } else {
                System.out.println("❌ Tipo de pasaporte desconocido");
            }
        }
    }

    @Override
    public void create_T(Pasaporte pasaporte) {
        String sql = "INSERT INTO pasaporte (id, fecha_expedicion, titular_id, pais_codigo, tipo) " +
                     "VALUES (?, ?, ?, ?, ?) " +
                     "ON CONFLICT (id) DO UPDATE SET " +
                     "fecha_expedicion = EXCLUDED.fecha_expedicion, " +
                     "titular_id = EXCLUDED.titular_id, " +
                     "pais_codigo = EXCLUDED.pais_codigo, " +
                     "tipo = EXCLUDED.tipo";
        try (Connection conn = ConexionDB.getInstancia().getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pasaporte.getId());
            stmt.setString(2, pasaporte.getFechaExpedicion());
            stmt.setString(3, pasaporte.getTitular().getId());
            stmt.setString(4, pasaporte.getPais().getCodigo());

            if (pasaporte instanceof Pasaporte_Ordinario) {
                stmt.setString(5, "ordinario");
            } else if (pasaporte instanceof Pasaporte_Diplomatico) {
                stmt.setString(5, "mision diplomatica");
            } else {
                stmt.setString(5, "desconocido");
            }

            stmt.executeUpdate();
            System.out.println("✅ Pasaporte insertado/actualizado en Supabase");
            mostrarTipo(pasaporte);
        } catch (SQLException e) {
            System.err.println("❌ Error creando/actualizando pasaporte: " + e.getMessage());
        }
    }

    @Override
    public Pasaporte read_T(String id) {
        String sql = "SELECT * FROM pasaporte WHERE id = ?";
        Pasaporte pasaporte = null;

        try (Connection conn = ConexionDB.getInstancia().getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String fechaExp = rs.getString("fecha_expedicion");
                String titularId = rs.getString("titular_id");
                String paisCodigo = rs.getString("pais_codigo");
                String tipo = rs.getString("tipo");

                // 👉 Usamos la factoría
                FactoriaPasaporte factoria = null;
                if ("ordinario".equalsIgnoreCase(tipo)) {
                    factoria = new FactoriaOrdinario();
                } else if ("mision diplomatica".equalsIgnoreCase(tipo)) {
                    factoria = new Factoria_MisionDiplomatica();
                }

                if (factoria != null) {
                    pasaporte = factoria.createPasaporte(rs.getString("id"), fechaExp, titularId, paisCodigo);
                }

                if (pasaporte != null) {
                    System.out.println("✅ Pasaporte leído desde BD: " + pasaporte);
                    mostrarTipo(pasaporte);
                }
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
        try (Connection conn = ConexionDB.getInstancia().getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pasaporte.getFechaExpedicion());
            stmt.setString(2, pasaporte.getTitular().getId());
            stmt.setString(3, pasaporte.getPais().getCodigo());

            if (pasaporte instanceof Pasaporte_Ordinario) {
                stmt.setString(4, "ordinario");
            } else if (pasaporte instanceof Pasaporte_Diplomatico) {
                stmt.setString(4, "mision diplomatica");
            } else {
                stmt.setString(4, "desconocido");
            }

            stmt.setString(5, pasaporte.getId());

            stmt.executeUpdate();
            System.out.println("✅ Pasaporte actualizado en Supabase");
            mostrarTipo(pasaporte);
        } catch (SQLException e) {
            System.err.println("❌ Error actualizando pasaporte: " + e.getMessage());
        }
    }

    @Override
    public void delete_T(String id) {
        Pasaporte pasaporte = read_T(id); // Leemos primero para mostrar tipo antes de eliminar
        String sql = "DELETE FROM pasaporte WHERE id = ?";
        try (Connection conn = ConexionDB.getInstancia().getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            stmt.executeUpdate();
            System.out.println("✅ Pasaporte eliminado de Supabase");
            mostrarTipo(pasaporte);
        } catch (SQLException e) {
            System.err.println("❌ Error eliminando pasaporte: " + e.getMessage());
        }
    }
}