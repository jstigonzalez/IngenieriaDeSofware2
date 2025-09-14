module Ingeneria_2 {
    requires java.sql;
    requires org.postgresql.jdbc;

    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.poli.Pasaporte.Controlador to javafx.fxml;
    opens co.edu.poli.Pasaporte.Vista to javafx.graphics, javafx.fxml;

    exports co.edu.poli.Pasaporte.Vista;
}
