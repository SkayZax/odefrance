package fr.univartois.butinfo.odefrance.stock;

import fr.univartois.butinfo.odefrance.model.client.Adresse;
import fr.univartois.butinfo.odefrance.model.client.Commune;
import fr.univartois.butinfo.odefrance.model.stock.Categorie;
import fr.univartois.butinfo.odefrance.model.stock.Entrepot;
import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import fr.univartois.butinfo.odefrance.model.stock.StockGlobal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StockGlobalTest {

    private fr.univartois.butinfo.odefrance.model.stock.StockGlobal stockGlobal;
    private fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot;

    @BeforeEach
    void setUp() {
        // Prépare un StockGlobal vide et un entrepôt fictif pour les tests
        stockGlobal = new StockGlobal();
        Commune commune = new Commune("Arras", "62000");
        Adresse adresse = new Adresse(1, "rue de l'eau", commune);
        entrepot = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(1, "EntrepotTest", adresse);
    }

    /**
     * Teste la méthode sub de StockGlobal.
     * - Vérifie qu'une exception est levée si l'index est invalide.
     * - Vérifie qu'aucune exception n'est levée pour des retraits valides, même jusqu'à quantité 0.
     * - Montre que le code actuel permet d'avoir une quantité négative (ce qui n'est pas souhaité).
     * Données : un stock de 2 unités, retraits successifs, puis tentative de retrait sur index inexistant.
     */
    @Test
    void testSubThrowsExceptionIfNotEnoughStock() {
        fr.univartois.butinfo.odefrance.model.stock.StockEau stockEau = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 2);
        stockGlobal.add(stockEau);
        assertThrows(IndexOutOfBoundsException.class, () -> stockGlobal.sub(1, 1)); // index invalide
        assertDoesNotThrow(() -> stockGlobal.sub(0, 1)); // OK
        assertDoesNotThrow(() -> stockGlobal.sub(0, 1)); // OK, quantité à 0
        assertDoesNotThrow(() -> stockGlobal.sub(0, 0)); // OK, quantité à 0
        stockGlobal.getStocks().get(0).deltaQuantity(-1); // quantité négative possible
        // Le code actuel ne lève pas d'exception si la quantité devient négative, il faudrait l'ajouter dans StockEau/deltaQuantity
    }

    /**
     * Teste l'ajout de stocks avec la même catégorie et le même entrepôt.
     * - Vérifie que les quantités sont additionnées (fusion).
     * Données : deux ajouts de 5 puis 3 unités, on attend une seule entrée de 8 unités.
     */
    @Test
    void testAddModifiesQuantityIfStockExists() {
        fr.univartois.butinfo.odefrance.model.stock.StockEau stockEau1 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 5);
        fr.univartois.butinfo.odefrance.model.stock.StockEau stockEau2 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 3);
        stockGlobal.add(stockEau1);
        stockGlobal.add(stockEau2); // Doit additionner la quantité
        assertEquals(1, stockGlobal.getStocks().size());
        assertEquals(8, stockGlobal.getStocks().get(0).getQuantite());
    }

    /**
     * Teste le tri des stocks par quantité croissante.
     * - Utilise trois entrepôts différents pour éviter la fusion des stocks.
     * - Vérifie que le tri place les quantités dans l'ordre attendu.
     * Données : quantités 10, 5, 20 → après tri : 5, 10, 20.
     */
    @Test
    void testTriQuantite() {
        Commune commune = new Commune("Arras", "62000");
        Adresse adresse1 = new Adresse(1, "rue de l'eau", commune);
        Adresse adresse2 = new Adresse(2, "rue de l'eau", commune);
        Adresse adresse3 = new Adresse(3, "rue de l'eau", commune);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot1 = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(1, "EntrepotTest1", adresse1);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot2 = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(2, "EntrepotTest2", adresse2);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot3 = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(3, "EntrepotTest3", adresse3);

        fr.univartois.butinfo.odefrance.model.stock.StockEau stock1 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 10, entrepot1);
        fr.univartois.butinfo.odefrance.model.stock.StockEau stock2 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_GAZEUSE, 5, entrepot2);
        fr.univartois.butinfo.odefrance.model.stock.StockEau stock3 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 20, entrepot3);
        stockGlobal.add(stock1);
        stockGlobal.add(stock2);
        stockGlobal.add(stock3);
        stockGlobal.triQuantite();
        assertEquals(5, stockGlobal.getStocks().get(0).getQuantite());
        assertEquals(10, stockGlobal.getStocks().get(1).getQuantite());
        assertEquals(20, stockGlobal.getStocks().get(2).getQuantite());
    }

    // Méthode utilitaire pour créer un StockEau avec l'entrepôt par défaut
    private fr.univartois.butinfo.odefrance.model.stock.StockEau createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie categorie, int quantite) {
        return createStockEau(categorie, quantite, entrepot);
    }

    // Méthode utilitaire pour créer un StockEau avec un entrepôt spécifique
    private fr.univartois.butinfo.odefrance.model.stock.StockEau createStockEau(Categorie categorie, int quantite, Entrepot entrepot) {
        fr.univartois.butinfo.odefrance.model.stock.StockEau stockEau = new fr.univartois.butinfo.odefrance.model.stock.StockEau();
        try {
            java.lang.reflect.Field catField = fr.univartois.butinfo.odefrance.model.stock.StockEau.class.getDeclaredField("categorie");
            java.lang.reflect.Field entField = fr.univartois.butinfo.odefrance.model.stock.StockEau.class.getDeclaredField("entrepot");
            java.lang.reflect.Field qteField = StockEau.class.getDeclaredField("quantite");
            catField.setAccessible(true);
            entField.setAccessible(true);
            qteField.setAccessible(true);
            catField.set(stockEau, categorie);
            entField.set(stockEau, entrepot);
            qteField.set(stockEau, quantite);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return stockEau;
    }
}