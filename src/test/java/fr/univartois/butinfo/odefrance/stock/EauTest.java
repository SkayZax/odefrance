package fr.univartois.butinfo.odefrance.stock;


import fr.univartois.butinfo.odefrance.model.stock.Eau;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EauTest {
    // Teste que deux objets Eau différents ne sont pas égaux.
    @Test
    public void testInstanceDifferent() {
        fr.univartois.butinfo.odefrance.model.stock.Eau eau1 = new fr.univartois.butinfo.odefrance.model.stock.Eau("Evian", "Plate", 1.5);
        fr.univartois.butinfo.odefrance.model.stock.Eau eau2 = new fr.univartois.butinfo.odefrance.model.stock.Eau("Vittel", "Gazeuse", 1.8);
        assertNotEquals(eau1, eau2);
    }
    // Teste que deux références vers le même objet Eau sont égales.
    @Test
    public void testMemeInstanceEgale() {
        fr.univartois.butinfo.odefrance.model.stock.Eau eau1 = new fr.univartois.butinfo.odefrance.model.stock.Eau("Evian", "Plate", 1.5);
        Eau eau2 = eau1;
        assertEquals(eau1, eau2);
    }
}
