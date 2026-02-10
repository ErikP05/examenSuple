package app.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Controlador para la pantalla de bienvenida.
 */
public class WelcomeController {
    
    @FXML
    private VBox welcomeContainer;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        messageLabel.setText("Bienvenido al Sistema de Laboratorio Biológico");
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}
