package app.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Controlador para la pantalla de bienvenida.
 */
public class WelcomeController {

    @FXML
    private VBox epWelcomeContainer;

    @FXML
    private Label epMessageLabel;

    @FXML
    public void epInitialize() {
        epMessageLabel.setText("Bienvenido al Sistema de Laboratorio Biologico");
    }

    public void epShowMessage(String epMessage) {
        epMessageLabel.setText(epMessage);
    }
}
