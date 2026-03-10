package fi.jyu.ohj2.lahtilit.todo;

import fi.jyu.ohj2.lahtilit.todo.data.Tehtava;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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

    private ObservableList<Tehtava> tehtavat = FXCollections.observableArrayList();


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tehtavat.addListener((ListChangeListener<Tehtava>) change -> {
            paivitaNakyma();
            tallena();
        });

        lataa();
        tehtavaKentta.setOnAction(actionEvent -> {lisaaTehtava();});
        lisaaTehtavaPainike.setOnAction(actionEvent -> {lisaaTehtava();});
    }

    private void paivitaNakyma() {
        tekematta.getChildren().clear();
        tehdyt.getChildren().clear();

        for (Tehtava tehtava : tehtavat){
            CheckBox cb = luoCheckBox(tehtava);
            if(tehtava.isTehty()){
                tehdyt.getChildren().add(cb);
            }else{
                tekematta.getChildren().add(cb);
            }

        }
    }

    private CheckBox luoCheckBox(Tehtava t){
        CheckBox tehtava = new CheckBox(t.getTeksti());
        tehtava.setSelected(t.isTehty());
        tehtava.setOnAction(event ->{
           tehtavat.remove(t);
           tehtavat.add(new Tehtava(t.getTeksti(), !t.isTehty()));
        } );
        return tehtava;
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
        tallena();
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