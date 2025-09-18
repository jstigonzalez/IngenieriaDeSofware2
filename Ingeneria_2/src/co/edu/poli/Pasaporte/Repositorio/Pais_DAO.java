package co.edu.poli.Pasaporte.Repositorio;

import java.sql.*;
import java.util.ArrayList;

import co.edu.poli.Pasaporte.Servicios.ConexionDB; // ✅ Importa la conexión Singleton
import co.edu.poli.Pasaporte.model.Pais;

public class Pais_DAO implements Crud<Pais> {

    private Connection con;

    public Pais_DAO() {
        try {
            // ✅ Usar Singleton
            this.con = ConexionDB.getInstancia().getConexion();
            System.out.println("✅ Conexión lista en Pais_DAO");
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("❌ Error al conectar con la base de datos", e);
        }
    }

    @Override
    public void create_T(Pais obj) {
        String sql = "INSERT INTO Pais (codigo, nombre) VALUES (?, ?) " +
                     "ON CONFLICT (codigo) DO UPDATE SET nombre = EXCLUDED.nombre";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, obj.getCodigo());
            stmt.setString(2, obj.getNombre());
            stmt.executeUpdate();
            System.out.println("✅ País insertado/actualizado: " + obj);
        } catch (SQLException e) {
            System.err.println("❌ Error creando/actualizando país: " + e.getMessage());
        }
    }

    @Override
    public Pais read_T(String id) {
        String sql = "SELECT * FROM Pais WHERE codigo = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Pais(rs.getString("codigo"), rs.getString("nombre"), new ArrayList<>());
            }
        } catch (SQLException e) {
            System.err.println("❌ Error leyendo país: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void update_T(Pais obj) {
        String sql = "UPDATE Pais SET nombre = ? WHERE codigo = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, obj.getNombre());
            stmt.setString(2, obj.getCodigo());
            stmt.executeUpdate();
            System.out.println("✅ País actualizado: " + obj);
        } catch (SQLException e) {
            System.err.println("❌ Error actualizando país: " + e.getMessage());
        }
    }

    @Override
    public void delete_T(String id) {
        String sql = "DELETE FROM Pais WHERE codigo = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.executeUpdate();
            System.out.println("✅ País eliminado con código: " + id);
        } catch (SQLException e) {
            System.err.println("❌ Error eliminando país: " + e.getMessage());
        }
    }
}