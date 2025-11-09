package fr.univartois.butinfo.odefrance.stock;

import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class StockGlobal {
    private final ObservableList<fr.univartois.butinfo.odefrance.model.stock.StockEau> stocks;

    public StockGlobal() {
        stocks = FXCollections.observableArrayList();
    }

    public void add(fr.univartois.butinfo.odefrance.model.stock.StockEau stock) {
        // Recherche si le stock existe déjà dans la liste
        int index = stocks.indexOf(stock);
        if (index >= 0) {
            // Si le stock existe déjà, met à jour la quantité
            stocks.get(index).deltaQuantity(stock.getQuantite());
        } else {
            // Sinon, ajoute un nouveau stock
            stocks.add(stock);
        }
    }

    public void sub(int index, int quantite) {
        if (index < 0 || index >= stocks.size()) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        stocks.get(index).deltaQuantity(-quantite);
    }

    public void triQuantite() {
        // Trie les stocks par quantité
        FXCollections.sort(stocks, fr.univartois.butinfo.odefrance.model.stock.StockEau.QuantityComparator);
    }

    // Getter pour récupérer les stocks
    public ObservableList<StockEau> getStocks() {
        return stocks;
    }
}