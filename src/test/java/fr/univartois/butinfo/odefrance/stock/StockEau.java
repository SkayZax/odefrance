package fr.univartois.butinfo.odefrance.stock;

import fr.univartois.butinfo.odefrance.model.stock.Categorie;
import fr.univartois.butinfo.odefrance.model.stock.Entrepot;

import java.util.Comparator;
import java.util.Objects;

public class StockEau {
    private fr.univartois.butinfo.odefrance.model.stock.Categorie categorie;
    private fr.univartois.butinfo.odefrance.model.stock.Entrepot entrepot;
    /**
     * Le nombre de caisses de bouteilles.
     */
    private int quantite;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof fr.univartois.butinfo.odefrance.model.stock.StockEau stockEau)) return false;
        return categorie == stockEau.getCategorie() && Objects.equals(entrepot, stockEau.getEntrepot());
    }

    @Override
    public int hashCode() {
        return Objects.hash(categorie, entrepot);
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public Entrepot getEntrepot() {
        return entrepot;
    }

    public int getQuantite() {
        return quantite;
    }

    public void deltaQuantity(int quantite) {
        this.quantite += quantite;
    }


    public static Comparator<fr.univartois.butinfo.odefrance.model.stock.StockEau> QuantityComparator = new Comparator<fr.univartois.butinfo.odefrance.model.stock.StockEau>() {
        @Override
        public int compare(fr.univartois.butinfo.odefrance.model.stock.StockEau o1, fr.univartois.butinfo.odefrance.model.stock.StockEau o2) {
            return o1.getQuantite() - o2.getQuantite();
        }
    };

    @Override
    public String toString() {
        return "StockEau{" +
                "categorie=" + categorie +
                ", entrepot=" + entrepot +
                ", quantite=" + quantite +
                '}';
    }
}
