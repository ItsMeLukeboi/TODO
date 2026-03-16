import fi.jyu.ohj2.lahtilit.todo.model.Tehtava;
import fi.jyu.ohj2.lahtilit.todo.model.Tehtavakokoelma;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class TehtavaKokoelmaTest {
        @Test
        void tehtavakokoelmaTehtavanLisasToimii(){
             //1. Arragne
            Tehtavakokoelma tehtavakokoelma = new Tehtavakokoelma(Path.of("tehtava.json"));
            //2. Act
            tehtavakokoelma.lisaaTehtava("Nuku");
            //3. Assert
            assertEquals(1, tehtavakokoelma.getTehtavat().size(), "Uusi tehtava lisattiin");

            Tehtava tehtava = tehtavakokoelma.getTehtavat().getFirst();
            assertEquals("Nuku", tehtava.getOtsikko(), "Otsikko on oikein");
            assertFalse(tehtava.isTehty(), "Uusi tehtävä on tekemättä");

    }
    @Test
    void tehtavakokoelmassaTehtavanPoistoToimii(){
            Tehtavakokoelma tehtavakokoelma = new Tehtavakokoelma(Path.of("tehtavatest.json"));
            tehtavakokoelma.lisaaTehtava("nuku");
            Tehtava tehtava = tehtavakokoelma.getTehtavat().getFirst();
            tehtavakokoelma.poistatehtava(tehtava);
            assertEquals(0, tehtavakokoelma.getTehtavat().size(), "Tehtavan poisto toimii");
    }
    @Test
    void tehtavakokelmaTyhjanTehtavanLisaysEiToimi(){
            Tehtavakokoelma tehtavakokoelma = new Tehtavakokoelma(Path.of("tehtavatest.json"));
            tehtavakokoelma.lisaaTehtava(null);
            assertEquals(0,tehtavakokoelma.getTehtavat().size(), "null ei voitu lisätä");

            tehtavakokoelma.lisaaTehtava("");
            assertEquals(0,tehtavakokoelma.getTehtavat().size(), "tyhjää ei voitu lisätä");

            tehtavakokoelma.lisaaTehtava("    ");
            assertEquals(0,tehtavakokoelma.getTehtavat().size(), "vain välilyentejä ei voitu lisätä");
    }
}
