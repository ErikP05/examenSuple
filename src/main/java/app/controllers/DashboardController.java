package app.controllers;

import app.services.BiologoService;
import app.services.AnimalMutadoService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Controlador para el dashboard principal.
 */
public class DashboardController {

    @FXML
    private VBox epDashboardContainer;

    @FXML
    private Label epTotalBiologosLabel;

    @FXML
    private Label epTotalAnimalesLabel;

    @FXML
    private Label epAnimalesExperimentoLabel;

    private BiologoService epBiologoService;
    private AnimalMutadoService epAnimalService;

    @FXML
    public void epInitialize() {
        this.epBiologoService = new BiologoService();
        this.epAnimalService = new AnimalMutadoService();
        epActualizarEstadisticas();
    }

    private void epActualizarEstadisticas() {
        int epTotalBiologos = epBiologoService.epObtenerTotalBiologos();
        int epTotalAnimales = epAnimalService.epObtenerTotalAnimales();
        int epAnimalesEnExperimento = epAnimalService.epObtenerAnimalesEnExperimento().size();

        epTotalBiologosLabel.setText(String.valueOf(epTotalBiologos));
        epTotalAnimalesLabel.setText(String.valueOf(epTotalAnimales));
        epAnimalesExperimentoLabel.setText(String.valueOf(epAnimalesEnExperimento));
    }

    public void epRefrescar() {
        epActualizarEstadisticas();
    }
}
