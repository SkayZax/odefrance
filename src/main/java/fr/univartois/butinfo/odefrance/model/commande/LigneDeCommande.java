package fr.univartois.butinfo.odefrance.model.commande;

import fr.univartois.butinfo.odefrance.model.stock.Eau;

public class LigneDeCommande {
    private final Eau eau;
    /**
     * Le nombre de bouteilles d'eau
     */
    private final int quantite;

    public LigneDeCommande(Eau eau, int quantite) {
        this.eau = eau;
        this.quantite = quantite;
    }

    public Eau getEau() {
        return eau;
    }

    public int getQuantite() {
        return quantite;
    }

    @Override
    public String toString() {
        return "LigneDeCommande{" +
                "eau=" + eau +
                ", quantite=" + quantite +
                '}';
    }
}
