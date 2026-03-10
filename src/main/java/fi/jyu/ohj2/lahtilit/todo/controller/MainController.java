package fi.jyu.ohj2.lahtilit.todo.controller;

import fi.jyu.ohj2.lahtilit.todo.model.Tehtava;
import fi.jyu.ohj2.lahtilit.todo.model.Tehtavakokoelma;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.layout.VBox;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.net.URL;
import java.nio.file.Files;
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


    Tehtavakokoelma tehtavakokoelma = new Tehtavakokoelma();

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
        tekstiSarake.setCellValueFactory(cd -> cd.getValue().tekstiProperty());
        tehtavaTaulu.getColumns().add(tekstiSarake);

        tehtavakokoelma.lataa();
        tehtavaKentta.setOnAction(actionEvent -> {lisaaTehtava();});
        lisaaTehtavaPainike.setOnAction(actionEvent -> {lisaaTehtava();});
        poistavalittuPainike.setOnAction(actionEvent -> poistavalittu());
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