package app.controllers;

import app.models.EPPerroPilatuña;
import app.services.AnimalMutadoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class EntrenamientoController {

    @FXML
    private TableView<EPPerroPilatuña> epEntrenamientoTable;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epNombreColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epSexoColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, Integer> epArmasColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, Integer> epEntrenamientoColumn;

    @FXML
    private TableColumn<EPPerroPilatuña, String> epEstadoColumn;

    @FXML
    private Label epStatusLabel;

    private AnimalMutadoService epAnimalService;

    @FXML
    public void epInitialize() {
        this.epAnimalService = new AnimalMutadoService();
        epConfigurarTabla();
        epCargarDatos();
    }

    private void epConfigurarTabla() {
        epNombreColumn.setCellValueFactory(epCellData -> new SimpleStringProperty(epCellData.getValue().epGetNombre()));
        epSexoColumn.setCellValueFactory(epCellData -> new SimpleStringProperty(epCellData.getValue().epGetSexo()));
        epArmasColumn.setCellValueFactory(
                epCellData -> new SimpleIntegerProperty(epCellData.getValue().epGetIntegraArma()).asObject());
        epEntrenamientoColumn.setCellValueFactory(
                epCellData -> new SimpleIntegerProperty(epCellData.getValue().epGetIntegraEntrenamiento()).asObject());
        epEstadoColumn.setCellValueFactory(epCellData -> new SimpleStringProperty(epCellData.getValue().epGetEstado()));
    }

    private void epCargarDatos() {
        ObservableList<EPPerroPilatuña> epPerros = FXCollections
                .observableArrayList(epAnimalService.epObtenerTodosAnimales());
        epEntrenamientoTable.setItems(epPerros);
    }

    @FXML
    public void epEntrenarSeleccionado() {
        EPPerroPilatuña epSeleccionado = epEntrenamientoTable.getSelectionModel().getSelectedItem();
        if (epSeleccionado == null) {
            epStatusLabel.setText("Error: Seleccione un perro para entrenar");
            return;
        }

        try {
            epAnimalService.epEntrenarPerro(epSeleccionado.epGetId());
            epStatusLabel.setText("¡Entrenamiento exitoso para " + epSeleccionado.epGetNombre() + "!");
            epCargarDatos();
        } catch (Exception epE) {
            epStatusLabel.setText("Error al entrenar: " + epE.getMessage());
        }
    }
}
