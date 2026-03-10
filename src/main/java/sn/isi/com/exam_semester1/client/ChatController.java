package sn.isi.com.exam_semester1.client;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ChatController {

    @FXML private Label welcomeLabel;
    @FXML private ListView<String> usersListView;
    @FXML private ListView<String> messagesListView;
    @FXML private TextField messageField;
    @FXML private Button sendBtn;
    @FXML private Button voirTousBtn;

    @FXML
    public void envoyerMessage() { }

    @FXML
    public void seDeconnecter() { }

    @FXML
    public void voirTousMembres() { }

    public void initialiser(String username, String role, ClientSocket clientSocket) {
        welcomeLabel.setText("Bienvenue " + username + " !");
        if ("ORGANISATEUR".equals(role)) {
            voirTousBtn.setVisible(true);
        }
    }
}