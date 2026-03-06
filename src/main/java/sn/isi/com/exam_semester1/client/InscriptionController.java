package sn.isi.com.exam_semester1.client;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class InscriptionController {
    @FXML
    private TextField nom_txt;

    @FXML
    private PasswordField password_confirm_txt;

    @FXML
    private PasswordField password_txt;

    @FXML
    private TextField prenom_txt;

    @FXML
    private ComboBox<?> role_cbx;

    @FXML
    private TextField username_txt;

    @FXML
    private Button valider_btn;
}
