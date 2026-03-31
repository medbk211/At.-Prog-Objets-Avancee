package com.example.chefdepartement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class OuvrirGroupeController implements Initializable {

    @FXML
    private TextField tfnom;

    @FXML
    private ToggleGroup niveau;

    @FXML
    private ComboBox<String> option;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        option.getItems().addAll("DSI", "RSI", "SEM", "TWIN");
        option.getSelectionModel().selectFirst();
    }

    @FXML
    private void annuler(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.hide();
    }

    @FXML
    private void creerGroupe(ActionEvent event) {
        String nom = tfnom.getText() == null ? "" : tfnom.getText().trim();
        String niveauValue = "";
        if (niveau != null && niveau.getSelectedToggle() != null) {
            Object data = niveau.getSelectedToggle().getUserData();
            niveauValue = data == null ? "" : data.toString();
        }
        String optionValue = option.getValue() == null ? "" : option.getValue();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Nouveau groupe");
        alert.setHeaderText("Informations du groupe");
        alert.setContentText(
                "Niveau : " + niveauValue + "\n" +
                "Nom : " + nom + "\n" +
                "Option : " + optionValue
        );
        alert.showAndWait();
    }
}
