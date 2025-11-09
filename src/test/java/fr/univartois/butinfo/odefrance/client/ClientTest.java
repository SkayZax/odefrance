package fr.univartois.butinfo.odefrance.client;

import fr.univartois.butinfo.odefrance.model.client.ClientEntreprise;
import fr.univartois.butinfo.odefrance.model.client.ClientEtablissementPublic;
import fr.univartois.butinfo.odefrance.model.client.ClientParticulier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClientTest {

    //1er Test sur la classe ClientEntreprise. On vérifie que pour la méthode ajoutPointsFidelite(), on obtient bien 10 points tous les 1 000€ dépensés. En partant de ce principe,
    //si une entreprise dépense 2 800€, il faut s'assurer que le nombre de point de fidélités obtenu est bien de 20 (2 * 1000 = 2 000). Si on obtient plus ou moins de points, le test sera faux.
    @Test
    void testAjoutPointsFideliteEntreprise() {
        fr.univartois.butinfo.odefrance.model.client.ClientEntreprise client = new ClientEntreprise();
        client.ajoutPointsFidelite(2800);
        assertEquals(20, client.getPointsFidelite());
    }

    //2ème test sur la classe ClientEtablissementPublic. On vérifie cette fois-ci que pour 500€ dépensés, on obtient bien 10 points. Ansi, dans ce test, on s'assure que si un
    //établissement public dépense 1 600€, il obtient bien 30 points (3 * 500 = 1 500).
    @Test
    void testAjoutPointsFideliteEtablissementPublic() {
        fr.univartois.butinfo.odefrance.model.client.ClientEtablissementPublic client = new ClientEtablissementPublic();
        client.ajoutPointsFidelite(1600);
        assertEquals(30, client.getPointsFidelite());
    }

    //3ème test sur la classe ClientParticulier. Cette fois, on vérifie que pour 100€ dépensés, on obtient bien 10 points. Ansi, dans ce test, on s'assure que si un
    //Particulier dépense 270€, il obtient bien 20 points (2 * 100 = 200).
    @Test
    void testAjoutPointsFideliteParticulier() {
        fr.univartois.butinfo.odefrance.model.client.ClientParticulier client = new ClientParticulier();
        client.ajoutPointsFidelite(270);
        assertEquals(20, client.getPointsFidelite());
    }
}

