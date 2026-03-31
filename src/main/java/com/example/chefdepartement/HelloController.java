package com.example.chefdepartement;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;
public class HelloController {

    @FXML
    private void designerChargeMax() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Désigner charge max");
        dialog.setHeaderText("Désigner la charge max des groupes");
        dialog.setContentText("Charge max :");
        Optional<String> result = dialog.showAndWait();
        if (result.isEmpty()) {
            return;
        }

        String value = result.get().trim();
        try {
            int charge = Integer.parseInt(value);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Charge max");
            alert.setHeaderText(null);
            alert.setContentText("Charge max : " + charge);
            alert.showAndWait();
        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText("Valeur invalide");
            alert.setContentText("Veuillez saisir un entier.");
            alert.showAndWait();
        }
    }

    @FXML
    private void nouveauGroupe() throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("ouvrirgroupe.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = new Stage();
        stage.setTitle("Ouvrir nouveau groupe");
        stage.setScene(scene);
        stage.show();
    }
}
