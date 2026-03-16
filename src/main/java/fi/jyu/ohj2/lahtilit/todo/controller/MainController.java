package fi.jyu.ohj2.lahtilit.todo.controller;

import fi.jyu.ohj2.lahtilit.todo.App;
import fi.jyu.ohj2.lahtilit.todo.model.Tehtava;
import fi.jyu.ohj2.lahtilit.todo.model.Tehtavakokoelma;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.input.MouseButton;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.*;

public class MainController implements Initializable {
    @FXML
    private TextField tehtavaKentta;
    @FXML
    private Button lisaaTehtavaPainike;
    @FXML
    private TableView<Tehtava> tehtavaTaulu;
    @FXML
    private Button poistavalittuPainike;


    Tehtavakokoelma tehtavakokoelma = new Tehtavakokoelma(Path.of("tehtavat.json"));

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        SortedList<Tehtava> tehtavatlajiteltu = tehtavakokoelma.getTehtavat().sorted(Comparator.comparing(Tehtava ::isTehty));
        tehtavaTaulu.setItems(tehtavatlajiteltu);
        tehtavaTaulu.setEditable(true);


        TableColumn<Tehtava, Boolean> tehtySarake = new TableColumn<>("Tehty");
        tehtySarake.setCellValueFactory( cd -> cd.getValue().tehtyProperty());
        tehtySarake.setCellFactory(CheckBoxTableCell.forTableColumn(tehtySarake));
        tehtavaTaulu.getColumns().add(tehtySarake);

        TableColumn<Tehtava, String> tekstiSarake = new TableColumn<>("Tehtava");
        tekstiSarake.setCellValueFactory(cd -> cd.getValue().otsikkoProperty());
        tehtavaTaulu.getColumns().add(tekstiSarake);

        tehtavaTaulu.setRowFactory(tv -> {
            TableRow<Tehtava> rivi = new TableRow<>();
            rivi.setOnMouseClicked(event -> {
                if(event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 2 && !rivi.isEmpty()){
                    Tehtava klikattuTehtava = rivi.getItem();
                    avaaTehtavanMuokkaus(klikattuTehtava);
                }
            });
            return rivi;
        });


        tehtavakokoelma.lataa();
        tehtavaKentta.setOnAction(actionEvent -> {lisaaTehtava();});
        lisaaTehtavaPainike.setOnAction(actionEvent -> {lisaaTehtava();});
        poistavalittuPainike.setOnAction(actionEvent -> poistavalittu());
    }

    private void avaaTehtavanMuokkaus(Tehtava muokattava){
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("edit-tehtava.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            TehtavaEditController ohjain = loader.getController();
            ohjain.setTehtava(muokattava);

            Stage dialogi = new Stage();
            dialogi.setScene(scene);

            dialogi.setTitle("Muokkaa: " + muokattava.getOtsikko());
            dialogi.setMinWidth(400);
            dialogi.setMinHeight(300);
            dialogi.initModality(Modality.APPLICATION_MODAL);


            dialogi.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void poistavalittu() {
        Tehtava valittuTehtava = tehtavaTaulu.getSelectionModel().getSelectedItem();
        if(valittuTehtava == null){
            return;
        }
        tehtavakokoelma.poistatehtava(valittuTehtava);
    }


    private void lisaaTehtava(){
        String teksti = tehtavaKentta.getText();
        tehtavakokoelma.lisaaTehtava(teksti);
        tehtavaKentta.clear();
        tehtavaKentta.requestFocus();
    }


}