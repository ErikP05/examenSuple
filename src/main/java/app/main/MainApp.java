package app.main;

import app.utils.ConsoleAuth;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Clase principal de la aplicación JavaFX.
 * Maneja la autenticación por consola e inicializa la interfaz gráfica.
 */
public class MainApp extends Application {

    private Stage primaryStage;
    private BorderPane rootLayout;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Antes de mostrar la ventana, validar credenciales
        if (!ConsoleAuth.authenticate()) {
            System.exit(1);
        }

        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("BioSystem Laboratory - Sistema de Gestión");
        this.primaryStage.setWidth(1000);
        this.primaryStage.setHeight(700);

        initRootLayout();
        showDashboard();
    }

    /**
     * Inicializa el layout raíz de la aplicación.
     */
    private void initRootLayout() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("/fxml/dashboard.fxml"));
            rootLayout = loader.load();

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (IOException e) {
            System.err.println("Error cargando el layout raíz: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Muestra el dashboard principal.
     */
    private void showDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("/fxml/dashboard.fxml"));
            BorderPane dashboard = loader.load();
            rootLayout.setCenter(dashboard);
        } catch (IOException e) {
            System.err.println("Error cargando el dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Punto de entrada principal de la aplicación.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
