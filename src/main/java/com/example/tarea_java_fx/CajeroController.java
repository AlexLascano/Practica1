package com.example.tarea_java_fx;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class CajeroController {

    @FXML private Label lblBienvenida;

    private Stage loginStage;

    public void setLoginStage(Stage loginStage) {
        this.loginStage = loginStage;
    }

    @FXML
    private void handleCerrarSesion() {
        try {
            Stage current = (Stage) lblBienvenida.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Login.fxml"));
            Parent root = loader.load();

            Stage loginNuevo = new Stage();
            LoginController ctrl = loader.getController();
            ctrl.setStage(loginNuevo);

            Scene scene = new Scene(root, 400, 340);
            scene.getStylesheets().add(
                    getClass().getResource("styles.css").toExternalForm()
            );
            loginNuevo.setTitle("Login - Práctica 1");
            loginNuevo.setScene(scene);
            loginNuevo.setResizable(false);

            current.close();
            loginNuevo.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSalir() {
        Platform.exit();
    }
}