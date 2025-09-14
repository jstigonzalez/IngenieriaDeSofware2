package co.edu.poli.Pasaporte.Repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import co.edu.poli.Pasaporte.model.Titular;

public class Titular_DAO implements Crud<Titular> {

    private Connection con;

    public Titular_DAO(Connection con) {
        this.con = con;
    }

    @Override
    public void create_T(Titular obj) {
        String sql = "INSERT INTO Titular (id, nombre, fec_nac) VALUES (?, ?, ?) " +
                     "ON CONFLICT (id) DO UPDATE SET nombre = EXCLUDED.nombre, fec_nac = EXCLUDED.fec_nac";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getId());
            ps.setString(2, obj.getNombre());
            ps.setDate(3, java.sql.Date.valueOf(obj.getFecNac()));
            ps.executeUpdate();
            System.out.println("✅ Titular insertado/actualizado: " + obj);
        } catch (SQLException e) {
            System.err.println("❌ Error creando titular: " + e.getMessage());
        }
    }

    @Override
    public Titular read_T(String id) {
        String sql = "SELECT * FROM Titular WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Titular t = new Titular(
                        rs.getString("id"),
                        rs.getString("nombre"),
                        rs.getDate("fec_nac").toString()
                );
                return t;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error leyendo titular: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void update_T(Titular obj) {
        String sql = "UPDATE Titular SET nombre = ?, fec_nac = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNombre());
            ps.setDate(2, java.sql.Date.valueOf(obj.getFecNac()));
            ps.setString(3, obj.getId());
            ps.executeUpdate();
            System.out.println("✅ Titular actualizado correctamente: " + obj);
        } catch (SQLException e) {
            System.err.println("❌ Error actualizando titular: " + e.getMessage());
        }
    }

    @Override
    public void delete_T(String id) {
        String sql = "DELETE FROM Titular WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
            System.out.println("✅ Titular eliminado correctamente: " + id);
        } catch (SQLException e) {
            System.err.println("❌ Error eliminando titular: " + e.getMessage());
        }
    }
}
