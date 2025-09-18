package co.edu.poli.Pasaporte.Servicios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:postgresql://aws-1-us-west-1.pooler.supabase.com:5432/postgres?sslmode=require";
    private static final String USER = "postgres.vhfgnxktfzqpkxrwmtmg";
    private static final String PASSWORD = "Ingeneria_2Dt";

    // 🔒 Instancia única (Singleton)
    private static ConexionDB instancia;

    // 🔒 Conexión única
    private Connection conexion;

    // 🔒 Constructor privado
    private ConexionDB() throws SQLException {
        try {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión establecida con Supabase (Singleton)");
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar: " + e.getMessage());
            throw e;
        }
    }

    // 🔑 Método para obtener la instancia única
    public static ConexionDB getInstancia() throws SQLException {
        if (instancia == null || instancia.getConexion().isClosed()) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    // 🔑 Método para obtener la conexión
    public Connection getConexion() {
        return conexion;
    }
}