package app.controllers;

import app.models.Biologo;
import app.models.AnimalMutado;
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
    private VBox dashboardContainer;

    @FXML
    private Label totalBiologosLabel;

    @FXML
    private Label totalAnimalesLabel;

    @FXML
    private Label animalesExperimentoLabel;

    private BiologoService biologoService;
    private AnimalMutadoService animalService;

    @FXML
    public void initialize() {
        this.biologoService = new BiologoService();
        this.animalService = new AnimalMutadoService();
        actualizarEstadisticas();
    }

    private void actualizarEstadisticas() {
        int totalBiologos = biologoService.obtenerTotalBiologos();
        int totalAnimales = animalService.obtenerTotalAnimales();
        int animalesEnExperimento = animalService.obtenerAnimalesEnExperimento().size();

        totalBiologosLabel.setText(String.valueOf(totalBiologos));
        totalAnimalesLabel.setText(String.valueOf(totalAnimales));
        animalesExperimentoLabel.setText(String.valueOf(animalesEnExperimento));
    }

    public void refrescar() {
        actualizarEstadisticas();
    }
}
