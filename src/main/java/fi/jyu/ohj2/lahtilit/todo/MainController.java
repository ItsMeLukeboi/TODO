package fi.jyu.ohj2.lahtilit.todo;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    @FXML
    private TextField tehtavaKentta;
    @FXML
    private Button lisaaTehtavaPainike;
    @FXML
    private VBox tekematta;
    @FXML
    private VBox tehdyt;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tehtavaKentta.setOnAction(actionEvent -> {
            lisaaTehtava();
        });
        lisaaTehtavaPainike.setOnAction(actionEvent -> {
            lisaaTehtava();
        });
    }
    private void lisaaTehtava(){
        String teksti = tehtavaKentta.getText();
        if (teksti == null || teksti.isBlank()) {
            tehtavaKentta.requestFocus();
            return;
        }

        CheckBox tehtava = new CheckBox(teksti);
        tehtava.setOnAction(event ->{
            if (tehtava.isSelected()) {
                tekematta.getChildren().remove(tehtava);
                tehdyt.getChildren().add(tehtava);
            } else{
                tehdyt.getChildren().remove(tehtava);
                tekematta.getChildren().add(tehtava);
            }

        } );
        tekematta.getChildren().add(tehtava);
        tehtavaKentta.clear();
        tehtavaKentta.requestFocus();
    }
}
