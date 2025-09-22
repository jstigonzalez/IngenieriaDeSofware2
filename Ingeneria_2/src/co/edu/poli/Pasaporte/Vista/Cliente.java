package co.edu.poli.Pasaporte.Vista;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;

import co.edu.poli.Pasaporte.model.Ciudad;
import co.edu.poli.Pasaporte.model.Pais;
import co.edu.poli.Pasaporte.model.Titular;
import co.edu.poli.Pasaporte.model.Pasaporte;

import co.edu.poli.Pasaporte.Repositorio.Pais_DAO;
import co.edu.poli.Pasaporte.Repositorio.Pasaporte_DAO;
import co.edu.poli.Pasaporte.Repositorio.Titular_DAO;
import co.edu.poli.Pasaporte.Servicios.ConexionDB;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
//h
public class Cliente extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/poli/Pasaporte/Vista/Formulario_Controlador.fxml"));
        Scene scene = new Scene(loader.load());
        primaryStage.setTitle("Gestión de Pasaportes");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);  // <-- aquí inicia JavaFX
    }
}
