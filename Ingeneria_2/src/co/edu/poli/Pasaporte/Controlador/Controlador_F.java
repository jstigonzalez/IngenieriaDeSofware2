package co.edu.poli.Pasaporte.Controlador;

import co.edu.poli.Pasaporte.Repositorio.Pasaporte_DAO;
import co.edu.poli.Pasaporte.model.Pasaporte;
import co.edu.poli.Pasaporte.model.Pasaporte_Ordinario;
import co.edu.poli.Pasaporte.model.Pasaporte_Diplomatico;
import co.edu.poli.Pasaporte.model.Pais;
import co.edu.poli.Pasaporte.model.Titular;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class Controlador_F {

    @FXML private Button btnCreate;
    @FXML private Button btnRead;
    @FXML private Button btnUpdate;
    @FXML private Button btnDelete;

    @FXML private TextField txtId;
    @FXML private TextField txtFecha;
    @FXML private TextField txtTitular;
    @FXML private TextField txtPais;

    @FXML private RadioButton rbOrdinario;
    @FXML private RadioButton rbMision;
    @FXML private ToggleGroup tipoGroup;

    private Pasaporte_DAO dao = new Pasaporte_DAO();

    @FXML
    void Click(ActionEvent event) {
        Object source = event.getSource();

        if (source == btnCreate) {
            createPasaporte();
        } else if (source == btnRead) {
            readPasaporte();
        } else if (source == btnUpdate) {
            updatePasaporte();
        } else if (source == btnDelete) {
            deletePasaporte();
        }
    }

    private String getTipoSeleccionado() {
        if (rbOrdinario.isSelected()) return "ORDINARIO";
        if (rbMision.isSelected()) return "MISION DIPLOMATICA";
        return null;
    }

    private void createPasaporte() {
        try {
            String tipo = getTipoSeleccionado();
            if (tipo == null) {
                showAlert(Alert.AlertType.WARNING, "Atención", "Seleccione un tipo de pasaporte");
                return;
            }

            Pasaporte p;
            if ("ORDINARIO".equalsIgnoreCase(tipo)) {
                p = new Pasaporte_Ordinario(txtId.getText(), txtFecha.getText(),
                        new Titular(txtTitular.getText(), "NombreEjemplo", "2000-01-01"),
                        new Pais(txtPais.getText(), "PaisEjemplo", null),
                        "Turismo");
            } else {
                p = new Pasaporte_Diplomatico(txtId.getText(), txtFecha.getText(),
                        new Titular(txtTitular.getText(), "NombreEjemplo", "2000-01-01"),
                        new Pais(txtPais.getText(), "PaisEjemplo", null),
                        "Misión Oficial");
            }

            dao.create_T(p);

            showAlert(Alert.AlertType.INFORMATION, "Éxito", "Pasaporte creado correctamente ✅");
            System.out.println("✅ Pasaporte guardado: " + p.getId() + " Tipo: " + tipo);

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "No se pudo crear el pasaporte:\n" + e.getMessage());
            System.err.println("❌ Error al crear pasaporte: " + e.getMessage());
        }
    }

    private void readPasaporte() {
        try {
            Pasaporte p = dao.read_T(txtId.getText());
            if (p != null) {
                txtFecha.setText(p.getFechaExpedicion());
                txtTitular.setText(p.getTitular().getId());
                txtPais.setText(p.getPais().getCodigo());

                if ("ORDINARIO".equalsIgnoreCase(p.getTipo())) {
                    rbOrdinario.setSelected(true);
                } else if ("MISION DIPLOMATICA".equalsIgnoreCase(p.getTipo())) {
                    rbMision.setSelected(true);
                }

                showAlert(Alert.AlertType.INFORMATION, "Consulta", "Pasaporte encontrado ✅");
                System.out.println("🔎 Pasaporte leído: " + p.getId() + " Tipo: " + p.getTipo());
            } else {
                showAlert(Alert.AlertType.WARNING, "Consulta", "No se encontró pasaporte con ese ID");
                System.out.println("⚠️ No se encontró pasaporte con ID: " + txtId.getText());
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "No se pudo leer el pasaporte:\n" + e.getMessage());
            System.err.println("❌ Error al leer pasaporte: " + e.getMessage());
        }
    }

    private void updatePasaporte() {
        try {
            String tipo = getTipoSeleccionado();
            if (tipo == null) {
                showAlert(Alert.AlertType.WARNING, "Atención", "Seleccione un tipo de pasaporte");
                return;
            }

            Pasaporte p;
            if ("ORDINARIO".equalsIgnoreCase(tipo)) {
                p = new Pasaporte_Ordinario(txtId.getText(), txtFecha.getText(),
                        new Titular(txtTitular.getText(), "NombreEjemplo", "2000-01-01"),
                        new Pais(txtPais.getText(), "PaisEjemplo", null),
                        "Turismo");
            } else {
                p = new Pasaporte_Diplomatico(txtId.getText(), txtFecha.getText(),
                        new Titular(txtTitular.getText(), "NombreEjemplo", "2000-01-01"),
                        new Pais(txtPais.getText(), "PaisEjemplo", null),
                        "Misión Oficial");
            }

            dao.update_T(p);

            showAlert(Alert.AlertType.INFORMATION, "Éxito", "Pasaporte actualizado correctamente ✅");
            System.out.println("♻️ Pasaporte actualizado: " + p.getId() + " Tipo: " + tipo);

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "No se pudo actualizar el pasaporte:\n" + e.getMessage());
            System.err.println("❌ Error al actualizar pasaporte: " + e.getMessage());
        }
    }

    private void deletePasaporte() {
        try {
            dao.delete_T(txtId.getText());
            showAlert(Alert.AlertType.INFORMATION, "Éxito", "Pasaporte eliminado correctamente ✅");
            System.out.println("🗑️ Pasaporte eliminado: " + txtId.getText());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "No se pudo eliminar el pasaporte:\n" + e.getMessage());
            System.err.println("❌ Error al eliminar pasaporte: " + e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}