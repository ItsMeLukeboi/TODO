package fi.jyu.ohj2.lahtilit.todo;

import fi.jyu.ohj2.lahtilit.todo.data.Tehtava;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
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

    private ObservableList<Tehtava> tehtavat = FXCollections.observableArrayList(
            tehtava -> new Observable[] {
                    tehtava.tehtyProperty()
            }
    );


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tehtavat.addListener((ListChangeListener<Tehtava>) change -> {
            tallena();
        });

        SortedList<Tehtava> tehtavatlajiteltu = tehtavat.sorted(Comparator.comparing(Tehtava ::isTehty));
        tehtavaTaulu.setItems(tehtavatlajiteltu);
        tehtavaTaulu.setEditable(true);


        TableColumn<Tehtava, Boolean> tehtySarake = new TableColumn<>("Tehty");
        tehtySarake.setCellValueFactory( cd -> cd.getValue().tehtyProperty());
        tehtySarake.setCellFactory(CheckBoxTableCell.forTableColumn(tehtySarake));
        tehtavaTaulu.getColumns().add(tehtySarake);

        TableColumn<Tehtava, String> tekstiSarake = new TableColumn<>("Tehtava");
        tekstiSarake.setCellValueFactory(cd -> cd.getValue().tekstiProperty());
        tehtavaTaulu.getColumns().add(tekstiSarake);

        lataa();
        tehtavaKentta.setOnAction(actionEvent -> {lisaaTehtava();});
        lisaaTehtavaPainike.setOnAction(actionEvent -> {lisaaTehtava();});
        poistavalittuPainike.setOnAction(actionEvent -> poistavalittu());
    }

    private void poistavalittu() {
        Tehtava valittuTehtava = tehtavaTaulu.getSelectionModel().getSelectedItem();
        if(valittuTehtava == null){
            return;
        }
        tehtavat.remove(valittuTehtava);
    }


    private void lisaaTehtava(){
        String teksti = tehtavaKentta.getText();
        if (teksti == null || teksti.isBlank()) {
            tehtavaKentta.requestFocus();
            return;
        }
        tehtavat.add(new Tehtava(teksti, false));
        tehtavaKentta.clear();
        tehtavaKentta.requestFocus();
    }

    private void lataa() {
        Path path = Path.of("tehtavat.json");
        if(Files.notExists(path)){
            return;
        }
        try{
            ObjectMapper mapper = new ObjectMapper();
            List<Tehtava> kaikiTehtavat = mapper.readValue(path, new TypeReference<>() {});
            tehtavat.addAll(kaikiTehtavat);
        }catch (JacksonException e){
            IO.println("Virhe" + e.getMessage());
        }
    }
    private void tallena(){
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(Path.of("tehtavat.json"), tehtavat);
    }
    private List<Tehtava> haeTehtavat(VBox vbox){
        return vbox.getChildren().stream()
                .map(n -> (CheckBox) n)
                .map(cb -> new Tehtava(cb.getText(),cb.isSelected()))
                .toList();
    }
}