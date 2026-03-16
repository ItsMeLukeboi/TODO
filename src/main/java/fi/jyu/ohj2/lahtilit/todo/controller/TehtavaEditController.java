package fi.jyu.ohj2.lahtilit.todo.controller;

import fi.jyu.ohj2.lahtilit.todo.model.Prioriteetti;
import fi.jyu.ohj2.lahtilit.todo.model.Tehtava;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


public class TehtavaEditController implements Initializable {

    @FXML
    private TextField otsikkoKentta;
    @FXML
    private ComboBox<Prioriteetti> prioriteettiCombo;
    @FXML
    private TextArea kuvausKentta;
    @FXML
    private Button tallenaPainike;
    @FXML
    private Button peruutaPainike;

    private Tehtava muokattavatehtava;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        prioriteettiCombo.setItems(FXCollections.observableArrayList(Prioriteetti.values()));

        peruutaPainike.setOnAction(event  -> sulje());
        tallenaPainike.setOnAction(event -> {
            if(!validoi()){
                return;
            }

            muokattavatehtava.setOtsikko(otsikkoKentta.getText());
            muokattavatehtava.setKuvaus(kuvausKentta.getText());
            muokattavatehtava.setPrioriteetti(prioriteettiCombo.getValue());
            sulje();
        });
    }
    private boolean validoi(){
        otsikkoKentta.setStyle("");
        otsikkoKentta.setPromptText("");
        String otsikko = otsikkoKentta.getText();
        if(otsikko == null || otsikko.isBlank()){
            otsikkoKentta.setStyle("-fx-border-color: red;");
            otsikkoKentta.setText("");
            otsikkoKentta.setPromptText("Lisää otsikko!");
            return false;
        }
        return true;
    }

    private void sulje(){
        Stage ikkuna = (Stage) otsikkoKentta.getScene().getWindow();
        ikkuna.close();
    }

    public void setTehtava(Tehtava muokattavatehtava){
        this.muokattavatehtava = muokattavatehtava;
        otsikkoKentta.setText(muokattavatehtava.getOtsikko());
        kuvausKentta.setText(muokattavatehtava.getKuvaus());
        prioriteettiCombo.setValue(muokattavatehtava.getPrioriteetti());
    }
}
