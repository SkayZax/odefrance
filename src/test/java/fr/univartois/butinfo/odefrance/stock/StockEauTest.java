package fr.univartois.butinfo.odefrance.stock;

import fr.univartois.butinfo.odefrance.model.stock.Categorie;
import fr.univartois.butinfo.odefrance.model.stock.Entrepot;
import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import fr.univartois.butinfo.odefrance.model.client.Adresse;
import fr.univartois.butinfo.odefrance.model.client.Commune;

public class StockEauTest {
    @Test
    public void testEgaliteStocksIdentiques() {
        Commune commune = new Commune("62000", "Arras");
        Adresse adresse = new Adresse(1, "rue Test", commune);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(1, "Test", adresse);

        fr.univartois.butinfo.odefrance.model.stock.StockEau stock1 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 100, entrepot);
        fr.univartois.butinfo.odefrance.model.stock.StockEau stock2 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 100, entrepot);

        assertEquals(stock1, stock2);
    }

    @Test
    public void testInegaliteCategorieDifferente() {
        Commune commune = new Commune("62000", "Arras");
        Adresse adresse = new Adresse(1, "rue Test", commune);
        fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot = new fr.univartois.butinfo.odefrance.model.stock.Entrepot(1, "Test", adresse);

        fr.univartois.butinfo.odefrance.model.stock.StockEau stock1 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_PLATE, 100, entrepot);
        fr.univartois.butinfo.odefrance.model.stock.StockEau stock2 = createStockEau(fr.univartois.butinfo.odefrance.model.stock.Categorie.EAU_GAZEUSE, 100, entrepot);

        assertNotEquals(stock1, stock2);
    }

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