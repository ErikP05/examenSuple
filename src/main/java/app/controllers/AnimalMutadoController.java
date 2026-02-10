package app.controllers;

import app.models.EPPerroPilatuña;
import app.services.AnimalMutadoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Controlador para gestion de Animales Mutados (Perros Pilatuña).
 * //Refactorización: Uso de EPPerroPilatuña y remoción de creación manual.
 */
public class AnimalMutadoController {

    @FXML
    private TableView<EPPerroPilatuña> epAnimalesTable;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epIdColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epNombreColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epEspecieColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epMutacionColumn;

    @FXML
    private Label epStatusLabel;

    private AnimalMutadoService epAnimalService;

    @FXML
    public void epInitialize() {
        this.epAnimalService = new AnimalMutadoService();
        epConfigurarTabla();
        epCargarAnimales();
    }

    private void epConfigurarTabla() {
        epIdColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(epCellData.getValue().epGetId()));
        epNombreColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(epCellData.getValue().epGetNombre()));
        epEspecieColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty("Perro"));
        epMutacionColumn.setCellValueFactory(
                epCellData -> new javafx.beans.property.SimpleStringProperty(epCellData.getValue().epGetEstado()));
    }

    private void epCargarAnimales() {
        ObservableList<EPPerroPilatuña> epAnimales = (ObservableList) FXCollections.observableArrayList(
                epAnimalService.epObtenerTodosAnimales());
        epAnimalesTable.setItems(epAnimales);
    }

    @FXML
    public void epAgregarAnimal() {
        epStatusLabel.setText("Error: Creación manual deshabilitada.");
    }

    @FXML
    public void epEliminarAnimal() {
        epStatusLabel.setText("Error: Eliminación deshabilitada.");
    }

    @FXML
    public void epEjecutarMutacion() {
        EPPerroPilatuña epSelected = epAnimalesTable.getSelectionModel().getSelectedItem();
        if (epSelected == null) {
            epStatusLabel.setText("Error: Selecciona un perro");
            return;
        }

        try {
            epAnimalService.epEjecutarMutacion(epSelected.epGetId());
            epStatusLabel.setText("✓ Mutación ejecutada / Disparo realizado en Perro");
            epCargarAnimales();
        } catch (Exception epE) {
            epStatusLabel.setText("Error: " + epE.getMessage());
        }
    }
}
