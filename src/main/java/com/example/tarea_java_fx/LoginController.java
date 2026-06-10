package com.example.tarea_java_fx;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtContrasena;
    @FXML private ComboBox<String> cmbRol;
    @FXML private Label lblError;

    private Stage stage;

    private static final String USUARIO_ADMIN     = "admin";
    private static final String CONTRASENA_ADMIN  = "admin123";
    private static final String USUARIO_CAJERO    = "cajero";
    private static final String CONTRASENA_CAJERO = "cajero123";

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cmbRol.setItems(FXCollections.observableArrayList("Administrador", "Cajero"));
        cmbRol.getSelectionModel().selectFirst();
        lblError.setVisible(false);
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void handleIngresar() {
        String usuario    = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText().trim();
        String rol        = cmbRol.getValue();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarError("Por favor, ingrese usuario y contraseña.");
            return;
        }

        if (rol.equals("Administrador")) {
            if (usuario.equals(USUARIO_ADMIN) && contrasena.equals(CONTRASENA_ADMIN)) {
                abrirPanel("Administrador.fxml", "Panel de Administrador", true);
            } else {
                mostrarError("Credenciales incorrectas para Administrador.");
            }
        } else {
            if (usuario.equals(USUARIO_CAJERO) && contrasena.equals(CONTRASENA_CAJERO)) {
                abrirPanel("Cajero.fxml", "Panel de Cajero", false);
            } else {
                mostrarError("Credenciales incorrectas para Cajero.");
            }
        }
    }

    private void abrirPanel(String fxml, String titulo, boolean esAdmin) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            if (esAdmin) {
                AdminController ctrl = loader.getController();
                ctrl.setLoginStage(stage);
            } else {
                CajeroController ctrl = loader.getController();
                ctrl.setLoginStage(stage);
            }

            Stage nuevo = new Stage();
            nuevo.setTitle(titulo);
            Scene scene = new Scene(root);
            scene.getStylesheets().add(
                    getClass().getResource("styles.css").toExternalForm()
            );
            nuevo.setScene(scene);
            nuevo.setResizable(false);

            stage.close();   // ← cierra el Login
            nuevo.show();

        } catch (Exception e) {
            mostrarError("Error al abrir: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSalir() {
        Platform.exit();
    }

    private void mostrarError(String msg) {
        lblError.setText(msg);
        lblError.setVisible(true);
    }
}