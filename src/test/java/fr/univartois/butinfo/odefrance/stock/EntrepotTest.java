package fr.univartois.butinfo.odefrance.stock;
import fr.univartois.butinfo.odefrance.model.client.Commune;
import fr.univartois.butinfo.odefrance.model.client.Adresse;
import fr.univartois.butinfo.odefrance.model.stock.Entrepot;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EntrepotTest {
    // Vérifie que deux entrepôts avec des codes différents ne sont pas égaux même avec la même adresse
    @Test
    public void testInstancesDifferentesNeSontPasEgales() {
        Commune arras = new Commune("62000", "Arras");
        Adresse adresse = new Adresse(12, "rue Victor Hugo", arras);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot1 = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(1, "Entrepot Nord", adresse);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot2 = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(2, "Entrepot Sud", adresse);
        assertNotEquals(entrepot1, entrepot2);
    }

    // Vérifie que deux références vers le même entrepôt sont égales
    @Test
    public void testMemeInstanceEgale() {
        Commune arras = new Commune("62000", "Arras");
        Adresse adresse = new Adresse(12, "rue Victor Hugo", arras);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot1 = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(1, "Entrepot Nord", adresse);
        Entrepot entrepot2 = entrepot1;
        assertEquals(entrepot1, entrepot2);
    }
}