package fi.jyu.ohj2.lahtilit.todo;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    @FXML
    private TextField tehtavaKentta;
    @FXML
    private Button lisaaTehtavaPainike;
    @FXML
    private Label tehdyt;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lisaaTehtavaPainike.setOnAction(actionEvent -> {
            String teksti = tehtavaKentta.getText();
            tehdyt.setText(tehdyt.getText() + teksti + "\n");
        });
    }
}
