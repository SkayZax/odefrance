package fr.univartois.butinfo.odefrance.commande;

import fr.univartois.butinfo.odefrance.model.client.ClientParticulier;
import fr.univartois.butinfo.odefrance.model.commande.Commande;
import fr.univartois.butinfo.odefrance.model.stock.Eau;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandeTest {

    private fr.univartois.butinfo.odefrance.model.commande.Commande commande;
    private ClientParticulier client;

    @BeforeEach
    void setUp() {
        client = new ClientParticulier();
        client.setNom("Dupont");
        client.setPrenom("Jean");
        commande = new Commande(client);
    }

    @Test
    @DisplayName("Ajoute une ligne de commande et vérifie qu'elle est bien ajoutée avec les bonnes données")
    void testAddLigneCommande() {
        Eau eau = new Eau("Evian", "Naturelle", 1.50);
        commande.addLigneCommande(eau, 5);

        assertEquals(1, commande.getLignesDeCommande().size());
        assertEquals(eau, commande.getLignesDeCommande().get(0).getEau());
        assertEquals(5, commande.getLignesDeCommande().get(0).getQuantite());
    }

    @Test
    @DisplayName("Met à jour une ligne de commande existante avec une nouvelle quantité")
    void testUpdateLigneCommande() {
        Eau eau = new Eau("Evian", "Naturelle", 1.50);
        commande.addLigneCommande(eau, 5);
        commande.updateLigneCommande(0, 10);

        assertEquals(1, commande.getLignesDeCommande().size());
        assertEquals(10, commande.getLignesDeCommande().get(0).getQuantite());
    }

    @Test
    @DisplayName("Calcule correctement la remise en fonction des points de fidélité pour un client particulier")
    void testMontantDeLaRemise() {
        client.ajoutPointsFidelite(1200);
        Eau eau = new Eau("Evian", "Naturelle", 2.0);
        commande.addLigneCommande(eau, 10);

        double remise = commande.montantDeLaRemise();

        assertEquals(10.0, remise, "La remise calculée est incorrecte.");
    }

    @Test
    @DisplayName("Vérifie le calcul du nombre de bouteilles gratuites pour un client particulier")
    void testNombreBouteillesGratuites() {
        Eau eau = new Eau("Evian", "Naturelle", 1.50);
        commande.addLigneCommande(eau, 13);

        int bouteillesGratuites = commande.nombreBouteillesGratuites();
        assertEquals(1, bouteillesGratuites);
    }

    @Test
    @DisplayName("Calcule correctement le montant total après application de la remise")
    void testMontantTotalCommande() {
        Eau eau1 = new Eau("Evian", "Naturelle", 2.00);
        Eau eau2 = new Eau("Volvic", "Gazeuse", 1.00);

        commande.addLigneCommande(eau1, 5);
        commande.addLigneCommande(eau2, 10);

        double montantTotal = commande.montant();

        assertEquals(15.0, montantTotal);
    }
}