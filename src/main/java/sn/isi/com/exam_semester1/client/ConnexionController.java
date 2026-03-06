package sn.isi.com.exam_semester1.client;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class ConnexionController {
    @FXML
    private Hyperlink creer_compte_link;

    @FXML
    private PasswordField password_txt;

    @FXML
    private TextField username_txt;

    @FXML
    private Button valider_btn;

    @FXML
    private void goToInscription() throws IOException {

        Stage stage = (Stage) creer_compte_link.getScene().getWindow();

        Parent root = FXMLLoader.load(
                getClass().getResource("/sn/isi/com/exam_semester1/inscription.fxml")
        );

        stage.setScene(new Scene(root));
    }



}
