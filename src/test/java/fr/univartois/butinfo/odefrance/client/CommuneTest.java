package fr.univartois.butinfo.odefrance.client;

import fr.univartois.butinfo.odefrance.model.client.Commune;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommuneTest {
    // Vérifie que deux communes avec des codes postaux, noms et départements différents ne sont pas égales
    @Test
    public void testInstancesDifferentesNeSontPasEgales() {
        fr.univartois.butinfo.odefrance.model.client.Commune commune1 = new fr.univartois.butinfo.odefrance.model.client.Commune("62000", "Arras");
        fr.univartois.butinfo.odefrance.model.client.Commune commune2 = new fr.univartois.butinfo.odefrance.model.client.Commune("75000", "Paris");
        assertNotEquals(commune1, commune2);
    }

    // Vérifie que deux références vers la même commune sont égales
    @Test
    public void testMemeInstanceEgale() {
        fr.univartois.butinfo.odefrance.model.client.Commune commune1 = new fr.univartois.butinfo.odefrance.model.client.Commune("62000", "Arras");
        Commune commune2 = commune1;
        assertEquals(commune1, commune2);
    }
}