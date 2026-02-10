package app.controllers;

import app.models.Biologo;
import app.services.BiologoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Controlador para gestión de Biólogos.
 */
public class BiologoController {
    
    @FXML
    private TableView<Biologo> biologosTable;

    @FXML
    private TableColumn<Biologo, String> idColumn;

    @FXML
    private TableColumn<Biologo, String> nombreColumn;

    @FXML
    private TableColumn<Biologo, String> especialidadColumn;

    @FXML
    private TableColumn<Biologo, String> emailColumn;

    @FXML
    private TextField nombreInput;

    @FXML
    private TextField especialidadInput;

    @FXML
    private TextField emailInput;

    @FXML
    private Spinner<Integer> yearsSpinner;

    @FXML
    private Label statusLabel;

    private BiologoService biologoService;

    @FXML
    public void initialize() {
        this.biologoService = new BiologoService();
        configurarTabla();
        cargarBiologos();
        configurarSpinner();
    }

    private void configurarTabla() {
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        nombreColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNombre()));
        especialidadColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEspecialidad()));
        emailColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
    }

    private void configurarSpinner() {
        yearsSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 60, 0));
    }

    private void cargarBiologos() {
        ObservableList<Biologo> biologos = FXCollections.observableArrayList(
                biologoService.obtenerTodosBiologos()
        );
        biologosTable.setItems(biologos);
    }

    @FXML
    public void agregarBiologo() {
        String nombre = nombreInput.getText();
        String especialidad = especialidadInput.getText();
        String email = emailInput.getText();
        int years = yearsSpinner.getValue();

        if (nombre.isEmpty() || especialidad.isEmpty() || email.isEmpty()) {
            statusLabel.setText("Error: Completa todos los campos");
            return;
        }

        try {
            biologoService.crearBiologo(nombre, especialidad, email, years);
            statusLabel.setText("✓ Biólogo agregado exitosamente");
            limpiarFormulario();
            cargarBiologos();
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    public void eliminarBiologo() {
        Biologo selected = biologosTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Error: Selecciona un biólogo");
            return;
        }

        try {
            biologoService.eliminarBiologo(selected.getId());
            statusLabel.setText("✓ Biólogo eliminado");
            cargarBiologos();
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        nombreInput.clear();
        especialidadInput.clear();
        emailInput.clear();
        yearsSpinner.getValueFactory().setValue(0);
    }
}
