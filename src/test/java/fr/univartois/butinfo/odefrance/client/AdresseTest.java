package fr.univartois.butinfo.odefrance.client;

import fr.univartois.butinfo.odefrance.model.client.Adresse;
import fr.univartois.butinfo.odefrance.model.client.Commune;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdresseTest {
    @Test
    public void testEgaliteAdressesIdentiques() {
        fr.univartois.butinfo.odefrance.model.client.Commune commune = new fr.univartois.butinfo.odefrance.model.client.Commune("62000", "Arras");
        fr.univartois.butinfo.odefrance.model.client.Adresse adresse1 = new fr.univartois.butinfo.odefrance.model.client.Adresse(12, "rue Victor Hugo", commune);
        fr.univartois.butinfo.odefrance.model.client.Adresse adresse2 = new fr.univartois.butinfo.odefrance.model.client.Adresse(12, "rue Victor Hugo", commune);

        // Deux adresses avec les mêmes valeurs sont considérées égales
        assertEquals(adresse1, adresse2);
    }

    @Test
    public void testInegaliteAdressesDifferentes() {
        fr.univartois.butinfo.odefrance.model.client.Commune commune = new fr.univartois.butinfo.odefrance.model.client.Commune("62000", "Arras");
        fr.univartois.butinfo.odefrance.model.client.Adresse adresse1 = new fr.univartois.butinfo.odefrance.model.client.Adresse(12, "rue Victor Hugo", commune);
        fr.univartois.butinfo.odefrance.model.client.Adresse adresse2 = new fr.univartois.butinfo.odefrance.model.client.Adresse(14, "rue Victor Hugo", commune);
        assertNotEquals(adresse1, adresse2);
    }

    @Test
    public void testEgaliteMemeInstance() {
        fr.univartois.butinfo.odefrance.model.client.Commune commune = new Commune("62000", "Arras");
        fr.univartois.butinfo.odefrance.model.client.Adresse adresse = new Adresse(12, "rue Victor Hugo", commune);
        assertEquals(adresse, adresse);
    }
}