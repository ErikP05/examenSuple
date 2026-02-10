package app.main;

import app.utils.ConsoleAuth;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Clase principal de la aplicacion JavaFX.
 * Maneja la autenticacion por consola e inicializa la interfaz grafica.
 */
public class MainApp extends Application {
    private Stage epPrimaryStage;
    private BorderPane epRootLayout;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Antes de mostrar la ventana, validar credenciales
        if (!ConsoleAuth.epAuthenticate()) {
            System.exit(1);
        }

        this.epPrimaryStage = primaryStage;
        this.epPrimaryStage.setTitle("BioSystem Laboratory - Sistema de Gestion");
        this.epPrimaryStage.setWidth(1000);
        this.epPrimaryStage.setHeight(700);

        epInitRootLayout();
        // Refactorización: Se elimina la llamada redundante a showDashboard() ya que
        // epInitRootLayout() carga la interfaz completa.
        // showDashboard();
    }

    /**
     * Inicializa el layout raiz de la aplicacion.
     */
    private void epInitRootLayout() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("/fxml/dashboard.fxml"));
            epRootLayout = loader.load();

            Scene scene = new Scene(epRootLayout);
            epPrimaryStage.setScene(scene);
            epPrimaryStage.show();

        } catch (IOException e) {
            System.err.println("Error cargando el layout raiz: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Muestra el dashboard principal.
     * Metodo deprecado por redundancia en la nueva arquitectura.
     */
    /*
     * private void showDashboard() {
     * try {
     * FXMLLoader loader = new FXMLLoader();
     * loader.setLocation(getClass().getResource("/fxml/dashboard.fxml"));
     * BorderPane dashboard = loader.load();
     * epRootLayout.setCenter(dashboard);
     * } catch (IOException e) {
     * System.err.println("Error cargando el dashboard: " + e.getMessage());
     * e.printStackTrace();
     * }
     * }
     */

    /**
     * Punto de entrada principal de la aplicacion.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
