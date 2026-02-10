package app.controllers;

import app.models.EPBiologo;
import app.services.BiologoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Controlador para gestion de Biologos.
 */
public class BiologoController {

    @FXML
    private TableView<EPBiologo> epBiologosTable;

    @FXML
    private TableColumn<EPBiologo, String> epIdColumn;

    @FXML
    private TableColumn<EPBiologo, String> epNombreColumn;

    @FXML
    private TableColumn<EPBiologo, String> epEspecialidadColumn;

    @FXML
    private TableColumn<EPBiologo, String> epEmailColumn;

    @FXML
    private TextField epNombreInput;

    @FXML
    private TextField epEspecialidadInput;

    @FXML
    private TextField epEmailInput;

    @FXML
    private Spinner<Integer> epYearsSpinner;

    @FXML
    private Label epStatusLabel;

    private BiologoService epBiologoService;

    @FXML
    public void epInitialize() {
        this.epBiologoService = new BiologoService();
        epConfigurarTabla();
        epCargarBiologos();
    }

    private void epConfigurarTabla() {
        epIdColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(epCellData.getValue().epGetCedula()));
        epNombreColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(epCellData.getValue().epGetNombre()));
        epEspecialidadColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(
                        epCellData.getValue().epGetEspecialidad()));
        epEmailColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(epCellData.getValue().epGetEmail()));
    }

    private void epCargarBiologos() {
        ObservableList<EPBiologo> epBiologos = FXCollections.observableArrayList(
                epBiologoService.epObtenerTodosBiologos());
        epBiologosTable.setItems(epBiologos);
    }

    @FXML
    public void epAgregarBiologo() {
        String epNombre = epNombreInput.getText();
        String epEspecialidad = epEspecialidadInput.getText();
        String epEmail = epEmailInput.getText();

        if (epNombre.isEmpty() || epEspecialidad.isEmpty() || epEmail.isEmpty()) {
            epStatusLabel.setText("Error: Completa todos los campos");
            return;
        }

        try {
            epBiologoService.epCrearBiologo(epNombre, epEspecialidad, epEmail, 0);
            epStatusLabel.setText("[+] Biologo agregado exitosamente");
            epLimpiarFormulario();
            epCargarBiologos();
        } catch (Exception epE) {
            epStatusLabel.setText("Error: " + epE.getMessage());
        }
    }

    @FXML
    public void epEliminarBiologo() {
        EPBiologo epSelected = epBiologosTable.getSelectionModel().getSelectedItem();
        if (epSelected == null) {
            epStatusLabel.setText("Error: Selecciona un biologo");
            return;
        }

        try {
            epBiologoService.epEliminarBiologo(epSelected.epGetCedula());
            epStatusLabel.setText("[+] Biologo eliminado");
            epCargarBiologos();
        } catch (Exception epE) {
            epStatusLabel.setText("Error: " + epE.getMessage());
        }
    }

    private void epLimpiarFormulario() {
        epNombreInput.clear();
        epEspecialidadInput.clear();
        epEmailInput.clear();
    }
}
