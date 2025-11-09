package fr.univartois.butinfo.odefrance.commande;

import fr.univartois.butinfo.odefrance.model.client.Client;
import fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande;
import fr.univartois.butinfo.odefrance.model.paiement.RemisesPossibles;
import fr.univartois.butinfo.odefrance.model.stock.Eau;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Commande implements RemisesPossibles {
    private final int id;

    private static int nextId = 0;
    private final ObservableList<fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande> lignesDeCommande;
    private final Client client;

    public Commande(Client client) {
        this.id = nextId++;
        this.client = client;
        lignesDeCommande = FXCollections.observableArrayList();
    }

    /*
        Méthode pour récupérer les lignes d'une commande
     */
    public ObservableList<fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande> getLignesDeCommande() {
        return lignesDeCommande;
    }

    @Override
    public double montantDeLaRemise() {
        int reduce = 0;
        if ("Particulier".equals(client.getTypeClient())) {
            reduce = Math.min(client.getPointsFidelite() / 100, 10);
        }
        return montantTotal() * reduce;
    }

    private double montantTotal() {
        //double montant= 0;
        return lignesDeCommande.stream().reduce(0.0, (montant, e) -> montant += e.getQuantite(), Double::sum);
    }

    public double montant() {
        return montantTotal() - montantDeLaRemise();
    }

    @Override
    public int nombreBouteillesGratuites() {
        if ("Particulier".equals(client.getTypeClient()))
            return nombreBouteillesGratuites(12);
        if ("Établissement public".equals(client.getTypeClient()))
            return nombreBouteillesGratuites(60);
        if ("Entreprise".equals(client.getTypeClient()))
            return nombreBouteillesGratuites(120);
        return 0;
    }

    private int nombreBouteillesGratuites(int bloc) {
        return lignesDeCommande.stream().reduce(0, (nb, ligne) -> nb + (ligne.getQuantite() / bloc), Integer::sum);
    }

    public void addLigneCommande(Eau eau, int quantite) {
        lignesDeCommande.add(new fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande(eau, quantite));
    }

    void updateLigneCommande(int index, int quantite) {
        fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande ligneDeCommande = lignesDeCommande.remove(index);
        lignesDeCommande.add(new LigneDeCommande(ligneDeCommande.getEau(), quantite));
    }

    public Client getClient() {
        return client;
    }

    public int getId() {
        return id;
    }
}
