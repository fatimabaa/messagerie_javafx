package sn.isi.com.exam_semester1.client;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class InscriptionController {

    @FXML private TextField nom_txt;
    @FXML private TextField prenom_txt;
    @FXML private TextField username_txt;
    @FXML private PasswordField password_txt;
    @FXML private PasswordField password_confirm_txt;
    @FXML private ComboBox<String> role_cbx;
    @FXML private Button valider_btn;

    private ClientSocket clientSocket = new ClientSocket();

    @FXML
    public void initialize() {

        role_cbx.getItems().addAll("ORGANISATEUR", "MEMBRE", "BENEVOLE");
        role_cbx.setValue("MEMBRE");

        clientSocket.connecterServeur();
    }

    @FXML
    public void sInscrire() {
        String username = username_txt.getText().trim();
        String password = password_txt.getText();
        String confirm  = password_confirm_txt.getText();
        String role     = role_cbx.getValue();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Remplissez tous les champs !");
            return;
        }

        if (!password.equals(confirm)) {
            showAlert("Erreur", "Les mots de passe ne correspondent pas !");
            return;
        }

        clientSocket.envoyer("INSCRIPTION:" + username + ":" + password + ":" + role);

        String reponse = clientSocket.lire();

        if (reponse != null && reponse.startsWith("INSCRIPTION_OK")) {
            showAlert("Succès", "Compte créé ! Vous pouvez vous connecter.");

            goToConnexion();
        } else {
            String erreur = reponse != null ? reponse.split(":")[1] : "Erreur serveur";
            showAlert("Erreur", erreur);
        }
    }

    private void goToConnexion() {
        try {
            Stage stage = (Stage) valider_btn.getScene().getWindow();
            Parent root = FXMLLoader.load(
                    getClass().getResource("/sn/isi/com/exam_semester1/connexion.fxml")
            );
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
