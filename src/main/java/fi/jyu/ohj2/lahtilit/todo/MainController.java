package fi.jyu.ohj2.lahtilit.todo;

import fi.jyu.ohj2.lahtilit.todo.data.Tehtava;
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


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lataa();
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
        tekematta.getChildren().add(luoCheckBox(teksti, false));
        tehtavaKentta.clear();
        tehtavaKentta.requestFocus();
        tallena();


    }
    private CheckBox luoCheckBox(String teksti, boolean tehty){
        CheckBox tehtava = new CheckBox(teksti);
        tehtava.setSelected(tehty);
        tehtava.setOnAction(event ->{
            if (tehtava.isSelected()) {
                tekematta.getChildren().remove(tehtava);
                tehdyt.getChildren().add(tehtava);
            } else{
                tehdyt.getChildren().remove(tehtava);
                tekematta.getChildren().add(tehtava);
            }
            tallena();
        } );
        return tehtava;
    }
    private void lataa() {
        Path path = Path.of("tehtavat.json");
        if(Files.notExists(path)){
            return;
        }
        try{
            ObjectMapper mapper = new ObjectMapper();
            List<Tehtava> tehtavat = mapper.readValue(path, new TypeReference<>() {});
            for(Tehtava t : tehtavat){
                CheckBox cb = luoCheckBox(t.getTeksti(), t.isTehty());
                if(t.isTehty()){
                    tehdyt.getChildren().add(cb);
                }else{
                    tekematta.getChildren().add(cb);
                }
            }
        }catch (JacksonException e){
            IO.println("Virhe" + e.getMessage());
        }
    }
    private void tallena(){
        List<Tehtava> tehtavat = new ArrayList<>();
        tehtavat.addAll(haeTehtavat(tekematta));
        tehtavat.addAll(haeTehtavat(tehdyt));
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
