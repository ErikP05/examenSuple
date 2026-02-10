package app.controllers;

import app.models.AnimalMutado;
import app.services.AnimalMutadoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Controlador para gestión de Animales Mutados.
 */
public class AnimalMutadoController {
    
    @FXML
    private TableView<AnimalMutado> animalesTable;

    @FXML
    private TableColumn<AnimalMutado, String> idColumn;

    @FXML
    private TableColumn<AnimalMutado, String> nombreColumn;

    @FXML
    private TableColumn<AnimalMutado, String> especieColumn;

    @FXML
    private TableColumn<AnimalMutado, String> mutacionColumn;

    @FXML
    private TextField nombreInput;

    @FXML
    private TextField especieInput;

    @FXML
    private TextField mutacionInput;

    @FXML
    private TextField biologoInput;

    @FXML
    private Spinner<Integer> tasaMortalidadSpinner;

    @FXML
    private Label statusLabel;

    private AnimalMutadoService animalService;

    @FXML
    public void initialize() {
        this.animalService = new AnimalMutadoService();
        configurarTabla();
        cargarAnimales();
        configurarSpinner();
    }

    private void configurarTabla() {
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        nombreColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNombre()));
        especieColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEspecieOriginal()));
        mutacionColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getMutacionADN()));
    }

    private void configurarSpinner() {
        tasaMortalidadSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
    }

    private void cargarAnimales() {
        ObservableList<AnimalMutado> animales = FXCollections.observableArrayList(
                animalService.obtenerTodosAnimales()
        );
        animalesTable.setItems(animales);
    }

    @FXML
    public void agregarAnimal() {
        String nombre = nombreInput.getText();
        String especie = especieInput.getText();
        String mutacion = mutacionInput.getText();
        String biologo = biologoInput.getText();
        int tasa = tasaMortalidadSpinner.getValue();

        if (nombre.isEmpty() || especie.isEmpty() || mutacion.isEmpty() || biologo.isEmpty()) {
            statusLabel.setText("Error: Completa todos los campos");
            return;
        }

        try {
            animalService.crearAnimal(nombre, especie, mutacion, tasa, biologo);
            statusLabel.setText("✓ Animal agregado exitosamente");
            limpiarFormulario();
            cargarAnimales();
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    public void eliminarAnimal() {
        AnimalMutado selected = animalesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Error: Selecciona un animal");
            return;
        }

        try {
            animalService.eliminarAnimal(selected.getId());
            statusLabel.setText("✓ Animal eliminado");
            cargarAnimales();
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    public void iniciarExperimento() {
        AnimalMutado selected = animalesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Error: Selecciona un animal");
            return;
        }

        try {
            animalService.iniciarExperimento(selected.getId());
            statusLabel.setText("✓ Experimento iniciado");
            cargarAnimales();
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        nombreInput.clear();
        especieInput.clear();
        mutacionInput.clear();
        biologoInput.clear();
        tasaMortalidadSpinner.getValueFactory().setValue(0);
    }
}
