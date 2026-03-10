package sn.isi.com.exam_semester1.client;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class ConnexionController {

    @FXML private TextField username_txt;
    @FXML private PasswordField password_txt;
    @FXML private Button valider_btn;
    @FXML private Hyperlink creer_compte_link;

    private ClientSocket clientSocket = new ClientSocket();

    @FXML
    public void initialize() {
        // Connecter au serveur dès l'ouverture de la page
        if (!clientSocket.connecterServeur()) {
            showAlert("Erreur", "Impossible de se connecter au serveur !");
        }
    }

    @FXML
    public void seConnecter() {
        String username = username_txt.getText().trim();
        String password = password_txt.getText();

        // Vérifications côté client
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Remplissez tous les champs !");
            return;
        }

        // Envoyer au serveur : CONNEXION:username:password
        clientSocket.envoyer("CONNEXION:" + username + ":" + password);

        // Lire la réponse du serveur
        String reponse = clientSocket.lire();

        if (reponse != null && reponse.startsWith("CONNEXION_OK")) {
            // CONNEXION_OK:username:role
            String[] parts = reponse.split(":");
            String role = parts[2];

            // Aller vers la page chat
            goToChat(username, role);

        } else {
            String erreur = reponse != null ? reponse.split(":")[1] : "Erreur serveur";
            showAlert("Erreur", erreur);
        }
    }

    @FXML
    private void goToInscription() throws IOException {
        Stage stage = (Stage) creer_compte_link.getScene().getWindow();
        Parent root = FXMLLoader.load(
                getClass().getResource("/sn/isi/com/exam_semester1/inscription.fxml")
        );
        stage.setScene(new Scene(root));
    }

    private void goToChat(String username, String role) {
        try {
            Stage stage = (Stage) valider_btn.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/sn/isi/com/exam_semester1/chat.fxml")
            );
            Parent root = loader.load();

            // Passer le username, role et clientSocket au ChatController
            ChatController chatController = loader.getController();
            chatController.initialiser(username, role, clientSocket);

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
