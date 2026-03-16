package fi.jyu.ohj2.lahtilit.todo.model;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Tehtavakokoelma {
    private ObservableList<Tehtava> tehtavat = FXCollections.observableArrayList(
            tehtava -> new Observable[] {
                    tehtava.tehtyProperty(),
                    tehtava.otsikkoProperty(),
                    tehtava.kuvausProperty(),
                    tehtava.prioriteettiProperty()

            }
    );
    public Tehtavakokoelma(Path polku){
        this.polku = polku;
        tehtavat.addListener((ListChangeListener<Tehtava>) change -> {
            tallena();
        });
    }
    public ObservableList<Tehtava> getTehtavat(){
        return this.tehtavat;
    }

    private final Path polku;

    public void lataa() {
        if(Files.notExists(polku)){
            return;
        }
        try{
            ObjectMapper mapper = new ObjectMapper();
            List<Tehtava> kaikiTehtavat = mapper.readValue(polku, new TypeReference<>() {});
            tehtavat.addAll(kaikiTehtavat);
        }catch (JacksonException e){
            IO.println("Virhe" + e.getMessage());
        }
    }
    public void tallena(){
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue((polku), tehtavat);
    }
    public void poistatehtava(Tehtava tehtava){
        if(tehtava == null){
            return;
        }
        tehtavat.remove(tehtava);
    }

    public void  lisaaTehtava(String otsikko){
        if(otsikko == null || otsikko.isBlank()){
            return;
        }
        tehtavat.add(new Tehtava(otsikko.trim(), false));
    }
}
